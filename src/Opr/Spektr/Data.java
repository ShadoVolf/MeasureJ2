/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;

import MSK.PSI.PSI_Numbers;
import Servers.Apps.Send;
import Servers.MySql.GetData;
import Servers.MySql.SetData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import measurej2.Login.LoginData;
import measurej2.Utils.DB.Delete;
import measurej2.Utils.Utility;


/**
 *
 * @author dima
 */
public class Data extends measurej2.Utils.getData{
   private final Vector FieldsPSI;
   private final Vector FieldsMSK;
   private final Vector FieldsCn;
   private final Vector FieldsSpektrID;
    private final Vector FieldsSpektrKomplekt;
   private int MskCount;
   private  int ResCount;
   private  int NomCount;
   private final ArrayList NomList;
   private final PrioritetList Prioritet;
   
   public Data(){
         NomList= new ArrayList();
         
         Prioritet= new PrioritetList();
         
         
         String [] FieldsPSIStr = new String[]{"Measure_ID","MSK","N","Fmax","Fmin","Filtr_Freq","R","RR1"};
         FieldsPSI=new Vector(Arrays.asList(FieldsPSIStr));

         
         FieldsMSK = new Vector();
         FieldsMSK.addElement("MSK");
         FieldsMSK.addElement("MSK_ID");
         FieldsMSK.addElement("Nominal");
         FieldsMSK.addElement("Count");
         FieldsMSK.addElement("Numbers");
         FieldsMSK.addElement("Measure_ID");
         
         FieldsCn= new Vector();
         FieldsCn.addElement("F");
         FieldsCn.addElement("Cn");
         
         FieldsSpektrID= new Vector();
         FieldsSpektrID.addElement("ID");
         FieldsSpektrID.addElement("Type");
         FieldsSpektrID.addElement("DateTime");
         FieldsSpektrID.addElement("Serial_N");
         
         FieldsSpektrKomplekt= new Vector();
         FieldsSpektrKomplekt.addElement("Komplekt_ID");
         FieldsSpektrKomplekt.addElement("Position");
         FieldsSpektrKomplekt.addElement("Serial_N");
         FieldsSpektrKomplekt.addElement("Type");
         FieldsSpektrKomplekt.addElement("N1");
         FieldsSpektrKomplekt.addElement("MSK1");
         FieldsSpektrKomplekt.addElement("Measure_ID1");
         FieldsSpektrKomplekt.addElement("Cn1");
         FieldsSpektrKomplekt.addElement("N2");
         FieldsSpektrKomplekt.addElement("MSK2");
         FieldsSpektrKomplekt.addElement("Measure_ID2");
         FieldsSpektrKomplekt.addElement("Cn2");
         
         
         
   }
   
  /**
   * Получает список блоко с номинальными частотами
   * @return 
   */ 
   private HashMap getSpektrBloks(){
       HashMap result = new HashMap();
       if (ConType.equals("HTTP")){
           HashMap send_data =  new HashMap();
            send_data.put("Command", "Blocks");
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (!temp.isEmpty()){
                result = temp;
                
            }
       }
       
       return result;
   }
  /**
   * Возвращает код номинала для мск с нулевой частотой спектра
   * @param msk
   * @return 
   */ 
   public String getNominalCode(String msk){
       String result="";
      if (ConType.equals("HTTP")){
         HashMap send_data =  new HashMap();
            send_data.put("Command", "GETNominalCode");
            send_data.put("MSK", msk);
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (!temp.isEmpty()){
                result = temp.get("result").toString();
                
            } 
      } 
       
       return result;
   }

    /**
     *
     * @return Возвращает значения счетчиков МСК, Номиналов и резонаторов для данного фильтра
     */
    public  HashMap getCount(){
       HashMap result= new HashMap();
       result.put("MSK", MskCount);
       result.put("Resonator", ResCount);
       result.put("Nominal", NomCount);
       return result;
   }
    /**
     * Списывает дагнные блоков мск для указанного комплетка
     * @param msklist - список msk
     * @param id - ид комплекта
     * @return MSK/Count/Number записанные блоки. Блоки которые уже списаны игнорируются
     */
    public HashMap Write_Blocks_MSK_ALL(HashMap msklist, String id){
        HashMap result = new HashMap();
        if (ConType.equals("HTTP")){
            HashMap send_data =  new HashMap();
            send_data.put("Command", "WriteMSKBlocks");
            send_data.put("List", msklist);
            send_data.put("ID", id);
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (temp!=null)
            {
                if (!temp.isEmpty())
                {
                    result = (HashMap)temp.get("result");
                }  
            }
        }
        return result;
    }
    /* 
    Получаем значение количесва резонаторов в накопителе для данной МСК база RQ
    
    */
    public  int get_MSK_100_Count(String msk){
        int count =0;
        if (ConType.equals("HTTP")){
            HashMap send_data =  new HashMap();
            send_data.put("Command", "getCount_100");
            send_data.put("Msk_Name", msk);
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
           if (temp!=null)
            {
                if (!temp.isEmpty())
                {
                    count = Integer.parseInt(temp.get("result").toString());
                }  
            } 
        }
        return count;
    }
    /**
     * Отправляет сообщение в лог файл спектра
     * @param mes 
     */
    public void log_to_bd(String mes){
        if (ConType.equals("HTTP"))
        {
            HashMap send_data =  new HashMap();
            send_data.put("Command", "Log");
            send_data.put("Message", mes);
            send_data.put("User", LoginData.getUserLogin());
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            
        }
    }
    
