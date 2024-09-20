/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;

import MSK.PSI.PSI_Numbers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import measurej2.Login.LoginData;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class Komplekt {
    private String ID; // ID номер комплекта
    private String Serial_N; // серийный номер комплекта
    private String Status; // Статус комплекта New/Load/Save.
    private int type; //Содержит тип фильтра от 1 до 15
    private ArrayList Freq; // Содержит список позиций и частот фильтра ключ позиция.
    private final ArrayList Cn; // Содержит таблицу емкостей HashMap поля F, Cn
    private HashMap Bloks; // Содержит список резонаторов на каждую позицию
    private HashMap BR;// Содержит список позиций на каждый БР. (ArrayList)
    private final ArrayList ChangeNumbers; // Содержит список измененых номеров
    private final HashMap ChangeNumbersMSK; // Содержит данные на МСК измененых номеров
    
    
    /**Инициализация для загрузки данных комплекта
     *при выходе за пределы номиналов создается комплект с типом 1.
     * @param ID - ID комплекта 
     */
    public Komplekt(String ID){ 
        Status="Load";
        this.ID=ID;
        Data t = new Data();
        Cn=t.LoadCnData();
        ChangeNumbers= new ArrayList();
        ChangeNumbersMSK = new HashMap();
        Serial_N="";
        CreateBR(); 
        Load();
    }

    /**
     *Инициализация для нового комплекта при выходе за пределы номиналов создается комплект с типом 1.
     * @param Type //Тип комплекта 1-15
     */
    public Komplekt (int Type){  
        Status="New";
        if (Type>=1 || Type<=15){
         type=Type;
        }
        else{
            type=1;
        }
       Data t = new Data();
       Freq=t.getFreqList(String.valueOf(type)); 
       CreateBloks();
       CreateBR();
       Cn=t.LoadCnData();
       ChangeNumbers= new ArrayList();
       ChangeNumbersMSK = new HashMap();
       Serial_N="";
    }

    /**
     * дорьбавляет серийный номер комплекта;
     * @param Serial
     */
    public void addSerial(String Serial){
       Serial_N=Serial;    
   }
    public String getSerial(){
        return Serial_N;
    }
    /**
     * Заменяет резонатор на указанной позиции в указанном блоке
     * @param N - номер резонатора
     * @param Position - номер позиции
     * @param blok - номер блока Blok1/Blok2
     * @return Возвращает True если удалось получить данные на резонатор 
     */
    public boolean changeResonator(String N, String Position, String blok){
        HashMap res=createBlokN(N);
        HashMap Blok=(HashMap)Bloks.get(Position);
        if (Blok.get(blok)!=null){
            HashMap oldRes=(HashMap)Blok.get(blok);
             addChangeNumber(oldRes.get("N").toString(),oldRes.get("MSK").toString());// Добавляем резонатор в список измененых номеров.    
        }
        Blok.put(blok, res);
        return !res.isEmpty();
    }
    /**
     * Добавляет или заменяет блок комплекта на указанной позиции
     * @param N_res1 -  Номер первого резонатора
     * @param N_res2 - номер второго резонатора
     * @param Position - номер позиции
     */
    public void addBlok(String N_res1, String N_res2, String Position){
        HashMap res1=createBlokN(N_res1);
        HashMap res2=createBlokN(N_res2);
        if (res1!=null & res2!=null){
            HashMap temp=createEmptyBlok(Position,true);
            temp.put("Blok1", res1);
            temp.put("Blok2", res2);
            temp.put("Freq",getFreq(Position));
        }
        
        
    }
    /**
     * Создает список использованных блоков по мск с номерами и количеством
     * @return 
     */
    public HashMap getMskList(){
        HashMap blocks =  getBloks();
        Iterator it = blocks.entrySet().iterator();
        HashMap MskList = new HashMap();
        while (it.hasNext()){
            Map.Entry blok_en= (Map.Entry)it.next();
            HashMap temp=(HashMap)blok_en.getValue();
            HashMap block1 = (HashMap)temp.get("Blok1");
            if (block1!=null){
                if (block1.containsKey("MSK")){
                    HashMap tempMsk = new HashMap();
                    tempMsk.put("MSK", block1.get("MSK").toString());
                    if (MskList.containsKey(block1.get("MSK").toString())){
                        HashMap tempCount = (HashMap)MskList.get(block1.get("MSK").toString());
                        double count = Double.parseDouble(tempCount.get("Count").toString());
                        count++;
                        tempMsk.put("Count", String.valueOf(count));
                        String Numbers = tempCount.get("Numbers").toString();
                        Numbers = Numbers+ ", "+block1.get("N").toString();
                        tempMsk.put("Numbers", Numbers);
                    }
                    else {
                       tempMsk.put("Count", "1"); 
                       tempMsk.put("Numbers", block1.get("N").toString());
                    }
                 MskList.put(block1.get("MSK").toString(), tempMsk );
                }
            }
           HashMap block2 = (HashMap)temp.get("Blok2"); 
           if (block2!=null){
                if (block2.containsKey("MSK")){
                    HashMap tempMsk = new HashMap();
                    tempMsk.put("MSK", block2.get("MSK").toString());
                    if (MskList.containsKey(block2.get("MSK").toString())){
                        HashMap tempCount = (HashMap)MskList.get(block2.get("MSK").toString());
                        double count = Double.parseDouble(tempCount.get("Count").toString());
                        count++;
                        tempMsk.put("Count", String.valueOf(count));
                        String Numbers = tempCount.get("Numbers").toString();
                        Numbers = Numbers+ ", "+block2.get("N").toString();
                        tempMsk.put("Numbers", Numbers);
                    }
                    else {
                       tempMsk.put("Count", "1"); 
                       tempMsk.put("Numbers", block2.get("N").toString());
                    }
                      MskList.put(block2.get("MSK").toString(), tempMsk );
                }
              
            }
        }
        
        return MskList;
    }
    /**
     * 
     * @param Pos - Номер позиции String
     * @return Возвращает значение номинальной частоты для данной позициии комплекта
     */
    private String getFreq(String Pos){
        String result = null;
        Iterator it=Freq.iterator();
        while (it.hasNext()){
            HashMap temp=(HashMap)it.next();
            if (temp.get("Position").toString().equals(Pos)){
                result=temp.get("Freq").toString();
            }
        }
        return result;
    }
    /**
     * 
     * @return Возвращает значение ID для комплекта
     */
    private String getNewID(){
        String result;
        HashMap ID_d= new HashMap();
        ID_d.put("Type", String.valueOf(type));
        ID_d.put("DateTime", Utility.getDateStamp());
        ID_d.put("Operator", LoginData.getUserFullName());
        Data  t= new Data();
        result=t.getSpektrID(ID_d);
        return result;
    }
    /**
     * Списывает блоки в базе RQ
     * @return 
     */
    public HashMap Bloks_To_RQ(){
        Data dt = new Data();
        HashMap result= dt.Write_Blocks_MSK_ALL(getMskList(), ID);
        
        return result;
    }
    /**
     * Отмена списывания блоков
     */
    public void Bloks_To_RQ_Cancel(){
        Data dt = new Data();
        dt.Cancel_Bloks_Write(getMskList(), ID);
    }
    /**
     * 
     * @param N - Номер резонатора
     * @return Возвращает данные для резонатора с номером N резонатор должен быть в таблице Spektr_MSK
     */
    private HashMap createBlokN(String N){
        HashMap result= new HashMap();
        MSK.PSI.Data dat= new MSK.PSI.Data ();
        String MSK=dat.getMskfromMarker(N); // Получаем номер МСК резонатора
        Data t = new Data();
        ArrayList temp=t.LoadNumberData(MSK, N,true); // Загружаем данные ПСИ
        if (!temp.isEmpty()){
            result=(HashMap)temp.get(0);
            result.put("Cn", getCn(result));  // Доьбавляем данные по нагрузочной емкости
            result.put("MSK", MSK);     // Заменяем номер мск на реальный
            String[] group=Data.getBlockGroup(result); // Определяем группы по частоте и ТЧХ
            result.put("GroupF", group[0]); // Добавляем группы по частоте
            result.put("GroupTCH", group[1]); // добавляем группу по ТЧХ
        }
        
        return result;
    }
    /**
     *
     * @param Pos - Номер позиции
     * @return Возвращает данные для блока резонаторов по номеру позиции
     */
    public HashMap getBlok(String Pos){
        HashMap result= (HashMap)Bloks.get(Pos);
        
        return result;
    }
    
    /**
     * Добавляет номер в список измененых
     * @param N -  Номер резонатора
     * @param Msk - Номер МСК
     */
    private void addChangeNumber(String N, String Msk){
        if (!ChangeNumbers.isEmpty()){
            if (!ChangeNumbers.contains(N)){
                ChangeNumbers.add(N);
                ChangeNumbersMSK.put(N, Msk);
            }
        }
    }
    
    /**
     *
     * @param data Список из двух резонаторов с данные HashMap
     * @param Nominal - Номинальная частота блоков
     * @return Добавляет резонаторы в комплект. Позиция определяется по номиналу. 
     */
    public boolean addBlokData(ArrayList data, String Nominal){
       HashMap res1=(HashMap)data.get(0);
       HashMap res2=(HashMap)data.get(1);
     
       boolean result=true;
       Iterator it = Freq.iterator();
       String Pos="";
       while (it.hasNext()){  // определяем позицию блока
           HashMap temp=(HashMap)it.next();
           float freq_temp=Float.parseFloat(temp.get("Freq").toString());
           if (freq_temp==Float.parseFloat(Nominal)){
               Pos=temp.get("Position").toString();
           }
       }
       if (Bloks.containsKey(Pos)){
           HashMap temp=(HashMap)Bloks.get(Pos);
           if (res1.size()>1){  
                res1.put("Cn", getCn(res1));
               
           }
           temp.put("Blok1", res1);
           if (res2.size()>1){
                res2.put("Cn", getCn(res2));
               
           }
           temp.put("Blok2", res2);
       }
       else {
           result=false;
       }
       return result;
   }
    
    /**
     *
     * @param BR_N - Номер блока резонаторов
     * @return Возвращает ArrayList с данными блоков для выбранного блока резонаторовэ
     * 
     */
    public ArrayList getBR(String BR_N){
        ArrayList result= new ArrayList();
        if (BR.containsKey(BR_N)){
            ArrayList pos=(ArrayList)BR.get(BR_N);
            Iterator it=pos.iterator();
            while (it.hasNext()){
                String Pos=it.next().toString();
                HashMap temp=(HashMap)Bloks.get(Pos);
                if(temp==null){
                    Iterator it_frq=Freq.iterator();
                    boolean isExist=false;
                    while(it_frq.hasNext()){
                        HashMap frq=(HashMap)it_frq.next();
                        if (Pos.equals(frq.get("Position").toString())){
                            isExist=true;
                            break;
                        }
                    }
                    result.add(createEmptyBlok(Pos, isExist));
                }
                else {
                    temp.put("Exist", true);
                    result.add(temp);
                }
                
            }
            
        }
        
        return result;
    }
    /**
     * Создает пустой блок под позицию
     * @param Pos номер позиции
     * @return  HashMap пустой блок
     */
    private HashMap createEmptyBlok(String Pos, boolean isExist){
        HashMap result= new HashMap();
        result.put("Position", Pos);
        result.put("Freq", "");
        result.put("Blok1", null);
        result.put("Blok2", null);
        result.put("Exist",isExist);
        return result;
    }
    /**
     * 
     * @param data - данные на резонатор
     * @return Возвращает значение емкости для резонатора блока
     */
    private String getCn(HashMap data){
        String result="0";
        Iterator it=Cn.iterator();
        float res_frq=Float.parseFloat(data.get("Filtr_Freq").toString());
        ArrayList delta=new <Float>ArrayList();
        ArrayList deltaCn=new <String>ArrayList();
        while (it.hasNext()){                                  // формируем массив разностей частот и массив номиналов емкостей
            HashMap Cn_temp=(HashMap)it.next();
            float frq=Float.parseFloat(Cn_temp.get("F").toString());
            delta.add(Math.abs(res_frq-frq));
            deltaCn.add(Cn_temp.get("Cn").toString());
        }     
        Iterator it_delta=delta.iterator();
        Iterator ii_deltaCn=deltaCn.iterator();
        float min=1000;
        while (it_delta.hasNext()){                         // ищем минимальное значение разности частот
            float temp_delta=(Float)it_delta.next();
            String res_temp=(String) ii_deltaCn.next();
              if (temp_delta<=min){
                  min=temp_delta;
                  result=res_temp;
              }
        }
        return result;
    }
    
    
    /**
     *
     * @return Возвращает количество требуемых номинальных частот комплекта
     */
    public int getNominalCount(){
        return Freq.size();
    }
    /**
     *
     * @return Возвращает ID номер комплекта в базе если он есть и "0"  если комплект новый.
     */
    public String getID(){
        if (!Status.equals("New")){
             return ID;
        }
        else {
            return "0";
        }
    }

    /**
     *
     * @return Возвращает тип комплекта от 1 до 15
     */
    public int getType(){
        return type;
    }
    
    /**
     *
     * @return Возвращает список частот и позиций комплекта.
     */
    public ArrayList getFreqList(){
        return Freq;
    }

    /**
     * Сохраняет комплект в БД
     * @return
     */
    public boolean Save(){
        Data t = new Data();
       if (Status.equals("New")){
            ID=getNewID();
       }
       else {
           addSerialToID();  // Обновляем данные на комплект в БД
           ArrayList k_data=t.LoadKomplektData(ID);  // загружаем резонаторы комплетка
           if (!k_data.isEmpty()){
               t.removeSpektrData(ID);
           }
         }
        Iterator it= Bloks.entrySet().iterator();
        while (it.hasNext()){                   // цикл по всем блокам
            Map.Entry blok_en= (Map.Entry)it.next();
            HashMap blok=(HashMap)blok_en.getValue();
            HashMap data= new HashMap();
            data.put("Komplekt_ID", ID);       // формируем данные для сохранения в БД
            data.put("Type", type);
            data.put("Position", blok.get("Position"));
            data.put("Serial_N", Serial_N);
            HashMap res= (HashMap)blok.get("Blok1");
            if(res!=null){                      // Проверяем наличие данных на резонатор
                data.put("N1", res.get("N").toString());
                data.put("MSK1", res.get("MSK").toString());
                data.put("Measure_ID1", res.get("Measure_ID").toString());
                data.put("Cn1", res.get("Cn").toString());
                RemoveNumbersMskSpektr(res);       // Удаляем номер из таблицы МСК
            }
            
            res= (HashMap)blok.get("Blok2");
            if (res!=null){                  //Проверяем наличие данных на резонатор
                data.put("N2", res.get("N").toString());
                data.put("MSK2", res.get("MSK").toString());
                data.put("Measure_ID2", res.get("Measure_ID").toString());
                data.put("Cn2", res.get("Cn").toString()); 
                RemoveNumbersMskSpektr(res);       // Удаляем номер из таблицы МСК
            }
            
            
            t.SaveSpektrBlok(data);                 // сохраняем в БД
        }
        if (!Status.equals("New")){
            AddNumbersMskSpektr();
        }
        Status="Save";
        return true; 
    }
    
    /**
     * Удаляет номер резонатора из таблицы МСК спектр
     * @param res - данные на резонатор HashMap
     */
    private void RemoveNumbersMskSpektr(HashMap res){
        String N=res.get("N").toString();
        String MSK=res.get("MSK").toString();
        Data t =  new Data();
        PSI_Numbers num=t.getMSKNumbers(MSK);
        num.deleteNumber(N);
        t.UpdateMSKNumbers(MSK, num);
    }
    /**
     * Добавляет замененные номера обратно МСК таблицу спектр
     */
    private void AddNumbersMskSpektr(){
        Iterator it = ChangeNumbers.iterator();
        while (it.hasNext()){
            String N=it.next().toString();
            String MSK=ChangeNumbersMSK.get(N).toString();
            Data t =  new Data();
            PSI_Numbers num=t.getMSKNumbers(MSK);
            num.addNumber(N);
            t.UpdateMSKNumbers(MSK, num);
        }
      ChangeNumbers.clear();
      ChangeNumbersMSK.clear();  
    }
        
    /**
     * Удаляет комплект из БД если он уже был сохранен. Удаляет все данные на резонаторы.
     */
    public void Delete(){
        if (Status.equals("New")){
            CreateBloks();
            
        }
        else{
            Iterator it= Bloks.entrySet().iterator();
            while (it.hasNext()){
                Map.Entry blok_en=(Map.Entry)it.next();
                HashMap blok = (HashMap)blok_en.getValue();
                HashMap blokN=(HashMap)blok.get("Blok1");
                if (blokN!=null){
                    if (!blokN.isEmpty()){
                        ChangeNumbers.add(blokN.get("N").toString());
                        ChangeNumbersMSK.put(blokN.get("N").toString(), blokN.get("MSK").toString());
                    }
                    
                }
                blokN=(HashMap)blok.get("Blok2");
                if (blokN!=null){
                    if (!blokN.isEmpty()){
                         ChangeNumbers.add(blokN.get("N").toString());
                         ChangeNumbersMSK.put(blokN.get("N").toString(), blokN.get("MSK").toString());
                    }
                }
            }
           AddNumbersMskSpektr();
            CreateBloks();
            
        }
      
  }
    /**
     * Возвращает список пустых позиций в комплекте.
     * @return 
     */
    public ArrayList getEmptyPos(){
        ArrayList result = new ArrayList();
        Iterator it= Bloks.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry blok_en=(Map.Entry)it.next();
                HashMap blok = (HashMap)blok_en.getValue();
                HashMap blok1=(HashMap)blok.get("Blok1");
                if (blok1==null){
                    HashMap temp = new HashMap();
                    temp.put("Position", blok.get("Position").toString());
                    temp.put("Freq", blok.get("Freq").toString());
                    result.add(temp);
                     
                }
                else {
                     HashMap blok2=(HashMap)blok.get("Blok2");   
                    if (blok2==null){
                        HashMap temp = new HashMap();
                        temp.put("Position", blok.get("Position").toString());
                        temp.put("Freq", blok.get("Freq").toString());
                        result.add(temp);
                     
                      }
                }
            
        }
        return result;
    }
    /**
     * Обновляет данные о серийном номере комплекта в БД
     */
    private void addSerialToID(){
        Data t = new Data();
        ArrayList temp=t.getSpektrIDOne(ID);
        if (!temp.isEmpty()){
           HashMap temp_h=(HashMap)temp.get(0);
           if (Serial_N!=null){
               if (!Serial_N.equals("")){
                   temp_h.put("Serial_N", Serial_N);
                   t.UpdateSpekrtID(temp_h);
               }
           }
           
        }
    }
    /**
     * Загружает данные комплекта с БД
     * @return 
     */
    private void Load(){
        Data t = new Data();
        ArrayList temp=t.getSpektrIDOne(ID);  // Получаем данные комплекта
        if (!temp.isEmpty()){
            HashMap tr=(HashMap)temp.get(0);
            ArrayList k_data=t.LoadKomplektData(ID);  // загружаем резонаторы комплетка
            type=Integer.parseInt(tr.get("Type").toString());
            
            if (tr.get("Serial_N")!=null){
                Serial_N=tr.get("Serial_N").toString();
            }
            if (!k_data.isEmpty()){               
                 Freq=t.getFreqList(String.valueOf(type));  // Загружаем список частот блока
                 CreateBloks();                             //Создаем блоки
                  Iterator it=k_data.iterator();
                  while (it.hasNext()){   // цикл по всем блокам резонаторов
                      HashMap blok_data= (HashMap)it.next();
                      String Position=blok_data.get("Position").toString();  // Получаем номер позиции блока
                      
                      HashMap blok=(HashMap)Bloks.get(Position);            // Получаем блок по номеру позиции
                      String N1;
                      if (blok_data.get("N1")!=null){
                          N1=blok_data.get("N1").toString();
                          blok.put("Blok1", LoadBlockNData(N1, blok_data.get("MSK1").toString(), blok_data.get("Cn1").toString())); // Добавляем резонатор1 
                      }
                     String N2; 
                   if (blok_data.get("N2")!=null){
                          N2=blok_data.get("N2").toString();
                          blok.put("Blok2", LoadBlockNData(N2, blok_data.get("MSK2").toString(), blok_data.get("Cn2").toString())); // добавляем резонатор 2
                      }
                   Bloks.put(Position, blok);
                  }
            }
        }
    }
    /**
     * 
     * @param N - Номер резонатора
     * @param MSK - Номер МСК
     * @param Cn -  нагрузочная емкость
     * @return - Загружает данные для резонатора блока
     */
    private HashMap LoadBlockNData(String N, String MSK, String Cn){
        HashMap result= new HashMap();
        Data t= new Data();
        ArrayList temp=t.LoadNumberData(MSK, N,false); // Загружаем данные ПСИ
        if (!temp.isEmpty()){
            result=(HashMap)temp.get(0);
            result.put("Cn", Cn);  // Доьбавляем данные по нагрузочной емкости
            result.put("MSK", MSK);     // Заменяем номер мск на реальный
            MSK.PSI.Data dat = new MSK.PSI.Data();
            String Note = dat.getMskNote(MSK);
            result.put("Note", Note);     // Заменяем номер мск на реальный
            String[] group=Data.getBlockGroup(result); // Определяем группы по частоте и ТЧХ
            result.put("GroupF", group[0]); // Добавляем группы по частоте
            result.put("GroupTCH", group[1]); // добавляем группу по ТЧХ
        }
        return result;
    }
    /**
     * Создает пустую таблицу блоков комплекта по списку частот и позиций
     */
    private void CreateBloks(){
        if (Freq.size()>15){
            Iterator it=Freq.iterator();
            Bloks= new HashMap();
            while (it.hasNext()){
                HashMap f=(HashMap)it.next();
                HashMap Data= new HashMap();
                Data.put("Position",f.get("Position").toString());
                Data.put("Freq",f.get("Freq").toString());
                Data.put("Blok1",null);
                Data.put("Blok2",null);
                Bloks.put(f.get("Position").toString(), Data);
              
            }
        }
    }

    /**
     *
     * @return Возвращает список (HashMap) блоков по позициям
     */
    public HashMap getBloks(){
       return Bloks;
   } 
    /**
     * Создает список позиций для блоков БР Каждый блок содержит массив ArrayList с номерами позиций блока
     */
   private void CreateBR(){
    int CountAll=0;   
    BR= new HashMap();
       for (int i=0; i<4; i++){
           String BlockName=String.valueOf(i+1);
           int Count;
            if (i==0){
                   Count=10;
                }
            else {
                 Count=11;
                }
           ArrayList temp = new <String>ArrayList();
           
           for (int j=0; j<Count;j++){
               int Pos=-21+CountAll;
               CountAll++;
               temp.add(String.valueOf(Pos));
           }
           if (Integer.parseInt(temp.get(0).toString())<0){
               Collections.reverse(temp);
           }
           BR.put(BlockName, temp);
        }
       
   } 
  
    
}
