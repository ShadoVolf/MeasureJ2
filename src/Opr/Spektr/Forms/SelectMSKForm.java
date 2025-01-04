/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr.Forms;


import Opr.Select.Form.SelectFrame;
import Opr.Spektr.Data;
import Opr.Spektr.Komplekt;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import measurej2.MeasureJ2;
import measurej2.Utils.FormUtility;

/**
 *
 * @author dima
 */
public class SelectMSKForm extends javax.swing.JFrame {
private static  SelectFrame SelFrame;
private static addMskFrame AddMsk;
private static View_Msk_Archive Archive;
private static ViewDataFrame viewData;
private static SpektrOptionsFrame S_options;
private static FreqViewFrame viewFreq;
private static KomplektFrame komplekt;
private static LoadSpektrKomplektForm IDFrame;
private DefaultListModel <String> dlm;
private Komplekt KomplektData;
private ArrayList Search_list;
private int Search_ind=0;
private ArrayList NomList;
private ArrayList Msk_Data_List;
    /**
     * Creates new form SelectMSKForm
     * @param Selframe
     */
    public SelectMSKForm(SelectFrame Selframe) {
        SelFrame=Selframe;  
        initComponents();
        UpdateMSKList(null,null, false);
        typeCmb.removeAllItems();
        Data t= new Data();
       ArrayList filtrType=t.getSpektrList();
        ((JLabel)typeCmb.getRenderer()).setHorizontalAlignment(JLabel.CENTER);
        typeCmb.setModel(new DefaultComboBoxModel<>((String[]) filtrType.toArray(new String[0])));
        typeCmb.setSelectedIndex(15);
        WorkButton.setVisible(false);
        WorkButton1.setVisible(false);
    }

    /**
     * Получает список МСК и счетчик МСК/Блоков/Номиналов для заданного занчения типа комплекта и частоты
     * @param Type Тип комплекта
     * @param freq Номинальная частота 
     * @param Test 
     */
    public void UpdateMSKList(String Type, String freq, boolean Test){
      Data d = new Data();
      ArrayList data= d.LoadMSKList(Type,freq,ShowBlank.isSelected(), Test);
      Msk_Data_List = data;
      HashMap Count=d.getCount();
      NomList=d.getNominalList();
      dlm= new DefaultListModel();
      MskView.setModel(dlm);
      dlm.addAll(data);
      MskCount_edt.setText(Count.get("MSK").toString());
      ResCount_edt.setText(Count.get("Resonator").toString());
      NomCount_edt.setText(Count.get("Nominal").toString());

  }
    /**
     * Обновляет лист МСК спектр с учетом выбранного фильтра
     * @param Test
     */
 public void UpdateMSKList(boolean Test){
     if (!typeCmb.getSelectedItem().toString().equals("Все")){
         UpdateMSKList(typeCmb.getSelectedItem().toString(),null, Test);  
         
       }
       else {
           UpdateMSKList(null,null, Test);
        
       }
 }
 /**
  * Поиск номера мск
  */
 private void SearchMsk(){
    String Search_Str = Search_EDT.getText();
    if (!Search_Str.isBlank()){
        Search_list = (ArrayList) FormUtility.findElementsContainingString(MskView, Search_Str);
        if (Search_list!=null){
          MskView.setSelectedValue(Search_list.get(0).toString(), true);
          Search_ind=0;  
          if (Search_list.size()>1){
              SearchRight.setEnabled(true);
              SearchLeft.setEnabled(false);    
          }
          else {
              SearchRight.setEnabled(false);
              SearchLeft.setEnabled(false); 
          }
        }
    }
     
 }
    /**
     *Добавляет Текст лога
     * @param Text
     */
    public void AppendLogText(String Text){
        LogText.append(Text+"\n");
    }

    /**
     *
     * @return Возвращает значение поля edtSerialN
     */
    public String getSerialN(){
        return edtSerialN.getText();
    }

    /**
     *
     * @param ID Устанавливает значение поля edtID
     */
    public void setID(String ID){
        edtID.setText(ID);
    }

