export type PersonType = 'PHYSICAL' | 'MORAL';

export interface Beneficiary {
  id: string;
  firstName: string;
  lastName: string;
  rib: string;
  personType: PersonType;
}

export interface CreateBeneficiaryRequest {
  firstName: string;
  lastName: string;
  rib: string;
  personType: PersonType;
}
