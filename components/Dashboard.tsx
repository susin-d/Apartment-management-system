import React from 'react';
import { User, UserRole } from '../types';
import { APARTMENTS, USERS, MAINTENANCE_REQUESTS, COMPLAINTS } from '../constants';
import { View } from '../App';

interface DashboardProps {
    currentUser: User;
    setView: (view: View) => void;
}

const StatCard: React.FC<{ title: string; value: string | number; icon: React.ReactNode; }> = ({ title, value, icon }) => (
    <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6 flex items-center justify-between">
        <div>
            <p className="text-sm font-medium text-gray-500 dark:text-gray-400">{title}</p>
            <p className="text-2xl font-semibold text-gray-800 dark:text-white">{value}</p>
        </div>
        <div className="text-primary-500 dark:text-primary-400">
            {icon}
        </div>
    </div>
);

// --- Tenant Dashboard ---
const TenantDashboard: React.FC<{ currentUser: User, setView: (view: View) => void; }> = ({ currentUser, setView }) => {
    const myApartment = APARTMENTS.find(apt => apt.id === currentUser.apartmentId);
    const myRequests = MAINTENANCE_REQUESTS.filter(req => req.tenantId === currentUser.id).slice(0, 2);
    const myComplaints = COMPLAINTS.filter(c => c.tenantId === currentUser.id).slice(0, 2);

    const handlePayRent = () => {
        if(myApartment) {
            alert(`Your rent payment of $${myApartment.rent.toLocaleString()} has been processed. Thank you!`);
        }
    };

    return (
         <div className="relative min-h-[calc(100vh-12rem)]">
            <h1 className="text-3xl font-bold text-gray-800 dark:text-white mb-4">Welcome, {currentUser.name}!</h1>
            <p className="text-gray-600 dark:text-gray-400 mb-8">Here's what's happening with your apartment.</p>
            
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
                {myApartment && (
                    <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6 flex flex-col">
                        <div className="flex-grow">
                            <h2 className="text-xl font-semibold text-gray-800 dark:text-white mb-2">My Apartment</h2>
                            <p className="text-gray-600 dark:text-gray-400">Unit: <span className="font-bold text-gray-800 dark:text-white">{myApartment.unitNumber}</span></p>
                            <p className="text-gray-600 dark:text-gray-400">Monthly Rent: <span className="font-bold text-gray-800 dark:text-white">${myApartment.rent.toLocaleString()}</span></p>
                        </div>
                        <button 
                            onClick={handlePayRent}
                            className="mt-4 w-full bg-green-600 hover:bg-green-700 text-white font-bold py-2 px-4 rounded-lg transition-all duration-200 ease-in-out transform hover:scale-105 shadow-md"
                        >
                           Pay Rent
                        </button>
                    </div>
                )}
                 <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
                    <h2 className="text-xl font-semibold mb-4 text-gray-800 dark:text-white">My Recent Activity</h2>
                    <ul className="divide-y divide-gray-200 dark:divide-gray-700">
                        {myRequests.length === 0 && myComplaints.length === 0 && <p className="text-gray-500 dark:text-gray-400">No recent activity.</p>}
                        {myRequests.map(req => (
                            <li key={`req-${req.id}`} className="py-3">
                                <p className="text-sm text-gray-800 dark:text-gray-200">Maintenance Request: "{req.description}"</p>
                                <p className="text-xs text-gray-500 dark:text-gray-400">{req.submittedDate} - <span className="font-semibold">{req.status}</span></p>
                            </li>
                        ))}
                        {myComplaints.map(c => (
                             <li key={`comp-${c.id}`} className="py-3">
                                <p className="text-sm text-gray-800 dark:text-gray-200">Complaint Filed: "{c.description}"</p>
                                <p className="text-xs text-gray-500 dark:text-gray-400">{c.submittedDate} - <span className="font-semibold">{c.status}</span></p>
                            </li>
                        ))}
                    </ul>
                </div>
            </div>

            {/* Floating Action Buttons */}
            <div className="absolute bottom-4 right-4 flex flex-col items-end space-y-4">
                <div className="group relative">
                    <button 
                        onClick={() => setView('maintenance')} 
                        className="w-14 h-14 bg-primary-600 text-white rounded-full flex items-center justify-center shadow-lg hover:bg-primary-700 transition-transform duration-200 transform hover:scale-110"
                        aria-label="New Maintenance Request"
                    >
                        <WrenchIconFAB />
                    </button>
                    <span className="absolute bottom-1/2 translate-y-1/2 right-16 w-max bg-gray-800 text-white text-xs rounded py-1 px-2 opacity-0 group-hover:opacity-100 transition-opacity pointer-events-none">
                        New Maintenance Request
                    </span>
                </div>
                 <div className="group relative">
                    <button 
                        onClick={() => setView('complaints')} 
                        className="w-14 h-14 bg-red-600 text-white rounded-full flex items-center justify-center shadow-lg hover:bg-red-700 transition-transform duration-200 transform hover:scale-110"
                        aria-label="File a Complaint"
                    >
                        <ExclamationIconFAB />
                    </button>
                     <span className="absolute bottom-1/2 translate-y-1/2 right-16 w-max bg-gray-800 text-white text-xs rounded py-1 px-2 opacity-0 group-hover:opacity-100 transition-opacity pointer-events-none">
                        File a Complaint
                    </span>
                </div>
            </div>
        </div>
    )
}