    /**
     *Добавляет данные на комплект в форму
     * @param data  Комплект фильтра
     */
    public void LoadKomplektData(Komplekt data){
        KomplektData=data;
        Komplekt_edt.setText(String.valueOf(KomplektData.getType()));
        edtID.setText(KomplektData.getID());
        if (KomplektData.getSerial()!=null){
            edtSerialN.setText(KomplektData.getSerial());
        }
        AppendLogText("Загружены данные комплекта ID "+ KomplektData.getID());
        AppendLogText("Серийный номер фильтра "+ KomplektData.getSerial());
        AppendLogText("Тип комплекта  "+ String.valueOf(KomplektData.getType()));
        ArrayList EmptPos = KomplektData.getEmptyPos();
        if (!EmptPos.isEmpty()){
           AppendLogText("Найдены пустые позиции в комплекте "+String.valueOf(EmptPos.size()));
           AppendLogText("Позиция    Частота     В наличии шт.");  
           WorkButton1.setVisible(true);
           for (Object row:EmptPos){
               HashMap temp = (HashMap)row;
               Data t = new Data();
               Double count = t.getNominalCount(String.valueOf(KomplektData.getType()), temp.get("Freq").toString());
               AppendLogText("     "+temp.get("Position").toString()+"        "+temp.get("Freq").toString()+"     "+String.valueOf(count)+"  шт.");
             
           }
        }
    }
     /**
     *Открытие формы добавления данных в МСК 
     */
   private void OpenMskView(){
       if (MskView.getSelectedValue()!=null){
        String[] temp=MskView.getSelectedValue().split(" ");
        OpenMskView(temp[0]);
       }    
   }
   /**
    * Открытие формы добавления данных в МСК
    * @param Msk 
    */
   public void OpenMskView(String Msk){
       if (!Msk.isBlank()){
           Data t = new Data();
          viewData= new ViewDataFrame(this,t.LoadMSKData(Msk),Msk); 
          Image image;
           try {
                 image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
                    viewData.setIconImage(image);
             } catch (IOException ex) {
            
             }
             viewData.setLocationRelativeTo(null);
              viewData.setVisible(true);
       }
   }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        closeButton = new javax.swing.JButton();
        delButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        MskView = new javax.swing.JList<>();
        deleteMskButton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        LogText = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        viewKomplekt = new javax.swing.JButton();
        openDataButton = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        MskCount_edt = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        ResCount_edt = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        NomCount_edt = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        typeCmb = new javax.swing.JComboBox<>();
        viewF_Button = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        edtID = new javax.swing.JTextField();
        LoadSpektrKomplekt_Button = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        NewFiltrID_button = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        optButton = new javax.swing.JButton();
        Komplekt_edt = new javax.swing.JLabel();
        WorkButton = new javax.swing.JButton();
        edtSerialN = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        switch_Button = new javax.swing.JButton();
        Search_EDT = new javax.swing.JTextField();
        SearchButton = new javax.swing.JButton();
        SearchLeft = new javax.swing.JButton();
        SearchRight = new javax.swing.JButton();
        WorkButton1 = new javax.swing.JButton();
        ShowBlank = new javax.swing.JCheckBox();
        Write_To_MSK_Button = new javax.swing.JButton();
        Write_To_MSK_Cancel_Button1 = new javax.swing.JButton();
        clearDataList_Button = new javax.swing.JButton();
        Code_View = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        view_msk_archive_button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        saveButton.setBackground(new java.awt.Color(255, 255, 255));
        saveButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/icons8-сохранить-50.png"))); // NOI18N
        saveButton.setToolTipText("Сохранить фильтр");
        saveButton.setBorderPainted(false);
        saveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveButtonActionPerformed(evt);
            }
        });

        closeButton.setBackground(new java.awt.Color(255, 255, 255));
        closeButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/icons8-закрыть-панель-50.png"))); // NOI18N
        closeButton.setToolTipText("Закрыть");
        closeButton.setBorderPainted(false);
        closeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeButtonActionPerformed(evt);
            }
        });

        delButton.setBackground(new java.awt.Color(255, 255, 255));
        delButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/clear48.png"))); // NOI18N
        delButton.setToolTipText("Удалить фильтр");
        delButton.setBorderPainted(false);
        delButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delButtonActionPerformed(evt);
            }
        });

        MskView.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        MskView.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MskViewMouseClicked(evt);
            }
        });
        MskView.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
                MskViewCaretPositionChanged(evt);
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
            }
        });
        MskView.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MskViewKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                MskViewKeyTyped(evt);
            }
        });
        MskView.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                MskViewValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(MskView);

        deleteMskButton.setBackground(new java.awt.Color(255, 255, 255));
        deleteMskButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/icons8-минус-32.png"))); // NOI18N
        deleteMskButton.setToolTipText("Удалить МСК");
        deleteMskButton.setBorderPainted(false);
        deleteMskButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteMskButtonActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/icons8-добавить-30.png"))); // NOI18N
        jButton1.setToolTipText("Добавить МСК");
        jButton1.setBorderPainted(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Список доступных МСК");

        LogText.setColumns(20);
        LogText.setRows(5);
        jScrollPane3.setViewportView(LogText);

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel4.setText("Доступно ");

        viewKomplekt.setBackground(new java.awt.Color(255, 255, 255));
        viewKomplekt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/Таблица_40.png"))); // NOI18N
        viewKomplekt.setToolTipText("Таблица комплектовки");
        viewKomplekt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        viewKomplekt.setBorderPainted(false);
        viewKomplekt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewKomplektActionPerformed(evt);
            }
        });

        openDataButton.setBackground(new java.awt.Color(255, 255, 255));
        openDataButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/Комплектация_40.png"))); // NOI18N
        openDataButton.setToolTipText("Данные МСК");
        openDataButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        openDataButton.setBorderPainted(false);
        openDataButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                openDataButtonActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel5.setText("Лог процесса");

        MskCount_edt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        MskCount_edt.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(204, 204, 255)));
        MskCount_edt.setFocusable(false);
        MskCount_edt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setText("Резонаторов");

        ResCount_edt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ResCount_edt.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(204, 204, 255)));
        ResCount_edt.setFocusable(false);
        ResCount_edt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8.setText("Номиналов");

        NomCount_edt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NomCount_edt.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(204, 204, 255)));
        NomCount_edt.setFocusable(false);
        NomCount_edt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setText("Номер фильтра");

        typeCmb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                typeCmbActionPerformed(evt);
            }
        });

        viewF_Button.setBackground(new java.awt.Color(255, 255, 255));
        viewF_Button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/Список_20.png"))); // NOI18N
        viewF_Button.setToolTipText("Список частот");
        viewF_Button.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        viewF_Button.setBorderPainted(false);
        viewF_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewF_ButtonActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel11.setText("ID фильтра");

        edtID.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        LoadSpektrKomplekt_Button.setBackground(new java.awt.Color(255, 255, 255));
        LoadSpektrKomplekt_Button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/icons8-содержание-32.png"))); // NOI18N
        LoadSpektrKomplekt_Button.setBorderPainted(false);
        LoadSpektrKomplekt_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoadSpektrKomplekt_ButtonActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel12.setText("МСК");

        NewFiltrID_button.setBackground(new java.awt.Color(255, 255, 255));
        NewFiltrID_button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/New_40.png"))); // NOI18N
        NewFiltrID_button.setToolTipText("Новый фильтр");
        NewFiltrID_button.setBorderPainted(false);
        NewFiltrID_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewFiltrID_buttonActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel13.setText("Комплект");

        optButton.setBackground(new java.awt.Color(255, 255, 255));
        optButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/icons8-options-60.png"))); // NOI18N
        optButton.setToolTipText("настройки");
        optButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        optButton.setBorderPainted(false);
        optButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optButtonActionPerformed(evt);
            }
        });

        Komplekt_edt.setBackground(new java.awt.Color(255, 255, 255));
        Komplekt_edt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Komplekt_edt.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(102, 204, 255), 1, true));
        Komplekt_edt.setFocusable(false);
        Komplekt_edt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        WorkButton.setBackground(new java.awt.Color(255, 255, 255));
        WorkButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/Play48.png"))); // NOI18N
        WorkButton.setToolTipText("Подборка блоков");
        WorkButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        WorkButton.setBorderPainted(false);
        WorkButton.setName(""); // NOI18N
        WorkButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WorkButtonActionPerformed(evt);
            }
        });

        edtSerialN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                edtSerialNActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel1.setText("Серийный номер");

        switch_Button.setBackground(new java.awt.Color(255, 255, 255));
        switch_Button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/switch48.png"))); // NOI18N
        switch_Button.setToolTipText("Обновить список");
        switch_Button.setBorderPainted(false);
        switch_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                switch_ButtonActionPerformed(evt);
            }
        });

        Search_EDT.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        Search_EDT.setActionCommand("<Not Set>");
        Search_EDT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Search_EDTActionPerformed(evt);
            }
        });
        Search_EDT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Search_EDTKeyPressed(evt);
            }
        });

        SearchButton.setBackground(new java.awt.Color(255, 255, 255));
        SearchButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/icons8-search-48.png"))); // NOI18N
        SearchButton.setToolTipText("Поиск МСК");
        SearchButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        SearchButton.setBorderPainted(false);
        SearchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchButtonActionPerformed(evt);
            }
        });

        SearchLeft.setBackground(new java.awt.Color(255, 255, 255));
        SearchLeft.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/icons8-arrow-30_Left.png"))); // NOI18N
        SearchLeft.setToolTipText("Предыдущая МСК");
        SearchLeft.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        SearchLeft.setBorderPainted(false);
        SearchLeft.setDisabledIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/red-arrow-left-30.png"))); // NOI18N
        SearchLeft.setEnabled(false);
        SearchLeft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchLeftActionPerformed(evt);
            }
        });

        SearchRight.setBackground(new java.awt.Color(255, 255, 255));
        SearchRight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/icons8-arrow-30.png"))); // NOI18N
        SearchRight.setToolTipText("Следующая МСК");
        SearchRight.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        SearchRight.setBorderPainted(false);
        SearchRight.setDisabledIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/red-arrow-right-30.png"))); // NOI18N
        SearchRight.setEnabled(false);
        SearchRight.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchRightActionPerformed(evt);
            }
        });

        WorkButton1.setBackground(new java.awt.Color(255, 255, 255));
        WorkButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/repeat_50_color.png"))); // NOI18N
        WorkButton1.setToolTipText("Повторная подборка блоков");
        WorkButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        WorkButton1.setBorderPainted(false);
        WorkButton1.setName(""); // NOI18N
        WorkButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WorkButton1ActionPerformed(evt);
            }
        });

        ShowBlank.setToolTipText("Отображать пустые МСК");
        ShowBlank.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ShowBlankActionPerformed(evt);
            }
        });

        Write_To_MSK_Button.setBackground(new java.awt.Color(255, 255, 255));
        Write_To_MSK_Button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/export_database_icon_211954.png"))); // NOI18N
        Write_To_MSK_Button.setToolTipText("Списать номера блоков в RQ");
        Write_To_MSK_Button.setBorderPainted(false);
        Write_To_MSK_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Write_To_MSK_ButtonActionPerformed(evt);
            }
        });

        Write_To_MSK_Cancel_Button1.setBackground(new java.awt.Color(255, 255, 255));
        Write_To_MSK_Cancel_Button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/removethedatabase_theapplication_delet_3361.png"))); // NOI18N
        Write_To_MSK_Cancel_Button1.setToolTipText("Отменить списание блоков в RQ");
        Write_To_MSK_Cancel_Button1.setBorderPainted(false);
        Write_To_MSK_Cancel_Button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Write_To_MSK_Cancel_Button1ActionPerformed(evt);
            }
        });

        clearDataList_Button.setBackground(new java.awt.Color(255, 255, 255));
        clearDataList_Button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/clear-40.png"))); // NOI18N
        clearDataList_Button.setToolTipText("Проверка всех МСК.");
        clearDataList_Button.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        clearDataList_Button.setBorderPainted(false);
        clearDataList_Button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearDataList_ButtonActionPerformed(evt);
            }
        });

        Code_View.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Code_View.setBorder(null);

        jLabel7.setText("Код");

        view_msk_archive_button.setBackground(new java.awt.Color(255, 255, 255));
        view_msk_archive_button.setIcon(new javax.swing.ImageIcon(getClass().getResource("/measurej2/Images/Icons/Archive_48.png"))); // NOI18N
        view_msk_archive_button.setToolTipText("Архив МСК");
        view_msk_archive_button.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 102)));
        view_msk_archive_button.setBorderPainted(false);
        view_msk_archive_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                view_msk_archive_buttonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(51, 51, 51)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(ShowBlank))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(deleteMskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(80, 80, 80)
                                        .addComponent(jLabel13)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Komplekt_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(openDataButton, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(switch_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(clearDataList_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(Code_View, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(view_msk_archive_button, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(29, 29, 29)
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(edtID, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 94, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(viewF_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(19, 19, 19))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(WorkButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(WorkButton, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(79, 79, 79)
                                        .addComponent(NewFiltrID_button, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(16, 16, 16))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(LoadSpektrKomplekt_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(180, 180, 180)
                                        .addComponent(edtSerialN))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(224, 224, 224)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel12)
                                            .addComponent(MskCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel6)
                                            .addComponent(ResCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel8)
                                            .addComponent(NomCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel10)
                                            .addComponent(typeCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(27, 27, 27)))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(135, 135, 135)
                        .addComponent(jLabel5)
                        .addGap(137, 137, 137))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Write_To_MSK_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Write_To_MSK_Cancel_Button1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(SearchLeft)
                        .addGap(79, 79, 79)
                        .addComponent(SearchRight))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Search_EDT, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SearchButton)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(optButton, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(179, 179, 179)
                .addComponent(viewKomplekt, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(delButton, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(closeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(edtID, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LoadSpektrKomplekt_Button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(edtSerialN))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(ShowBlank))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(deleteMskButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Code_View, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(view_msk_archive_button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(clearDataList_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(openDataButton, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(switch_Button)
                                .addGap(6, 6, 6))
                            .addComponent(jScrollPane1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(SearchLeft, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(SearchRight, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(SearchButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(Search_EDT, javax.swing.GroupLayout.Alignment.TRAILING))))
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel13)
                                    .addComponent(Komplekt_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(MskCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(8, 8, 8)
                                        .addComponent(jLabel6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(ResCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(NomCount_edt, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(44, 44, 44)
                                        .addComponent(jLabel10)
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(typeCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(viewF_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 169, Short.MAX_VALUE)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(WorkButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(NewFiltrID_button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(WorkButton, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(Write_To_MSK_Cancel_Button1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Write_To_MSK_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(closeButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(viewKomplekt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(delButton, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(optButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(11, 11, 11))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(22, 22, 22))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveButtonActionPerformed
     SaveKomplekt_();
    }//GEN-LAST:event_saveButtonActionPerformed
public void SaveKomplekt_(){
   KomplektData.addSerial(getSerialN());
        if (KomplektData.Save()){
            AppendLogText("Комплект тип "+String.valueOf(KomplektData.getType())+" ID "+String.valueOf(KomplektData.getID())+ " Сохранен");
            setID(KomplektData.getID());
            UpdateMSKList(typeCmb.getSelectedItem().toString(),null, false); 
            write_msk_rq();// Списываем МСК
            
        } 
}
/**
 * Списываем МСК
 */
private void write_msk_rq(){
   // Выводим этот список в лог
            AppendLogText("Список МСК "); 
             WriteMSKList_toLog(KomplektData.getMskList());
            AppendLogText("Списание блоков МСК...");
            WriteMSKList_toLog(KomplektData.Bloks_To_RQ());
            Data wr_M = new Data();
            HashMap Msk_List =wr_M.Test_MSK_RQ(KomplektData.getMskList()); //Проверяем МСК и списываем их
            if (!Msk_List.isEmpty()){
             Iterator it1 = Msk_List.entrySet().iterator();
                while(it1.hasNext()){
                       Map.Entry msk_en= (Map.Entry)it1.next();
                         if ((Boolean)msk_en.getValue()){
                              AppendLogText("МСК  "+msk_en.getKey().toString()+" ...... Списана в архив");
                         }
                     }
            }
            else {
                AppendLogText("Законченные МСК отсутсвуют ");
            }
}
/**
 * Выводим список мск в лог
 * @param MSKList 
 */
private void WriteMSKList_toLog(HashMap MSKList){
             Iterator it1 = MSKList.entrySet().iterator();
             AppendLogText("МСК         Количество шт.");
            while(it1.hasNext()){
                Map.Entry msk_en= (Map.Entry)it1.next();
                HashMap msk=(HashMap)msk_en.getValue();
                float temp =Float.parseFloat(msk.get("Count").toString());
                AppendLogText(msk.get("MSK").toString()+" ......"+String.valueOf(Math.round(temp)));  
           }
}
/**
 * Отмена списания в RQ
     * @param MskList - список мск комплетка
     * @param ID - номер ID комплекта
 */
public void CancelWriteRQ(HashMap MskList, String ID){
    AppendLogText("Отмена списывание блоков комплект № "+ID);
    KomplektData.Bloks_To_RQ_Cancel(); // отменяем списание блоков
    Data wr_M = new Data();
            HashMap Msk_List =wr_M.Cancel_Close_MSK_RQ(MskList); //Отменяем списание МСК
            Iterator it1 = Msk_List.entrySet().iterator();
            while(it1.hasNext()){
                Map.Entry msk_en= (Map.Entry)it1.next();
                if ((Boolean)msk_en.getValue()){
                    AppendLogText("МСК  "+msk_en.getKey().toString()+" ...... Востановлена");
                }
            } 

    AppendLogText("Отмена завершена");
}
    
    private void closeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeButtonActionPerformed
        SelFrame.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_closeButtonActionPerformed

    private void delButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delButtonActionPerformed
     if (KomplektData!=null){
         if (KomplektData.getID()!=null){
             Data t = new Data();
             t.deleteSpektrKomplekt(KomplektData.getID()); 
             AppendLogText("Удалены данные комплекта ID "+ KomplektData.getID()); 
         }
         else {
               KomplektData.Delete();
               AppendLogText("Удалены данные комплекта"); 
         } 
      edtID.setText("");
      Komplekt_edt.setText("");
      edtSerialN.setText("");
     }
    }//GEN-LAST:event_delButtonActionPerformed

    private void MskViewValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_MskViewValueChanged
      Data d = new Data();
      String temp=MskView.getSelectedValue();
      int index = Msk_Data_List.indexOf(temp);
      if (index!=-1){
          if (temp.contains("*")){
              String[] temp_ar=MskView.getSelectedValue().split(" ");
              String Nominal_code = d.getNominalCode(temp_ar[0]);
              Code_View.setText(Nominal_code);
 
          }
          
      }   
    
    }//GEN-LAST:event_MskViewValueChanged

    private void deleteMskButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteMskButtonActionPerformed
           String temp=MskView.getSelectedValue();
           String[] data=temp.split(" ");
           Data t = new Data();
           t.deleteMSK(data[0]);
           UpdateMSKList(null,null, false);

    }//GEN-LAST:event_deleteMskButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       AddMsk= new addMskFrame(this);
                 
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             AddMsk.setIconImage(image);
        } catch (IOException ex) {
            
        }
       AddMsk.setLocationRelativeTo(null);
       AddMsk.setVisible(true);
   
    }//GEN-LAST:event_jButton1ActionPerformed

    private void viewKomplektActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewKomplektActionPerformed
     if (KomplektData!=null){
        if (!KomplektData.getBloks().isEmpty()){
        komplekt= new KomplektFrame(this,KomplektData);
                 
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             komplekt.setIconImage(image);
        } catch (IOException ex) {
            
        }
       komplekt.setLocationRelativeTo(null);
       komplekt.setVisible(true);
       
     }
     }
    }//GEN-LAST:event_viewKomplektActionPerformed

    private void openDataButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openDataButtonActionPerformed
       OpenMskView();
    }//GEN-LAST:event_openDataButtonActionPerformed

    private void viewF_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewF_ButtonActionPerformed
        Data t = new Data();
        viewFreq = new FreqViewFrame(this,t.getFreqList(typeCmb.getSelectedItem().toString()),typeCmb.getSelectedItem().toString());
        Image image;
           try {
                 image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
                    viewFreq.setIconImage(image);
             } catch (IOException ex) {
            
             }
             viewFreq.setLocationRelativeTo(null);
              viewFreq.setVisible(true);
    }//GEN-LAST:event_viewF_ButtonActionPerformed

    private void LoadSpektrKomplekt_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoadSpektrKomplekt_ButtonActionPerformed
      IDFrame = new LoadSpektrKomplektForm(this);
        Image image;
           try {
                 image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
                    IDFrame.setIconImage(image);
             } catch (IOException ex) {
            
             }
             IDFrame.setLocationRelativeTo(null);
              IDFrame.setVisible(true);
    }//GEN-LAST:event_LoadSpektrKomplekt_ButtonActionPerformed

    private void NewFiltrID_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewFiltrID_buttonActionPerformed
         if (!typeCmb.getSelectedItem().toString().equals("Все")){
         UpdateMSKList(typeCmb.getSelectedItem().toString(),null, false);  
         Komplekt_edt.setText(typeCmb.getSelectedItem().toString());
         KomplektData= new Komplekt(Integer.parseInt(typeCmb.getSelectedItem().toString()));
         WorkButton.setVisible(true);
         LogText.setText("");
         AppendLogText("Создан новый комплект ");
         AppendLogText("Тип комплекта - "+Komplekt_edt.getText());
       }
       else {
           UpdateMSKList(null,null, false);
           Komplekt_edt.setText("--");
       }
    }//GEN-LAST:event_NewFiltrID_buttonActionPerformed

    private void optButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optButtonActionPerformed
          S_options= new SpektrOptionsFrame();
                 
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             S_options.setIconImage(image);
        } catch (IOException ex) {
            
        }
       S_options.setLocationRelativeTo(null);
       S_options.setVisible(true);
    }//GEN-LAST:event_optButtonActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        SelFrame.setVisible(true);
    }//GEN-LAST:event_formWindowClosed

    private void typeCmbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_typeCmbActionPerformed
       UpdateMSKList(false);
        
    }//GEN-LAST:event_typeCmbActionPerformed

    private void MskViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MskViewMouseClicked
     OpenMskView();
    }//GEN-LAST:event_MskViewMouseClicked

    private void edtSerialNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_edtSerialNActionPerformed
        
        KomplektData.addSerial(edtSerialN.getText());
    }//GEN-LAST:event_edtSerialNActionPerformed

    private void switch_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_switch_ButtonActionPerformed
     UpdateMSKList(false);
     AppendLogText("Список МСК обновлен"); 
    }//GEN-LAST:event_switch_ButtonActionPerformed

    private void SearchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchButtonActionPerformed
      SearchMsk(); 
    }//GEN-LAST:event_SearchButtonActionPerformed

    private void SearchLeftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchLeftActionPerformed
        Search_ind--;
        MskView.setSelectedValue(Search_list.get(Search_ind).toString(), true);
        SearchRight.setEnabled(true);
        if (Search_ind-1<0){
         SearchLeft.setEnabled(false);
        }
    }//GEN-LAST:event_SearchLeftActionPerformed

    private void SearchRightActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchRightActionPerformed
       Search_ind++;
        MskView.setSelectedValue(Search_list.get(Search_ind).toString(), true);
        SearchLeft.setEnabled(true);
        if (Search_ind+1>=Search_list.size()){
         SearchRight.setEnabled(false);
        }
    }//GEN-LAST:event_SearchRightActionPerformed

    private void WorkButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WorkButtonActionPerformed
         AppendLogText("Запущен подбор блоков для комплекта...");
        WorkButton1.setVisible(false);
       int NomCount=Integer.parseInt(NomCount_edt.getText());
       if (KomplektData.getNominalCount()>=NomCount){  // Проверяем количество доступных номиналов
           String temp=String.valueOf(KomplektData.getNominalCount()-Integer.parseInt(NomCount_edt.getText()));
          AppendLogText("Отсутсвует номиналов - "+temp); 
    
          ArrayList nom=Data.testNominals(KomplektData.getFreqList(), NomList); // Проверяем какие номиналы отсуствуют
          if (nom!=null){                                 
              if (!nom.isEmpty()){
                  Iterator it=nom.iterator();
                  while (it.hasNext()){
                     AppendLogText(it.next().toString());   // Выводим данные в лог.
                  }
              }
          }
          Iterator nom_it= NomList.iterator();
          while (nom_it.hasNext()){  // Перебираем все доступные номинальные частоты
              String Nom=nom_it.next().toString();// Текущий номинал
              makeBlock(Komplekt_edt.getText(),Nom);
            
              
          }
          
          
       }
     AppendLogText("Комплектовка завершена...");
     WorkButton.setVisible(false);
    }//GEN-LAST:event_WorkButtonActionPerformed

    private void WorkButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WorkButton1ActionPerformed
       //Повторная подборка блоков в комплект
       AppendLogText("Запущен подбор блоков для комплекта...");
       ArrayList EmptPos = KomplektData.getEmptyPos();
       for (Object row: EmptPos){
           HashMap temp = (HashMap)row;
           String Nom=temp.get("Freq").toString();
           makeBlock(String.valueOf(KomplektData.getType()),Nom);
    
       }
     AppendLogText("Комплектовка завершена...");
     WorkButton1.setVisible(false);
    }//GEN-LAST:event_WorkButton1ActionPerformed
