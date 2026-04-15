export type TransactionType = 'DEPOSIT' | 'WITHDRAWAL';

export interface Transaction {
  id: number;
  type: TransactionType;
  amount: number;
  balanceAfter: number;
  createdAt: string;
}

export interface TransactionPayload {
  type: TransactionType;
  amount: number;
}
