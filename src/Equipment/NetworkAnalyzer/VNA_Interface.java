/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Equipment.NetworkAnalyzer;

/**
 *
 * @author dima
 */
public interface VNA_Interface {
    /**
     * Запускает программу управления пнплизатором цепей.
     */
    public void start();
    /**
     * Запускает измерения
     */
    public void measure();
    
    /**
     * Остановка измерений
     */
    public void abort();
    /**
     * Закрытие анализатора
     */
    public void terminate();
    
    /**
     * Скрыть программу анализатора
     */
    public void hide();
    
    /**
     * Показать программу анализатора
     */
    public void show();
    
}
