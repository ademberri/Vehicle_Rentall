package com.example.vehiclerental.utils;

import android.content.Context;
import com.example.vehiclerental.models.Rental; // Make sure this is imported
import com.example.vehiclerental.models.Vehicle;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class DataStorage {

    private static final String VEHICLE_FILE = "vehicles.dat";
    private static final String RENTAL_FILE = "rentals.dat";

    public static void saveVehicles(Context context, ArrayList<Vehicle> vehicles) {
        saveList(context, vehicles, VEHICLE_FILE);
    }

    public static ArrayList<Vehicle> loadVehicles(Context context) {
        return loadList(context, VEHICLE_FILE);
    }

    public static void saveRentals(Context context, ArrayList<Rental> rentals) {
        saveList(context, rentals, RENTAL_FILE);
    }

    public static ArrayList<Rental> loadRentals(Context context) {
        return loadList(context, RENTAL_FILE);
    }

    private static <T> void saveList(Context context, ArrayList<T> list, String filename) {
        try {
            FileOutputStream fos = context.openFileOutput(filename, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(list);
            oos.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static <T> ArrayList<T> loadList(Context context, String filename) {
        ArrayList<T> list = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(filename);
            ObjectInputStream ois = new ObjectInputStream(fis);
            list = (ArrayList<T>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) {
            return new ArrayList<>();
        }
        return list;
    }
}