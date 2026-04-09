package hahamirror;
//????????????????  ???°§??

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.media.*;
import javax.media.control.FrameGrabbingControl;
import javax.media.control.TrackControl;
import javax.media.format.VideoFormat;
import javax.media.protocol.ContentDescriptor;
import javax.media.protocol.DataSource;
import javax.media.protocol.FileTypeDescriptor;
import javax.media.protocol.SourceCloneable;
import javax.media.util.BufferToImage;
import javax.swing.*;

import jmapps.util.StateHelper;
import com.sun.media.format.AviVideoFormat;


public class Main extends JFrame {


    JPanel jp_select, jp_original, jp_transform, jp_video1, jp_video2;
    //	static JPanel jp_video2;
    JLabel jLabel, jl_SDirectory, jl_VDirectory, jl_SFormat, jl_VFormat;
    JButton btn_capture, btn_pause, btn_screenshot, btn_record, btn_set, btn_SDirectory, btn_VDirectory, btn_sure, btn_cutstop, btn_cutstart, btn_exit;
    JComboBox jBox;
    static JComboBox jb_SFormat, jb_SFormat1;
    static JComboBox jb_VFormat;
    JList jList;
    JFrame setFrame, cutFrame;
    static JTextField jf_SDirectory;
    static JTextField jf_VDirectory;//,"?????ßπ"
    Object[] show = {"????????", "???????", "???????", "????", "???", "???????????"};
    static Object[] sFormat = {"bmp", "png", "jpg", "gif"};
    static Object[] vFormat = {"avi", "rm", "rmvb", "mp4", "mov"};
    private static String SDirectory = System.getProperty("user.dir");//???????
    private static String VDirectory = System.getProperty("user.dir");//????????
    private static String SFormat = "bmp";//??????????
    private static String VFormat = "avi";//???????????
    private static int VFormatIndex;
    public String vfileName = null;

    private static Processor originalProcessor = null;//???????????????
    //	private static DataSource dataSource;//?????
    private static DataSource OutputData = null;//originalprocessor???????
    private static DataSource cloneData = null;//??????????
    private static Processor videoProcessor = null;//?????????
    private static javax.media.Processor captureProcessor;//?????????????
    private static DataSink dataSink = null;//???????????????
    private static StateHelper sh = null;//????????????
    private static Format suitableFormat = new Format(VideoFormat.RGB);//????????????

    private static boolean isStop = false;
    private static AviVideoFormat aviFormat = new AviVideoFormat(VideoFormat.YUV);
    private static String fileTypeDescriptor = FileTypeDescriptor.MSVIDEO;


    //startCapture()   ???????
    public Player player = null;//?????????
    public static Player transPlayer = null;
    private CaptureDeviceInfo deviceInfo = null;   //??????????????ıÙ??????
    private MediaLocator mediaLocator = null;//???????????
    private static Component component = null;
    private static Component component2 = null;
    String str = "vfw:Microsoft WDM Image Capture (Win32):0";    //???????????????????


    //screenshot()  ????
    private Buffer buffer;
    private BufferToImage bufferToImage;
    private Image image;
    private FrameGrabbingControl fgc;
    private static int selectEffect = -1;

    //??????
    public Main() {
        try {
            readObject();
        } catch (Exception ignored) {
            /* ??????ß›?????????? */
        }

        this.setBounds(150, 150, 1200, 555);//(x,y,width,height)
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);


        //??????? ????
        btn_capture = new JButton("????");
        btn_capture.setFont(new Font("????", Font.BOLD, 30));

        btn_capture.setBorderPainted(false);
        btn_capture.setBackground(Color.green);
        //btn_capture.setContentAreaFilled(false);
        btn_capture.setBounds(20, 25, 180, 70);
        btn_capture.addActionListener(new ActionListener() { //???????
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
//				if (null != player)
//					player.start();
//				else
//					startCapture();
//				btn_capture.setText("????");
                if (btn_capture.getText().equals("????") || btn_capture.getText().equals("????")) {
                    if (null != player)
                        player.start();
                    else
                        startCapture();
                    btn_capture.setText("???");
                } else if (btn_capture.getText().equals("???")) {
                    player.stop();
                    btn_capture.setText("????");
                }
            }
        });
        this.add(btn_capture);


        //??????? ????
