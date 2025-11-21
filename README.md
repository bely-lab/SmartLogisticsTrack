SmartLogiTrack is a mini REST API for fleet logistics management. It handles vehicles, deliveries, and their related operations using Jakarta REST (Jersey) and runs on Tomcat 10.

The system supports CRUD operations and nested resources with JSON communication and includes HATEOAS and exception handling.

Features

Manage Vehicles and Deliveries

Nested resources:

/vehicles/{id}/maintenance

/deliveries/{id}/items

CRUD operations (Create, Read, Update, Delete)

HATEOAS support

Centralized exception handling

Deployed as WAR on Tomcat 10

Technologies Used

Java

Jakarta REST (Jersey)

Tomcat 10

Maven

JSON
