
import { User, Apartment, MaintenanceRequest, Complaint, UserRole, RequestStatus } from './types';

export const USERS: User[] = [
  { id: 1, name: 'Alice Johnson', email: 'alice@example.com', role: UserRole.Tenant, apartmentId: 101 },
  { id: 2, name: 'Bob Smith', email: 'bob@example.com', role: UserRole.Tenant, apartmentId: 202 },
  { id: 3, name: 'Charlie Brown', email: 'charlie@example.com', role: UserRole.Tenant, apartmentId: 301 },
  { id: 4, name: 'David Williams', email: 'david@example.com', role: UserRole.Owner, },
  { id: 5, name: 'Eve Davis', email: 'eve@example.com', role: UserRole.Admin, },
  { id: 6, name: 'Demo User', email: 'demo@example.com', role: UserRole.Demo },
];

export const APARTMENTS: Apartment[] = [
  { id: 101, unitNumber: '101', floor: 1, rent: 1200, tenantId: 1 },
  { id: 102, unitNumber: '102', floor: 1, rent: 1250 },
  { id: 201, unitNumber: '201', floor: 2, rent: 1300 },
  { id: 202, unitNumber: '202', floor: 2, rent: 1350, tenantId: 2 },
  { id: 301, unitNumber: '301', floor: 3, rent: 1400, tenantId: 3 },
];

export const MAINTENANCE_REQUESTS: MaintenanceRequest[] = [
  { id: 1, tenantId: 1, apartmentId: 101, description: 'Leaky faucet in the kitchen.', status: RequestStatus.InProgress, submittedDate: '2023-10-26' },
  { id: 2, tenantId: 2, apartmentId: 202, description: 'Air conditioner is not cooling.', status: RequestStatus.Pending, submittedDate: '2023-10-27' },
  { id: 3, tenantId: 1, apartmentId: 101, description: 'Broken window latch.', status: RequestStatus.Completed, submittedDate: '2023-10-20' },
  { id: 4, tenantId: 3, apartmentId: 301, description: 'Clogged bathroom drain.', status: RequestStatus.Pending, submittedDate: '2023-10-28' },
];

export const COMPLAINTS: Complaint[] = [
    { id: 1, tenantId: 1, description: 'Loud music from apartment 102 after 10 PM.', status: 'Submitted', submittedDate: '2023-10-25' },
    { id: 2, tenantId: 3, description: 'Neighbor\'s dog barking constantly.', status: 'Resolved', submittedDate: '2023-10-15' },
];