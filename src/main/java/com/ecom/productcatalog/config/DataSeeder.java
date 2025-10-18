package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Clear all existing data
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create Categories
        Category electronics = new Category();
        electronics.setName("Electronics");

        Category clothing = new Category();
        clothing.setName("Clothing");

        Category home = new Category();
        home.setName("Home and Kitchen");

        Category sports = new Category();
        sports.setName("Sports & Outdoors");

        Category books = new Category();
        books.setName("Books");

        Category beauty = new Category();
        beauty.setName("Beauty & Personal Care");

        Category toys = new Category();
        toys.setName("Toys & Games");

        Category groceries = new Category();
        groceries.setName("Groceries");

        Category automotive = new Category();
        automotive.setName("Automotive");

        Category health = new Category();
        health.setName("Health & Wellness");

        categoryRepository.saveAll(Arrays.asList(electronics,clothing,home,sports, books,
                beauty, toys, groceries, automotive, health));

        // Creating Products

    // Electronics Products
        Product phone = new Product();
        phone.setName("Smart Phone");
        phone.setDescription("Latest model smartphone with amazing features");
        phone.setImageUrl("https://images.unsplash.com/photo-1575695342320-d2d2d2f9b73f?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D");
        phone.setPrice(699.99);
        phone.setCategory(electronics);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setDescription("High performance laptop for work and gaming");
        laptop.setImageUrl("https://images.unsplash.com/photo-1484788984921-03950022c9ef?q=80&w=932&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D");
        laptop.setPrice(1299.99);
        laptop.setCategory(electronics);

        Product headphones = new Product();
        headphones.setName("Wireless Headphones");
        headphones.setDescription("Noise cancelling over-ear headphones");
        headphones.setImageUrl("https://plus.unsplash.com/premium_photo-1679513691474-73102089c117?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8SGVhZHBob25lc3xlbnwwfHwwfHx8MA%3D%3D");
        headphones.setPrice(199.99);
        headphones.setCategory(electronics);

// Clothing Products
        Product tshirt = new Product();
        tshirt.setName("T-Shirt");
        tshirt.setDescription("Comfortable cotton t-shirt in various colors");
        tshirt.setImageUrl("https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8VCUyMFNoaXJ0fGVufDB8fDB8fHww");
        tshirt.setPrice(19.99);
        tshirt.setCategory(clothing);

        Product jeans = new Product();
        jeans.setName("Jeans");
        jeans.setDescription("Stylish denim jeans with slim fit design");
        jeans.setImageUrl("https://images.unsplash.com/photo-1602293589930-45aad59ba3ab?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Nnx8SmVhbnN8ZW58MHx8MHx8fDA%3D");
        jeans.setPrice(49.99);
        jeans.setCategory(clothing);

        Product jacket = new Product();
        jacket.setName("Jacket");
        jacket.setDescription("Warm and cozy winter jacket");
        jacket.setImageUrl("https://images.unsplash.com/photo-1611312449408-fcece27cdbb7?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Nnx8SmFja2V0fGVufDB8fDB8fHww");
        jacket.setPrice(89.99);
        jacket.setCategory(clothing);

// Home and Kitchen Products
        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("Powerful blender for smoothies and shakes");
        blender.setImageUrl("https://media.istockphoto.com/id/1504318631/photo/metal-cook-blender-mixer.jpg?s=612x612&w=is&k=20&c=FuJH9D1q6E-zwtFBGuD6RUbQo2pFLaMSBFSRZ2Slgqw");
        blender.setPrice(59.99);
        blender.setCategory(home);

        Product sofa = new Product();
        sofa.setName("Sofa");
        sofa.setDescription("Comfortable 3-seater sofa with modern design");
        sofa.setImageUrl("https://plus.unsplash.com/premium_photo-1661765778256-169bf5e561a6?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8U29mYXxlbnwwfHwwfHx8MA%3D%3D");
        sofa.setPrice(499.99);
        sofa.setCategory(home);

        Product diningSet = new Product();
        diningSet.setName("Dining Set");
        diningSet.setDescription("Wooden dining set with 6 chairs");
        diningSet.setImageUrl("https://images.unsplash.com/photo-1740759546813-6b58d44f5dce?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Nnx8RGluaW5nJTIwU2V0fGVufDB8fDB8fHww");
        diningSet.setPrice(799.99);
        diningSet.setCategory(home);

    // Sports
        Product football = new Product();
        football.setName("Football");
        football.setDescription("High-quality leather football");
        football.setImageUrl("https://images.unsplash.com/photo-1486286701208-1d58e9338013?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8Rm9vdGJhbGx8ZW58MHx8MHx8fDA%3D");
        football.setPrice(29.99);
        football.setCategory(sports);

        Product tennisRacket = new Product();
        tennisRacket.setName("Tennis Racket");
        tennisRacket.setDescription("Lightweight tennis racket with grip handle");
        tennisRacket.setImageUrl("https://images.unsplash.com/photo-1615343303847-443dd6167322?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8VGVubmlzJTIwUmFja2V0fGVufDB8fDB8fHww");
        tennisRacket.setPrice(49.99);
        tennisRacket.setCategory(sports);

