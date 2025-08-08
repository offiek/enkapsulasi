/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testabungan;

/**
 *
 * @author asus_
 */
public class Tabungan {
    public int saldo;
    
    public Tabungan(int initsaldo){
        this.saldo = initsaldo;
    }
    public int getSaldo(){
        return saldo;
    }
    public void simpanUang(int jumlah){
        saldo = saldo +jumlah;
    }
    
    public boolean ambilUang(int jumlah){
        if (saldo > jumlah ){
            saldo = saldo - jumlah;
           return true; 
        }
        else{
            return false;
        }
    }
    
    
}
