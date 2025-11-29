/*
  # Car Parking System Database Schema

  1. New Tables
    - `parking_spots`
      - `id` (bigserial, primary key)
      - `spot_number` (text, unique, not null) - Parking spot identifier
      - `spot_type` (text, not null) - Type of parking spot (COMPACT, STANDARD, LARGE, HANDICAPPED)
      - `is_occupied` (boolean, default false) - Occupation status
      - `floor_number` (integer, not null) - Floor level
      - `created_at` (timestamptz, default now())
      - `updated_at` (timestamptz, default now())

    - `vehicles`
      - `id` (bigserial, primary key)
      - `license_plate` (text, unique, not null) - Vehicle license plate
      - `vehicle_type` (text, not null) - Type of vehicle (CAR, MOTORCYCLE, TRUCK, VAN)
      - `owner_name` (text, not null) - Vehicle owner name
      - `owner_phone` (text) - Contact phone
      - `color` (text) - Vehicle color
      - `created_at` (timestamptz, default now())

    - `parking_sessions`
      - `id` (bigserial, primary key)
      - `vehicle_id` (bigint, foreign key to vehicles)
      - `spot_id` (bigint, foreign key to parking_spots)
      - `entry_time` (timestamptz, default now())
      - `exit_time` (timestamptz, nullable)
      - `parking_fee` (numeric(10,2), default 0.00)
      - `session_status` (text, default 'ACTIVE') - Session status (ACTIVE, COMPLETED, CANCELLED)
      - `created_at` (timestamptz, default now())
      - `updated_at` (timestamptz, default now())

  2. Security
    - Enable RLS on all tables
    - Add policies for public access (for demonstration purposes)
    
  3. Important Notes
    - This schema supports a comprehensive car parking management system
    - Tracks parking spots, vehicles, and parking sessions
    - Designed to demonstrate Java features with database persistence
*/

-- Create parking_spots table
CREATE TABLE IF NOT EXISTS parking_spots (
  id bigserial PRIMARY KEY,
  spot_number text UNIQUE NOT NULL,
  spot_type text NOT NULL,
  is_occupied boolean DEFAULT false,
  floor_number integer NOT NULL,
  created_at timestamptz DEFAULT now(),
  updated_at timestamptz DEFAULT now()
);

-- Create vehicles table
CREATE TABLE IF NOT EXISTS vehicles (
  id bigserial PRIMARY KEY,
  license_plate text UNIQUE NOT NULL,
  vehicle_type text NOT NULL,
  owner_name text NOT NULL,
  owner_phone text,
  color text,
  created_at timestamptz DEFAULT now()
);

-- Create parking_sessions table
CREATE TABLE IF NOT EXISTS parking_sessions (
  id bigserial PRIMARY KEY,
  vehicle_id bigint NOT NULL REFERENCES vehicles(id) ON DELETE CASCADE,
  spot_id bigint NOT NULL REFERENCES parking_spots(id) ON DELETE CASCADE,
  entry_time timestamptz DEFAULT now(),
  exit_time timestamptz,
  parking_fee numeric(10,2) DEFAULT 0.00,
  session_status text DEFAULT 'ACTIVE',
  created_at timestamptz DEFAULT now(),
  updated_at timestamptz DEFAULT now()
);

-- Create indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_parking_spots_type ON parking_spots(spot_type);
CREATE INDEX IF NOT EXISTS idx_parking_spots_occupied ON parking_spots(is_occupied);
CREATE INDEX IF NOT EXISTS idx_vehicles_license ON vehicles(license_plate);
CREATE INDEX IF NOT EXISTS idx_sessions_status ON parking_sessions(session_status);
CREATE INDEX IF NOT EXISTS idx_sessions_vehicle ON parking_sessions(vehicle_id);
CREATE INDEX IF NOT EXISTS idx_sessions_spot ON parking_sessions(spot_id);

-- Enable Row Level Security
ALTER TABLE parking_spots ENABLE ROW LEVEL SECURITY;
ALTER TABLE vehicles ENABLE ROW LEVEL SECURITY;
ALTER TABLE parking_sessions ENABLE ROW LEVEL SECURITY;

-- Create policies for public access (for demonstration)
CREATE POLICY "Public can view parking spots"
  ON parking_spots FOR SELECT
  USING (true);

CREATE POLICY "Public can insert parking spots"
  ON parking_spots FOR INSERT
  WITH CHECK (true);

CREATE POLICY "Public can update parking spots"
  ON parking_spots FOR UPDATE
  USING (true)
  WITH CHECK (true);

CREATE POLICY "Public can delete parking spots"
  ON parking_spots FOR DELETE
  USING (true);

CREATE POLICY "Public can view vehicles"
  ON vehicles FOR SELECT
  USING (true);

CREATE POLICY "Public can insert vehicles"
  ON vehicles FOR INSERT
  WITH CHECK (true);

CREATE POLICY "Public can update vehicles"
  ON vehicles FOR UPDATE
  USING (true)
  WITH CHECK (true);

CREATE POLICY "Public can delete vehicles"
  ON vehicles FOR DELETE
  USING (true);

CREATE POLICY "Public can view parking sessions"
  ON parking_sessions FOR SELECT
  USING (true);

CREATE POLICY "Public can insert parking sessions"
  ON parking_sessions FOR INSERT
  WITH CHECK (true);

CREATE POLICY "Public can update parking sessions"
  ON parking_sessions FOR UPDATE
  USING (true)
  WITH CHECK (true);

CREATE POLICY "Public can delete parking sessions"
  ON parking_sessions FOR DELETE
  USING (true);
