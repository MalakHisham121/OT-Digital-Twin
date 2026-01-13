import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { AssetService } from '../../services/asset.service';
import { SensorReadingService } from '../../services/sensor-reading.service';
import { MatCardModule } from '@angular/material/card'; 

import{ Asset } from '../../models/asset.model';
import{ sensorReading } from '../../models/sensorReading.model';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
@Component({
  selector: 'app-asset-details',
  standalone: true,
  imports: [CommonModule, MatCardModule,MatButtonModule,RouterLink],
  templateUrl: './asset-details.component.html',
  styleUrl: './asset-details.component.css'
})
export class AssetDetailsComponent implements OnInit {
  asset?: Asset;
  latest?: sensorReading;

  constructor(private route: ActivatedRoute,private assetService: AssetService,private sensorReadingService: SensorReadingService)
  {}

  ngOnInit(): void {
    const assetId = Number(this.route.snapshot.paramMap.get('id'));
    this.assetService.getAssetById(assetId).subscribe(asset => {
      this.asset = asset;
    });

    this.sensorReadingService.getLatestSensorReadingByAssetId(assetId).subscribe(reading => {
      this.latest = reading;
    });
  }

}
