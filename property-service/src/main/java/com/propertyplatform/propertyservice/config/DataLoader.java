package com.propertyplatform.propertyservice.config;

import com.propertyplatform.propertyservice.entity.Property;
import com.propertyplatform.propertyservice.repository.PropertyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

/**
 * DATA LOADER — Loads sample properties on startup.
 * CommandLineRunner runs AFTER Spring Boot finishes starting.
 */
@Configuration
public class DataLoader {

    /** Helper to create a Property with all fields set */
    private Property createProperty(String title, String desc, String price,
                                     String city, String type, Integer beds,
                                     String img, String agent, String email) {
        Property p = new Property();
        p.setTitle(title);
        p.setDescription(desc);
        p.setPrice(new BigDecimal(price));
        p.setCity(city);
        p.setPropertyType(type);
        p.setBedrooms(beds);
        p.setImageUrl(img);
        p.setAgentName(agent);
        p.setAgentEmail(email);
        return p;
    }

    @Bean
    @SuppressWarnings("null")
    CommandLineRunner loadSampleData(PropertyRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                System.out.println("Database already has data, skipping sample load.");
                return;
            }

            System.out.println("Loading sample property data...");

            List<Property> samples = List.of(
                // ─── MUMBAI ───
                createProperty("2BHK Apartment near Andheri Station",
                    "Spacious 2BHK with sea-facing balcony. 24/7 security, gym, and swimming pool. 5 min walk to Andheri metro station.",
                    "7500000", "Mumbai", "APARTMENT", 2,
                    "https://images.unsplash.com/photo-1545324418-cc1a3fa10c00?w=600",
                    "Rahul Mehta", "rahul@realestate.com"),

                createProperty("Luxury 4BHK Penthouse in Bandra",
                    "Premium penthouse with private terrace, Italian marble flooring, and panoramic city views. Includes 2 covered parking spots.",
                    "35000000", "Mumbai", "APARTMENT", 4,
                    "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=600",
                    "Priya Singh", "priya@realestate.com"),

                createProperty("3BHK Row House in Powai",
                    "Independent row house with private garden, modular kitchen, and clubhouse access. Gated community near IIT Bombay.",
                    "18000000", "Mumbai", "HOUSE", 3,
                    "https://images.unsplash.com/photo-1564013799919-ab600027ffc6?w=600",
                    "Rahul Mehta", "rahul@realestate.com"),

                // ─── DELHI ───
                createProperty("Modern 3BHK in Dwarka Sector 21",
                    "Newly constructed flat with smart home features. Walking distance to Dwarka Sector 21 metro. Schools and hospitals nearby.",
                    "9500000", "Delhi", "APARTMENT", 3,
                    "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=600",
                    "Amir Khan", "amir@realestate.com"),

                createProperty("Heritage Kothi in Civil Lines",
                    "Renovated heritage bungalow with modern amenities. 4000 sq ft plot with mature garden. Perfect for large families.",
                    "45000000", "Delhi", "HOUSE", 5,
                    "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=600",
                    "Amir Khan", "amir@realestate.com"),

                // ─── BANGALORE ───
                createProperty("3BHK Villa in Whitefield",
                    "Premium villa near ITPB Tech Park. Private garden, wooden flooring, and home office space. Perfect for IT professionals.",
                    "15000000", "Bangalore", "VILLA", 3,
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=600",
                    "Sneha Reddy", "sneha@realestate.com"),

                createProperty("2BHK in Electronic City Phase 1",
                    "Affordable apartment in tech hub. Fully furnished with AC in all rooms. Excellent connectivity via NICE road.",
                    "5500000", "Bangalore", "APARTMENT", 2,
                    "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=600",
                    "Sneha Reddy", "sneha@realestate.com"),

                createProperty("Luxury 4BHK Villa in Sarjapur Road",
                    "Gated community villa with private pool, home theater, and smart automation. Grand living room with double-height ceiling.",
                    "28000000", "Bangalore", "VILLA", 4,
                    "https://images.unsplash.com/photo-1613490493576-7fde63acd811?w=600",
                    "Sneha Reddy", "sneha@realestate.com"),

                // ─── PUNE ───
                createProperty("1BHK Studio in Hinjewadi Phase 3",
                    "Compact studio apartment ideal for bachelors. Walking distance to Rajiv Gandhi Infotech Park. Fully furnished.",
                    "3200000", "Pune", "APARTMENT", 1,
                    "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=600",
                    "Vikram Patil", "vikram@realestate.com"),

                createProperty("3BHK Duplex in Koregaon Park",
                    "Elegant duplex with rooftop terrace and city views. Premium locality with restaurants, cafes, and nightlife nearby.",
                    "22000000", "Pune", "HOUSE", 3,
                    "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=600",
                    "Vikram Patil", "vikram@realestate.com"),

                // ─── HYDERABAD ───
                createProperty("2BHK in HITEC City",
                    "Modern apartment in the heart of IT corridor. Close to shopping malls, hospitals, and international schools.",
                    "6800000", "Hyderabad", "APARTMENT", 2,
                    "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=600",
                    "Lakshmi Devi", "lakshmi@realestate.com"),

                createProperty("Residential Plot in Shamirpet",
                    "200 sq yard plot in upcoming residential area. HMDA approved layout. Good investment opportunity near ORR.",
                    "4500000", "Hyderabad", "PLOT", null,
                    "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=600",
                    "Lakshmi Devi", "lakshmi@realestate.com")
            );

            repository.saveAll(samples);
            System.out.println("Loaded " + samples.size() + " sample properties!");
        };
    }
}
