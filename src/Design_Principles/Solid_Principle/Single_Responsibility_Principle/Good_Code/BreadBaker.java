package Design_Principles.Solid_Principle.Single_Responsibility_Principle.Good_Code;

public class BreadBaker {

        public static void main(String[] args) {
            BreadBaker baker = new BreadBaker();
            InventoryManager inventoryManager = new InventoryManager();
            SupplyOrder supplyOrder = new SupplyOrder();
            CustomerService customerService = new CustomerService();

            // Each class focuses on its specific responsibility
            // and wwe hve use the rule perfetorly here
            inventoryManager.manageInventory();
            supplyOrder.orderSupplies();
            customerService.serveCustomer();
        }

}
