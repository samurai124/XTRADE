package services;

import model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class TradingPlatform {
    private ArrayList<Trader> traders = new ArrayList<>();
    private ArrayList<Asset> assets = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();


    private Scanner input = new Scanner(System.in);


    // the user portofolio session

    Portfolio UserportfolioInsession;

    // function to create a trader obj and its portfolio
    public void traderPortfolio(String name, int age, float balance) {
        Trader trader = new Trader(name, age, balance);
        Portfolio<Asset> portfolio = new Portfolio<Asset>(balance, trader);
        trader.setPortfolio(portfolio);
        traders.add(trader);
        System.out.println("You're portfolio has been created successfully ✅");
        System.out.println("📈 You're portfolio id is : " + portfolio.getId());
    }

    //function to log In
    public void logIn() {
        System.out.println("📥 log In to your account : ");
        // user portfolio id :
        int userPortfolioId = 0;
        do {
            System.out.print("Enter your portfolio id : ");
            try {
                userPortfolioId = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ pleas enter a valid portfolio id");
                userPortfolioId = 0;
            }
        } while (userPortfolioId == 0);
        Portfolio<Asset> portfolio = null;
        for (Trader t : traders) {
            if (t.getPortfolio().getId() == userPortfolioId) {
                portfolio = t.getPortfolio();
            }
        }
        if (portfolio == null) {
            System.out.println("❌ this portfolio doesn't exist");
            return;
        }
        UserportfolioInsession = portfolio;
        // call a function to start the session
        startSession();
    }

    // function to register a Trader :
    public void registerTrader() {
        // getting the trader's name
        String name = "invalid";
        do {
            System.out.print("Enter your name : ");
            name = input.nextLine();
            if (name.isEmpty()) {
                System.out.println("Pleas enter your name !!!");
                name = "invalid";
            }
        } while (name.equals("invalid"));
        // getting the trader's age
        int age = 0;
        do {
            System.out.print("Enter your age : ");
            try {
                age = input.nextInt();
            } catch (NumberFormatException e) {
                System.out.println("Pleas enter a valid age !!!");
                age = 0;
            }
            if (age < 18) {
                System.out.println("you are not old enough !!!");
                age = 0;
            }
        } while (age == 0);
        // getting the balance
        float balance = -1;
        do {
            System.out.print("Enter your balance : ");
            try {
                balance = input.nextFloat();
            } catch (NumberFormatException e) {
                System.out.println("Pleas enter a valid balance !!!");
                balance = -1;
            }
            if (balance < -1) {
                System.out.println("you can't start with a negative balance !!! ");
                balance = -1;
            }
        } while (balance == -1);
        traderPortfolio(name, age, balance);
    }

    // function of start a session
    public void startSession() {
        System.out.println("_______________________________________________________________________\n____________________________ session started ____________________________\n_______________________________________________________________________");
        System.out.println("Welcome to your account : "+UserportfolioInsession.getTrader().getName());
        int choice = 0;
        do {
            System.out.println("1 ==> By an Asset\n2 ==> Display the portfolio \n3 ==> deposit \n4 ==> withdraw" +
                    "\n5 ==> log out");
            try{
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }
            switch (choice){
                case 1 -> holdAnAsset();
                default -> System.out.println("Invalid choice !!!");
            }

        }while(choice != 5);
    }

    // create a stock
    public Stock creatStock() {
        // getting the name of the stock
        String name = "";
        do {
            System.out.print("Enter the stock name : ");
            name = input.nextLine();
            if (name.isEmpty()) {
                System.out.println("Pleas enter a name !!!");
                name = "";
            }
        } while (name.isEmpty());
        // getting the price ;
        float price = 0;
        do {
            System.out.print("Enter the stock price : ");
            try {
                price = Float.parseFloat(input.nextLine());
                if (price < 0) {
                    System.out.println("Pleas enter a positive price !!!");
                    price = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Pleas enter a valid price");
                price = 0;
            }
        } while (price == 0);
        // getting the price interval
        int a = 0101;

        System.out.println("Enter the price interval :");
        do {
            System.out.print("Enter the first Endpoint of the interval : ");
            try {
                a = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Pleas Enter a valid number !!!");
                a = 0101;
            }
        } while (a == 0101);


        int b = 0101;
        do {
            System.out.print("Enter the first Endpoint of the interval : ");
            try {
                b = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Pleas Enter a valid number !!!");
                b = 0101;
            }
        } while (b == 0101);

        // getting the stock quantity
        int quantity = 0;
        do {
            System.out.print("Enter the stock's quantity : ");
            try {
                quantity = Integer.parseInt(input.nextLine());
                if (quantity < 0) {
                    System.out.println("the quantity cant be negative !!!");
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid quantity pleas !!!");
                quantity = 0;
            }
        } while (quantity == 0);
        // company name
        String companyName = "";
        do {
            System.out.print("Enter the company name : ");
            companyName = input.nextLine();
            if (companyName.isEmpty()) {
                System.out.println("Pleas enter a company name !!!");
                companyName = "";
            }
        } while (companyName.isEmpty());
        String type = "Stock";
        ArrayList<Integer> intervale = new ArrayList<>(Arrays.asList(a, b));
        Stock s = new Stock(name, price, intervale, quantity, companyName,type);
        return s;
    }





    // function to create a cryptoCurrency
    public CryptoCurrency creatCryptoCUrrency(){
        // getting the name of the Crypto Currency
        String name = "";
        do {
            System.out.print("Enter the Crypto Currency name : ");
            name = input.nextLine();
            if (name.isEmpty()) {
                System.out.println("Pleas enter a name !!!");
                name = "";
            }
        } while (name.isEmpty());
        // getting the price ;
        float price = 0;
        do {
            System.out.print("Enter the Crypto Currency price : ");
            try {
                price = Float.parseFloat(input.nextLine());
                if (price < 0) {
                    System.out.println("Pleas enter a positive price !!!");
                    price = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Pleas enter a valid price");
                price = 0;
            }
        } while (price == 0);
        // getting the price interval
        int a = 0101;

        System.out.println("Enter the price interval :");
        do {
            System.out.print("Enter the first Endpoint of the interval : ");
            try {
                a = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Pleas Enter a valid number !!!");
                a = 0101;
            }
        } while (a == 0101);


        int b = 0101;
        do {
            System.out.print("Enter the first Endpoint of the interval : ");
            try {
                b = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Pleas Enter a valid number !!!");
                b = 0101;
            }
        } while (b == 0101);

        // getting the stock quantity
        int quantity = 0;
        do {
            System.out.print("Enter the Crypto Currency's quantity : ");
            try {
                quantity = Integer.parseInt(input.nextLine());
                if (quantity < 0) {
                    System.out.println("the quantity cant be negative !!!");
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid quantity pleas !!!");
                quantity = 0;
            }
        } while (quantity == 0);
        String type = "Crypto currency";
        ArrayList<Integer> intervale = new ArrayList<>(Arrays.asList(a, b));
        CryptoCurrency c = new CryptoCurrency(name,price,intervale,quantity,type);
        return c;
    }



    // function to add Assets
    public void addAsset() {
        System.out.println("_______________________________________________________________________\n____________________________ Add Asset ____________________________\n_______________________________________________________________________");
        // clarify if the asset a stock or a crypto :
        String assetType = "";
        do {
            System.out.print("you want to add a stock or a crypto currency : (s ==> stock / c ==> crypto) : ");
            assetType = input.nextLine();
            if (assetType.isEmpty()) {
                System.out.println("Pleas enter a choice !!!");
                assetType = "";
            }
            if (!assetType.equals("s") || !assetType.equals("c")) {
                System.out.println("Pleas enter a choice from the available choices !!!!");
                assetType = "";
            }
        } while (assetType.isEmpty());
        if (assetType.equals("s")){
            Stock s = creatStock();
            assets.add(s);
            System.out.println("Stock has been created successfully ✅");

        }
        if (assetType.equals("c")){
            CryptoCurrency c = creatCryptoCUrrency();
            assets.add(c);
            System.out.println("Crypto Currency has been created successfully ✅");
        }

    }
    // function to register a transaction
    public void registerTansaction(Asset asset,Trader trader,float priceAtExecution,String typeOperation , int quantite){
        Transaction t = new Transaction(asset,trader,priceAtExecution,typeOperation,quantite);
        transactions.add(t);
        System.out.println("Transaction has been registered successfully ✅");
    }

    // function to display the asset available
    public void displayAssets(){
        System.out.println("_______________________________________________________________________\n____________________________ Assets available  ____________________________\n_______________________________________________________________________");
        for (Asset a : assets){
            System.out.printf("|| Asset id : %d || type : %s || price : %.2f || quantity : %d ||",a.getId(),a.getType(),a.getPrice(),a.getQuantity());
        }
    }

    // function to update the portfolio
    public void updatePortfolio(Asset asset){
        UserportfolioInsession.addAsset(asset);




    }

    // function to hold an asset or a crypto
    public void holdAnAsset(){
        displayAssets();
        // assets id
        int assetId = 0;
        do {
            System.out.print("Enter the id of the asset you want to purchase : ");
            try{
                assetId = Integer.parseInt(input.nextLine());
                if (assetId < 0){
                    System.out.println("❌ pleas enter a valid id");
                    assetId = 0;
                }
            }catch (NumberFormatException e){
                System.out.println("❌ pleas enter a valid id");
                assetId = 0;
            }
        }while (assetId == 0);

        // getting the asset by its id
        final int finalassetid = assetId;
        Asset asset = assets.stream().filter(item -> item.getId() == finalassetid).findFirst().orElse(null);
        if (asset == null){
            System.out.println("❌ the assets you are trying to purchase don't exist");
            return;
        }



    }






    // app interface
    public void appInterface(){
        System.out.println("_______________________________________________________________________\n____________________________ Welcome to XTRADE ____________________________\n_______________________________________________________________________");
        // get the user choice
        int choice = 5;
        do {
            System.out.println("1 ==> Create An Account \n2 ==> log to your account\n3 ==> log in as an admin\n5 ==> to quite the app");
            System.out.print("Pleas enter your choice : ");
            try {
                choice = Integer.parseInt(input.nextLine());
            }catch (NumberFormatException e){
                choice = 4;
            }
            switch (choice){
                case 1 -> registerTrader();
                case 2 -> logIn();
                default -> System.out.println("invalid choice !!!");
            }

        }while (choice != 5);
    }

}

