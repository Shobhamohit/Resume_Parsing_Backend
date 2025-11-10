Features

The system provides a complete backend pipeline for evaluating how well a resume fits a Job Description (JD):

Parses resumes to extract relevant skills, experience keywords, and key entities

Analyzes Job Descriptions to identify required skills, responsibilities, and expectations

Compares extracted resume keywords with JD keywords to calculate a match percentage

Highlights matched and missing keywords for better clarity

Built with Spring Boot for modular, scalable backend architecture

Offers clean REST API endpoints for uploading resumes and job descriptions

Ideal for job portals, HR automation tools, and resume screening systems

Tech Stack

Java

Spring Boot

NLP Libraries for keyword extraction

REST API

MongoDB / SQL (based on configuration)

How It Works

User uploads a resume in PDF or text format.

The backend extracts keywords and skill entities using NLP.

The Job Description is processed to identify required skills and role expectations.

A match score is generated based on overlap and relevance between resume and JD.

The API returns the score along with matched and missing keywords.
