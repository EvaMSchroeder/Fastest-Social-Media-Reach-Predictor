# Social Media Reach Predictor
# Overview
The Fastest Social Media Reach Predictor is a Java program that uses Dijkstra's shortest-path algorithm to determine the minimum amount of time required for a social media post to reach a specific audience member through a network of users.
# Features
-Directed Graph Representation: models social media users and their relationships using a directed graph\
-Weighted Relationships: assigns time delays to connections between users to represent how quickly content spreads\
-Shortest-Path Calculation: uses Dijkstra's algorithm to determine the fastest route between two users\
-Path Reconstruction: identifies the sequences of users through which a post travels to reach its destination\
-Minimum Time Calculation: calculates the total time required for a post to reach the target user
# Project Structure:
-User: represents an individual user, including information such as their username\
-UserDistance: stores a user and their current distance from the source user; implements Comparable so users may be ordered from shortest to longest distance\
-SocialGraph: represents the social media network as a weighted and directed graph\
-PredictorProblem: represents the shortest-path problem being solved\
-ReachResult: stores the result of running the alogrithm on the problem, including the minimum time and the sequence of users along the shortest path\
-TestCases: contains JUnit tests for verifying the algorithm's correctness\
# Algorithm:
-This project implements Dijkstra's shortest-path algorithm to determine the fastest route for a post to travel through the social media network from the source user to the destination user\
-Dijkstra's algorithm finds the shortest paths from a starting node to other nodes in a weighted graph\
-Because the edge weights represent time delays, Dijkstra's algorithm can be used to minimize the time required for content to travel between users\


