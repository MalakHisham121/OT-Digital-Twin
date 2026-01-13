import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Asset } from '../models/asset.model';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class AssetService {
  private url = 'http://localhost:8080/api/assets';
  constructor( private http: HttpClient) { }
  
  getAssets() : Observable<Asset[]> {
    return this.http.get<Asset[]>(this.url);
  }
  getAssetById(id: number) : Observable<Asset> {
    return this.http.get<Asset>(`${this.url}/${id}`);
  }
  


}
