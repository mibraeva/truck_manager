package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import models.Driver;
import models.Truck;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtil {


    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static final Path TRUCKS_PATH = Paths.get("src/data/trucks.json");
    private static final Path DRIVERS_PATH = Paths.get("src/data/drivers.json");


    private FileUtil() {
    }


    public static Truck[] readTruck() {

        try {
            String read = Files.readString(TRUCKS_PATH);

            return GSON.fromJson(read, Truck[].class);
        } catch (IOException e) {
            e.printStackTrace();

        }
        return new Truck[3];

    }

    public static Driver[] readDrivers() {
        try {
            String read = Files.readString(DRIVERS_PATH);
            return GSON.fromJson(read, Driver[].class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Driver[3];

    }

    public static void writeFile(Truck[] trucks) {
        String newJson = GSON.toJson(trucks);

        byte[] strToBytes = newJson.getBytes();


        try {
            Files.write(TRUCKS_PATH, strToBytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writeDrivers(Driver[] drivers) {
        String newJson = GSON.toJson(drivers);

        byte[] strToBytes = newJson.getBytes();

        try {
            Files.write(DRIVERS_PATH, strToBytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
