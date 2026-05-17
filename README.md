# Lab 5: Room Database Integration (Cupcake App)

## Project Metadata
* Course: TM2213 / TK2323 Mobile Programming 
* Institution: Universiti Kebangsaan Malaysia (UKM) 
* Student Name: Norfadhilah Binti M. Nasir
* Matric Number: A216196
* Assignment: Lab 5: Room Integration 
* Project Base: Cupcake Ordering Application (Continuation from Lab 4) 

## Project Overview
This repository contains the implementation of Lab 5: Room Integration for the Mobile Programming course. The core objective of this lab is to upgrade the dynamic UI state from Lab 4 into a real-world, end-to-end MVVM application that leverages local data persistence.

While a ViewModel successfully holds transient UI state, its state is strictly in-memory and is lost when the Android operating system destroys the application process. This project integrates a Room Database to provide physical, persistent storage on the device, ensuring that order data securely survives application restarts.

## Architecture & Components

The application implements a clean MVVM + Repository + Room architecture pattern:

1. Entity (OrderEntity): Defines the local SQLite database schema for the orders table, containing parameters for id, quantity, flavor, date, and price.

2. DAO (OrderDao): An interface declaring database access methods, utilizing @Insert annotations for writing records and querying the database with Kotlin Coroutine Flow<List> for real-time, reactive UI streaming.

3. Database (OrderDatabase): The main database access point, implemented as a thread-safe Singleton instance to avoid memory resource leaks.

4. Repository (OrderRepository): Acts as a mediator layer that abstracts data access operations from the DAO away from the business logic layer.

5. ViewModel (OrderViewModel): Processes UI event intents and executes asynchronous background operations via viewModelScope to write configuration states into the persistence layer.


* VSR Video Link: [https://youtu.be/z86Y9j6IvQw]
