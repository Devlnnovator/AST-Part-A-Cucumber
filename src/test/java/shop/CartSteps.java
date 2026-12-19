package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;
import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty shopping cart")
    public void an_empty_shopping_cart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @When("the customer adds {int} {string}")
    public void addItem(int quantity, String item) {
        world.caughtException = null;
        try {
            world.cart.add(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer removes {string}")
    public void removeItem(String item) {
        world.cart.remove(item);
    }

    @Then("the cart should contain {int} {string}")
    public void checkQuantity(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void checkItemAbsent(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the cart total should be {double}")
    public void checkTotal(double total) {
        assertEquals(total, world.cart.getTotal(), 0.001);
    }

    @Then("the cart subtotal should be {money}")
    public void checkSubtotal(double subtotal) {
        assertEquals(subtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping charge should be {money}")
    public void checkShipping(double shipping) {
        assertEquals(shipping, world.cart.getShipping(), 0.001);
    }

    @When("the customer prepares a cart with subtotal {int}")
    public void prepareSubtotal(int subtotal) {
        int notebooks = subtotal % 2 == 0 ? 0 : 1;
        int remaining = subtotal - notebooks * 5;

        int backpacks = remaining / 40;
        remaining %= 40;

        notebooks += (remaining / 10) * 2;
        remaining %= 10;

        int pens = remaining / 2;

        if (backpacks > 0) {
            world.cart.add("Backpack", backpacks);
        }

        if (notebooks > 0) {
            world.cart.add("Notebook", notebooks);
        }

        if (pens > 0) {
            world.cart.add("Pen", pens);
        }

        assertEquals(subtotal, world.cart.getSubtotal(), 0.001);
    }

    @When("the customer applies discount {string}")
    public void applyDiscount(String code) {
        world.caughtException = null;

        try {
            if (!code.isEmpty()) {
                world.cart.applyDiscount(code);
            }
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the discount result should be {string}")
    public void checkDiscountResult(String result) {
        if ("Success".equals(result)) {
            assertNull(world.caughtException);
        } else {
            assertNotNull(world.caughtException);
            assertEquals(result, world.caughtException.getMessage());
        }
    }

    @Then("the discounted subtotal should be {double}")
    public void checkDiscountedSubtotal(double expected) {
        assertEquals(expected,
            world.cart.getDiscountedSubtotal(), 0.001);
    }

    @When("the customer adds these items")
    public void addMultipleItems(DataTable table) {
        for (java.util.Map<String, String> row : table.asMaps()) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.add(item, quantity);
        }
    }

    @ParameterType("\\$[0-9]+(?:\\.[0-9]{1,2})?")
    public double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in: " + scenario.getName());
        }
    }
}