    /**
     * Получает список списанных мск по заданным датам в формате списка
     * @param begin начальная дата в формате YYYY-MM-dd
     * @param end формате YYYY-MM-dd
     * @return 
     */
    public ArrayList MskList_Close_By_Date(String begin, String end){
        ArrayList result = new ArrayList();
        if (ConType.equals("HTTP"))
        {
           HashMap send_data =  new HashMap();
            send_data.put("Command", "getCloseMskByDate");
            send_data.put("Begin", begin);
            send_data.put("End", end);
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (!temp.isEmpty()){
                result = (ArrayList)temp.get("result");
            }
            
        }
        
        return result;
    }
    /**
     * Проверяет статус МСК если количество блоков в МСК равно 0 то она списывается в архив
     * @param msklist - список мск 
     * @return - Список мск в формате номер Мск - True/False True -если мск списана
     */
    public HashMap Test_MSK_RQ(HashMap msklist){
        HashMap result = new HashMap();
        if (ConType.equals("HTTP")){
            HashMap send_data =  new HashMap();
            send_data.put("Command", "TestMSKRQ");
            send_data.put("List", msklist);
            send_data.put("User", LoginData.getUserLogin()); 
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (temp!=null){
                if (!temp.isEmpty()){
                    result = (HashMap)temp.get("result");             
                }
            }
        
        }
       return result; 
    }
    /**
     * Проверяет закрытва ли МСК в базе RQ
     * @param MSK
     * @return 
     */
    public boolean isClose_MSK(String MSK){
        boolean result= false;
        if (ConType.equals("HTTP")){
         HashMap send_data =  new HashMap();
            send_data.put("Command", "isClose");
            HashMap mskList = new HashMap();
            mskList.put("MSK", MSK);
            send_data.put("List", mskList);
            send_data.put("User", LoginData.getUserLogin()); 
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (!temp.isEmpty()){
                result = temp.get("Close").toString().equals("True");
            }
        }
        
        return result;
    }
    
   /**
    * Отменяет закрытие мск
    * @param msklist
    * @return Список мск в формате номер Мск - True/False True -если мск заново открыта
    */ 
    public HashMap Cancel_Close_MSK_RQ(HashMap msklist){
        HashMap result = new HashMap();
        if (ConType.equals("HTTP")){
            HashMap send_data =  new HashMap();
            send_data.put("Command", "CloseCancel");
            send_data.put("User", LoginData.getUserLogin());
            send_data.put("List", msklist);
            HashMap temp =(HashMap) Send.Data(send_data,"Spektr", Host, Port);
            if (temp!=null)
            {
                if (!temp.isEmpty())
                {
                    result = (HashMap)temp.get("result");             
                }
            }
        
        }
       return result; 
        
        
    }
    /**
     * отмена списания блоков RQ
     * @param mskList
     * @param ID 
     */
    public void Cancel_Bloks_Write(HashMap mskList, String ID){
       if (ConType.equals("HTTP")){
            HashMap send_data =  new HashMap();
            send_data.put("Command", "WriteBlocksCancel");
            send_data.put("List", mskList);
            send_data.put("ID", ID);
            Send.Data(send_data,"Spektr", Host, Port);

        }
        
    }
    /**
     * Загружает набор границ для спектра для заданного пользователя. 0 - значения по умолчанию
     * @param Login_ID - ID пользователя
     * @return - Границы HashMap
     */
    public HashMap LoadBoarders(int Login_ID){
        HashMap result;
        GetData t = new GetData("Spektr_Options",MySqlHost);
        HashMap usl = new HashMap();
        usl.put("Sort", "0");
        usl.put("Login_ID", String.valueOf(Login_ID));
        result=t.getRow(usl, new Vector(Options.getSpektrOptionsFields()));
        return result;
    }
    
    /**
     * Добавляет в БД данные границ для данного пользователя
     * @param Borders  Границы Спектр
     */
    public void InsertBorders(HashMap Borders){
        SetData t = new SetData("Spektr_Options",MySqlHost);
        Borders.put("Login_ID", LoginData.getUserID());
        t.insert(Borders);
    }
    
    /**
     * Обновляет данные границ для данного пользователя
     * @param Borders
     */
    public void UpdateBorders(HashMap Borders){
       SetData t = new SetData("Spektr_Options",MySqlHost); 
       HashMap usl = new HashMap();
       usl.put("Login_ID", Borders.get("Login_ID").toString());
       t.Update(usl, Borders);
    }

    /**
     *
     * @param KomplektList -Список частот выбранного комплекта
     * @param MskNomList -  список доступных номиналов
     * @return Врзвращает список отстуствующих номинальных частот
     */
    public static ArrayList testNominals(ArrayList KomplektList, ArrayList MskNomList){
        ArrayList result= new <String>ArrayList();
        ArrayList KomplektFreq=getFiltrFreq(KomplektList);
        Iterator it=KomplektFreq.iterator();
        while (it.hasNext()){
            String temp=it.next().toString();
            float list1=Float.parseFloat(temp);
            Iterator MskNom=MskNomList.iterator();
            boolean consist=false;
            while (MskNom.hasNext()){
                float list2=Float.parseFloat(MskNom.next().toString());
                if (list2==list1){
                    consist=true;
                    break;  
                }
            }
            if (!consist){
                result.add(temp);
            }
        }
        
        return result;
    }

    /**
     *
     * @return Возвращает список доступных номиналов частот для выбранного комплекта
     */
    public ArrayList getNominalList(){
        return NomList;
    }
    /**
     * Возвращает список МСК для данного номинала и данного номера комплекта
     * @param Nominal - Номинальная частота 
     * @param Type -  номер комплекта
     * @return Список мск
     */
    private ArrayList getMskForNominal(String Nominal, String Type){
        ArrayList result= new <String>ArrayList();
        ArrayList msklist=LoadMSKList(Type,Nominal, false, false);
        Iterator it=msklist.iterator();
        while(it.hasNext()){
            String[] temp=it.next().toString().split(" ");
            result.add(temp[0]);
        }
        return result;
    }
    
