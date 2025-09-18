package blackjack;
import java.util.*;

public class Blackjack implements BlackjackEngine {
	
	/**
	 * Constructor you must provide.  Initializes the player's account 
	 * to 200 and the initial bet to 5.  Feel free to initialize any other
	 * fields. Keep in mind that the constructor does not define the 
	 * deck(s) of cards.
	 * @param randomGenerator
	 * @param numberOfDecks
	 */
	private Random shuffleTimes;
	private int playerAccount;
	private int initialBet;
	private int numOfDecks;
	private ArrayList<Card> gameDeck = new ArrayList<Card>();
	private ArrayList<Card> playerList = new ArrayList<Card>();
	private ArrayList<Card> dealerList = new ArrayList<Card>();
	private int gameStatus;
	
	public Blackjack(Random randomGenerator, int numberOfDecks) {
		shuffleTimes = randomGenerator;
	    playerAccount = 200;
	    initialBet = 5;
	    numOfDecks = numberOfDecks;	
	    gameStatus = DRAW;
	}
	
	public int getNumberOfDecks() {
		return numOfDecks;
	}
	
	public void createAndShuffleGameDeck() {
		gameDeck = new ArrayList<Card>();
		for(int i = 0 ; i < numOfDecks ; i++)
			for(CardSuit CS : CardSuit.values())
				for(CardValue CV : CardValue.values())
				{
					gameDeck.add(new Card(CV,CS));
				}
		Collections.shuffle(gameDeck, shuffleTimes);
	}
	
	public Card[] getGameDeck() {
		Card[] gameCards = new Card[gameDeck.size()];
		for(int i = 0 ; i < gameCards.length ; i++)
			gameCards[i] = gameDeck.get(i);
		return gameCards;
	}
	
	public void deal() {
		createAndShuffleGameDeck();
		playerAccount -= initialBet;
		playerList = new ArrayList<Card>();
		dealerList = new ArrayList<Card>();
		playerList.add(gameDeck.remove(0));
		dealerList.add(gameDeck.remove(0));
		dealerList.get(0).setFaceDown();
		playerList.add(gameDeck.remove(0));
		dealerList.add(gameDeck.remove(0));
		gameStatus = GAME_IN_PROGRESS;
	}
		
	public Card[] getDealerCards() {
		Card[] dealerCards = new Card[dealerList.size()];
		for(int i = 0 ; i < dealerCards.length ; i++)
			dealerCards[i] = dealerList.get(i);
		return dealerCards;
	}

	public int[] getDealerCardsTotal() {
		boolean flag = true;
		int[] dealerCardsTotal = new int[1];
		for(Card c : dealerList)
			if(c.getValue().equals(CardValue.Ace))
				dealerCardsTotal = new int[2];
		
		for(int i = 0 ; i < dealerCardsTotal.length ; i++)
			dealerCardsTotal[i] = 0;
		
		if(dealerCardsTotal.length == 1)
			for(Card c : dealerList)
				dealerCardsTotal[0]+=c.getValue().getIntValue();
		else
		{
			for(Card c : dealerList)
				dealerCardsTotal[0]+=c.getValue().getIntValue();
			for(Card c : dealerList)
				if(c.getValue().equals(CardValue.Ace)&&flag)
				{
					dealerCardsTotal[1]+=11;
					flag = false;
				}
				else
					dealerCardsTotal[1]+=c.getValue().getIntValue();
		}
		
		if(dealerCardsTotal[0]>21)
			return null;
		if(dealerCardsTotal.length==2)
			if(dealerCardsTotal[1]>21)
			{
				int num = dealerCardsTotal[0];
				dealerCardsTotal = new int[1];
				dealerCardsTotal[0] = num;
			}
		
		return dealerCardsTotal;
	}

	public int getDealerCardsEvaluation() {
		int[] dealerCards = getDealerCardsTotal();
		if(dealerCards == null)
			return BUST;
		else if(dealerCards.length == 1)
			if(dealerCards[0] < 21)
				return LESS_THAN_21;
			else
				return HAS_21;
		else
			if(dealerCards[1] < 21)
				return LESS_THAN_21;
			else if(dealerCards[1] == 21 && dealerCards[0] == 11 && dealerList.size() == 2)
				return BLACKJACK;
			else
				return HAS_21;
	}
	
	public Card[] getPlayerCards() {
		Card[] playerCards = new Card[playerList.size()];
		for(int i = 0 ; i < playerCards.length ; i++)
			playerCards[i] = playerList.get(i);
		return playerCards;
	}
	
