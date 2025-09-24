
export enum UserRole {
  Tenant = 'Tenant',
  Owner = 'Owner',
  Admin = 'Admin',
  Demo = 'Demo',
}

export interface User {
  id: number;
  name: string;
  email: string;
  role: UserRole;
  apartmentId?: number;
}

export interface Apartment {
  id: number;
  unitNumber: string;
  floor: number;
  rent: number;
  tenantId?: number;
}

export enum RequestStatus {
  Pending = 'Pending',
  InProgress = 'In Progress',
  Completed = 'Completed',
}

export interface MaintenanceRequest {
  id: number;
  tenantId: number;
  apartmentId: number;
  description: string;
  status: RequestStatus;
  submittedDate: string;
}

export interface Complaint {
  id: number;
  tenantId: number;
  description: string;
  status: 'Submitted' | 'Resolved';
  submittedDate: string;
}