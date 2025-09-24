
import React, { useState, useEffect } from 'react';
import { User, UserRole, RequestStatus } from '../types';
import { getMaintenanceRequests, updateMaintenanceRequest, MaintenanceRequest, Tenant, getTenants } from '../api';

interface MaintenanceRequestsProps {
    currentUser: User;
}

const statusColors: { [key: string]: string } = {
    'Pending': 'bg-yellow-100 text-yellow-800',
    'In Progress': 'bg-blue-100 text-blue-800',
    'Completed': 'bg-green-100 text-green-800',
};

const MaintenanceRequests: React.FC<MaintenanceRequestsProps> = ({ currentUser }) => {
    const [requests, setRequests] = useState<MaintenanceRequest[]>([]);
    const [tenants, setTenants] = useState<Tenant[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchData = async () => {
            try {
                const [requestsData, tenantsData] = await Promise.all([
                    getMaintenanceRequests(),
                    getTenants()
                ]);
                setRequests(requestsData);
                setTenants(tenantsData);
            } catch (err) {
                setError('Failed to load maintenance requests');
                console.error(err);
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, []);

    const handleStatusChange = async (id: number, newStatus: string) => {
        try {
            const updatedRequest = { ...requests.find(r => r.id === id)!, status: newStatus };
            await updateMaintenanceRequest(id, updatedRequest);
            setRequests(requests.map(r => r.id === id ? updatedRequest : r));
        } catch (err) {
            console.error('Failed to update maintenance request status', err);
        }
    };

    const isManager = currentUser.role === UserRole.Admin || currentUser.role === UserRole.Owner;
    const isDemo = currentUser.role === UserRole.Demo;

    const filteredRequests = (isManager || isDemo)
        ? requests
        : requests.filter(req => req.tenantId === currentUser.id);

    const getTenantName = (tenantId: number) => tenants.find(t => t.id === tenantId)?.name || 'Unknown Tenant';

    if (loading) return <div className="text-center py-8">Loading...</div>;
    if (error) return <div className="text-center py-8 text-red-500">{error}</div>;

    return (
        <div>
            <h1 className="text-3xl font-bold text-gray-800 dark:text-white mb-6">Maintenance Requests</h1>
            <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md overflow-hidden">
                <table className="min-w-full divide-y divide-gray-200 dark:divide-gray-700">
                    <thead className="bg-gray-50 dark:bg-gray-700">
                        <tr>
                            {(isManager || isDemo) && <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Tenant</th>}
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Apartment</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Description</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Submitted</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Status</th>
                        </tr>
                    </thead>
                    <tbody className="bg-white dark:bg-gray-800 divide-y divide-gray-200 dark:divide-gray-700">
                        {filteredRequests.map((req) => (
                            <tr key={req.id} className="hover:bg-gray-100 dark:hover:bg-gray-600">
                                {(isManager || isDemo) && <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900 dark:text-white">{getTenantName(req.tenantId)}</td>}
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500 dark:text-gray-300">{req.apartmentId}</td>
                                <td className="px-6 py-4 text-sm text-gray-500 dark:text-gray-300 break-words max-w-xs">{req.description}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500 dark:text-gray-300">{req.submittedDate}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm">
                                    {isManager ? (
                                        <select
                                            value={req.status}
                                            onChange={(e) => handleStatusChange(req.id, e.target.value as RequestStatus)}
                                            className={`w-full p-1 rounded-md text-xs border-gray-300 focus:ring-primary-500 focus:border-primary-500 dark:bg-gray-700 dark:border-gray-600 ${statusColors[req.status]}`}
                                        >
                                            {Object.values(RequestStatus).map(status => (
                                                <option key={status} value={status}>{status}</option>
                                            ))}
                                        </select>
                                    ) : (
                                        <span className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${statusColors[req.status]}`}>
                                            {req.status}
                                        </span>
                                    )}
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default MaintenanceRequests;