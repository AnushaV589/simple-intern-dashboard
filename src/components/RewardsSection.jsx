import React from 'react';
import { Star, Lock, Gift, Trophy, Target, Zap } from 'lucide-react';

const RewardsSection = () => {
  const rewards = [
    {
      id: 1,
      title: 'First Donation',
      description: 'Raise your first $100',
      icon: Gift,
      unlocked: true,
      progress: 100,
      target: 100
    },
    {
      id: 2,
      title: 'Rising Star',
      description: 'Reach $1,000 in donations',
      icon: Star,
      unlocked: true,
      progress: 100,
      target: 1000
    },
    {
      id: 3,
      title: 'Team Player',
      description: 'Get 10 successful referrals',
      icon: Target,
      unlocked: false,
      progress: 7,
      target: 10
    },
    {
      id: 4,
      title: 'Top Performer',
      description: 'Reach top 10 on leaderboard',
      icon: Trophy,
      unlocked: false,
      progress: 15,
      target: 10
    },
    {
      id: 5,
      title: 'Lightning Fast',
      description: 'Raise $5,000 in donations',
      icon: Zap,
      unlocked: false,
      progress: 2800,
      target: 5000
    },
    {
      id: 6,
      title: 'Elite Status',
      description: 'Raise $10,000 in donations',
      icon: Trophy,
      unlocked: false,
      progress: 2800,
      target: 10000
    }
  ];

  return (
    <div className="bg-white/70 backdrop-blur-lg rounded-2xl p-6 border border-white/20">
      <h2 className="text-xl font-semibold text-gray-800 mb-6">Rewards & Achievements</h2>
      
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {rewards.map((reward) => (
          <RewardCard key={reward.id} reward={reward} />
        ))}
      </div>
    </div>
  );
};

const RewardCard = ({ reward }) => {
  const { title, description, icon: Icon, unlocked, progress, target } = reward;
  const progressPercentage = Math.min((progress / target) * 100, 100);

  return (
    <div className={`relative p-4 rounded-xl border transition-all duration-300 hover:scale-105 ${
      unlocked 
        ? 'bg-gradient-to-br from-green-50 to-emerald-50 border-green-200 shadow-md' 
        : 'bg-gray-50 border-gray-200'
    }`}>
      {/* Unlock indicator */}
      <div className={`absolute top-3 right-3 w-6 h-6 rounded-full flex items-center justify-center ${
        unlocked ? 'bg-green-500' : 'bg-gray-300'
      }`}>
        {unlocked ? (
          <Gift className="w-3 h-3 text-white" />
        ) : (
          <Lock className="w-3 h-3 text-gray-600" />
        )}
      </div>

      {/* Icon */}
      <div className={`w-12 h-12 rounded-lg flex items-center justify-center mb-3 ${
        unlocked 
          ? 'bg-gradient-to-r from-green-400 to-emerald-600' 
          : 'bg-gray-300'
      }`}>
        <Icon className={`w-6 h-6 ${unlocked ? 'text-white' : 'text-gray-600'}`} />
      </div>

      {/* Content */}
      <h3 className={`font-semibold mb-1 ${unlocked ? 'text-gray-800' : 'text-gray-500'}`}>
        {title}
      </h3>
      <p className={`text-sm mb-3 ${unlocked ? 'text-gray-600' : 'text-gray-400'}`}>
        {description}
      </p>

      {/* Progress bar */}
      {!unlocked && (
        <div className="space-y-2">
          <div className="flex justify-between text-xs text-gray-500">
            <span>{progress.toLocaleString()}</span>
            <span>{target.toLocaleString()}</span>
          </div>
          <div className="w-full bg-gray-200 rounded-full h-2">
            <div 
              className="bg-gradient-to-r from-blue-400 to-purple-600 h-2 rounded-full transition-all duration-500"
              style={{ width: `${progressPercentage}%` }}
            ></div>
          </div>
        </div>
      )}

      {unlocked && (
        <div className="flex items-center gap-1 text-green-600 text-sm font-medium">
          <Trophy className="w-4 h-4" />
          Unlocked!
        </div>
      )}
    </div>
  );
};

export default RewardsSection;