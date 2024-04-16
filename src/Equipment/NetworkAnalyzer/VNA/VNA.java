/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Equipment.NetworkAnalyzer.VNA;

import Equipment.NetworkAnalyzer.Constants;
import Equipment.NetworkAnalyzer.VNA_Interface;
import com.jacob.activeX.ActiveXComponent;
import com.jacob.com.LibraryLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;


/**
 * Абстрактный класс для работы с Анализаторами цепей с COM интерфейсом
 * @author dima
 */
public  class VNA implements VNA_Interface{
private final String VNA_Type;
private ActiveXComponent compProgramID;


public VNA(String vna_type){
 VNA_Type=vna_type;   
}
  @Override
  public void start(){
      FileOutputStream outputStream = null;
        try {
            String libFile = System.getProperty("os.arch").equals("amd64") ? "jacob-1.20-x64.dll" : "jacob-1.20-x86.dll";
            InputStream inputStream = Equipment.NetworkAnalyzer.VNA.VNA.class.getResourceAsStream(libFile);
            
            File temporaryDll = File.createTempFile("jacob", ".dll");
            outputStream = new FileOutputStream(temporaryDll);
            byte[] array = new byte[8192];
            for (int i = inputStream.read(array); i != -1; i = inputStream.read(array)) {
                outputStream.write(array, 0, i);
            }
            outputStream.close();
           System.setProperty(LibraryLoader.JACOB_DLL_PATH, temporaryDll.getAbsolutePath());
            LibraryLoader.loadJacobLibrary();
            
            compProgramID = new ActiveXComponent(VNA_Type);
            

        } catch (FileNotFoundException ex) {
            
        } catch (IOException ex) {
            
        } finally {
            try {
                outputStream.close();
            } catch (IOException ex) {
                
            }
        } 
  }
  
  public String getID(){
      return compProgramID.getPropertyAsString("Name");
      
  }

    @Override
    public void measure() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void abort() {
        compProgramID.invoke("SYST:TERM");
    }

    @Override
    public void terminate() {
       ActiveXComponent SCPI=compProgramID.getPropertyAsComponent("SCPI");
       ActiveXComponent Syst=SCPI.getPropertyAsComponent("System");
       Syst.invoke("Terminate");
    }

    @Override
    public void hide() {
        ActiveXComponent SCPI=compProgramID.getPropertyAsComponent("SCPI");
       ActiveXComponent Syst=SCPI.getPropertyAsComponent("System");
       Syst.invoke("Hide");
    }

    @Override
    public void show() {
        ActiveXComponent SCPI=compProgramID.getPropertyAsComponent("SCPI");
       ActiveXComponent Syst=SCPI.getPropertyAsComponent("System");
       Syst.invoke("Show");
    }
    
}
