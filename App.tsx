import React, { useState, useCallback } from 'react';
import { User, UserRole } from './types';
import Login from './components/Login';
import Sidebar from './components/Sidebar';
import Header from './components/Header';
import Dashboard from './components/Dashboard';
import TenantList from './components/TenantList';
import ApartmentList from './components/ApartmentList';
import MaintenanceRequests from './components/MaintenanceRequests';
import ComplaintList from './components/ComplaintList';

export type View = 'dashboard' | 'tenants' | 'apartments' | 'maintenance' | 'complaints';

const App: React.FC = () => {
    const [currentUser, setCurrentUser] = useState<User | null>(null);
    const [view, setView] = useState<View>('dashboard');

    const handleLogin = (user: User) => {
        setCurrentUser(user);
        setView('dashboard');
    };

    const handleLogout = useCallback(() => {
        setCurrentUser(null);
    }, []);

    const renderView = () => {
        if (!currentUser) return null;
        switch (view) {
            case 'dashboard':
                return <Dashboard currentUser={currentUser} setView={setView} />;
            case 'tenants':
                return <TenantList currentUser={currentUser} />;
            case 'apartments':
                return <ApartmentList currentUser={currentUser} />;
            case 'maintenance':
                return <MaintenanceRequests currentUser={currentUser} />;
            case 'complaints':
                return <ComplaintList currentUser={currentUser} />;
            default:
                return <Dashboard currentUser={currentUser} setView={setView} />;
        }
    };

    if (!currentUser) {
        return <Login onLogin={handleLogin} />;
    }

    return (
        <div className="flex h-screen bg-gray-50 dark:bg-gray-900 text-gray-800 dark:text-gray-200">
            <Sidebar userRole={currentUser.role} activeView={view} setView={setView} />
            <div className="flex-1 flex flex-col overflow-hidden">
                <Header user={currentUser} onLogout={handleLogout} />
                <main className="flex-1 overflow-x-hidden overflow-y-auto bg-gray-50 dark:bg-gray-900">
                    <div className="container mx-auto px-6 py-8">
                        {renderView()}
                    </div>
                </main>
            </div>
        </div>
    );
};

export default App;