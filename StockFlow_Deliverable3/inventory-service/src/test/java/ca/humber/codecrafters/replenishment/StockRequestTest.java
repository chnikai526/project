package ca.humber.codecrafters.replenishment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class StockRequestTest {
 @Test void calculatesShortageAndRestock(){var r=new StockRequest(new RequestInput("SKU","Warehouse",8,12),false);assertEquals(4,r.getShortage());assertEquals(16,r.getRecommendedUnits());}
 @Test void adequateStockNeedsNoRestock(){var r=new StockRequest(new RequestInput("SKU","Warehouse",20,12),false);assertEquals(0,r.getShortage());assertEquals(0,r.getRecommendedUnits());}
}
