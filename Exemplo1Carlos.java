package com.mycompany.exemplo1carlos;

import javax.swing.JOptionPane;

public class Exemplo1Carlos {

    public static void main(String[] args) 
    {
        int a;
        digite();
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        dobro(a);
    }
     static void digite()
    {
        JOptionPane.showMessageDialog(null, "Iremos descobrir o dobro do número que você quiser: ");
    }
    
    static void dobro (int n)
    {
        int d = n * 2;
        JOptionPane.showMessageDialog(null, " O dobro de "+n+" é "+ d);
    }
}