    /**
     * 
     * @param Type - Номер комплекта
     * @param Nominal - Номинальная частота комплектовки
     * @return Возвращает список из двух резонаторов для комплектовки блока одной заданной частоты
     */
     public ArrayList getJoinBloks(String Type, String Nominal){
       ArrayList result= new ArrayList();
       HashMap res1,res2;
       ArrayList msk=getMskForNominal(Nominal,Type);  // Получаем список мск для данного номинала.
       Iterator it=msk.iterator();
       //Обьединяем все МСК одного номинала
       ArrayList MskDataAll= new ArrayList();
       while (it.hasNext()){  
           String Msk=it.next().toString();  // Текущий номер МСК
           ArrayList MSKData=LoadMSKData(Msk);
           MskDataAll.addAll(MSKData);
       }
       Iterator it1=MskDataAll.iterator();
       while(it1.hasNext()){ // Добавляем данные по группа F и ТЧХ
           HashMap temp=(HashMap)it1.next();
           String[] GroupList=getBlockGroup(temp);
           temp.put("GroupF",GroupList[0]);
           temp.put("GroupTCH",GroupList[1]);
       }
       ArrayList pr=Prioritet.get();
       Iterator pr_it=pr.iterator(); // Загрузка порядка приоритета подбора групп
       while (pr_it.hasNext()){
           PrioritetGroup pr_group=(PrioritetGroup)pr_it.next();
           ArrayList Grouop1_list=getBloksWithGroup(MskDataAll,pr_group.getBegin()); //Получаем список резонаторов для начальной группы
           ArrayList Grouop2_list=getBloksWithGroup(MskDataAll,pr_group.getEnd()); // Получаем список резонаторов группы комплектовки
           if (!Grouop1_list.isEmpty() & !Grouop2_list.isEmpty()){ // Проверяем наличие резонаторов в группах отбора
               res1=getBlokMinR(Grouop1_list, false); // Получаем максимальный по сопротивлению резонатор
               Grouop2_list=getBloksWithDeltaF(Grouop2_list,res1); //отбираем резонаторы с разницей частот меньше 250
               if (pr_group.getBegin()[0].equals("IV")){
                 res2=getBlokMinF(Grouop2_list,!isR(res1),res1.get("N").toString()); // получаем минимальнй по точности настройки резонатор  
               }
               else {
                     res2=getBlokMaxR(Grouop2_list,!isR(res1),res1.get("N").toString()); // получаем минимальнй по сопротивлению резонатор
               }
               
               if (!res2.isEmpty()){
                   result.add(res1);
                   result.add(res2);
                   break;
               }
               
           }
           
       }
       return result;
   }
   /**
    * 
    * @param data - Список резонаторов
    * @param Res - Задаваемый резонатор
    * @return Возвращает список резонаторов имеющих разницу частот с заданным не более 250 Гц
    */
   private ArrayList getBloksWithDeltaF(ArrayList data, HashMap Res){
       ArrayList result= new ArrayList();
       Iterator it= data.iterator();
       while (it.hasNext()){ 
           HashMap Res_temp=(HashMap)it.next();
           if (isF(Res,Res_temp)){
               result.add(Res_temp);
           }
       }
       
       return result;
   }
   /**
    * Подбор резонаторов с выбранной группой по ТЧХ и частоте настройки
    * @param Data  - Список резонаторов
    * @param GroupF -  Требуеммая группа по частоте настройки
    * @param GroupTCH -  Требуемая группа по ТЧХ
    * @return  Список резонаторов удовлетворящих условиям
    */
   private ArrayList getBloksWithGroup(ArrayList Data, String[] Group){
       ArrayList result = new ArrayList();
       Iterator it=Data.iterator();
       while (it.hasNext()){
           HashMap temp= (HashMap)it.next();
           if (temp.get("GroupF")!=null & temp.get("GroupTCH")!=null & Group[0]!=null & Group[1]!=null){
                if (temp.get("GroupF").toString().equals(Group[0]) & temp.get("GroupTCH").toString().equals(Group[1])){
                    result.add(temp);
                }
           }
           
       }
       
       return result;
   }
   /**
    *  Проверяет пару резонаторов на соответствие условиям разница по частоте не более 250 Гц 
    * @param Data1 - Резонатор 1 
    * @param Data2 - резонатор 2
    * @return True если условмия выполнены False если нет.
    */
   private boolean isF(HashMap Data1, HashMap Data2){
       boolean result= false;
       float F1=Float.parseFloat(Data1.get("Filtr_Freq").toString());
       float F2=Float.parseFloat(Data2.get("Filtr_Freq").toString());
       if (Math.abs(F2-F1)<=250){
               result=true;
       }
       return result;
   }
   /**
    * Проверяет соответсвие сопротивления резонатора условию <=130 Если выполняется то True иначе False
    * @param Data - Данные на резонатор в соответствии с FieldPSI
    * @return - True/Fasle R<=130
    */
   private boolean isR(HashMap Data){
       boolean result=false;
       float R=Float.parseFloat(Data.get("R").toString());
       if (R<=130){
           result=true;
       }
       return result;
   }
   /**
    * 
    * @param Data - Список резонаторов
    * @return Возвращает резонатор с максимальным сопротивлением из массива
    *  @Border  Включает отбраковку по границе 130 Ом
    */
   private HashMap getBlokMaxR(ArrayList Data,boolean Border, String Res1Number){
       HashMap result= new HashMap();
       Iterator it= Data.iterator();
       float max=0;
       float R=0;
       while (it.hasNext()){
           HashMap temp=(HashMap)it.next();
           String ResN=temp.get("N").toString();
           if (!ResN.equals(Res1Number)){
                R=Float.parseFloat(temp.get("R").toString());
                     if (R>max){
                            max=R;
                            if (Border){  
                                    if (R<130){
                                            result=temp;
                                    }  
                            }
                      else{
                            result=temp;  
                        }
                        }
          }     
       }
       
       return result;
   }
   /**
    * Вовращает блок с минимальной частото из группы
    * @param Data
    * @param Border
    * @param Res1Number
    * @return 
    */
    private HashMap getBlokMinF(ArrayList Data,boolean Border, String Res1Number){
       HashMap result= new HashMap();
       Iterator it= Data.iterator();
       if (!Data.isEmpty()){
        HashMap first = (HashMap)Data.get(0);
        
         double min=Math.abs(Double.parseDouble(first.get("Filtr_Freq").toString()));
         double F;
         double R;
         while (it.hasNext()){
               HashMap temp=(HashMap)it.next();
               String ResN=temp.get("N").toString();
            if (!ResN.equals(Res1Number)){
                    F=Math.abs(Double.parseDouble(temp.get("Filtr_Freq").toString()));
                    R= Double.parseDouble(temp.get("R").toString());
                        if (F<=min){
                              min=F;
                             if (Border){  
                                     if (R<130){
                                            result=temp;
                                    }  
                              }
                              else{
                                  result=temp;  
                                 }
                        }
          }     
         }
       }
       return result;
   }
   
