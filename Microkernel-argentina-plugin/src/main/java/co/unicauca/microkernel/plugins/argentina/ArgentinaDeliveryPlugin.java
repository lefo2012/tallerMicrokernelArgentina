/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package co.unicauca.microkernel.plugins.argentina;

import co.unicauca.microkernel.common.entities.Delivery;
import co.unicauca.microkernel.common.entities.Product;
import co.unicauca.microkernel.common.interfaces.IDeliveryPlugin;

/**
 *
 * @author PixelBot Gaming
 */
public class ArgentinaDeliveryPlugin implements IDeliveryPlugin {
    @Override
    public double calculateCost(Delivery delivery) {

        Product product = delivery.getProduct();
        double cost;


        if (product.getWeight() <= 3) {
        cost = 7;
        } else {

            cost = 7 + (product.getWeight() - 3) * 0.8;
        }

    return cost;
}

}