//		btn_pause = new JButton("???");
//		btn_pause.setBounds(20, 120, 180, 30);
//		btn_pause.addActionListener(new ActionListener() {
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				try{
//					player.stop();
//					btn_capture.setText("????");
//				}catch (Exception e1) {
//					JOptionPane.showMessageDialog(null,"?????????????","????",JOptionPane.WARNING_MESSAGE);	//????????
//				}
//
//				//jp_video1.removeAll();
//			}
//		});
//		this.add(btn_pause);

        //??? ????
        btn_screenshot = new JButton("???");
        btn_screenshot.setFont(new Font("????", Font.BOLD, 20));
        btn_screenshot.setBorderPainted(false);
        btn_screenshot.setBackground(Color.cyan);

        btn_screenshot.setBounds(20, 100, 80, 30);
        btn_screenshot.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                screenShot();
            }
        });
        this.add(btn_screenshot);

//		String arr0[] = {"??????","MP4","FLV","M4V"};
//		ComboBoxModel cm0 = new DefaultComboBoxModel(arr0);
//		JComboBox<String> jr = new JComboBox<String>();
//		jr.addItemListener(new ItemListener() {
//			public void itemStateChanged(ItemEvent e) {
//				if (e.getStateChange() == ItemEvent.SELECTED) {
//					String selected = (String) e.getItem();
//					JOptionPane.showMessageDialog(null,selected,"???????",JOptionPane.INFORMATION_MESSAGE);	//????????
//				}
//			}
//		});
//		jr.setModel(cm0);
//		jr.setBounds(110,160,90,30);
//		this.add(jr);


        jb_SFormat1 = new JComboBox();
        jb_SFormat1.setBounds(110, 100, 90, 30);
        for (int i = 0; i < 4; i++) {
            jb_SFormat1.addItem(sFormat[i]);
        }
        jb_SFormat1.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selected = (String) e.getItem();
                    SFormat = (String) jb_SFormat1.getSelectedItem();//?????????
                    System.out.println("===============\n???????????????"+SFormat);
                }
            }
        });
        this.add(jb_SFormat1);


        btn_set = new JButton("????");
        btn_set.setBounds(1060, 10, 90, 30);
        btn_set.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showSetFrame();
            }
        });
        this.add(btn_set);


        //?????? ????
        btn_record = new JButton("???");
        btn_record.setFont(new Font("????", Font.BOLD, 20));
        btn_record.setBorderPainted(false);
        btn_record.setBackground(Color.cyan);
        btn_record.setBounds(20, 140, 80, 30);
        btn_record.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Capvideoview();
            }
        });
        this.add(btn_record);

        String arr[] = {"?????", "MP4", "FLV", "M4V"};
        ComboBoxModel cm = new DefaultComboBoxModel(vFormat);
        JComboBox<String> jc = new JComboBox<String>();
        jc.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selected = (String) e.getItem();
                    VFormat = (String) jc.getSelectedItem();//?????????
                    System.out.println("===============\n????????????????"+VFormat);
                }
            }
        });
        jc.setModel(cm);
        jc.setBounds(110, 140, 90, 30);
        this.add(jc);

        //???? ????
        btn_set = new JButton("????");
        btn_set.setBounds(20, 180, 180, 30);
        btn_set.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showSetFrame();
            }
        });
        btn_set.setVisible(false);
        this.add(btn_set);


        btn_exit = new JButton("???");
        btn_exit.setFont(new Font("????", Font.BOLD, 30));
        btn_exit.setBorderPainted(false);
        btn_exit.setBackground(Color.orange);
        btn_exit.setBounds(20, 180, 180, 70);
        btn_exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("===============\n???????");
                dispose();
            }
        });
        this.add(btn_exit);

        //?????ßπ ????
        jp_select = new JPanel();
        jp_select.setLayout(null);
        jp_select.setBounds(20, 260, 180, 220);
        jp_select.setBorder(BorderFactory.createTitledBorder("???????ßπ??"));
        this.add(jp_select);

        //JList  ????ß“?
        jList = new JList(show);
        jList.setBounds(5, 20, 170, 190);
        jList.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectEffect = jList.getSelectedIndex() + 1;
                transform();
            }
        });
        jp_select.add(jList);

        jp_original = new JPanel();
        jp_original.setLayout(null);
        jp_original.setBounds(220, 20, 470, 460);
        jp_original.setBorder(BorderFactory.createTitledBorder("???????"));
        this.add(jp_original);

        jp_transform = new JPanel();
        jp_transform.setLayout(null);
        jp_transform.setBounds(690, 20, 470, 460);
        jp_transform.setBorder(BorderFactory.createTitledBorder("?»Œ?????"));
        this.add(jp_transform);

        jp_video1 = new JPanel();
        jp_video1.setLayout(null);
        jp_video1.setBounds(10, 25, 450, 420);
        jp_video1.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        jp_original.add(jp_video1);

        jp_video2 = new JPanel();
        jp_video2.setLayout(null);
        jp_video2.setBounds(10, 25, 450, 420);
        jp_video2.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        jp_transform.add(jp_video2);

        this.setVisible(true);
    }


    /**
     * ??????? ????
     */
    public void startCapture() {
        deviceInfo = CaptureDeviceManager.getDevice(str);  //????????????????ıÙ???????????????
        mediaLocator = deviceInfo.getLocator(); //??CaptureDevicesInfo?????ß›??MediaLocator????????????????????DataSource?????????

        Format[] FORMATS = new Format[]{suitableFormat};

        ContentDescriptor CONTENT_DESCRIPTOR = new ContentDescriptor(ContentDescriptor.RAW);
        //???????ıÙ???¶À????????????????????????????????????

        try {
//			dataSource =  Manager.createDataSource(mediaLocator);
            originalProcessor = Manager.createRealizedProcessor(new ProcessorModel(mediaLocator, FORMATS, CONTENT_DESCRIPTOR));
            OutputData = originalProcessor.getDataOutput();//?????????¶√????????
            OutputData = Manager.createCloneableDataSource(OutputData);
            cloneData = ((SourceCloneable) OutputData).createClone();
            //System.out.println(cloneData + "????clonedata");
//			videoProcessor = Manager.createProcessor(cloneData);
            player = Manager.createRealizedPlayer(OutputData);// ????????? ??????player ?????????player????
            videoProcessor = Manager.createProcessor(cloneData);
            originalProcessor.start();
            component = player.getVisualComponent(); //player ????????????????????????????????
            component.setBounds(0, 0, 450, 420);
            if (component != null) {
				/* 
		  	?????????ßª????
				 */
                jp_video1.add(component);

                player.start();  //?????????????????
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * ??????? ????
     */
    public void showSetFrame() {
        //??????????
        setFrame = new JFrame("???????");
        //???????????¶À??
        setFrame.setLocation(750, 320);
        //?????ß≥
        setFrame.setSize(530, 360);

        setFrame.setLayout(null);

        jl_SDirectory = new JLabel("?õ•???????");
        jl_SDirectory.setBounds(80, 5, 100, 30);
        setFrame.add(jl_SDirectory);

        jf_SDirectory = new JTextField();
        jf_SDirectory.setBounds(80, 40, 240, 30);
        jf_SDirectory.setText(SDirectory);
        jf_SDirectory.setFocusable(false);
        setFrame.add(jf_SDirectory);

        btn_SDirectory = new JButton("?????");
        btn_SDirectory.setBounds(340, 40, 90, 30);
        setFrame.add(btn_SDirectory);
        btn_SDirectory.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                JFileChooser fileChooser = new JFileChooser("D:\\");
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int returnVal = fileChooser.showOpenDialog(fileChooser);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    String filePath = fileChooser.getSelectedFile().getAbsolutePath();//???????????????ß÷?°§??
                    jf_SDirectory.setText(filePath);

                }
            }
        });

        jl_VDirectory = new JLabel("?õ•???????");
        jl_VDirectory.setBounds(80, 75, 100, 30);
        setFrame.add(jl_VDirectory);

        jf_VDirectory = new JTextField();
        jf_VDirectory.setBounds(80, 110, 240, 30);
        jf_VDirectory.setText(VDirectory);
        jf_VDirectory.setFocusable(false);
        setFrame.add(jf_VDirectory);

        btn_VDirectory = new JButton("?????");
        btn_VDirectory.setBounds(340, 110, 90, 30);
        setFrame.add(btn_VDirectory);
        btn_VDirectory.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                JFileChooser fileChooser = new JFileChooser("D:\\");
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int returnVal = fileChooser.showOpenDialog(fileChooser);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    String filePath = fileChooser.getSelectedFile().getAbsolutePath();//???????????????ß÷?°§??
                    jf_VDirectory.setText(filePath);
                }
            }
        });

        jl_SFormat = new JLabel("???????????");
        jl_SFormat.setBounds(80, 155, 100, 30);
        setFrame.add(jl_SFormat);

        jb_SFormat = new JComboBox();
        jb_SFormat.setBounds(190, 155, 100, 30);
        for (int i = 0; i < 4; i++) {
            jb_SFormat.addItem(sFormat[i]);
        }
        jb_SFormat.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent e) {
                //
            }
        });
        setFrame.add(jb_SFormat);


        jl_VFormat = new JLabel("???????????");
        jl_VFormat.setBounds(80, 200, 100, 30);
        setFrame.add(jl_VFormat);

        jb_VFormat = new JComboBox();
        jb_VFormat.setBounds(190, 200, 100, 30);
        jb_VFormat.setBorder(BorderFactory.createRaisedBevelBorder());
        for (int i = 0; i < 5; i++) {
            jb_VFormat.addItem(vFormat[i]);
            if (vFormat[i].equals(VFormat)) {
                VFormatIndex = i;
            }
        }
        jb_VFormat.setSelectedIndex(VFormatIndex);

        jb_VFormat.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent e) {
                // TODO Auto-generated method stub
            }
        });
        setFrame.add(jb_VFormat);

        btn_sure = new JButton("???");
        btn_sure.setBounds(220, 260, 80, 30);
        btn_sure.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                SDirectory = jf_SDirectory.getText();//??????°§??
                SFormat = (String) jb_SFormat.getSelectedItem();//????????
                VDirectory = jf_VDirectory.getText();//???????°§??
                VFormat = (String) jb_VFormat.getSelectedItem();//?????????

                try {
                    writeObject();//?????????????
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                try {
                    readObject();
                } catch (ClassNotFoundException | IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }

                setFrame.dispose();
            }
        });
        setFrame.add(btn_sure);

        if (setFrame == null || setFrame.isVisible() == false) {
            //???????
            setFrame.setVisible(true);
        }
    }

    //?????????ß’?????
    public void WriteDowm() {
        SDirectory = jf_SDirectory.getText();//??????°§??
        SFormat = (String) jb_SFormat.getSelectedItem();//????????
        VDirectory = jf_VDirectory.getText();//???????°§??
        VFormat = (String) jb_VFormat.getSelectedItem();//?????????

        try {
            writeObject();//?????????????
        } catch (IOException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        try {
            readObject();
        } catch (ClassNotFoundException | IOException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }

    private static File settingsFile() {
        File dir = new File(System.getProperty("user.home"), ".hahamirror");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "settings.dat");
    }

    public static void writeObject() throws IOException {
        File f = settingsFile();
        try (FileOutputStream fos = new FileOutputStream(f);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(new Set(SDirectory, VDirectory, SFormat, VFormat));
        }
    }

    public static void readObject() throws IOException, ClassNotFoundException {
        File f = settingsFile();
        if (!f.isFile()) {
            File legacy = new File("D:\\data.txt");
            if (legacy.isFile()) {
                f = legacy;
            } else {
                return;
            }
        }
        try (FileInputStream fis = new FileInputStream(f);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            Set loaded = (Set) ois.readObject();
            SDirectory = loaded.ScreenshotDirectory;
            VDirectory = loaded.VideoDirectory;
            SFormat = loaded.ScreenshotFormat;
            VFormat = loaded.VideoFormat;
        }
    }

    //???? ????
    public void screenShot() {
        if (player == null) {
            JOptionPane.showMessageDialog(null, "?????????????");
            return;
        }
        if (player != null) {
            //???????
            fgc = (FrameGrabbingControl) player.getControl("javax.media.control.FrameGrabbingControl");
            this.buffer = fgc.grabFrame();
            bufferToImage = new BufferToImage((VideoFormat) buffer.getFormat());
            image = bufferToImage.createImage(this.buffer);

            try {
                String DateFormatString = "yyyy-MM-dd HH.mm.ss";
                SimpleDateFormat sdf = new SimpleDateFormat(DateFormatString);
                String dateString = sdf.format(new Date());
                String savename = dateString + "." + SFormat;
                ImageIO.write((RenderedImage) image, SFormat, new File(SDirectory + "\\" + savename));
                JOptionPane.showMessageDialog(null, "????????", "???", JOptionPane.INFORMATION_MESSAGE);
                System.out.println("==========????????==========\n????????"+savename+"\n???¶À???"+SDirectory+"\n????????"+SFormat);
            } catch (IOException e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        }

    }

    /**
     * ?????? ????
     */
    public void Capvideoview() {
        //??????????
        cutFrame = new JFrame("??????");
        cutFrame.setLocation(500, 320);
        cutFrame.setSize(390, 240);
        cutFrame.setLayout(null);


        CircleButton cr_strat = new CircleButton("??????");
        cr_strat.setFont(new Font("????", Font.BOLD, 25));
        cr_strat.setBounds(20, 20, 150, 150);
        cr_strat.setBackground(Color.GREEN);
        cr_strat.setBorderPainted(false);

        CircleButton cr_end = new CircleButton("???????");
        cr_end.setFont(new Font("????", Font.BOLD, 25));
        cr_end.setBounds(200, 20, 150, 150);
        //cr_end.setBackground(Color.magenta);
        cr_end.setBackground(Color.gray);
        cr_end.setBorderPainted(false);


        cr_strat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                String DateFormatString = "yyyy-MM-dd HH.mm.ss";
                SimpleDateFormat sdf = new SimpleDateFormat(DateFormatString);
                String dataString = sdf.format(new Date());
                vfileName = dataString + "." + VFormat;
                String fileName = VDirectory + "\\" + dataString + "." + VFormat;
                //?????????
                MediaLocator dest = new MediaLocator(new String("file:///" + fileName));
                if (player == null) {
                    JOptionPane.showMessageDialog(null, "?????????????");
                    return;
                }
                cloneData = ((SourceCloneable) OutputData).createClone();
                try {
                    captureProcessor = Manager.createProcessor(cloneData);
                    sh = new StateHelper(captureProcessor);//??????????????ßÿ???
                } catch (NoProcessorException e1) {
                    e1.printStackTrace();
                    return;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return;
                }
                if (!sh.configure(1000)) {
                    return;
                }
                captureProcessor.setContentDescriptor(new ContentDescriptor(fileTypeDescriptor));
                TrackControl trackControls[] = captureProcessor.getTrackControls();
                javax.media.Format formats[] = trackControls[0].getSupportedFormats();
                if (formats == null || formats.length <= 0) {
                    throw new UnsupportedOperationException("no uotput format available");
                }
                String encoding = aviFormat.getEncoding();
                javax.media.Format selecteFormat = null;
                for (javax.media.Format f : formats) {
                    if (f.getEncoding().equals(encoding)) {
                        selecteFormat = f;
                        break;
                    }
                }


                if (selecteFormat == null) {
                    throw new UnsupportedOperationException("No output format aelected.");
                }
                trackControls[0].setFormat(selecteFormat);
                if (!sh.realize(1000)) {
                    System.out.println("realize wrong!");
                }
                try {
                    DataSource capoutsDataSource = captureProcessor.getDataOutput();
                    //jmf???? ????????????????
                    dataSink = Manager.createDataSink(capoutsDataSource, dest);
                    dataSink.open();
                } catch (NoDataSinkException ez1) {
                    ez1.printStackTrace();
                } catch (IOException ez2) {
                    ez2.printStackTrace();
                } catch (SecurityException ez3) {
                    ez3.printStackTrace();
                }
                try {
                    dataSink.start();
                    captureProcessor.start();

                } catch (IOException ez4) {
                    ez4.printStackTrace();

                }
                cr_strat.setBackground(Color.gray);
                cr_end.setBackground(Color.magenta);
            }

        });
        cutFrame.add(cr_strat);


        cr_end.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                try{
                    captureProcessor.close();
                    dataSink.close();
                    captureProcessor = null;
                    JOptionPane.showMessageDialog(null, "???????", "???", JOptionPane.INFORMATION_MESSAGE);
                    System.out.println("==========???????==========\n????????"+vfileName+"\n???¶À???"+VDirectory+"\n????????"+VFormat);
                }catch (Exception e1){

                }

            }
        });
        cutFrame.add(cr_end);



