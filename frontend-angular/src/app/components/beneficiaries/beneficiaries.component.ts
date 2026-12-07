import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BeneficiaryService } from '../../services/beneficiary.service';
import { Beneficiary, PersonType } from '../../models/beneficiary.model';

@Component({
  selector: 'app-beneficiaries',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './beneficiaries.component.html'
})
export class BeneficiariesComponent implements OnInit {
  beneficiaries: Beneficiary[] = [];
  firstName = '';
  lastName = '';
  rib = '';
  personType: PersonType = 'PHYSICAL';
  message = '';
  error = '';

  constructor(private beneficiaryService: BeneficiaryService) {}

  ngOnInit(): void {
    this.loadBeneficiaries();
  }

  loadBeneficiaries(): void {
    this.beneficiaryService.getAll().subscribe({
      next: (data) => (this.beneficiaries = data),
      error: (err) => (this.error = err?.error?.error || 'Erreur lors du chargement des bénéficiaires')
    });
  }

  onCreate(): void {
    this.message = '';
    this.error = '';

    this.beneficiaryService.create({
      firstName: this.firstName,
      lastName: this.lastName,
      rib: this.rib,
      personType: this.personType
    }).subscribe({
      next: () => {
        this.message = 'Bénéficiaire créé avec succès.';
        this.firstName = '';
        this.lastName = '';
        this.rib = '';
        setTimeout(() => this.loadBeneficiaries(), 400);
      },
      error: (err) => {
        this.error = err?.error?.error || 'Erreur lors de la création du bénéficiaire';
      }
    });
  }
}
