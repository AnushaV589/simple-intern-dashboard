import React, { useState, useEffect } from 'react';
import { Trophy, Medal, Award, TrendingUp, Users } from 'lucide-react';

const Leaderboard = () => {
  const [leaderboardData, setLeaderboardData] = useState([]);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    // Simulate API call to Spring Boot backend
    const fetchLeaderboard = async () => {
      setIsLoading(true);
      try {
        // In real app, this would call: http://localhost:8080/api/leaderboard
        await new Promise(resolve => setTimeout(resolve, 1200));
        
        const mockData = [
          { id: 1, name: 'Sarah Johnson', donationsRaised: 15420, referrals: 32, rank: 1 },
          { id: 2, name: 'Michael Chen', donationsRaised: 14890, referrals: 28, rank: 2 },
          { id: 3, name: 'Emily Rodriguez', donationsRaised: 13650, referrals: 25, rank: 3 },
          { id: 4, name: 'David Kim', donationsRaised: 12300, referrals: 22, rank: 4 },
          { id: 5, name: 'Jessica Thompson', donationsRaised: 11750, referrals: 20, rank: 5 },
          { id: 6, name: 'Alex Williams', donationsRaised: 10200, referrals: 18, rank: 6 },
          { id: 7, name: 'Maya Patel', donationsRaised: 9800, referrals: 16, rank: 7 },
          { id: 8, name: 'John Doe', donationsRaised: 8900, referrals: 15, rank: 8 },
          { id: 9, name: 'Lisa Chang', donationsRaised: 8200, referrals: 12, rank: 9 },
          { id: 10, name: 'Ryan Foster', donationsRaised: 7500, referrals: 10, rank: 10 }
        ];
        
        setLeaderboardData(mockData);
      } catch (error) {
        console.error('Error fetching leaderboard:', error);
      } finally {
        setIsLoading(false);
      }
    };

    fetchLeaderboard();
  }, []);

  if (isLoading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="text-center">
          <div className="w-12 h-12 border-4 border-blue-600/30 border-t-blue-600 rounded-full animate-spin mb-4"></div>
          <p className="text-gray-600">Loading leaderboard...</p>
        </div>
      </div>
    );
  }

  const getRankIcon = (rank) => {
    switch (rank) {
      case 1: return <Trophy className="w-6 h-6 text-yellow-500" />;
      case 2: return <Medal className="w-6 h-6 text-gray-400" />;
      case 3: return <Award className="w-6 h-6 text-orange-500" />;
      default: return <span className="text-lg font-bold text-gray-600">#{rank}</span>;
    }
  };

  const getRankColor = (rank) => {
    switch (rank) {
      case 1: return 'bg-gradient-to-r from-yellow-400 to-yellow-600';
      case 2: return 'bg-gradient-to-r from-gray-300 to-gray-500';
      case 3: return 'bg-gradient-to-r from-orange-400 to-orange-600';
      default: return 'bg-gradient-to-r from-blue-400 to-blue-600';
    }
  };

  return (
    <div className="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      {/* Header */}
      <div className="text-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900 mb-2">Leaderboard</h1>
        <p className="text-gray-600">See how you stack up against other interns</p>
      </div>

      {/* Top 3 Podium */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
        {leaderboardData.slice(0, 3).map((intern, index) => (
          <div 
            key={intern.id} 
            className={`bg-white/70 backdrop-blur-lg rounded-2xl p-6 border border-white/20 text-center transition-all duration-300 hover:shadow-lg ${
              index === 0 ? 'md:order-2 transform md:scale-110' : 
              index === 1 ? 'md:order-1' : 'md:order-3'
            }`}
          >
            <div className={`w-16 h-16 mx-auto rounded-full flex items-center justify-center mb-4 ${getRankColor(intern.rank)}`}>
              {getRankIcon(intern.rank)}
            </div>
            <h3 className="font-semibold text-gray-800 mb-2">{intern.name}</h3>
            <p className="text-2xl font-bold text-gray-900 mb-1">
              ${intern.donationsRaised.toLocaleString()}
            </p>
            <p className="text-sm text-gray-600 flex items-center justify-center gap-1">
              <Users className="w-4 h-4" />
              {intern.referrals} referrals
            </p>
          </div>
        ))}
      </div>

      {/* Full Leaderboard */}
      <div className="bg-white/70 backdrop-blur-lg rounded-2xl border border-white/20 overflow-hidden">
        <div className="p-6 border-b border-gray-200">
          <h2 className="text-xl font-semibold text-gray-800">Full Rankings</h2>
        </div>
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead className="bg-gray-50/50">
              <tr>
                <th className="px-6 py-4 text-left text-sm font-medium text-gray-600">Rank</th>
                <th className="px-6 py-4 text-left text-sm font-medium text-gray-600">Name</th>
                <th className="px-6 py-4 text-left text-sm font-medium text-gray-600">Donations</th>
                <th className="px-6 py-4 text-left text-sm font-medium text-gray-600">Referrals</th>
                <th className="px-6 py-4 text-left text-sm font-medium text-gray-600">Growth</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-200">
              {leaderboardData.map((intern) => (
                <tr key={intern.id} className="hover:bg-gray-50/50 transition-colors duration-200">
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center">
                      {getRankIcon(intern.rank)}
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="font-medium text-gray-900">{intern.name}</div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="text-gray-900 font-semibold">
                      ${intern.donationsRaised.toLocaleString()}
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center gap-1 text-gray-600">
                      <Users className="w-4 h-4" />
                      {intern.referrals}
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center gap-1 text-green-600">
                      <TrendingUp className="w-4 h-4" />
                      +{(Math.random() * 20 + 5).toFixed(1)}%
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default Leaderboard;