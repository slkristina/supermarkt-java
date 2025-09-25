public class Customer {
    public String name;
    public SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem(String productName, int amount) {
        switch (productName) {
            case "bread": superMarket.buyBread(amount);break;
            case "fruit": superMarket.buyFruit(amount);break;
            case "toiletPaper": superMarket.buyToiletPaper(amount);break;
            case "cheese": superMarket.buyCheese(amount);break;
            default: System.out.println(productName + " hebben we niet");
        }
    }
}
