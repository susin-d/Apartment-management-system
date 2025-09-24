
import React from 'react';
import { UserRole } from '../types';

interface SidebarProps {
    userRole: UserRole;
    activeView: string;
    setView: (view: any) => void;
}

const NavLink: React.FC<{
    // FIX: Changed type from JSX.Element to React.ReactNode to resolve "Cannot find namespace 'JSX'" error.
    icon: React.ReactNode;
    label: string;
    view: string;
    activeView: string;
    onClick: (view: any) => void;
}> = ({ icon, label, view, activeView, onClick }) => (
    <a
        href="#"
        onClick={(e) => { e.preventDefault(); onClick(view); }}
        className={`flex items-center px-4 py-2.5 text-sm font-medium transition-colors duration-200 rounded-lg ${
            activeView === view
                ? 'bg-primary-600 text-white'
                : 'text-gray-600 dark:text-gray-400 hover:bg-gray-200 dark:hover:bg-gray-700'
        }`}
    >
        {icon}
        <span className="mx-4">{label}</span>
    </a>
);

const Sidebar: React.FC<SidebarProps> = ({ userRole, activeView, setView }) => {
    const getNavLinks = () => {
        const allLinks = {
            dashboard: <NavLink key="dashboard" icon={<DashboardIcon />} label="Dashboard" view="dashboard" activeView={activeView} onClick={setView} />,
            tenants: <NavLink key="tenants" icon={<UsersIcon />} label="Tenants" view="tenants" activeView={activeView} onClick={setView} />,
            apartments: <NavLink key="apartments" icon={<BuildingIcon />} label="Apartments" view="apartments" activeView={activeView} onClick={setView} />,
            maintenance: <NavLink key="maintenance" icon={<WrenchIcon />} label="Maintenance" view="maintenance" activeView={activeView} onClick={setView} />,
            complaints: <NavLink key="complaints" icon={<ExclamationIcon />} label="Complaints" view="complaints" activeView={activeView} onClick={setView} />,
        };

        switch (userRole) {
            case UserRole.Admin:
            case UserRole.Demo:
                return [allLinks.dashboard, allLinks.tenants, allLinks.apartments, allLinks.maintenance, allLinks.complaints];
            case UserRole.Owner:
                return [allLinks.dashboard, allLinks.apartments, allLinks.maintenance];
            case UserRole.Tenant:
                return [allLinks.dashboard, allLinks.maintenance, allLinks.complaints];
            default:
                return [];
        }
    };

    return (
        <div className="flex flex-col w-64 bg-white dark:bg-gray-800 border-r dark:border-gray-700">
            <div className="flex items-center justify-center h-16 border-b dark:border-gray-700">
                <span className="text-xl font-bold text-primary-600 dark:text-primary-400">AMS</span>
            </div>
            <div className="flex-1 overflow-y-auto">
                <nav className="flex-1 px-2 py-4 space-y-2">
                    {getNavLinks()}
                </nav>
            </div>
        </div>
    );
};

const DashboardIcon = () => (
    <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6"></path></svg>
);
const UsersIcon = () => (
    <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M15 21a6 6 0 00-9-5.197m0 0A5.975 5.975 0 0112 13a5.975 5.975 0 013 5.197M15 21a6 6 0 00-9-5.197"></path></svg>
);
const BuildingIcon = () => (
    <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M19 21V5a2 2 0 00-2-2H7a2 2 0 00-2 2v16m14 0h2m-2 0h-5m-9 0H3m2 0h5M9 7h1m-1 4h1m4-4h1m-1 4h1m-5 10v-5a1 1 0 011-1h2a1 1 0 011 1v5m-4 0h4"></path></svg>
);
const WrenchIcon = () => (
    <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.783-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"></path></svg>
);
const ExclamationIcon = () => (
    <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path></svg>
);

export default Sidebar;