   /**
    * 
    * @param Data - Список резонаторов
    * @return Возвращает резонатор с минимальным сопротивлением из массива
    * @Border  Включает отбраковку по границе 130 Ом
    */
     private HashMap getBlokMinR(ArrayList Data, boolean Border){
       HashMap result;
       Iterator it= Data.iterator();
       HashMap tt=(HashMap)Data.get(0);
       float min=Float.parseFloat(tt.get("R").toString());
       result=tt;
       while (it.hasNext()){
           HashMap temp=(HashMap)it.next();
           float R=Float.parseFloat(temp.get("R").toString());
           if (R<min){
               min=R;
               if (Border){
                  if (R<130){
                    result=temp;  
                  } 
               }
               else {
                  result=temp; 
               }
               
           }
       }
       
       return result;
   }

    /**
     * Получает ID комплекта. Добавляя ID в таблицу БД
     * @param id -  Данные на комплект в формате HashMap поля Type/DataTime/Operator
     * @return -  Значение ID
     */
    public String getSpektrID(HashMap id){
       String result = null;
       SetData t = new SetData("Spektr_Komplekt_ID",MySqlHost);
       t.insert(id);
       GetData dat = new GetData("Spektr_Komplekt_ID",MySqlHost);
       HashMap usl = new HashMap();
       usl.put("Sort", "ID");
       Vector Fields = new Vector();
       Fields.addElement("ID");
       Vector temp=dat.getArray(usl, Fields);
       HashMap result_temp=(HashMap)temp.get(temp.size()-1);
       result=result_temp.get("ID").toString();
       t.CloseDB();
       return result;
   }

    /**
     * обновляет данные внесенные в таблицу SPektr_Komplekt_ID для конкретного ID
     * @param data - Данные для записи в таблицу / Дата и оператор меняются на текущие/ ID не меняется
     */
    public void UpdateSpekrtID(HashMap data){
       SetData t = new SetData("Spektr_Komplekt_ID",MySqlHost);
       HashMap usl = new HashMap();
       usl.put("ID", data.get("ID").toString());
       data.remove("ID");
       data.put("DateTime", Utility.getDateStamp());
       data.put("Operator", LoginData.getUserFullName());
       t.Update(usl, data);
       t.CloseDB();
       
   } 
    /**
     *
     * @return Возвращает список сохраненых комплектов в фОРМАТЕ списка HaspMap
     */
    public ArrayList getSpektrIDList(){

        return getSpektrIDOne(null);
    }

    /**
     *
     * @param ID - Номер комплетка
     * @return Возвращает список комплектоов с заданным ID если ID = null возвращает все комплекты
     */
    public ArrayList getSpektrIDOne(String ID){
        ArrayList result;
        HashMap usl= new HashMap();
        usl.put("Sort", "0");
        if (ID!=null){
            usl.put("ID", ID);
        }
        GetData t = new GetData("Spektr_Komplekt_ID",MySqlHost);
        Vector temp=t.getArray(usl, FieldsSpektrID);
        result= new ArrayList(temp);
        t.CloseDB();
        return result;   
    }
    
    /**
     *
     * @param ID - Номер комплекта
     * @return Загружает данные комплекта из БД
     */
    public ArrayList LoadKomplektData(String ID){
        ArrayList result;
        HashMap usl= new HashMap();
        usl.put("Sort", "0");
        usl.put("Komplekt_ID", ID);
        GetData t = new GetData("Spektr_Komplekt",MySqlHost);
        Vector temp=t.getArray(usl, FieldsSpektrKomplekt);
        result= new ArrayList(temp);
        t.CloseDB();
        return result;
    }
    /**
     * Мохраняет данные блока номера резонатора/ МСК/ емкости/ИД замера в БД
     * @param data - Данные блока спектра для сохранения в БД
     */
    public void SaveSpektrBlok(HashMap data){
       SetData t = new SetData("Spektr_Komplekt",MySqlHost); 
        t.insert(data);
    }