	public int[] getPlayerCardsTotal() {
		boolean flag = true;
		int[] playerCardsTotal = new int[1];
		for(Card c : playerList)
			if(c.getValue().equals(CardValue.Ace))
				playerCardsTotal = new int[2];
		
		for(int i = 0 ; i < playerCardsTotal.length ; i++)
			playerCardsTotal[i] = 0;
		
		if(playerCardsTotal.length == 1)
			for(Card c : playerList)
				playerCardsTotal[0]+=c.getValue().getIntValue();
		else
		{
			for(Card c : playerList)
				playerCardsTotal[0]+=c.getValue().getIntValue();
			for(Card c : playerList)
				if(c.getValue().equals(CardValue.Ace) && flag)
				{
					playerCardsTotal[1]+=11;
					flag = false;
				}
				else
					playerCardsTotal[1]+=c.getValue().getIntValue();
		}
		
		if(playerCardsTotal[0]>21)
			return null;
		if(playerCardsTotal.length==2)
			if(playerCardsTotal[1]>21)
			{
				int num = playerCardsTotal[0];
				playerCardsTotal = new int[1];
				playerCardsTotal[0] = num;
			}
		
		return playerCardsTotal;
	}
		
	public int getPlayerCardsEvaluation() {
		int[] playerCards = getPlayerCardsTotal();
		if(playerCards == null)
			return BUST;
		else if(playerCards.length == 1)
			if(playerCards[0] < 21)
				return LESS_THAN_21;
			else
				return HAS_21;
		else
			if(playerCards[1] < 21)
				return LESS_THAN_21;
			else if(playerCards[1] == 21 && playerCards[0] == 11 && playerList.size() == 2)
				return BLACKJACK;
			else
				return HAS_21;
	}
	
	public void playerHit() {
		playerList.add(gameDeck.remove(0));
		if(getPlayerCardsEvaluation() == BUST)
		{
			gameStatus = DEALER_WON;
		}
	}
	
	public void playerStand() {
		dealerList.get(0).setFaceUp();
		int[] dealerTotal = getDealerCardsTotal();
		int DP = 0;
		if(dealerTotal == null)
		{
			gameStatus = PLAYER_WON;
			return;
		}
		if(dealerTotal.length == 1)
			DP = dealerTotal[0];
		else
			DP = dealerTotal[1];
		while(DP < 16)
		{
			dealerList.add(gameDeck.remove(0));
			dealerTotal = getDealerCardsTotal();
			if(dealerTotal == null)
			{
				gameStatus = PLAYER_WON;
				return;
			}
			if(dealerTotal.length == 1)
				DP = dealerTotal[0];
			else
				DP = dealerTotal[1];
		}
		
		int playerStatus = getPlayerCardsEvaluation();
		int dealerStatus = getDealerCardsEvaluation();
		if(playerStatus == BUST)
		{
			gameStatus = DEALER_WON;
			return;
		}
		else if(dealerStatus == BUST)
		{
			gameStatus = PLAYER_WON;
			playerAccount+=2*initialBet;
			return;
		}
		int[] playerTotal = getPlayerCardsTotal();
		int PP = 0;
		if(playerTotal.length == 1)
			PP = playerTotal[0];
		else
			PP = playerTotal[1];
		if(dealerTotal.length == 1)
			DP = dealerTotal[0];
		else
			DP = dealerTotal[1];
		
		if((dealerStatus == BLACKJACK || dealerStatus == HAS_21)&&(playerStatus == BLACKJACK || playerStatus == HAS_21))
		{
			gameStatus = DRAW;
			playerAccount+=initialBet;
		}
		else if((dealerStatus == BLACKJACK || dealerStatus == HAS_21) && playerStatus == LESS_THAN_21)
		{
			gameStatus = DEALER_WON;
		}
		else if((playerStatus == BLACKJACK || playerStatus == HAS_21) && dealerStatus == LESS_THAN_21)
		{
			gameStatus = PLAYER_WON;
			playerAccount+=2*initialBet;
		}
		else if(dealerStatus == playerStatus && dealerStatus == LESS_THAN_21)
			if(PP>DP)
			{
				gameStatus = PLAYER_WON;
				playerAccount+=2*initialBet;
			}
			else if(DP>PP)
			{
				gameStatus = DEALER_WON;
			}
			else
			{
				gameStatus = DRAW;
				playerAccount+=initialBet;
			}
	}
	
	public int getGameStatus() {
		return gameStatus;
	}
		
	public void setBetAmount(int amount) {
		initialBet = amount;
	}
	
	public int getBetAmount() {
		return initialBet;
	}
	
	public void setAccountAmount(int amount) {	
		playerAccount = amount;
	}
	
	public int getAccountAmount() {
		return playerAccount;
	}
	
	/* Feel Free to add any private methods you might need */
}