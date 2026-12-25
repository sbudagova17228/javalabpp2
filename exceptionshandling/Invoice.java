package exceptionshandling;
//from hw2
public class Invoice {
        private String partNumber;
        private String partDescription;
        private int quantity;
        private double pricePerItem;

        //constructor
        public Invoice(String number, String description, int quantity, double price){
            this.partNumber = number;
            this.partDescription = description;
            this.quantity = quantity;
            this.pricePerItem = price;
        }

        //setters
        public void set_partNumber(String number){
            this.partNumber = number;
        }

        public void set_partDescription(String description){
            this.partDescription = description;

        }

        public void set_quantity(int quantity){
            if(quantity<0){
                throw new IllegalArgumentException("Quantity should be positive");
            }
                this.quantity = quantity;
            
        }
        
        public void set_pricePerItem(double price){
            if(price<0){
                throw new IllegalArgumentException("Price should be positive");
            }
            this.pricePerItem = price;

        }
        //getters

        public String get_partNumber(){
            return partNumber;
        }
        public String get_partDescription(){
            return partDescription;
        }
        public int get_quantity(){
            if(this.quantity<0){
                return 0;
            } else{
               return quantity;
            }
        }
        public double get_pricePerItem(){
            if(pricePerItem<0){
               return 0.0;
            } else{
                return pricePerItem;

            }
        }


        //getinvoiceamount
        public double getInvoiceAmount(){
            return get_quantity() * get_pricePerItem();
        }
        @Override 
        public String toString(){
            return "Description = "+ get_partDescription() + ". Number = "+ get_partNumber()  +". Invoice= " + getInvoiceAmount();
        }
    
}
