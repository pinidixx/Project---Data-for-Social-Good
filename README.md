# Project---Data-for-Social-Good
## Introduction

Software engineers develop programs to work with data and provide information to a user. Each user has different needs based on the information they are looking for from data. Your goal is to create a data analysis program for your user that stores and analyzes data to provide the information they need.

## Requirements

Use your knowledge of object-oriented programming, one-dimensional (1D) arrays, and algorithms to create your data analysis program:
- **Write a class** – Write a class to represent your user or business and store and analyze their data with no-argument and parameterized constructors.
- **Create at least two 1D arrays** – Create at least two 1D arrays to store the data that your user needs information about.
- **Write a method** – Write a method that finds or manipulates the elements in a 1D array to provide the information your user needs.
- **Implement a toString() method** – Write a toString() method that returns general information about the data (for example, number of values in the dataset).
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## User Story 

As an avid music listener, I would want to know the most trending current artists so I can predict song popularity.

Question 1: Who's the most listened to artist?
Question 2: What ranking is the song/artist in?
Question 3: What is the name of the song?

## Dataset 

Dataset: https://www.kaggle.com/datasets/nelgiriyewithana/most-streamed-spotify-songs-2024 

-Artist (String) - the name of the artist
-Title (String) - the name of the song
-Streams (int) - number of streams in millions
-Popularity (int) - popularity of song on spotify

## UML Diagram 

![UML Diagram](UML Diagram.png) 

## Description 

In this project, we used our understanding of methods and 1D arrays to find the most listened to artists in 2024 in order to predict song popularity. This project shows a solution to our user story, "As an avid music listener, I would want to know the most trending current artists so I can predict song popularity." This project features a data runner as well as the user story which contains all the methods. Our UML diagram showcases all the methods as well as the instance variables for each class. We used scanner methods to use user input and then print out the information that the user needed. In the tester class, we showed how the toString method was implemented. Default values were set using the no argument constructor as well as the parameterized constructor. We chose the dataset from the website Kaggle that shows the track, album name, artist, the amount of streams, and its spotify popularity. Overall, our project addressed the users goal as they could now find the most popular songs belonging to an artist. 
