package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BasePage;
import pages.SelectablePage;

public class SelectableTest extends BasePage {

    @Test
    public void testSelectableListAndGrid() {
        SelectablePage selectablePage = new SelectablePage(driver);

        // Part 1 – List
        selectablePage.clickListItem();
        Assert.assertTrue(selectablePage.isListItemActive(),
                "List item was not selected!");

        // Part 2 – Grid
        selectablePage.clickGridTab();
        selectablePage.clickGridItem();
        Assert.assertTrue(selectablePage.isGridItemActive(),
                "Grid item was not selected!");
    }
}