// --- Owner Dashboard ---
const OwnerDashboard: React.FC<{ currentUser: User }> = ({ currentUser }) => {
    const occupiedUnits = APARTMENTS.filter(a => a.tenantId).length;
    const totalUnits = APARTMENTS.length;
    const vacancyRate = totalUnits > 0 ? (((totalUnits - occupiedUnits) / totalUnits) * 100).toFixed(1) + '%' : '0%';
    const potentialRent = APARTMENTS.reduce((sum, apt) => sum + apt.rent, 0);

    return (
        <div>
            <h1 className="text-3xl font-bold text-gray-800 dark:text-white mb-4">Owner's Overview</h1>
             <p className="text-gray-600 dark:text-gray-400 mb-8">A summary of your property's performance.</p>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                <StatCard title="Occupied Units" value={`${occupiedUnits} / ${totalUnits}`} icon={<BuildingIcon />} />
                <StatCard title="Vacancy Rate" value={vacancyRate} icon={<VacancyIcon />} />
                <StatCard title="Monthly Potential Rent" value={`$${potentialRent.toLocaleString()}`} icon={<MoneyIcon />} />
                <StatCard title="Open Maintenance Requests" value={MAINTENANCE_REQUESTS.filter(r => r.status !== 'Completed').length} icon={<WrenchIcon />} />
            </div>

            <div className="mt-8 bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
                <h2 className="text-xl font-semibold mb-4 text-gray-800 dark:text-white">Recent Maintenance Requests</h2>
                <ul className="divide-y divide-gray-200 dark:divide-gray-700">
                    {MAINTENANCE_REQUESTS.slice(0, 3).map(req => (
                        <li key={req.id} className="py-3">
                            <p className="text-sm text-gray-800 dark:text-gray-200">New maintenance request for Apt {req.apartmentId}: "{req.description}"</p>
                            <p className="text-xs text-gray-500 dark:text-gray-400">{req.submittedDate}</p>
                        </li>
                    ))}
                </ul>
            </div>
        </div>
    )
}


// --- Admin/Demo Dashboard ---
const AdminDashboard: React.FC<{ currentUser: User }> = ({ currentUser }) => {
     return (
        <div>
            <h1 className="text-3xl font-bold text-gray-800 dark:text-white mb-4">Welcome, {currentUser.name}!</h1>
            <p className="text-gray-600 dark:text-gray-400 mb-8">Here's a summary of the apartment complex.</p>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                <StatCard title="Total Tenants" value={USERS.filter(u => u.role === UserRole.Tenant).length} icon={<UsersIcon />} />
                <StatCard title="Total Apartments" value={APARTMENTS.length} icon={<BuildingIcon />} />
                <StatCard title="Open Maintenance Requests" value={MAINTENANCE_REQUESTS.filter(r => r.status !== 'Completed').length} icon={<WrenchIcon />} />
            </div>

            <div className="mt-8 bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
                <h2 className="text-xl font-semibold mb-4 text-gray-800 dark:text-white">Recent Activity</h2>
                <ul className="divide-y divide-gray-200 dark:divide-gray-700">
                    {MAINTENANCE_REQUESTS.slice(0, 3).map(req => (
                        <li key={req.id} className="py-3">
                            <p className="text-sm text-gray-800 dark:text-gray-200">New maintenance request for Apt {req.apartmentId}: "{req.description}"</p>
                            <p className="text-xs text-gray-500 dark:text-gray-400">{req.submittedDate}</p>
                        </li>
                    ))}
                </ul>
            </div>
        </div>
    );
}

const Dashboard: React.FC<DashboardProps> = ({ currentUser, setView }) => {
    switch(currentUser.role) {
        case UserRole.Admin:
        case UserRole.Demo:
            return <AdminDashboard currentUser={currentUser} />;
        case UserRole.Owner:
            return <OwnerDashboard currentUser={currentUser} />;
        case UserRole.Tenant:
            return <TenantDashboard currentUser={currentUser} setView={setView} />;
        default:
            return <p>No dashboard available for your role.</p>
    }
};

const UsersIcon = () => <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.653-.125-1.274-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.653.125-1.274.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z"></path></svg>;
const BuildingIcon = () => <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M19 21V5a2 2 0 00-2-2H7a2 2 0 00-2 2v16m14 0h2m-2 0h-5m-9 0H3m2 0h5M9 7h1m-1 4h1m4-4h1m-1 4h1m-5 10v-5a1 1 0 011-1h2a1 1 0 011 1v5m-4 0h4"></path></svg>;
const WrenchIcon = () => <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.783-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"></path></svg>;
const MoneyIcon = () => <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v.01M12 6v-1.667a1.167 1.167 0 00-1.167-1.167H9.167a1.167 1.167 0 00-1.167 1.167V6m0 0v1.667a1.167 1.167 0 001.167 1.167h1.666a1.167 1.167 0 001.167-1.167V6m-5.833 8.333a1.167 1.167 0 011.167-1.167h1.666a1.167 1.167 0 011.167 1.167v1.667a1.167 1.167 0 01-1.167 1.167H9.167a1.167 1.167 0 01-1.167-1.167v-1.667z"></path></svg>
const VacancyIcon = () => <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.467V19a2 2 0 11-4 0v-.533c0-.896-.336-1.733-.92-2.355l-.548-.547z"></path></svg>
const WrenchIconFAB = () => <svg className="w-7 h-7" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.783-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"></path></svg>;
const ExclamationIconFAB = () => <svg className="w-7 h-7" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path></svg>;


export default Dashboard;