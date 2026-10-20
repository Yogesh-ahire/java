/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.collagemanagementapplication;

import javax.swing.SwingUtilities;

/**
 *
 * @author HP
 */
public class CollageManagementApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        new Welcome().setVisible(true);
    });
    }
}