    /**
     * Удаляет данные комплекта
     * @param ID - Номер комплекта
     * @return - список мск комплекта
     */
    public HashMap deleteSpektrKomplekt(String ID){
       HashMap result = new HashMap();
        Komplekt data = new Komplekt(ID);
       data.Bloks_To_RQ_Cancel();
       result =new HashMap(data.getMskList());
       data.Delete();
       removeSpektrData(ID);
       SetData t1 = new SetData("Spektr_Komplekt_ID",MySqlHost); 
       HashMap usl= new HashMap();
       usl.put("ID", "ID");
       usl.put("Value", ID);
       t1.delete(usl);
       t1.CloseDB();
       return result;
    }

    /**
     * Удаляет данные комплекта с номером 
     * @param ID - номер комплетка
     */
    public void removeSpektrData(String ID){
       SetData t = new SetData("Spektr_Komplekt",MySqlHost); 
       HashMap usl= new HashMap();
       usl.put("ID", "Komplekt_ID");
       usl.put("Value", ID);
       t.delete(usl);
       t.CloseDB();
    }
    /**
     *Проверяет наличие ищзмерений ТЧХ в данных измерений Результат возвращается в параметр
     * @param mes Данные на МСК в БД резонаторов. Добавляется параметр PSI True если есть замер ТЧХ False если нет
     */
    public void testMeasure(HashMap mes){
       Iterator it= mes.entrySet().iterator();
       GetData t = null;
       while (it.hasNext()){
           Map.Entry data= (Map.Entry)it.next();
           t = new GetData("psidata",MySqlHost);
           HashMap usl = new HashMap();
           usl.put("Sort", "0");
           usl.put("Measure_ID", data.getKey().toString());
           Vector psi_result=t.getArray(usl, FieldsPSI);
           Iterator it1= psi_result.iterator();
           boolean test=false;
              while (it1.hasNext()){
                 HashMap datapsi= (HashMap)it1.next(); 
                 if (datapsi.get("Fmax")!=null & datapsi.get("Fmin")!=null & datapsi.get("R")!=null){
                     if (Double.parseDouble(datapsi.get("Fmax").toString())!=0 || Double.parseDouble(datapsi.get("Fmin").toString())!=0){
                         if (Double.parseDouble(datapsi.get("R").toString())>0){
                            test=true; 
                             break;
                         }   
                     }
                 }  
                 else {
                     break;
                 }
             }
         HashMap Rdata=(HashMap) data.getValue();
         Rdata.put("PSI", test);
         
       }
       if (t!=null){
            t.CloseDB();
       }   
   } 

    /**
     *
     * @param MSKID Идентификатор МСК в базе RQ
     * @return Возвращает значение true если МСК присутсвует в таблице Spektr_MSK и false в случае ее отсутсвия
     */
    public boolean testMSKTable(String MSKID){
     GetData t = new GetData("Spektr_MSK",MySqlHost);
     HashMap usl = new HashMap();
           usl.put("Sort", "0");
           usl.put("MSK_ID", MSKID);
           Vector psi_result=t.getArray(usl, FieldsMSK);
       return !psi_result.isEmpty();
   }
   
    /**
     * Возвращает список всех  МСК из базы данных спектра.
     * @return
     */

