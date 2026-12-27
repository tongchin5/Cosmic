package constants.inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemConstantsExpiringCashTest {
    @Test
    void mapleRoyalsExpiringExceptions() {
        assertTrue(ItemConstants.isExpiringCashItem(5140000)); // Regular Store Permit
        assertTrue(ItemConstants.isExpiringCashItem(5030000)); // Hired Merchant / cash store
        assertTrue(ItemConstants.isExpiringCashItem(5370000)); // Chalkboard
        assertTrue(ItemConstants.isExpiringCashItem(5370001)); // Chalkboard
        assertTrue(ItemConstants.isExpiringCashItem(5211045)); // rate coupon / Everstone id
        assertTrue(ItemConstants.isExpiringCashItem(5360000)); // drop coupon
    }

    @Test
    void otherCashItemsArePermanent() {
        assertFalse(ItemConstants.isExpiringCashItem(5000000)); // pet
        assertFalse(ItemConstants.isExpiringCashItem(5010000));
        assertFalse(ItemConstants.isExpiringCashItem(1040000));
        assertFalse(ItemConstants.isExpiringCashItem(3010000)); // chair
    }
}
