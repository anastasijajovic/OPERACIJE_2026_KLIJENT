/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Korisnik
 */
public class Komunikacija {
    private Socket s;
    private ObjectInputStream ois;
    private ObjectOutputStream oos;
    private static Komunikacija instance;

    public Komunikacija() {
        try {
            s = new Socket("localhost", 9000);
            oos = new ObjectOutputStream(s.getOutputStream());
            oos.flush();
            ois = new ObjectInputStream(s.getInputStream());
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public static Komunikacija getInstance() {
        if(instance == null)
            instance = new Komunikacija();
        return instance;
    }

    public void posaljiZahtev(KlijentskiZahtev kz) {
        try {
            oos.writeObject(kz);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public ServerskiOdgovor primiOdgovor() {
        try {
            return (ServerskiOdgovor) ois.readObject();
        } catch (EOFException ex) {
            // Klijent je normalno zatvorio konekciju
            System.out.println("Klijent je normalno zatvorio konekciju.");
            return null; // ili neka druga logika za kraj konekcije
        } catch (IOException | ClassNotFoundException ex) {
            // Ostale greške IO-a
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
   public void odjava() {
       if(s != null && !s.isClosed()){
           try {
               s.close();
           } catch (IOException ex) {
               Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
           }
       }
   }
    
    
}
