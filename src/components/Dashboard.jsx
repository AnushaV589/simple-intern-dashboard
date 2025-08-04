import React, { useState, useEffect } from 'react';
import { DollarSign, Users, Trophy, Gift, Copy, Check, TrendingUp } from 'lucide-react';
import RewardsSection from './RewardsSection';

const Dashboard = ({ userData }) => {
  const [stats, setStats] = useState(null);
  const [copied, setCopied] = useState(false);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    // Simulate API call to Spring Boot backend
    const fetchDashboardData = async () => {
      setIsLoading(true);
      try {
        // In real app, this would call: http://localhost:8080/api/interns/{id}/dashboard
        await new Promise(resolve => setTimeout(resolve, 1000));
        
        const response = {
          totalDonations: userData.donationsRaised,
          totalReferrals: Math.floor(Math.random() * 25) + 5,
          rank: userData.rank,
          weeklyGrowth: (Math.random() * 30 + 5).toFixed(1)
        };
        
        setStats(response);
      } catch (error) {
        console.error('Error fetching dashboard data:', error);
      } finally {
        setIsLoading(false);
      }
    };

    fetchDashboardData();
  }, [userData]);

  const copyReferralCode = () => {
    navigator.clipboard.writeText(userData.referralCode);
    setCopied(true);
    setTimeout(() => setCopied(false), 2000);
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="text-center">
          <div className="w-12 h-12 border-4 border-blue-600/30 border-t-blue-600 rounded-full animate-spin mb-4"></div>
          <p className="text-gray-600">Loading dashboard...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      {/* Welcome Section */}
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-900 mb-2">
          Welcome back, {userData.name}!
        </h1>
        <p className="text-gray-600">Here's your intern performance overview</p>
      </div>

      {/* Stats Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
        <StatsCard
          title="Total Donations"
          value={`$${stats.totalDonations.toLocaleString()}`}
          icon={DollarSign}
          gradient="from-green-400 to-emerald-600"
          growth={`+${stats.weeklyGrowth}%`}
        />
        <StatsCard
          title="Referrals"
          value={stats.totalReferrals}
          icon={Users}
          gradient="from-blue-400 to-blue-600"
          growth="+12%"
        />
        <StatsCard
          title="Current Rank"
          value={`#${stats.rank}`}
          icon={Trophy}
          gradient="from-yellow-400 to-orange-600"
          growth="↑2"
        />
        <StatsCard
          title="Rewards Earned"
          value="8"
          icon={Gift}
          gradient="from-purple-400 to-purple-600"
          growth="+3"
        />
      </div>

      {/* Referral Code Section */}
      <div className="bg-white/70 backdrop-blur-lg rounded-2xl p-6 mb-8 border border-white/20">
        <h2 className="text-xl font-semibold text-gray-800 mb-4">Your Referral Code</h2>
        <div className="flex items-center gap-4">
          <div className="flex-1 bg-gradient-to-r from-blue-50 to-purple-50 rounded-lg p-4 border border-blue-200">
            <code className="text-lg font-mono text-blue-800">{userData.referralCode}</code>
          </div>
          <button
            onClick={copyReferralCode}
            className="flex items-center gap-2 bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition-colors duration-200"
          >
            {copied ? <Check className="w-4 h-4" /> : <Copy className="w-4 h-4" />}
            {copied ? 'Copied!' : 'Copy'}
          </button>
        </div>
      </div>

      {/* Rewards Section */}
      <RewardsSection />
    </div>
  );
};

const StatsCard = ({ title, value, icon: Icon, gradient, growth }) => {
  return (
    <div className="bg-white/70 backdrop-blur-lg rounded-2xl p-6 border border-white/20 transition-all duration-300 hover:shadow-lg hover:scale-105">
      <div className="flex items-center justify-between mb-4">
        <div className={`p-3 rounded-xl bg-gradient-to-r ${gradient}`}>
          <Icon className="w-6 h-6 text-white" />
        </div>
        <span className="text-sm text-green-600 bg-green-50 px-2 py-1 rounded-full flex items-center gap-1">
          <TrendingUp className="w-3 h-3" />
          {growth}
        </span>
      </div>
      <h3 className="text-sm font-medium text-gray-600 mb-1">{title}</h3>
      <p className="text-2xl font-bold text-gray-900">{value}</p>
    </div>
  );
};

export default Dashboard;