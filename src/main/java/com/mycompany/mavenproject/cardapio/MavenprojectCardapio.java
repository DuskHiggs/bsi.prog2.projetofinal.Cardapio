/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mavenproject.cardapio;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import com.mycompany.mavenproject.cardapio.view.Principal;
import java.awt.Insets;

/**
 *
 * @author Usuario
 */
public class MavenprojectCardapio {

    public static void main(String[] args) {

        try {

            FlatLightLaf.setup();
         
            UIManager.put("TabbedPane.showTabSeparators", true);
            UIManager.put("TabbedPane.tabInsets", new Insets(10,20,10,20));
            UIManager.put("TabbedPane.tabArc", 20);
            UIManager.put("TabbedPane.tabHeight", 40);

        } catch (Exception e) {
            e.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> {
            new Principal().setVisible(true);
        });
    }
}