   public ArrayList LoadMSKList(){
       return LoadMSKList(null,null,false, false);
   }
   /**
    * Возвращает количество резонаторов для данного типа фильтра и номинала.
    * @param Type
    * @param Freq
    * @return 
    */
   public double getNominalCount(String Type, String Freq){
       double result = 0;
      LoadMSKList(Type, Freq,false,false);
       result =  ResCount;
       return result;
   }
    /**
     * Получаем с БД список МСК для заданного типа фильтра и/или с заданным номиналом резонатора
     * @param Type Тип фильтра
     * @param Freq Номинальная частота резонатора 
     * @param Blank 
     * @param Test при TRue выполняет полную проверку и списание лишних МСК
     * @return
     */
    public ArrayList LoadMSKList(String Type, String Freq, boolean Blank, boolean Test){
       MskCount=0;
       ResCount=0;
       NomCount=0;
       HashMap Bloks_Pos= getSpektrBloks();
       ArrayList result= new ArrayList();
       ArrayList freq= new ArrayList();
       GetData t = new GetData("Spektr_MSK",MySqlHost);
       HashMap usl = new HashMap();
       usl.put("Sort", "MSK_ID");
        if (Type!=null & Freq==null){
            freq=getFiltrFreq(getFreqList(Type));
        }
       Vector temp=t.getArray(usl, FieldsMSK);
       Iterator it = temp.iterator();
       int count_it=0;
       while (it.hasNext()){
           //System.out.println();
          // System.out.print(Utils.Utyl.getDate());
          // System.out.print("  ");
          // System.out.print(count_it);
           HashMap data =(HashMap)it.next();
           double nom_d=getNominalValue(data.get("Nominal").toString());
           if (Type!=null){
               if (Freq==null){
                    if (freq.contains(nom_d)){
                        if (Integer.parseInt(data.get("Count").toString())>0 || Blank){
                            result.add(getMskListStr(data,Bloks_Pos));
                            plusListCount(data.get("Count").toString(),nom_d);
                        }
                    }
               }
               else {
                   double frq=Double.parseDouble(Freq);
                   if (frq==nom_d){
                        if (Integer.parseInt(data.get("Count").toString())>0 || Blank){
                            result.add(getMskListStr(data,Bloks_Pos));  
                             plusListCount(data.get("Count").toString(),nom_d);
                        }
                   }
               }
           }
           else {
                if (Integer.parseInt(data.get("Count").toString())>0 || Blank) //Если счетчик количества блоков >0
                {
                    if (Test){
                         PSI_Numbers num = getMSKNumbers(data.get("MSK").toString()); //Получаем данные на номера из данной мск
                         int count = num.getCount(); //Полочаем количество оставшихся резонаторов
                         if (count == 0)
                             { // Если оставшихся 0
                                UpdateMSKNumbers(data.get("MSK").toString(), num); //Изменяем значение счетчика МСК (spektr_msk)
                              //Создаем новый лист для списания МСК
                                 HashMap out = new HashMap();
                                 HashMap temp_ = new HashMap();
                                 temp_.put("Count", String.valueOf(0));
                                 temp_.put("Numbers", num.getNumbers());
                                 temp_.put("MSK",data.get("MSK").toString());
                                 out.put(data.get("MSK").toString(), temp_);
                                 HashMap Msk_List = Test_MSK_RQ(out); //Проверяем МСК и списываем их       
                    } 
                    }
                     result.add(getMskListStr(data,Bloks_Pos));
                     plusListCount(data.get("Count").toString(),nom_d);
                }  else { //Если число блоков в МСК == 0
                    if (Test){
                         if (!isClose_MSK(data.get("MSK").toString()))
                         { //Прверяем закрыта ли МСК
                             PSI_Numbers num = getMSKNumbers(data.get("MSK").toString()); //Получаем данные на номера из данной мск
                             HashMap out = new HashMap();
                             HashMap temp_ = new HashMap();
                             temp_.put("Count", String.valueOf(0));
                             temp_.put("Numbers", num.getNumbers());
                             temp_.put("MSK",data.get("MSK").toString());
                             out.put(data.get("MSK").toString(), temp_);
                             HashMap Msk_List = Test_MSK_RQ(out); //Проверяем МСК и списываем их 
                          }
                    }   
                }
              
           }
           //System.out.print("  ");
           //System.out.print(Utils.Utyl.getDate());
           count_it++;
       }
       NomCount=NomList.size();
       return result;
   }
    /**
     * 
     * @param Nominal Строка с БД содержащая номинальное значение частоты резонатора
     * @return Возвращает числовое значение номинальной частоты в кГц
     */
    private double getNominalValue(String Nominal){
        double result;
        result=Double.parseDouble(Nominal);
        result=Math.round(result*1000);
        result=result/1000; 
        return result;
    }
    /**
     * 
     * @param Nominal Строка с БД содержащая номинальное значение частоты резонатора
     * @return Возвращает преобразованное значение номинальной частоты
     */
    private String getNominalStr(String Nominal){
        String result=String.valueOf(getNominalValue(Nominal));
        return result;
    }
    /**
     * 
     * @param data -HashMap содержащая данные на текущую МСК
     * @return Возвращает строку для списка доступных МСК 
     */
    private String getMskListStr(HashMap data, HashMap Bloks_pos){
        String Nominal_code="(*,*)";
        String Nominal = Utility.changetype(Double.parseDouble(data.get("Nominal").toString()));
        if (Bloks_pos.containsKey(Nominal) )//Проверяем есть ли номинал в списке блоков
        {
            ArrayList temp = (ArrayList) Bloks_pos.get(Nominal);
            if (temp.size() > 1){
                
            } else {
              Nominal_code = temp.get(0).toString();
            }
        }    
  
        String result=data.get("MSK").toString()+" ("+getNominalStr(data.get("Nominal").toString())+" кГц) "+Nominal_code+" -  "+data.get("Count").toString()+" шт.";
        return result;
    }
    /**
     Увеличивает счетчики значений МСК, Номиналов и резонаторов на 1.
     */
    private void plusListCount(String Count, double Nom){
        MskCount=MskCount+1;
                ResCount=ResCount+Integer.parseInt(Count);
                if (!NomList.contains(String.valueOf(Nom))){
                                NomList.add(String.valueOf(Nom));
                        }
    }
    
    /**
     * 
     * @param data Массив с номинальными частотами резонаторов данного фильтра и списком позиций
     * @return Возвращает массив с числовыми значениями частот резонаторов.
     */
    private static ArrayList getFiltrFreq(ArrayList data){
        ArrayList result = new <Double>ArrayList();
        Iterator it=data.iterator();
        while (it.hasNext()){
            HashMap temp=(HashMap)it.next();
            result.add(Double.valueOf(temp.get("Freq").toString()));
        }
        return result;
    }
    
    /**
     *
     * @param Msk - Номер МСК
     * @param N -  номер резонатора
     * @param isExist
     * @return Массив ArrayList содержащий одлин элемент с данным на резонатор в HashMap
     */
    public ArrayList LoadNumberData(String Msk, String N, boolean isExist){
       ArrayList result= new ArrayList();
       GetData t= new GetData("Spektr_MSK",MySqlHost);
       HashMap usl = new HashMap();
       usl.put("Sort", "0");
       usl.put("MSK", Msk);
     
       HashMap temp=t.getRow(usl, FieldsMSK);
       if (!temp.isEmpty()){
        String MeasureID=temp.get("Measure_ID").toString();
        GetData t1= new GetData("psidata",MySqlHost);
        HashMap usl1= new HashMap();
        usl1.put("Measure_ID", MeasureID);
            if (N!=null){
                usl1.put("N",N);
            }
        usl1.put("Sort", "N");
        Vector M_data=t1.getArray(usl1, FieldsPSI);
        Iterator it=M_data.iterator();
            if (isExist){
                     PSI_Numbers nums= new PSI_Numbers();
                     nums.setNumbers(temp.get("Numbers").toString());
                 while (it.hasNext()){
                     HashMap tempdata=(HashMap)it.next();
                        if (nums.getNumbers().contains(tempdata.get("N").toString())){
                          result.add(tempdata);
                        }   
                }
       }
       else {
           while (it.hasNext()){
                     HashMap tempdata=(HashMap)it.next();
                          result.add(tempdata); 
                }
       }
       }
       t.CloseDB();
       return result; 
    }
    /**
     * Загрузка данных измерений ПСИ для МСК
     * @param msk МСК из БАЗЫ RQ
     * @return Массив ArrayList содержащий HashMap в соотвесвии с числом резонаторов в МСК
     */
    public ArrayList LoadMSKData(String msk){
      
       return LoadNumberData(msk,null,true);
   }
  
