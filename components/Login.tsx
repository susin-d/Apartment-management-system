import React, { useState, useEffect } from 'react';
import { User, UserRole } from '../types';
import { getUsers, Tenant } from '../api';

// --- Reusable Icon Components ---
const BuildingIcon = (props) => (
    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" strokeWidth={1.5} stroke="currentColor" className="w-8 h-8" {...props}>
        <path strokeLinecap="round" strokeLinejoin="round" d="M3.75 21h16.5M4.5 3h15M5.25 3v18m13.5-18v18M8.25 21V3.75m1.5 17.25V3.75m3.75 17.25V3.75m1.5 17.25V3.75M9 6.75h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75m2.25-3h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75m3-3h.75m-3.75 3h.75" />
    </svg>
);

const UserIcon = (props) => (
    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" strokeWidth={1.5} stroke="currentColor" className="w-6 h-6" {...props}>
      <path strokeLinecap="round" strokeLinejoin="round" d="M15.75 6a3.75 3.75 0 11-7.5 0 3.75 3.75 0 017.5 0zM4.501 20.118a7.5 7.5 0 0114.998 0A17.933 17.933 0 0112 21.75c-2.676 0-5.216-.584-7.499-1.632z" />
    </svg>
);


// --- Reusable UI State Components ---
const LoadingSpinner = () => (
    <div className="flex items-center justify-center">
        <div role="status" className="animate-spin rounded-full h-10 w-10 border-t-2 border-b-2 border-indigo-500">
            <span className="sr-only">Loading...</span>
        </div>
    </div>
);

const ErrorDisplay = ({ message, onRetry }) => (
    <div className="text-center p-4 bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-500/30 rounded-lg">
        <p className="text-red-600 dark:text-red-400 mb-4" role="alert">{message}</p>
        <button
            onClick={onRetry}
            className="px-5 py-2 bg-indigo-600 text-white font-semibold rounded-lg shadow-md hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 dark:focus:ring-offset-gray-900"
        >
            Retry
        </button>
    </div>
);

// --- Redesigned User Profile Card Component ---
const UserProfileCard = ({ user, onLogin }) => {
    const roleClasses = {
        [UserRole.Admin]: 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-200 border-red-500/20',
        [UserRole.Owner]: 'bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-200 border-blue-500/20',
        [UserRole.Tenant]: 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200 border-green-500/20',
        [UserRole.Guest]: 'bg-purple-100 text-purple-800 dark:bg-purple-900 dark:text-purple-200 border-purple-500/20',
    };

    return (
        <button
            onClick={() => onLogin(user)}
            className="w-full flex items-center space-x-4 p-4 rounded-xl border border-gray-200 dark:border-gray-700 bg-white/50 dark:bg-gray-800/50 text-left transition-all duration-300 ease-in-out hover:shadow-lg hover:scale-105 hover:border-indigo-400 dark:hover:border-indigo-500 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 dark:focus:ring-offset-gray-900"
            aria-label={`Log in as ${user.name}, ${user.role}`}
        >
            <div className="flex-shrink-0 p-3 bg-gray-100 dark:bg-gray-700 rounded-full text-gray-500 dark:text-gray-400">
                <UserIcon />
            </div>
            <div className="flex-grow">
                <p className="font-bold text-gray-800 dark:text-gray-100">{user.name}</p>
                <p className="text-sm text-gray-500 dark:text-gray-400">{user.email}</p>
            </div>
            <div className="flex flex-col items-end">
                <span className={`px-2.5 py-1 text-xs font-semibold rounded-full border ${roleClasses[user.role] || roleClasses[UserRole.Guest]}`}>
                    {user.role}
                </span>
                {user.apartmentId && (
                    <span className="text-xs text-gray-500 dark:text-gray-400 mt-1.5">
                        Apt #{user.apartmentId}
                    </span>
                )}
            </div>
        </button>
    );
};

// --- Custom Hook for Data Fetching (Unchanged) ---
const useUsers = (propUsers) => {
    // ... (This hook's implementation remains the same as the previous version)
    const [users, setUsers] = useState(propUsers || []);
    const [loading, setLoading] = useState(!propUsers);
    const [error, setError] = useState(null);

    const fetchUsers = async () => {
        setLoading(true);
        setError(null);
        try {
            const tenants = await getUsers();
            const mappedUsers = tenants.map(tenant => ({
                id: tenant.id,
                name: tenant.name,
                email: tenant.email,
                role: tenant.role,
                apartmentId: tenant.apartmentId || undefined
            }));
            setUsers(mappedUsers);
        } catch (err) {
            setError('Failed to load users. Please try again.');
            console.error(err);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        if (!propUsers) {
            fetchUsers();
        }
    }, [propUsers]);

    return { users, loading, error, fetchUsers };
};

// --- Main Login Component ---
const Login = ({ users: propUsers, onLogin }) => {
    const { users, loading, error, fetchUsers } = useUsers(propUsers);

    const renderContent = () => {
        if (loading) {
            return <LoadingSpinner />;
        }
        if (error) {
            return <ErrorDisplay message={error} onRetry={fetchUsers} />;
        }
        return (
            <div className="grid gap-4" role="group" aria-labelledby="user-selection-heading">
                {users.map(user => (
                    <UserProfileCard key={user.id} user={user} onLogin={onLogin} />
                ))}
            </div>
        );
    };

    return (
        <main className="min-h-screen w-full flex items-center justify-center p-4 bg-gray-100 dark:bg-gray-900 bg-gradient-to-br from-gray-50 to-gray-200 dark:from-gray-900 dark:to-black">
            <div className="w-full max-w-md mx-auto">
                <header className="text-center mb-8">
                    <div className="inline-flex items-center justify-center text-indigo-600 dark:text-indigo-400">
                        <BuildingIcon aria-hidden="true" />
                        <span className="ml-3 text-3xl font-bold tracking-wider">AMS</span>
                    </div>
                    <h1 className="mt-6 text-3xl font-extrabold text-gray-900 dark:text-white">
                        Welcome Back
                    </h1>
                    <p className="mt-2 text-md text-gray-600 dark:text-gray-400">
                        Select a profile to continue.
                    </p>
                </header>

                <div className="p-8 space-y-6 bg-white/70 dark:bg-gray-800/70 backdrop-blur-xl shadow-2xl rounded-2xl border border-gray-200 dark:border-gray-700">
                   {renderContent()}
                </div>

                <footer className="text-center mt-8">
                    <p className="text-sm text-gray-500 dark:text-gray-400">
                        Apartment Management System &copy; {new Date().getFullYear()}
                    </p>
                </footer>
            </div>
        </main>
    );
};

export default Login;