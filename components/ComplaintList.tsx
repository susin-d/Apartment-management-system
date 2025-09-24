
import React, { useState, useEffect } from 'react';
import { User, UserRole } from '../types';
import { getComplaints, updateComplaint, Complaint, Tenant, getTenants } from '../api';

interface ComplaintListProps {
    currentUser: User;
}

const statusColors = {
    Submitted: 'bg-red-100 text-red-800',
    Resolved: 'bg-green-100 text-green-800',
};

const ComplaintList: React.FC<ComplaintListProps> = ({ currentUser }) => {
    const [complaints, setComplaints] = useState<Complaint[]>([]);
    const [tenants, setTenants] = useState<Tenant[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchData = async () => {
            try {
                const [complaintsData, tenantsData] = await Promise.all([
                    getComplaints(),
                    getTenants()
                ]);
                setComplaints(complaintsData);
                setTenants(tenantsData);
            } catch (err) {
                setError('Failed to load complaints');
                console.error(err);
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, []);

    const handleStatusChange = async (id: number, newStatus: 'Submitted' | 'Resolved') => {
        try {
            const updatedComplaint = { ...complaints.find(c => c.id === id)!, status: newStatus };
            await updateComplaint(id, updatedComplaint);
            setComplaints(complaints.map(c => c.id === id ? updatedComplaint : c));
        } catch (err) {
            console.error('Failed to update complaint status', err);
        }
    };

    const isManager = currentUser.role === UserRole.Admin;
    const isDemo = currentUser.role === UserRole.Demo;

    const filteredComplaints = (isManager || isDemo)
        ? complaints
        : complaints.filter(c => c.tenantId === currentUser.id);

    const getTenantName = (tenantId: number) => tenants.find(t => t.id === tenantId)?.name || 'Unknown Tenant';

    if (loading) return <div className="text-center py-8">Loading...</div>;
    if (error) return <div className="text-center py-8 text-red-500">{error}</div>;

    return (
        <div>
            <h1 className="text-3xl font-bold text-gray-800 dark:text-white mb-6">Complaints</h1>
            <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md overflow-hidden">
                <table className="min-w-full divide-y divide-gray-200 dark:divide-gray-700">
                    <thead className="bg-gray-50 dark:bg-gray-700">
                        <tr>
                            {(isManager || isDemo) && <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Submitted By</th>}
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Description</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Date</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 dark:text-gray-300 uppercase tracking-wider">Status</th>
                        </tr>
                    </thead>
                    <tbody className="bg-white dark:bg-gray-800 divide-y divide-gray-200 dark:divide-gray-700">
                        {filteredComplaints.map((complaint) => (
                            <tr key={complaint.id} className="hover:bg-gray-100 dark:hover:bg-gray-600">
                                {(isManager || isDemo) && <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900 dark:text-white">{getTenantName(complaint.tenantId)}</td>}
                                <td className="px-6 py-4 text-sm text-gray-500 dark:text-gray-300 break-words max-w-md">{complaint.description}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500 dark:text-gray-300">{complaint.submittedDate}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm">
                                    {isManager ? (
                                        <select
                                            value={complaint.status}
                                            onChange={(e) => handleStatusChange(complaint.id, e.target.value as 'Submitted' | 'Resolved')}
                                            className={`w-full p-1 rounded-md text-xs border-gray-300 focus:ring-primary-500 focus:border-primary-500 dark:bg-gray-700 dark:border-gray-600 ${statusColors[complaint.status]}`}
                                        >
                                            <option value="Submitted">Submitted</option>
                                            <option value="Resolved">Resolved</option>
                                        </select>
                                    ) : (
                                        <span className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${statusColors[complaint.status]}`}>
                                            {complaint.status}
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

export default ComplaintList;