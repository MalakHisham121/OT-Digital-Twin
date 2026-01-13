class Asset {
    Id!: number;
    name!: string;
    type!: 'PUMP' | 'CONVEYOR' | 'MOTOR';
    status!: 'RUNNING' | 'STOPPED' | 'ALARM'; 
}
export { Asset };