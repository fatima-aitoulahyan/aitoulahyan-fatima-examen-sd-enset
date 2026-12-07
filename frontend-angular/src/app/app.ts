import { Component } from '@angular/core';
import { BeneficiariesComponent } from './components/beneficiaries/beneficiaries.component';
import { TransfersComponent } from './components/transfers/transfers.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [BeneficiariesComponent, TransfersComponent],
  template: `
    <div class="app-container">
      <header class="app-header">
        <h1>Gestion des Bénéficiaires et Virements</h1>
        <p>Spring Boot · Axon Framework (CQRS / Event Sourcing) · Spring Cloud Gateway · Angular</p>
      </header>
      <section class="card">
        <app-beneficiaries></app-beneficiaries>
      </section>
      <section class="card">
        <app-transfers></app-transfers>
      </section>
    </div>
  `
})
export class App {}
