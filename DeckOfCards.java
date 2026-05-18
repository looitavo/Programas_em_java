package projetosEmJava;

import java.util.Random;

public class DeckOfCards
{
    private static final int NUMBER_OF_CARDS = 52;

    private Card[] deck = new Card[NUMBER_OF_CARDS];

    private int currentCard = 0;

    private static final Random randomNumbers = new Random();

    // construtor
    public DeckOfCards()
    {
        String[] faces = {
            "Ace", "Dois", "Três", "Quatro", "Cinco", "Seis",
            "Sete", "Oito", "Nove", "Dez", "Valete", "Rainha", "Rei"
        };

        String[] suits = {
            "Copas", "Ouros", "Paus", "Espadas"
        };

        for (int count = 0; count < deck.length; count++)
        {
            deck[count] =
                new Card(faces[count % 13], suits[count / 13]);
        }
    }

    public void shuffle()
    {
        currentCard = 0;

        for (int first = 0; first < deck.length; first++)
        {
            int second = randomNumbers.nextInt(NUMBER_OF_CARDS);

            Card temp = deck[first];
            deck[first] = deck[second];
            deck[second] = temp;
        }
    }

    public Card dealCard()
    {
        if (currentCard < deck.length)
        {
            return deck[currentCard++];
        }
        else
        {
            return null;
        }
    }
}