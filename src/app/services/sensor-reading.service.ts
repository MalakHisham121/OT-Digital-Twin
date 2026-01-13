import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { sensorReading } from '../models/sensorReading.model';
import { Observable } from 'rxjs/internal/Observable';

@Injectable({
  providedIn: 'root'
})
export class SensorReadingService {
  private url = 'http://localhost:8080/api/sensor-readings';

  constructor(private http: HttpClient) { }
  
  getLatestSensorReadingByAssetId(assetId: number) : Observable<sensorReading> {
    return this.http.get<sensorReading>(`${this.url}/latest/${assetId}`);
  }
}