    /**
     *Загружает таблицу емкостей блока
     * @return Возвращает список емкостей для блоков в виде HashMap 
     */
    public ArrayList LoadCnData(){
        ArrayList result;
        GetData t= new GetData("Spektr_Cn",MySqlHost);
        HashMap usl = new HashMap();
        usl.put("Sort", "0");
        Vector temp=t.getArray(usl, FieldsCn);
        result= new ArrayList(temp);
        t.CloseDB();
        return result;
    }
    /**
     * Удаляет МСК из таблицы Spektr_MSK
     * @param Msk
     */
    public void deleteMSK(String Msk){
       ArrayList MskPsiData=LoadMSKData(Msk);//загружаем данные из таблицы PSIDATA
       Iterator it = MskPsiData.iterator();
       while (it.hasNext()){ //Модифицируем данные таблицы PSIDATA устанавливает Filtr_Freq=1E+30
           HashMap temp = (HashMap)it.next();
           temp.put("Filtr_Freq", "1E+30");
       }
       MSK.PSI.Data t1= new MSK.PSI.Data();
       t1.UpdatePsiData("Filtr_Freq",MskPsiData);//Сохраняем данные мск
       
       Delete del = new Delete("Spektr_MSK"); //Удаляем МСК спектра
       HashMap usl = new HashMap();
       usl.put("ID", "MSK");
       usl.put("Value",Msk);
       del.Delete(usl);
       
   }

    /**
     * Обновляет номера в БД таблица спектр для данной мск
     * @param msk - номер МСК
     * @param nums - массив номеров в формате PSI_Numbers
     */
    public void UpdateMSKNumbers(String msk,PSI_Numbers nums){
       //System.err.println"UpdateMSKNumbers"+msk);
       SetData s = new SetData("Spektr_MSK",MySqlHost);
       HashMap usl = new HashMap();
       usl.put("MSK", msk);
       HashMap data = new HashMap();
       data.put("Numbers", nums.getStr());
       data.put("Count", nums.getCount());
       s.Update(usl, data);
       s.CloseDB();
   }

    /**
     *
     * @param msk - номер мск
     * @return Возвращает номера для МСК спектр в формате PSI_Numbers
     */
    public PSI_Numbers getMSKNumbers(String msk){
       PSI_Numbers  result= new PSI_Numbers();
       GetData t = new GetData("Spektr_MSK",MySqlHost);
       HashMap usl= new HashMap();
       usl.put("MSK", msk);
       usl.put("Sort", "0");
       HashMap temp= t.getRow(usl, FieldsMSK);    // Загружаем номера из БД
       if (!temp.isEmpty()){
           result.setNumbers(temp.get("Numbers").toString()); // Преобразовываем строку номеров в массив
       }
       t.CloseDB();
       return result;
   }
    /**
     *
     * @param F - Номинальная частота резонатора
     * @return Возвращает значение группы по частоте 
     */
    public static String getGroupF(String F){
       String result="Не определено";
       HashMap borders=Options.getBorders();
       if (!F.isBlank()){
          double Fd=Double.parseDouble(F); 
            if (Fd>=Double.parseDouble(borders.get("GroupF_1_Min").toString()) & Fd<Double.parseDouble(borders.get("GroupF_1_Max").toString())){
                            result="I";
                        }
                        else if (Fd>=Double.parseDouble(borders.get("GroupF_2_Min").toString()) & Fd<=Double.parseDouble(borders.get("GroupF_2_Max").toString())){
                            result="II";
                        }
                        else if (Fd>Double.parseDouble(borders.get("GroupF_3_Min").toString()) & Fd<=Double.parseDouble(borders.get("GroupF_3_Max").toString())){
                            result="III";
                        }
                        else if (Fd>Double.parseDouble(borders.get("GroupF_4_Min").toString()) & Fd<=Double.parseDouble(borders.get("GroupF_4_Max").toString())){
                            result="IV";
                        }
                        else {
                            result="Брак";
                        }

       }
       
       return result;
   }
 
    /**
     *
     * @param Fmax - Значение ТЧХ МАКС
     * @param Fmin -  Значение ТЧХ Мин
     * @return Возвращает значение группы ТЧХ для резонатора
     */
    public static String getGroupTCH(String Fmax, String Fmin){
       String result="Не определено";
       HashMap borders=Options.getBorders();
       if (!Fmax.isBlank() & !Fmin.isBlank()){
               double FmaxD=Double.parseDouble(Fmax);
               double FminD=Double.parseDouble(Fmin);
               boolean UslAmin=(FminD>=Double.parseDouble(borders.get("GroupA_Fmin_min").toString()) & FminD<Double.parseDouble(borders.get("GroupA_Fmin_max").toString()));
               boolean UslAmax=(FmaxD<=Double.parseDouble(borders.get("GroupA_Fmax_max").toString()) & FmaxD>Double.parseDouble(borders.get("GroupA_Fmax_min").toString()));
               boolean UslBmin=(FminD>Double.parseDouble(borders.get("GroupB_Fmin_min").toString()) & FminD<Double.parseDouble(borders.get("GroupA_Fmin_max").toString()));
               boolean UslBmax=(FmaxD<Double.parseDouble(borders.get("GroupB_Fmax_max").toString()) & FmaxD>Double.parseDouble(borders.get("GroupA_Fmax_min").toString()));
            if (UslAmax || UslAmin){
                result="А";
            }
            else if (UslBmin & UslBmax){
               result="Б"; 
            }  
            else {
              result="Брак";   
            }
       }
   
       return result;
   }

