-- Insert sample rooms
INSERT IGNORE INTO rooms (number, type, description, price_per_night, active) VALUES
('101', 'SINGLE', 'Single bed, AC room', 1200.00, TRUE),
('102', 'DOUBLE', 'Double bed, AC room', 1800.00, TRUE),
('103', 'DELUXE', 'Deluxe room with balcony', 2500.00, TRUE),
('201', 'SUITE', 'Luxury suite with living area', 4500.00, TRUE);

-- Optional: Insert a sample booking
-- Make sure the booking dates are future dates
INSERT INTO bookings (room_id, guest_name, guest_email, check_in, check_out, status)
VALUES
(1, 'Test User', 'test@example.com', '2025-01-10', '2025-01-12', 'CONFIRMED');
