import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TransferService } from '../../services/transfer.service';
import { BeneficiaryService } from '../../services/beneficiary.service';
import { Transfer, TransferStatus, TransferType } from '../../models/transfer.model';
import { Beneficiary } from '../../models/beneficiary.model';

@Component({
  selector: 'app-transfers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './transfers.component.html'
})
export class TransfersComponent implements OnInit {
  transfers: Transfer[] = [];
  beneficiaries: Beneficiary[] = [];

  beneficiaryId = '';
  sourceRib = '230810123456789012345678';
  amount = 500;
  description = '';
  transferType: TransferType = 'INSTANT';

  message = '';
  error = '';

  constructor(
    private transferService: TransferService,
    private beneficiaryService: BeneficiaryService
  ) {}

  ngOnInit(): void {
    this.loadBeneficiaries();
    this.loadTransfers();
  }

  loadBeneficiaries(): void {
    this.beneficiaryService.getAll().subscribe({
      next: (data) => {
        this.beneficiaries = data;
        if (data.length > 0 && !this.beneficiaryId) {
          this.beneficiaryId = data[0].id;
        }
      }
    });
  }

  loadTransfers(): void {
    this.transferService.getAll().subscribe({
      next: (data) => (this.transfers = data),
      error: (err) => (this.error = err?.error?.error || 'Erreur lors du chargement des virements')
    });
  }

  onCreate(): void {
    this.message = '';
    this.error = '';

    this.transferService.create({
      beneficiaryId: this.beneficiaryId,
      sourceRib: this.sourceRib,
      amount: Number(this.amount),
      description: this.description,
      transferType: this.transferType
    }).subscribe({
      next: () => {
        this.message = 'Virement initié (statut PENDING).';
        this.description = '';
        setTimeout(() => this.loadTransfers(), 400);
      },
      error: (err) => {
        this.error = err?.error?.error || 'Erreur lors de la création du virement';
      }
    });
  }

  onChangeStatus(id: string, status: TransferStatus): void {
    this.message = '';
    this.error = '';

    this.transferService.updateStatus(id, status).subscribe({
      next: () => {
        this.message = `Statut mis à jour vers ${status}.`;
        setTimeout(() => this.loadTransfers(), 400);
      },
      error: (err) => {
        this.error = err?.error?.error || 'Transition d’état refusée';
      }
    });
  }
}