// Books
        Product novel = new Product();
        novel.setName("Mystery Novel");
        novel.setDescription("Thrilling mystery novel by a famous author");
        novel.setImageUrl("https://images.unsplash.com/photo-1605515531867-a394b2838594?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTR8fE15c3RlcnklMjBOb3ZlbHxlbnwwfHwwfHx8MA%3D%3D");
        novel.setPrice(14.99);
        novel.setCategory(books);

        Product scienceBook = new Product();
        scienceBook.setName("Science Textbook");
        scienceBook.setDescription("Comprehensive science textbook for students");
        scienceBook.setImageUrl("https://images.unsplash.com/photo-1585059466160-5cd3af4c49d3?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8U2NpZW5jZSUyMGJvb2t8ZW58MHx8MHx8fDA%3D");
        scienceBook.setPrice(39.99);
        scienceBook.setCategory(books);

// Beauty
        Product lipstick = new Product();
        lipstick.setName("Lipstick");
        lipstick.setDescription("Long-lasting matte lipstick");
        lipstick.setImageUrl("https://images.unsplash.com/photo-1625093742435-6fa192b6fb10?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8TGlwc3RpY2t8ZW58MHx8MHx8fDA%3D");
        lipstick.setPrice(9.99);
        lipstick.setCategory(beauty);

        Product perfume = new Product();
        perfume.setName("Perfume");
        perfume.setDescription("Refreshing fragrance for daily use");
        perfume.setImageUrl("https://images.unsplash.com/photo-1590736704728-f4730bb30770?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8N3x8UGVyZnVtZXxlbnwwfHwwfHx8MA%3D%3D");
        perfume.setPrice(59.99);
        perfume.setCategory(beauty);

// Toys
        Product lego = new Product();
        lego.setName("LEGO Set");
        lego.setDescription("Creative building blocks set");
        lego.setImageUrl("https://images.unsplash.com/photo-1618003657844-aa7560c8676a?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8TEVHTyUyMHRveXxlbnwwfHwwfHx8MA%3D%3D");
        lego.setPrice(49.99);
        lego.setCategory(toys);

        Product teddyBear = new Product();
        teddyBear.setName("Teddy Bear");
        teddyBear.setDescription("Soft and cuddly teddy bear");
        teddyBear.setImageUrl("https://plus.unsplash.com/premium_photo-1664373233010-7c4abae40f78?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8VGVkZHklMjBCZWFyfGVufDB8fDB8fHww");
        teddyBear.setPrice(19.99);
        teddyBear.setCategory(toys);

// Groceries
        Product rice = new Product();
        rice.setName("Basmati Rice");
        rice.setDescription("5kg pack of premium basmati rice");
        rice.setImageUrl("https://images.unsplash.com/photo-1625827626291-6fbd47a431ae?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8UmljZSUyMGJhZ3xlbnwwfHwwfHx8MA%3D%3D");
        rice.setPrice(12.99);
        rice.setCategory(groceries);

        Product oliveOil = new Product();
        oliveOil.setName("Olive Oil");
        oliveOil.setDescription("Extra virgin olive oil, 1L");
        oliveOil.setImageUrl("https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8T2xpdmUlMjBPaWx8ZW58MHx8MHx8fDA%3D");
        oliveOil.setPrice(8.99);
        oliveOil.setCategory(groceries);

// Automotive
        Product carTire = new Product();
        carTire.setName("Car Tire");
        carTire.setDescription("Durable car tire for all seasons");
        carTire.setImageUrl("https://images.unsplash.com/photo-1579044924785-6fdd8ef713b1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MjB8fENhciUyMFRpcmV8ZW58MHx8MHx8fDA%3D");
        carTire.setPrice(99.99);
        carTire.setCategory(automotive);

        Product carWax = new Product();
        carWax.setName("Car Wax");
        carWax.setDescription("High-gloss protective car wax");
        carWax.setImageUrl("https://images.unsplash.com/photo-1594798546489-0a5cd52bb4c8?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Nnx8Q2FyJTIwV2F4fGVufDB8fDB8fHww");
        carWax.setPrice(14.99);
        carWax.setCategory(automotive);

    // Health
        Product vitamins = new Product();
        vitamins.setName("Multivitamins");
        vitamins.setDescription("Daily multivitamin supplement");
        vitamins.setImageUrl("https://plus.unsplash.com/premium_photo-1661310049869-5bf9e06f83f7?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8TXVsdGl2aXRhbWluc3xlbnwwfHwwfHx8MA%3D%3D");
        vitamins.setPrice(19.99);
        vitamins.setCategory(health);

        Product firstAidKit = new Product();
        firstAidKit.setName("First Aid Kit");
        firstAidKit.setDescription("Complete first aid kit for emergencies");
        firstAidKit.setImageUrl("https://plus.unsplash.com/premium_photo-1677860447055-5ce8092c0d7e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8Rmlyc3QlMjBBaWQlMjBLaXR8ZW58MHx8MHx8fDA%3D");
        firstAidKit.setPrice(29.99);
        firstAidKit.setCategory(health);

        productRepository.saveAll(Arrays.asList(
                phone, laptop, headphones,
                tshirt, jeans, jacket,
                blender, sofa, diningSet,
                football, tennisRacket,
                novel, scienceBook,
                lipstick, perfume,
                lego, teddyBear,
                rice, oliveOil,
                carTire, carWax,
                vitamins, firstAidKit
        ));


    }
}
