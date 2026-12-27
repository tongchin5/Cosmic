package client.creator;

import client.Job;
import config.YamlConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CharacterFactoryRecipeTest {
    @Test
    void starterRecipeUsesManualAp() {
        assertFalse(YamlConfig.config.server.USE_AUTOASSIGN_STARTERS_AP);
        CharacterFactoryRecipe recipe = new CharacterFactoryRecipe(Job.BEGINNER, 1, 0, 0, 0, 0, 0);
        assertEquals(4, recipe.getStr());
        assertEquals(4, recipe.getDex());
        assertEquals(4, recipe.getInt());
        assertEquals(4, recipe.getLuk());
        assertEquals(9, recipe.getRemainingAp());
    }
}
