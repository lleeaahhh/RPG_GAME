public class CardShark extends Enemy {

    public CardShark() {
        super("Card Shark", 70, 12);
    }

    public int risk() {
        return (int)(Math.random() * 6) + 2;
    }
} 

// TESTING BECUASE I DONT KNOW IF ITS GETTING INTO GIT HUB  