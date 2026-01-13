import { Component, OnInit } from '@angular/core';
import { Asset } from '../../models/asset.model';
import { AssetService } from '../../services/asset.service';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
@Component({
  selector: 'app-asset-list',
  imports: [CommonModule,MatTableModule, MatButtonModule,MatIconModule],
  templateUrl: './asset-list.component.html',
  styleUrl: './asset-list.component.css'
})
export class AssetListComponent implements OnInit {
  assets: Asset[] = []
  displayedColumns: string[] = ['name', 'type', 'status', 'actions'];
  dataSource = this.assets;
  constructor(private assetService: AssetService,private route: Router) { }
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
  
    if (asset && asset.Id !== undefined)
      this.route.navigate(['/assets', asset.Id]);
    else
      console.error('Asset ID is undefined or asset is null');
   
   
  }
  
}