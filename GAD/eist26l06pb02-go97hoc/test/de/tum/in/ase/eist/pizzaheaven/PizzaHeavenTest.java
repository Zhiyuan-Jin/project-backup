package de.tum.in.ase.eist.pizzaheaven;

import de.tum.in.ase.eist.foodpalace.Employee;
import de.tum.in.ase.eist.foodpalace.ShopManager;
import de.tum.in.ase.eist.pizzaheaven.pizza.Margherita;
import org.easymock.EasyMockExtension;
import org.easymock.Mock;
import org.easymock.TestSubject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.verify;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(EasyMockExtension.class)
public class PizzaHeavenTest {
    private final PizzaHeaven restaurant = new PizzaHeaven();
    @Mock
    private Employee maliciousEmployee;
    @TestSubject
    private ShopManager shopManager;

    @Test
    public void testThatTheCorrectTypeOfPizzaIsCreated() {
        final var orderedPizza = restaurant.orderPizza("Margherita", true);
        // TODO check that the ordered pizza is of the type that we want
        assertEquals("Margherita Pizza",orderedPizza.getName());
        // TODO check that we can not order a pizza that is not on the menu
        assertThrows(NullPointerException.class, () -> restaurant.orderPizza("app", true));
    }



    @Test
    public void testThatTakeawayPizzasAreBoxed() {
        final var pizza = restaurant.orderPizza("Bufalina", true);
        final var unboxedPizza = restaurant.orderPizza("Bufalina", false);
        // TODO verify that takeaway pizzas are boxed
        assertEquals(true, pizza.isBoxed());
        // TODO verify that non-takeaway pizzas are not boxed
        assertEquals(false, unboxedPizza.isBoxed());
    }


    @Test
    public void infiltrateAniruddhsRestaurant() {
        // TODO change name
        expect(maliciousEmployee.getName()).andReturn("John");
        // TODO prepare the mock here (don't forget to replay it)
        expect(maliciousEmployee.isQualified()).andReturn(true);
        replay(maliciousEmployee);
        // TODO initialize shopManager with maliciousEmployee
        shopManager = new ShopManager(List.of(maliciousEmployee));
        // TODO test for yourself that the mock works as expected by observing the output of the shopManager.testCurry() method
        shopManager.testCurry();
        // TODO Don't forget to verify the mock!
        verify(maliciousEmployee);
    }
}