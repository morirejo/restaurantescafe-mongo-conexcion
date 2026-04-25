/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.itson.conexionmongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.Arrays;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

/**
 *
 * @author LABORATORIOS
 */
public class ConexionMongoDB {

    public static void main(String[] args) {
        MongoClient cafes = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase basedatos = cafes.getDatabase("restaurantesDB");
        MongoCollection<Document> coleccion = basedatos.getCollection("cafes");
        
        Document cafePlaza = new Document("name", "Cafe de la Plaza")
                .append("stars", 4.3)
                .append("categories", Arrays.asList("Cafe", "Postres", "Desayuno"));
        coleccion.insertOne(cafePlaza);
        
        ArrayList<Document> listaCafes = new ArrayList<>();
        listaCafes.add(new Document("name", "Espresso Express")
                .append("stars", 4.8)
                .append("categories", Arrays.asList("Cafe", "Rapido", "Takeaway")));
        listaCafes.add(new Document("name", "The Tea House")
                .append("stars", 3.9)
                .append("categories", Arrays.asList("Te", "Infusiones", "Postres")));
        listaCafes.add(new Document("name", "Morning Brew")
                .append("stars", 4.0)
                .append("categories", Arrays.asList("Cafe", "Desayuno", "Bakery")));
        coleccion.insertMany(listaCafes);

        
        System.out.println("4.5 o mas estrellas");
        for (Document d : coleccion.find(Filters.gte("stars", 4.5))) {
            System.out.println(d.toJson());
        }

        System.out.println("cafes que empiecen con cafe");
        for (Document d : coleccion.find(Filters.regex("name", "Cafe"))) {
            System.out.println(d.toJson());
        }

        System.out.println("postres");
        for (Document d : coleccion.find(Filters.in("categories", "Postres"))) {
            System.out.println(d.toJson());
        }

        System.out.println("entre 3 y 4.3 estrellas");
        for (Document d : coleccion.find(Filters.and(Filters.gte("stars", 3), Filters.lte("stars", 4.3)))) {
            System.out.println(d.toJson());
        }

        System.out.println("Nombres empiecen con t");
        for (Document d : coleccion.find(Filters.regex("name", "^T"))) {
            System.out.println(d.toJson());
        }

        coleccion.updateOne(Filters.eq("name", "Morning Brew"), Updates.set("stars", 4.5));

        coleccion.updateMany(Filters.or(Filters.in("categories", "Bakery"), Filters.in("categories", "Desayuno")), 
                Updates.inc("stars", 0.2));

        coleccion.updateOne(Filters.eq("name", "Cafe de la Plaza"), 
                Updates.combine(Updates.set("phone", "555-111-2222"), Updates.set("open", true)));

        coleccion.deleteOne(Filters.eq("name", "Espresso Express"));

        coleccion.deleteMany(Filters.lt("stars", 4));

        coleccion.deleteMany(Filters.or(Filters.in("categories", "Takeaway"), Filters.in("categories", "Infusiones")));
        
    }
        
}
