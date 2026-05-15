# SantheConnect

SantheConnect is an Android application designed to digitally connect tourists and local communities in Karnataka by helping users discover authentic weekly markets (Santhe), local eateries, crafts, and hidden cultural experiences.

---

# Problem Statement

Tourists visiting heritage towns often struggle to discover authentic local experiences such as:

- Weekly village markets (Santhe)
- Traditional food centers
- Local craft stalls
- Small homestays
- Regional specialties

Most of these businesses do not have any digital presence on major tourism or food platforms.

SantheConnect solves this problem by acting as a digital discovery platform for local experiences.

---

# Project Vision

The goal of SantheConnect is to:

- Promote inclusive tourism
- Support local vendors and families
- Preserve Karnataka cultural identity
- Help travelers discover authentic local experiences
- Create a bridge between tourists and local communities

---

# Features

## Local Discovery

Users can explore:
- Local food spots
- Weekly markets
- Handmade craft locations
- Traditional experiences

---

## Santhe Calendar

The app stores:
- Village market schedules
- Day-based filtering system
- Specialty market information

Example:
- Sunday → Village Santhe
- Friday → Organic Market

---

## Specialty Tags

Locations can include:
- Authentic Honey
- Jolada Rotti
- Handwoven Towels
- Local Crafts

---

## Supabase Backend Integration

The project uses Supabase as the backend service for:
- Database management
- Real-time data storage
- Cloud-based location data

---

# Tech Stack

## Frontend
- Kotlin
- Jetpack Compose
- Material 3

## Backend
- Supabase
- PostgREST API

## Networking
- Ktor Client

## IDE
- Android Studio

---

# Architecture

The application follows clean Android architecture:

```text
UI Layer → ViewModel → Repository → Supabase Database
