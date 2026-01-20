import java.util.ArrayList;
import java.util.List;

class Stock{
    String item_name;
    int stock_level;

    public Stock(String item_name,int stock_level){
        this.item_name=item_name;
        this.stock_level=stock_level;
    }


 }

public class Inventory_Stockout_Alert {

    public static  void main(String[] args){
        List<Stock> arrayList=new ArrayList<>();
        arrayList.add(new Stock("rice",10));
        arrayList.add(new Stock("oil",5));
        arrayList.add(new Stock("wheat",15));
        arrayList.add(new Stock("rice",10));
        arrayList.add(new Stock("salt",0));
        arrayList.add(new Stock("sugar",20));



        for(Stock s:arrayList){
            if(s.stock_level==0){
                System.out.print(s.item_name+" "+"out of stock"+" "+ s.stock_level);
                
            } else if (s.stock_level<=5) {
                System.out.println(s.item_name+" "+"Restock Immediately"+" "+s.stock_level);
            }

        }
    }

    





}
