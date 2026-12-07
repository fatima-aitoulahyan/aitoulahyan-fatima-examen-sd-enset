export type TransferType = 'NORMAL' | 'INSTANT';
export type TransferStatus = 'PENDING' | 'EXECUTED' | 'REJECTED' | 'CANCELED';

export interface Transfer {
  id: string;
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  createdAt: string;
  transferType: TransferType;
  status: TransferStatus;
}

export interface CreateTransferRequest {
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  transferType: TransferType;
}
