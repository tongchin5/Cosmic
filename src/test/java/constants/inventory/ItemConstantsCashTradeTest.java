package constants.inventory;

import constants.id.ItemId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemConstantsCashTradeTest {
    @Test
    void restrictedCashItemsMatchMapleRoyals() {
        assertTrue(ItemConstants.isCashTradeRestricted(5000000)); // pet
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.CARAT_RING_BASE));
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.CARAT_RING_BASE + 11));
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.WEDDING_RING_STAR));
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.WEDDING_RING_SILVER));
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.GACHAPON_TICKET));
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.REMOTE_GACHAPON_TICKET));
        assertTrue(ItemConstants.isCashTradeRestricted(5140000)); // Regular Store Permit
        assertTrue(ItemConstants.isCashTradeRestricted(5030000)); // Hired Merchant
        assertTrue(ItemConstants.isCashTradeRestricted(ItemId.EVERSTONE));
    }

    @Test
    void mostCashItemsAreTradeable() {
        assertFalse(ItemConstants.isCashTradeRestricted(ItemId.CHALKBOARD_1));
        assertFalse(ItemConstants.isCashTradeRestricted(ItemId.CHALKBOARD_2));
        assertFalse(ItemConstants.isCashTradeRestricted(5010000));
        assertFalse(ItemConstants.isCashTradeRestricted(1112800)); // friendship ring, not wedding ring
        assertFalse(ItemConstants.isCashTradeRestricted(1112312)); // outside carat ring range
        assertFalse(ItemConstants.isCashTradeRestricted(2000000));
    }
}