    /**
     *
     * @return Возвращает список типов комплектов спектра
     */
    public ArrayList getSpektrList(){
       GetData t = new GetData("Spektr_Blocks",MySqlHost);
       HashMap usl= new HashMap();
       usl.put("Sort", "Type");
       ArrayList result=t.getArrayDistinct(usl, "Type");
       //ArrayList result= new <String>ArrayList(temp);
       result.add("Все");
       t.CloseDB();
       return result;
   }
   //Получаем с БД список частот и позиций для данного фильтра

    /**
     *
     * @param Type Тип фильтра
     * @return Список частот и позиций фильтра Список ArrrayList внутри HashMap 
     */
   public ArrayList getFreqList(String Type){
      GetData t = new GetData("Spektr_Blocks",MySqlHost);
       HashMap usl= new HashMap();
       usl.put("Sort", "0");
        if (!Type.equals("Все")){ 
            usl.put("Type", Type);
        }
       Vector Fields = new Vector();
       Fields.addElement("Freq");
       Fields.addElement("Position");
       Vector temp=t.getArray(usl, Fields);
       t.CloseDB();
       ArrayList result= new ArrayList(temp);
       return result;
   }
  
    /**
     *
     * 
     * @param data - Данные на резонатор ПСИ в соотвествии с FieldsPSI
     * @return Возвращает массив String с результатами разделения резонаторов по группам настройки и ТЧХ
     */
    public static String[] getBlockGroup(HashMap data){
       String[] result = new String[2];
        if (data.get("Filtr_Freq")!=null){
          result[0]=getGroupF(data.get("Filtr_Freq").toString());
        }
        else {
           result[0]="Не определено"; 
        }
        if (data.get("Fmax")!=null & data.get("Fmin")!=null){
         result[1]=getGroupTCH(data.get("Fmax").toString(),data.get("Fmin").toString());
        }
        else {
            result[1]="Не определено";
        }
       return result;
   }


}
/**
 * Класс для данных групп комплектовки
 * @author dima
 */
final class PrioritetGroup{
  private int Prioritet;
  private String BeginFGroup;
  private String BeginTCHGroup;
  private String EndFGroup;
  private String EndTCHGroup;
  
  public PrioritetGroup(int Prior,String F1, String TCH1, String F2, String TCH2){
      set(Prior,F1,TCH1,F2,TCH2);
  }
  public int getPrioritet(){
      return Prioritet;
  }
  /**
   * 
   * @return возвращает начальные группы комплетктовки 
   */
  public String[] getBegin(){
      String[] result= new String[2];
      result[0]=BeginFGroup;
      result[1]=BeginTCHGroup;
      return result;
  }
  /**
   * 
   * @return Возвращает конечные группы комплектовки
   */
  public String[] getEnd(){
     String[] result= new String[2];
      result[0]=EndFGroup;
      result[1]=EndTCHGroup;
      return result;
  }
  /**
   * 
   * @param Prior Приоритет группы 
   * @param F1 -  Группа точности настройки из которой берут
   * @param TCH1 - Группа ТЧХ из которой берут
   * @param F2 - Группа точности настройки откуда комплектуют
   * @param TCH2  - Группа ТЧХ их которой комплектуют
   */
  public void set(int Prior,String F1, String TCH1, String F2, String TCH2){
      Prioritet=Prior;
      BeginFGroup=F1;
      BeginTCHGroup=TCH1;
      EndFGroup=F2;
      EndTCHGroup=TCH2;
  }
   
}
class PrioritetList{
    private ArrayList list;
    
    public PrioritetList(){
         list= new ArrayList();
         /*list.add(new PrioritetGroup(1,"I","Б","II","А"));
         list.add(new PrioritetGroup(2,"IV","Б","III","А"));
         list.add(new PrioritetGroup(3,"I","А","II","Б"));
         list.add(new PrioritetGroup(4,"I","А","II","А"));
         list.add(new PrioritetGroup(5,"IV","А","III","Б"));
         list.add(new PrioritetGroup(6,"IV","А","III","А"));
         list.add(new PrioritetGroup(7,"II","Б","III","А"));
         list.add(new PrioritetGroup(8,"II","Б","II","А"));
         list.add(new PrioritetGroup(9,"III","Б","II","А"));
         list.add(new PrioritetGroup(10,"III","Б","III","А"));
         list.add(new PrioritetGroup(11,"II","А","III","А"));
         list.add(new PrioritetGroup(12,"II","А","II","А"));
         list.add(new PrioritetGroup(13,"III","А","II","А"));
         list.add(new PrioritetGroup(14,"III","А","III","А"));
        */ 
        
         list.add(new PrioritetGroup(1,"I","А","II","А"));
         list.add(new PrioritetGroup(2,"IV","А","III","А"));
         list.add(new PrioritetGroup(3,"II","А","III","А"));
         list.add(new PrioritetGroup(4,"II","А","II","А"));
         list.add(new PrioritetGroup(5,"III","А","II","А"));
         list.add(new PrioritetGroup(6,"III","А","III","А"));
         list.add(new PrioritetGroup(7,"I","А","II","Б"));
         list.add(new PrioritetGroup(8,"IV","А","III","Б"));
          list.add(new PrioritetGroup(9,"I","Б","II","А"));
         list.add(new PrioritetGroup(10,"IV","Б","III","А"));
         list.add(new PrioritetGroup(11,"II","Б","III","А"));
         list.add(new PrioritetGroup(12,"II","Б","II","А"));
         list.add(new PrioritetGroup(13,"III","Б","II","А"));
         list.add(new PrioritetGroup(14,"III","Б","III","А"));
         
         
         
         
         
         
    }
    
    public ArrayList get(){
        return list;
    }
}