//        btn_cutstop = new JButton("???????");
//        btn_cutstop.setBounds(200, 180, 150, 50);
//        btn_cutstop.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                // TODO Auto-generated method stub
//                captureProcessor.close();
//                dataSink.close();
//                captureProcessor = null;
//            }
//
//        });
//        cutFrame.add(btn_cutstop);

        cutFrame.setVisible(true);


    }


    /**
     * ??ßπ ????
     */
    public void transform() {

        transPlayer = null;
        component2 = null;
        try {
            videoProcessor = Manager.createProcessor(cloneData);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        ContentDescriptor CONTENT_DESCRIPOR = new ContentDescriptor(ContentDescriptor.RAW);
        TrackControl[] tc = null;
        if (videoProcessor != null) {
            if (!isStop) {
                component = null;
                try {
                    //videoProcessor.configure();
                    videoProcessor.configure();
                    while (videoProcessor.getState() != videoProcessor.Configured && videoProcessor.getState() != 600) {
                        Thread.sleep(1000);
                        //System.out.println("Configuring is" + videoProcessor.getState());
                    }
                    //System.out.println("Configured is" + videoProcessor.getState());
                    if (videoProcessor.getState() == videoProcessor.Configured) {
                        videoProcessor.setContentDescriptor(CONTENT_DESCRIPOR);
                        tc = videoProcessor.getTrackControls();

                        if (tc.length > 0) {
                            Codec[] cd = new Codec[1];
                            // ??????????????????ßπ??
                            System.out.println("===============\n????????ßπ??"+show[selectEffect-1]);
                            if (selectEffect == 1) {
                                cd[0] = new E1();
                            }
                            if (selectEffect == 2) {
                                cd[0] = new E2();
                            }
                            if (selectEffect == 3) {
                                cd[0] = new E3();
                            }
                            if (selectEffect == 4) {
                                cd[0] = new E4();
                            }
                            if (selectEffect == 5) {
                                cd[0] = new E5();
                            }
                            if (selectEffect == 6) {
                                cd[0] = new E6();
                            }
                            try {
                                // ???????????????????????????????????
                                tc[0].setCodecChain(cd);
                            } catch (UnsupportedPlugInException err) {
                                // TODO: handle exception
                                err.toString();
                            }
                        }

                    }
                    videoProcessor.realize();
                    //System.out.println("realizing is" + videoProcessor.getState());
                    while (videoProcessor.getState() != videoProcessor.Realized) {
                        Thread.sleep(1000);
                    }
                    //System.out.println("Realized is" + videoProcessor.getState());
                    transPlayer = Manager.createRealizedPlayer(videoProcessor.getDataOutput());
                    videoProcessor.start();
                    transPlayer.start();
                    component2 = transPlayer.getVisualComponent();
                    component2.setBounds(0, 0, 450, 420);
                    if (component2 != null) {
                        jp_video2.removeAll();
                        jp_video2.add(component2);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(null, "????????????,?????????????!");
            }

        } else {
            JOptionPane.showMessageDialog(null, "?????????????!");
        }

    }

    public static void main(String[] args) throws Exception {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                // TODO Auto-generated method stub
                try {
                    new Main();
                } catch (Exception e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
            }
        });

    }


}
 