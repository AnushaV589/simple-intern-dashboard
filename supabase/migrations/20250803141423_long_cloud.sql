-- Insert sample rewards
INSERT INTO rewards (title, description, required_amount, required_referrals, type, icon_url, is_active) VALUES
('First Donation', 'Raise your first $100', 100.0, NULL, 'BADGE', '/icons/first-donation.png', true),
('Rising Star', 'Reach $1,000 in donations', 1000.0, NULL, 'BADGE', '/icons/rising-star.png', true),
('Team Player', 'Get 10 successful referrals', NULL, 10, 'BADGE', '/icons/team-player.png', true),
('Top Performer', 'Reach top 10 on leaderboard', 5000.0, NULL, 'GIFT_CARD', '/icons/top-performer.png', true),
('Lightning Fast', 'Raise $5,000 in donations', 5000.0, NULL, 'CASH_BONUS', '/icons/lightning-fast.png', true),
('Elite Status', 'Raise $10,000 in donations', 10000.0, NULL, 'CERTIFICATE', '/icons/elite-status.png', true);

-- Insert sample interns
INSERT INTO interns (name, email, referral_code, donations_raised, total_referrals, current_rank, created_at, updated_at) VALUES
('Sarah Johnson', 'sarah.johnson@example.com', 'sarahjohnson2025', 15420.00, 32, 1, NOW(), NOW()),
('Michael Chen', 'michael.chen@example.com', 'michaelchen2025', 14890.00, 28, 2, NOW(), NOW()),
('Emily Rodriguez', 'emily.rodriguez@example.com', 'emilyrodriguez2025', 13650.00, 25, 3, NOW(), NOW()),
('David Kim', 'david.kim@example.com', 'davidkim2025', 12300.00, 22, 4, NOW(), NOW()),
('Jessica Thompson', 'jessica.thompson@example.com', 'jessicathompson2025', 11750.00, 20, 5, NOW(), NOW());

-- Insert sample donations
INSERT INTO donations (intern_id, amount, donor_name, donor_email, donation_date, status) VALUES
(1, 500.00, 'John Doe', 'john.doe@email.com', NOW(), 'COMPLETED'),
(1, 1000.00, 'Jane Smith', 'jane.smith@email.com', NOW(), 'COMPLETED'),
(2, 750.00, 'Bob Wilson', 'bob.wilson@email.com', NOW(), 'COMPLETED'),
(3, 300.00, 'Alice Brown', 'alice.brown@email.com', NOW(), 'COMPLETED'),
(4, 450.00, 'Charlie Davis', 'charlie.davis@email.com', NOW(), 'COMPLETED');

-- Insert sample referrals
INSERT INTO referrals (referrer_id, referred_email, referred_name, referral_date, status, conversion_amount) VALUES
(1, 'ref1@example.com', 'Referral One', NOW(), 'CONVERTED', 200.00),
(1, 'ref2@example.com', 'Referral Two', NOW(), 'CONVERTED', 150.00),
(2, 'ref3@example.com', 'Referral Three', NOW(), 'ACTIVE', NULL),
(3, 'ref4@example.com', 'Referral Four', NOW(), 'CONVERTED', 300.00);

-- Insert sample intern rewards (unlocked rewards)
INSERT INTO intern_rewards (intern_id, reward_id, unlocked_at, is_claimed, claimed_at) VALUES
(1, 1, NOW(), true, NOW()),
(1, 2, NOW(), true, NOW()),
(2, 1, NOW(), false, NULL),
(3, 1, NOW(), true, NOW());