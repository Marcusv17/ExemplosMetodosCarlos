package com.mycompany.exemplo2carlos;

import javax.swing.JOptionPane;

public class Exemplo2Carlos {

    public static void main(String[] args)
    {
        int t;
        String p;
        digite();
        p = JOptionPane.showInputDialog("Digite uma palavra qualquer: ");
        t=tamanho(p);
        JOptionPane.showMessageDialog(null,p+ " possui "+t+" caracteres.");         
    }
    
static void digite()
{
    JOptionPane.showMessageDialog(null, "Vamos descobrir a quantidade de caracteres da palavra que quiser:");
}

static int tamanho(String x)
{
    return x.length();
}
}
