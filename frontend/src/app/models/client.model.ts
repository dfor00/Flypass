export type IdentificationType = 'CC' | 'CE' | 'PASSPORT';

export interface Client {
  id: number;
  firstName: string;
  lastName: string;
  identificationType: IdentificationType;
  identificationNumber: string;
  email: string;
  birthDate: string;
  createdAt: string;
  updatedAt: string;
}

export type ClientPayload = Omit<Client, 'id' | 'createdAt' | 'updatedAt'>;
