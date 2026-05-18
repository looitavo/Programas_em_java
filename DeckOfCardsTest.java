package projetosEmJava;

import javax.swing.JOptionPane;

public class DeckOfCardsTest
{
    public static void main(String[] args)
    {
        DeckOfCards myDeckOfCards = new DeckOfCards();

        myDeckOfCards.shuffle();

        String output = "";

       
        for (int i = 1; i <= 52; i++)
        {
            output += String.format("%-19s",
                myDeckOfCards.dealCard());

            if (i % 4 == 0)
            {
                output += "\n";
            }
        }

        JOptionPane.showMessageDialog(null, output);
    }
}