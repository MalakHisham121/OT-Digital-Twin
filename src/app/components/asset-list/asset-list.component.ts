import { Component, OnInit } from '@angular/core';
import { Asset } from '../../models/asset.model';
import { AssetService } from '../../services/asset.service';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-asset-list',
  imports: [CommonModule,MatTableModule, MatButtonModule],
  templateUrl: './asset-list.component.html',
  styleUrl: './asset-list.component.css'
})
export class AssetListComponent implements OnInit {
  assets: Asset[] = []
  displayedColumns: string[] = ['name', 'type', 'status', 'actions'];
  dataSource = this.assets;
  constructor(private assetService: AssetService) { }
  ngOnInit(): void {
    this.assetService.getAssets().subscribe({
      next: (data) => {
        this.assets = data;
        this.dataSource = this.assets;
      },
      error: (err) => {
        console.error('Error fetching assets:', err);
      }
    }
    );
  }

  viewDetails(asset: Asset): void {
    // Logic to view asset details
    console.log('Viewing details for asset:', asset);
  }
  deleteAsset(asset: Asset): void {
    // Logic to delete asset
    console.log('Deleting asset:', asset);
  }
}