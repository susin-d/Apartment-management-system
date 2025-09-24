const API_BASE_URL = 'http://localhost:8081/api';

export interface Apartment {
  id: number;
  unitNumber: string;
  floor: number;
  rent: number;
  tenantId?: number;
}

export interface Tenant {
  id: number;
  name: string;
  email: string;
  role: string;
  apartmentId?: number;
}

export interface Complaint {
  id: number;
  tenantId: number;
  description: string;
  status: 'Submitted' | 'Resolved';
  submittedDate: string;
}

export interface MaintenanceRequest {
  id: number;
  tenantId: number;
  apartmentId: number;
  description: string;
  status: string;
  submittedDate: string;
}

// Apartments
export const getApartments = async (): Promise<Apartment[]> => {
  const response = await fetch(`${API_BASE_URL}/apartments`);
  if (!response.ok) throw new Error('Failed to fetch apartments');
  return response.json();
};

export const createApartment = async (apartment: Omit<Apartment, 'id'>): Promise<Apartment> => {
  const response = await fetch(`${API_BASE_URL}/apartments`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(apartment),
  });
  if (!response.ok) throw new Error('Failed to create apartment');
  return response.json();
};

export const updateApartment = async (id: number, apartment: Apartment): Promise<Apartment> => {
  const response = await fetch(`${API_BASE_URL}/apartments/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(apartment),
  });
  if (!response.ok) throw new Error('Failed to update apartment');
  return response.json();
};

export const deleteApartment = async (id: number): Promise<void> => {
  const response = await fetch(`${API_BASE_URL}/apartments/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete apartment');
};

// Tenants
export const getTenants = async (): Promise<Tenant[]> => {
  const response = await fetch(`${API_BASE_URL}/tenants`);
  if (!response.ok) throw new Error('Failed to fetch tenants');
  return response.json();
};

export const createTenant = async (tenant: Omit<Tenant, 'id'>): Promise<Tenant> => {
  const response = await fetch(`${API_BASE_URL}/tenants`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(tenant),
  });
  if (!response.ok) throw new Error('Failed to create tenant');
  return response.json();
};

export const updateTenant = async (id: number, tenant: Tenant): Promise<Tenant> => {
  const response = await fetch(`${API_BASE_URL}/tenants/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(tenant),
  });
  if (!response.ok) throw new Error('Failed to update tenant');
  return response.json();
};

export const deleteTenant = async (id: number): Promise<void> => {
  const response = await fetch(`${API_BASE_URL}/tenants/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete tenant');
};

// Complaints
export const getComplaints = async (): Promise<Complaint[]> => {
  const response = await fetch(`${API_BASE_URL}/complaints`);
  if (!response.ok) throw new Error('Failed to fetch complaints');
  return response.json();
};

export const createComplaint = async (complaint: Omit<Complaint, 'id'>): Promise<Complaint> => {
  const response = await fetch(`${API_BASE_URL}/complaints`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(complaint),
  });
  if (!response.ok) throw new Error('Failed to create complaint');
  return response.json();
};

export const updateComplaint = async (id: number, complaint: Complaint): Promise<Complaint> => {
  const response = await fetch(`${API_BASE_URL}/complaints/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(complaint),
  });
  if (!response.ok) throw new Error('Failed to update complaint');
  return response.json();
};

export const deleteComplaint = async (id: number): Promise<void> => {
  const response = await fetch(`${API_BASE_URL}/complaints/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete complaint');
};

// Maintenance Requests
export const getMaintenanceRequests = async (): Promise<MaintenanceRequest[]> => {
  const response = await fetch(`${API_BASE_URL}/maintenance-requests`);
  if (!response.ok) throw new Error('Failed to fetch maintenance requests');
  return response.json();
};

export const createMaintenanceRequest = async (request: Omit<MaintenanceRequest, 'id'>): Promise<MaintenanceRequest> => {
  const response = await fetch(`${API_BASE_URL}/maintenance-requests`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(request),
  });
  if (!response.ok) throw new Error('Failed to create maintenance request');
  return response.json();
};

export const updateMaintenanceRequest = async (id: number, request: MaintenanceRequest): Promise<MaintenanceRequest> => {
  const response = await fetch(`${API_BASE_URL}/maintenance-requests/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(request),
  });
  if (!response.ok) throw new Error('Failed to update maintenance request');
  return response.json();
};

export const deleteMaintenanceRequest = async (id: number): Promise<void> => {
  const response = await fetch(`${API_BASE_URL}/maintenance-requests/${id}`, {
    method: 'DELETE',
  });
  if (!response.ok) throw new Error('Failed to delete maintenance request');
};

// Users
export const getUsers = async (): Promise<Tenant[]> => {
  const response = await fetch(`${API_BASE_URL}/tenants`);
  if (!response.ok) throw new Error('Failed to fetch users');
  return response.json();
};