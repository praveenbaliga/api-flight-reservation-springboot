#!/bin/bash

# Flight Booking System - Data Setup Script (Corrected Version)
# This script creates passengers, flights, and sample reservations for your Spring Boot API.

set -e  # Exit on any error

BASE_URL="http://localhost:8080/api/v1"

echo "========================================="
echo "Flight Booking System - Data Setup"
echo "========================================="

# Function to make POST request with error handling and print server response on failure
make_post_request() {
    local endpoint="$1"
    local data="$2"
    local description="$3"
    
    echo "Creating: $description"
    if curl -X POST "$BASE_URL/$endpoint" \
        -H "Content-Type: application/json" \
        -d "$data" \
        --silent --show-error --fail > /dev/null; then
        echo "✓ Successfully created: $description"
    else
        echo "✗ Failed to create: $description"
        # Print the error response for debugging
        curl -X POST "$BASE_URL/$endpoint" \
            -H "Content-Type: application/json" \
            -d "$data"
        return 1
    fi
}

# Function to make GET request
make_get_request() {
    local endpoint="$1"
    local description="$2"
    
    echo -e "\n========== $description =========="
    curl -X GET "$BASE_URL/$endpoint" --silent --show-error --fail | jq . 2>/dev/null || curl -X GET "$BASE_URL/$endpoint"
}

echo -e "\n========== CREATING PASSENGERS =========="

make_post_request "passengers" '{
    "name": "Rajesh Kumar",
    "email": "rajesh.kumar@email.com",
    "phone": "9876543210"
}' "Passenger: Rajesh Kumar"

make_post_request "passengers" '{
    "name": "Priya Sharma",
    "email": "priya.sharma@email.com",
    "phone": "9876543211"
}' "Passenger: Priya Sharma"

make_post_request "passengers" '{
    "name": "Amit Patel",
    "email": "amit.patel@email.com",
    "phone": "9876543212"
}' "Passenger: Amit Patel"

make_post_request "passengers" '{
    "name": "Sneha Reddy",
    "email": "sneha.reddy@email.com",
    "phone": "9876543213"
}' "Passenger: Sneha Reddy"

make_post_request "passengers" '{
    "name": "Vikram Singh",
    "email": "vikram.singh@email.com",
    "phone": "9876543214"
}' "Passenger: Vikram Singh"

make_post_request "passengers" '{
    "name": "Anita Gupta",
    "email": "anita.gupta@email.com",
    "phone": "9876543215"
}' "Passenger: Anita Gupta"

make_post_request "passengers" '{
    "name": "Kiran Joshi",
    "email": "kiran.joshi@email.com",
    "phone": "9876543216"
}' "Passenger: Kiran Joshi"

make_post_request "passengers" '{
    "name": "Ravi Menon",
    "email": "ravi.menon@email.com",
    "phone": "9876543217"
}' "Passenger: Ravi Menon"

echo -e "\n========== CREATING FLIGHTS =========="

make_post_request "flights" '{
    "flightNumber": "AI101",
    "origin": "Bengaluru",
    "destination": "Delhi",
    "departureTime": "2025-09-15T08:00:00",
    "arrivalTime": "2025-09-15T11:00:00",
    "availableSeats": 180,
    "totalSeats": 180
}' "Flight AI101: Bengaluru to Delhi"

make_post_request "flights" '{
    "flightNumber": "AI202",
    "origin": "Delhi",
    "destination": "Mumbai",
    "departureTime": "2025-09-15T14:30:00",
    "arrivalTime": "2025-09-15T16:45:00",
    "availableSeats": 150,
    "totalSeats": 150
}' "Flight AI202: Delhi to Mumbai"

make_post_request "flights" '{
    "flightNumber": "AI303",
    "origin": "Mumbai",
    "destination": "Chennai",
    "departureTime": "2025-09-15T18:00:00",
    "arrivalTime": "2025-09-15T19:45:00",
    "availableSeats": 120,
    "totalSeats": 120
}' "Flight AI303: Mumbai to Chennai"

make_post_request "flights" '{
    "flightNumber": "AI404",
    "origin": "Chennai",
    "destination": "Kolkata",
    "departureTime": "2025-09-16T06:00:00",
    "arrivalTime": "2025-09-16T08:15:00",
    "availableSeats": 140,
    "totalSeats": 140
}' "Flight AI404: Chennai to Kolkata"

make_post_request "flights" '{
    "flightNumber": "AI505",
    "origin": "Kolkata",
    "destination": "Bengaluru",
    "departureTime": "2025-09-16T10:30:00",
    "arrivalTime": "2025-09-16T13:00:00",
    "availableSeats": 160,
    "totalSeats": 160
}' "Flight AI505: Kolkata to Bengaluru"

make_post_request "flights" '{
    "flightNumber": "AI801",
    "origin": "Lucknow",
    "destination": "Mumbai",
    "departureTime": "2025-09-18T13:15:00",
    "arrivalTime": "2025-09-18T15:30:00",
    "availableSeats": 140,
    "totalSeats": 140
}' "Flight AI801: Lucknow to Mumbai"

make_post_request "flights" '{
    "flightNumber": "AI204",
    "origin": "Varanasi",
    "destination": "Delhi",
    "departureTime": "2025-09-19T14:20:00",
    "arrivalTime": "2025-09-19T16:10:00",
    "availableSeats": 140,
    "totalSeats": 140
}' "Flight AI204: Varanasi to Delhi"

echo -e "\n========== CREATING SAMPLE RESERVATIONS =========="

sleep 2 # Wait for flights and passengers to be persisted

# ReservationRequest expects: flightId, passengerId, seatsBooked
make_post_request "reservations" '{
    "flightId": 1,
    "passengerId": 1,
    "seatsBooked": 1
}' "Reservation: Rajesh Kumar on AI101"

make_post_request "reservations" '{
    "flightId": 2,
    "passengerId": 2,
    "seatsBooked": 2
}' "Reservation: Priya Sharma on AI202"

make_post_request "reservations" '{
    "flightId": 3,
    "passengerId": 3,
    "seatsBooked": 1
}' "Reservation: Amit Patel on AI303"

make_post_request "reservations" '{
    "flightId": 4,
    "passengerId": 4,
    "seatsBooked": 1
}' "Reservation: Sneha Reddy on AI404"

echo -e "\n========================================="
echo "DATA SETUP COMPLETED SUCCESSFULLY!"
echo "========================================="

echo -e "\n========== VERIFICATION =========="

make_get_request "flights" "All Flights"
make_get_request "passengers" "All Passengers"
make_get_request "reservations" "All Reservations"

echo -e "\n========== TESTING FLIGHT SEARCH =========="
echo "Searching for flights: Bengaluru to Delhi on 2025-09-15"
curl -X POST "$BASE_URL/flights/search" \
  -H "Content-Type: application/json" \
  -d '{
    "origin": "Bengaluru",
    "destination": "Delhi",
    "travelDate": "2025-09-15"
  }' | jq . 2>/dev/null || curl -X POST "$BASE_URL/flights/search" \
  -H "Content-Type: application/json" \
  -d '{
    "origin": "Bengaluru",
    "destination": "Delhi",
    "travelDate": "2025-09-15"
  }'

echo -e "\n========================================="
echo "SETUP SCRIPT COMPLETED!"
echo "========================================="