/**
 * Списывает МСК с текущего комплетка
 * @param evt 
 */
    private void Write_To_MSK_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Write_To_MSK_ButtonActionPerformed
       if (!KomplektData.getID().equals("0")){
           write_msk_rq(); 
       }
       
    }//GEN-LAST:event_Write_To_MSK_ButtonActionPerformed
/**
 * Отмена списывания блоков и мск
 * @param evt 
 */
    private void Write_To_MSK_Cancel_Button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Write_To_MSK_Cancel_Button1ActionPerformed
       if (!KomplektData.getID().equals("0")){
           CancelWriteRQ(KomplektData.getMskList(), KomplektData.getID());
       } 
    }//GEN-LAST:event_Write_To_MSK_Cancel_Button1ActionPerformed

    private void ShowBlankActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ShowBlankActionPerformed
        UpdateMSKList(null,null, false);
    }//GEN-LAST:event_ShowBlankActionPerformed

    private void Search_EDTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Search_EDTActionPerformed
         SearchMsk();
         MskView.requestFocusInWindow();
    }//GEN-LAST:event_Search_EDTActionPerformed

    private void Search_EDTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Search_EDTKeyPressed
        
    }//GEN-LAST:event_Search_EDTKeyPressed

    private void MskViewKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MskViewKeyTyped

        
    }//GEN-LAST:event_MskViewKeyTyped

    private void MskViewKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MskViewKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
             OpenMskView();
        }
    }//GEN-LAST:event_MskViewKeyPressed

    private void clearDataList_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearDataList_ButtonActionPerformed
       UpdateMSKList(true);
    }//GEN-LAST:event_clearDataList_ButtonActionPerformed

    private void MskViewCaretPositionChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_MskViewCaretPositionChanged
       
    }//GEN-LAST:event_MskViewCaretPositionChanged

    private void view_msk_archive_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_view_msk_archive_buttonActionPerformed
   
        Archive= new View_Msk_Archive();
                 
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             Archive.setIconImage(image);
        } catch (IOException ex) {
            
        }
       Archive.setLocationRelativeTo(null);
       Archive.setVisible(true);

    }//GEN-LAST:event_view_msk_archive_buttonActionPerformed
  /**
   * Подбор резонаторов для блока с определенным номиналом
   * @param KomplektType  тип фильтра
   * @param nominal номинал блока
   */
    private void makeBlock(String KomplektType, String nominal){
        Data t= new Data();
        MSK.PSI.Data dat= new MSK.PSI.Data ();
        int Count=0;
         ArrayList Blok_temp=t.getJoinBloks(KomplektType,nominal);
           AppendLogText(String.valueOf(Count+1)+": Номера блоков   "+nominal);
              Count++;
              if (Blok_temp.size()>1){ 
              HashMap res=(HashMap)Blok_temp.get(0);   
             
              if (!res.isEmpty()){                  //Добавляем данные в ЛОГ
                String Msk=dat.getMskfromMarker(res.get("N").toString());  // Получаем реальный номер МСК
                AppendLogText("1: "+res.get("N").toString()+"  МСК "+Msk);
                res.put("MSK", Msk);                                        //Заменяем номер МСК в данных
                String MskNote = dat.getMskNote(Msk);
                res.put("Note", MskNote);
              }
              else {
                 AppendLogText("1: -------  МСК --------"); 
              }
              
                res=(HashMap)Blok_temp.get(1);
                if (!res.isEmpty()){
                    String Msk=dat.getMskfromMarker(res.get("N").toString()); // Получаем реальный номер МСК
                   AppendLogText("2: "+res.get("N").toString()+"  МСК "+Msk); 
                   res.put("MSK", Msk);    //Заменяем номер МСК в данных
                   String MskNote = dat.getMskNote(Msk);
                    res.put("Note", MskNote);
                }
                else {
                   AppendLogText("2: -------  МСК --------");  
                }
                KomplektData.addBlokData(Blok_temp, nominal); // Добавляем данные в комплект
              }
              else {
                 AppendLogText("Номера не найдены");  
              }
        
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SelectMSKForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SelectMSKForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SelectMSKForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SelectMSKForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Code_View;
    private javax.swing.JLabel Komplekt_edt;
    private javax.swing.JButton LoadSpektrKomplekt_Button;
    private javax.swing.JTextArea LogText;
    private javax.swing.JLabel MskCount_edt;
    private javax.swing.JList<String> MskView;
    private javax.swing.JButton NewFiltrID_button;
    private javax.swing.JLabel NomCount_edt;
    private javax.swing.JLabel ResCount_edt;
    private javax.swing.JButton SearchButton;
    private javax.swing.JButton SearchLeft;
    private javax.swing.JButton SearchRight;
    private javax.swing.JTextField Search_EDT;
    private javax.swing.JCheckBox ShowBlank;
    private javax.swing.JButton WorkButton;
    private javax.swing.JButton WorkButton1;
    private javax.swing.JButton Write_To_MSK_Button;
    private javax.swing.JButton Write_To_MSK_Cancel_Button1;
    private javax.swing.JButton clearDataList_Button;
    private javax.swing.JButton closeButton;
    private javax.swing.JButton delButton;
    private javax.swing.JButton deleteMskButton;
    private javax.swing.JTextField edtID;
    private javax.swing.JTextField edtSerialN;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JButton openDataButton;
    private javax.swing.JButton optButton;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton switch_Button;
    private javax.swing.JComboBox<String> typeCmb;
    private javax.swing.JButton viewF_Button;
    private javax.swing.JButton viewKomplekt;
    private javax.swing.JButton view_msk_archive_button;
    // End of variables declaration//GEN-END:variables
}
