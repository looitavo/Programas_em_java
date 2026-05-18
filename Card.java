package projetosEmJava;

public class Card
{
    private String face;
    private String suit;

    // construtor
    public Card(String cardFace, String cardSuit)
    {
        face = cardFace;
        suit = cardSuit;
    }

    // retorna carta como String
    public String toString()
    {
        return face + " de " + suit;
    }
}