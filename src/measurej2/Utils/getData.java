/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils;

/**
 *
 * @author dima
 */
public abstract class getData {
  protected  String ConType;
  protected String Host;
  protected int Port;
  protected  String MSHost;
  protected  String MySqlHost;
  public getData(){
        ConType=measurej2.Options.Options.getConnectionType();
        Host=measurej2.Options.Options.getApplication().get("IP").toString();
        Port=Integer.parseInt(measurej2.Options.Options.getApplication().get("Port").toString());
        MSHost=measurej2.Options.Options.getMSSQL().get("IP").toString();
        MySqlHost=measurej2.Options.Options.getMySQLWrite().get("IP").toString();
    }
}
