# Watchlist Project
A watchlist generator and organizational tool for deciding movie night films. A project for CS193 @ Purdue.
## Project Goal
The goal of this project is to create an interactive web application that helps groups of friends organize movies and decide what to watch together. Users will be able to submit movie suggestions, categorize films, and enter their interests and available free time. The application will use this information to generate movie recommendations that fit the group's preferences and schedule.

## The overall purpose of this project is to make choosing a movie easier, more organized, and more collaborative.

## MVP Scope
The initial version of the application will focus on organizing movie suggestions and generating recommendations.

## The MVP will include:
* Movie Input: Allow users to enter movie titles they are interested in watching.
* Movie Categorization: Organize movies by genre or other categories.
* User Preferences: Allow users to enter their movie interests and preferences.
* Availability: Allow users to indicate how much time they have available.
* Movie Matching: Compare movie genres, runtimes, and group preferences.
* Random Selection: Randomly select a movie from the matching options.
* Recommendation Display: Display the selected movie and its information.

## Future Plans
* User accounts
* Movie ratings and reviews
* Additional filters
* Integration with movie databases

## Tech Stack List
* HTML
* java
* github
* draw.io
* javalin.io
* JSON files
* Maven
* jetbrains

## Project Documentation
* [System Diagram](https://github.com/ellismilanowski/watchlist-project/blob/main/System%20Diagram.drawio.png)
* [Matrix](https://github.com/ellismilanowski/watchlist-project/blob/main/Untitled%20document-2.pdf)

## The Problem
- [Add a short 3-4 sentence paragraph describing the problem of movie night decision fatigue and what your project aims to solve]**

## How It Works
- The backend collects movie lists, genre preferences, and time limits. It filters out incompatible titles and randomly selects a final movie from the remaining matches.

## Setup & Installation
1. Ensure you have **Git**, **Java (JDK 17+)**, **JetBrains**, and **IntelliJ IDEA** installed before attempting to run.
2. Clone the repository in your terminal:
   `git clone https://github.com/ellismilanowski/watchlist-project.git`
3. Open **IntelliJ IDEA**, click **Open**, and select the `watchlist-project` folder.
4. Wait a few seconds for IntelliJ to automatically download dependencies.
5. In the left sidebar, navigate to `src/main/java/edu/purdue/watchlist/Main.java` and click the green **Run** button next to `main`.
6. Open your browser and go to `http://localhost:7070` or click the blue link at the bottom of the terminal output.
7. End IntelliJ project when finished by clicking the red square **Stop** button at the top

## Roadmap
- [x] Define project scope and functional requirements
- [x] Design initial system architecture diagram
- [x] Implement core movie input and categorization logic
- [x] Build preference matching and selection algorithms
- [X] Add future feature(s) -> ("watched" toggle, 

## Demo
- [[demo](https://youtu.be/NZvu-hMutG0)]
