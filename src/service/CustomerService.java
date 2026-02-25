package service;
import model.Customer;
import model.PrintClass;
import model.Taxi;

import java.util.*;
public class CustomerService {
    private Map<Integer, Taxi> taxiMap = new HashMap<>();
    private Map<Integer, Customer> customerMap = new HashMap<>();
    private Map<Integer,List<PrintClass>> printMap = new HashMap<>();
    private List<Taxi> taxiList = new ArrayList<>();
    private Taxi bextTaxi = null;
    public void addTaxi(int n)
    {
        for(int i=1;i<=n;i++) {
            Taxi taxi = new Taxi(i);
            taxiMap.put(taxi.getTaxiId(),taxi);
        }
    }
    public void bookTaxi(Customer customer)
    {
        taxiList.clear();
        bextTaxi = null;
        customerMap.put(customer.getId(), customer);
        for(Taxi i:taxiMap.values())
        {
            if(i.getisAvailable())
                taxiList.add(i);
        }
        int minDist = Integer.MAX_VALUE;
        int minEarning = Integer.MAX_VALUE;
        for(Taxi i:taxiList)
        {
            int dist = Math.abs(i.getCurrLoc().charAt(0)-customer.getPickLoc().charAt(0));
            if(dist<minDist)
            {
                minDist = dist;
                minEarning = (int)i.getEarning();
                bextTaxi = i;
            }
            else if(dist == minDist)
            {
                if(i.getEarning()<minEarning)
                {
                    minEarning = (int) i.getEarning();
                    bextTaxi = i;
                }
            }
        }
        if(bextTaxi == null){
            System.out.println("No taxi availabe");
            return;
        }
        PrintClass booking = new PrintClass(bextTaxi.getTaxiId(),customer.getId(),customer.getPickLoc(), customer.getDropLoc(), customer.getPickTime());
        printMap.putIfAbsent(bextTaxi.getTaxiId(),new ArrayList<>());
        printMap.get(bextTaxi.getTaxiId()).add(booking);
        bextTaxi.setCurrLoc(customer.getDropLoc());
        bextTaxi.setEarning(bextTaxi.getEarning()+booking.getCharge());
        System.out.println("Taxi Alloted");
        System.out.println("Taxi ID: "+bextTaxi.getTaxiId());
    }
    public void viewAllTaxi(){
        for(Map.Entry<Integer,List<PrintClass>> en:printMap.entrySet())
        {
            System.out.println("Taxi Id: "+en.getKey());
            System.out.println("Total earning: "+taxiMap.get(en.getKey()).getEarning());
            System.out.println(en.getValue());
        }
    }
}
