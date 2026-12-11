package AISlop;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CanteenLog {
    public void saveOrders(Order[] orders, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Order order : orders) {
                writer.write(order.toFileLine());
                writer.newLine();
            }
            System.out.println("Saved " + orders.length + " orders to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void readOrders(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println();
            System.out.println("----- Daily Canteen Report -----");

            double totalSales = 0;
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String itemName = parts[0];
                int quantity = Integer.parseInt(parts[1]);
                double unitPrice = Double.parseDouble(parts[2]);

                Order order = new Order(itemName, quantity, unitPrice);
                double lineTotal = order.getTotal();
                totalSales += lineTotal;

                System.out.printf("%-14s x%-3d = %7.2f Tk%n", order.getItemName(), order.getQuantity(), lineTotal);
            }

            System.out.println("--------------------------------");
            System.out.printf("Total sales: %.2f Tk%n", totalSales);
            System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}