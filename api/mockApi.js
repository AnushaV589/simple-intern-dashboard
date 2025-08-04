// Mock API to simulate Spring Boot backend for frontend demonstration
import express from 'express';
import cors from 'cors';

const app = express();
const PORT = 3001;

app.use(cors());
app.use(express.json());

// Sample data
const interns = [
  {
    id: 1,
    name: 'Sarah Johnson',
    email: 'sarah.johnson@example.com',
    referralCode: 'sarahjohnson2025',
    donationsRaised: 15420.0,
    totalReferrals: 32,
    currentRank: 1
  },
  {
    id: 2,
    name: 'Michael Chen',
    email: 'michael.chen@example.com',
    referralCode: 'michaelchen2025',
    donationsRaised: 14890.0,
    totalReferrals: 28,
    currentRank: 2
  },
  {
    id: 3,
    name: 'Emily Rodriguez',
    email: 'emily.rodriguez@example.com',
    referralCode: 'emilyrodriguez2025',
    donationsRaised: 13650.0,
    totalReferrals: 25,
    currentRank: 3
  }
];

const leaderboardData = [
  { id: 1, name: 'Sarah Johnson', donationsRaised: 15420, totalReferrals: 32, currentRank: 1, weeklyGrowth: 12.5 },
  { id: 2, name: 'Michael Chen', donationsRaised: 14890, totalReferrals: 28, currentRank: 2, weeklyGrowth: 8.3 },
  { id: 3, name: 'Emily Rodriguez', donationsRaised: 13650, totalReferrals: 25, currentRank: 3, weeklyGrowth: 15.2 },
  { id: 4, name: 'David Kim', donationsRaised: 12300, totalReferrals: 22, currentRank: 4, weeklyGrowth: 6.7 },
  { id: 5, name: 'Jessica Thompson', donationsRaised: 11750, totalReferrals: 20, currentRank: 5, weeklyGrowth: 9.8 }
];

// Routes matching Spring Boot API structure

// Get intern by ID
app.get('/api/interns/:id', (req, res) => {
  const intern = interns.find(i => i.id === parseInt(req.params.id));
  if (intern) {
    res.json(intern);
  } else {
    res.status(404).json({ error: 'Intern not found' });
  }
});

// Get dashboard stats
app.get('/api/interns/:id/dashboard', (req, res) => {
  const intern = interns.find(i => i.id === parseInt(req.params.id));
  if (intern) {
    res.json({
      totalDonations: intern.donationsRaised,
      totalReferrals: intern.totalReferrals,
      currentRank: intern.currentRank,
      weeklyGrowth: (Math.random() * 20 + 5).toFixed(1),
      rewardsEarned: Math.floor(Math.random() * 8) + 3
    });
  } else {
    res.status(404).json({ error: 'Intern not found' });
  }
});

// Get leaderboard
app.get('/api/interns/leaderboard', (req, res) => {
  res.json(leaderboardData);
});

// Register intern
app.post('/api/interns/register', (req, res) => {
  const { name, email } = req.body;
  const newIntern = {
    id: interns.length + 1,
    name,
    email,
    referralCode: `${name.toLowerCase().replace(/\s+/g, '')}2025`,
    donationsRaised: Math.floor(Math.random() * 5000) + 1000,
    totalReferrals: Math.floor(Math.random() * 15) + 5,
    currentRank: interns.length + 1
  };
  
  interns.push(newIntern);
  res.json(newIntern);
});

// Get rewards for intern
app.get('/api/rewards/intern/:internId', (req, res) => {
  const rewards = [
    {
      id: 1,
      title: 'First Donation',
      description: 'Raise your first $100',
      requiredAmount: 100.0,
      requiredReferrals: null,
      type: 'BADGE',
      isUnlocked: true,
      isClaimed: true
    },
    {
      id: 2,
      title: 'Rising Star',
      description: 'Reach $1,000 in donations',
      requiredAmount: 1000.0,
      requiredReferrals: null,
      type: 'BADGE',
      isUnlocked: true,
      isClaimed: false
    },
    {
      id: 3,
      title: 'Team Player',
      description: 'Get 10 successful referrals',
      requiredAmount: null,
      requiredReferrals: 10,
      type: 'GIFT_CARD',
      isUnlocked: false,
      isClaimed: false
    }
  ];
  
  res.json(rewards);
});

app.listen(PORT, () => {
  console.log(`Mock API server running on http://localhost:${PORT}`);
});

export default app;