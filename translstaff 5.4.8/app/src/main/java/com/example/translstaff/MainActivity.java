package com.example.translstaff;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;

import android.media.AudioFormat;
import android.media.MediaRecorder;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Environment;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.FileOutputStream;
import java.net.URL;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;

import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;

import android.os.Handler;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;

import android.widget.Spinner;
import android.widget.ArrayAdapter;


import android.widget.ImageView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.os.Looper;
import android.media.AudioRecord;

import javax.net.ssl.HttpsURLConnection;


public class MainActivity extends AppCompatActivity {

    private final int REQUEST_RECORD_AUDIO_PERMISSION = 200;
    private SpeechRecognizer speechRecognizer;
    private TextView textViewResult,textreceive,textViewResult2,translateResult;

    private TextView can1;
    private TextView can2;
    private TextView can3;


    private boolean isListening = false;
    private boolean isTextScrolling = false;
    private String stringVoiceText1 = "";
    private String stringVoiceText2 = "";

    private String stringVoiceText3 = "";
    private String stringVoicePartialText;

    private String selectedLanguage = "en-US";
    private RequestQueue requestQueue;

    private static  String SERVER_IP ;
    private static final int SERVER_PORT = 9000; // 向client 發送data
    private static final int SERVER_PORT2 = 9005; // 用於向server 送出 on off language


    private static final int MYOPEN_PORT = 9050;
    private static final int Log_PORT = 9042;

    private  static final int passiveLanguageport = 5090; // 用於被client 改變language

    private static final int Startupportforclient = 8020;
    private CountDownLatch latch;
    private  String translatedText;

    private ArrayList<Message> messages = new ArrayList<>();

    private ArrayList<String> stafflog = new ArrayList<>();
    private ArrayList<String> paxlog = new ArrayList<>();
    private MessageAdapter adapter;

    private RecyclerView recyclerView;

    private Spinner languagebox;
    private  Spinner spinnerQandA;

    private  Button clearalllist;

    private ImageView miclogo;
    private boolean isimageA = true;
    private int imageA_Resource = R.drawable.mic_off3; // 替换为你的图像 A 的资源 ID
    private int imageB_Resource = R.drawable.mic_on2;

    private int img_micdisable = R.drawable.mic_off2;

    private Button dellasttext;

    private Button buttonMicLevel;
    private TextView textViewMicLevel;
    private Map<String, String> qaMap = new HashMap<>();

    private String deviceid = "";

    private ArrayAdapter<String> adapter1;

    private static final String FILE_NAME = "sample.txt";
    private static final String DEVICE_NAME = "IP.txt";
    private static final int PICK_FILE_REQUEST = 1;
    private static List<String> question = new ArrayList<>();

    private static List<FqaModel> demolist = new ArrayList<>();

    private  String addornot;
    private String staffsidemic;
    private  String conversationstatus = "0";
    private  LanguageList languageListwhole = new LanguageList();

    private  String BASE_URL= "http://antares.ksstec.com.hk:57001/";
    private  List<FqaModel> fqaModels = new ArrayList<>();
    private  List<TranslateList> TransModels = new ArrayList<>();
    private  List<TranslateList> TransModelsforusing = new ArrayList<>();
    private List<dictmodel> dictstaffrow = new ArrayList<>();
    private Intent speechRecognizerIntent;
    private  int resetornot = 0;

    private Handler handler = new Handler();
    private int countdown = 3;
    private int resumecounter = 0;

    private Runnable runnable;
    private LocalDateTime d1;
    private OkHttpClient client = new OkHttpClient();
    private  Runnable runnable11;
    private  Runnable runnable22 ;
    private  int rebootcount = 0;
    private TextView headerTextView;
    private  String keystatus = "0";
    private static final int SAMPLE_RATE = 44100;
    private static final int CHANNEL_CONFIG = AudioFormat.CHANNEL_IN_MONO;
    private static final int AUDIO_FORMAT = AudioFormat.ENCODING_PCM_16BIT;
    private static final int REQUEST_MIC_PERMISSION = 200;
    private boolean isKeyPressed = false;
    private AudioRecord audioRecord;
    private Handler handlerMicLevel = new Handler(Looper.getMainLooper());
    private int reconcount = 0;
    private long lastPressTime = System.currentTimeMillis();;
    private int pressCount = 0;
    Map<String, String> rules = new LinkedHashMap<>();

    Map<String, String> staffrules = new LinkedHashMap<>();
    List<String> skeys = new ArrayList<>();
    List<String> svalues = new ArrayList<>();

    List<String> pkeys = new ArrayList<>();
    List<String> pvalues = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        headerTextView = findViewById(R.id.headerTextView);
        buttonMicLevel= findViewById(R.id.buttonMicLevel);
        textViewMicLevel = findViewById(R.id.textViewMicLevel);

        // Get the versionName and update the TextView
        String versionName = getAppVersionName();
        if (versionName != null) {
            headerTextView.setText(versionName);
        } else {
            headerTextView.setText(" ");
        }


        initializeFile();
        String numberforreset=readFile();
        Log.e("MainActivity", "number : " + numberforreset);

        if(!("0".equals(numberforreset))&&!(numberforreset==null)&&Integer.valueOf(numberforreset)%2!=0){

            System.exit(0);
        }

        Log.e("MainActivity", "number : " + numberforreset);


        initializeFile2();
        deviceid = readFile2();
        latch = new CountDownLatch(1);


        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MessageAdapter(messages);
        recyclerView.setAdapter(adapter);

        dellasttext= findViewById(R.id.clearlast);
        dellasttext.setBackgroundColor((Color.parseColor("#009183")));
        dellasttext.setOnClickListener(V->{
            deleteLastMessage();
            sendToSocket2("del last message");

        });

        new Thread(this::startServerforlanguageboxdata).start();

        Button btnEnglish = findViewById(R.id.btn_en);
        Button btnJapanese = findViewById(R.id.btn_ja);
        Button btnKorean = findViewById(R.id.btn_ko);
        textViewResult = findViewById(R.id.textViewResult);
        textViewResult2 = findViewById(R.id.textViewResult2);
        translateResult = findViewById(R.id.transalteResult); //
        textreceive = findViewById(R.id.textreceive);  //


        can1=findViewById(R.id.bubbleTextView);
        can2=findViewById(R.id.bubbleTextView2);
        can3=findViewById(R.id.bubbleTextView3);
        clearalllist= findViewById(R.id.clearlist);

        spinnerQandA=findViewById(R.id.spinnerQandA);

        String strbat = String.valueOf(getBatteryPercentage());

        api2();
        api();
        Log.d("fqamodel size", String.valueOf(fqaModels.size()));
        //sendToSocketforlanguageboxdata("appleapledemo123");


        Log.d("MainActivity", "api2()TranslateList的 " + TransModels.size());


        //--------------------------------


        buttonMicLevel.setOnClickListener(v -> {
            if (textViewMicLevel.getVisibility() == View.VISIBLE) {
                textViewMicLevel.setVisibility(View.INVISIBLE);
                if (audioRecord != null) {
                    audioRecord.stop();
                    audioRecord.release();
                }
            } else {
                textViewMicLevel.setVisibility(View.VISIBLE);

                int bufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, CHANNEL_CONFIG, AUDIO_FORMAT);
                audioRecord = new AudioRecord(MediaRecorder.AudioSource.MIC, SAMPLE_RATE,
                        CHANNEL_CONFIG, AUDIO_FORMAT, bufferSize);
                audioRecord.startRecording();

                // Start thread to read audio data
                new Thread(() -> {
                    short[] buffer = new short[bufferSize];
                    while (textViewMicLevel.getVisibility() == View.VISIBLE) {
                        int read = audioRecord.read(buffer, 0, bufferSize);
                        if (read > 0) {
                            // Calculate RMS amplitude
                            double amplitude = calculateRMS(buffer, read);
                            int level = (int) Math.min(100, (20 * Math.log10(amplitude / 32768.0) + 90));
                            handlerMicLevel.post(() -> {
                                textViewMicLevel.setText(String.format("MicLevel: %d dB", level));
                            });
                        }
                    }
                }).start();
            }
        });




        languagebox=findViewById(R.id.languagebox);

        List<String> languagelist = new ArrayList<>();
        languagelist.add("其他語言▼");
        for(int i =0;i<languageListwhole.getLanguageList().size();i++){
            languagelist.add(languageListwhole.getLanguageList().get(i));
        }


        adapter1 = new ArrayAdapter<String>(this, R.layout.custom_spinner_item, languagelist){
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView text = (TextView) view.findViewById(android.R.id.text1);
                return view;
            }
        };


        adapter1.setDropDownViewResource(R.layout.c2);


        languagebox.setAdapter(adapter1);

        languagebox.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                TextView selectedText = (TextView) view.findViewById(android.R.id.text1);
                String selectedItem = (String) parent.getItemAtPosition(position);

                if (position != 0) {
                    selectedText.setTextColor(Color.parseColor("#ffffff"));
                    languagebox.setBackgroundResource(R.drawable.rad_bluegreen);

                    if(selectedItem.equals("阿拉伯語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff  changes to Arabic");
                        sendToDB(" Staff  changes to Arabic");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));
                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="ar";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換阿拉伯語 >>","0");
                        sendToSocket2("ar");

                    }
                    if(selectedItem.equals("德語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to German");
                        sendToDB(" Staff changes to German");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));
                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="de";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("de");

                    }
                    if(selectedItem.equals("法語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to French");
                        sendToDB(" Staff changes to French");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="fr";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("fr");

                    }
                    if(selectedItem.equals("印度語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Hindi");
                        sendToDB(" Staff changes to Hindi");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="hi";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("hi");

                    }
                    if(selectedItem.equals("印尼語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Indonesia");
                        sendToDB(" Staff changes to Indonesia");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="id";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換印尼語 >>","0");
                        sendToSocket2("id");

                    }
                    if(selectedItem.equals("馬來西亞語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Malaysian");
                        sendToDB(" Staff changes to Malaysian");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="ms";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("ms");

                    }
                    if(selectedItem.equals("荷蘭語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Dutch");
                        sendToDB(" Staff changes to Dutch");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="nl";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("nl");

                    }
                    if(selectedItem.equals("俄語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Russia");
                        sendToDB(" Staff changes to Russia");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="ru";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("ru");

                    }
                    if(selectedItem.equals("泰語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Thai");
                        sendToDB(" Staff changes to Thai");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="th";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("th");

                    }
                    if(selectedItem.equals("越南語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Vietnamese");
                        sendToDB(" Staff changes to Vietnamese");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="vi";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        sendToSocket2("vi");

                    }
                    if(selectedItem.equals("普通話")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Putonghua");
                        sendToDB(" Staff changes to Putonghua");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="zh";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換普通話 >>","0");
                        sendToSocket2("zh");

                    }
                    if(selectedItem.equals("西班牙語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Spanish");
                        sendToDB(" Staff changes to Spanish");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="es";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換西班牙語 >>","0");
                        sendToSocket2("es");

                    }
                    if(selectedItem.equals("廣東話")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Cantonese");
                        sendToDB(" Staff changes to Cantonese");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="zh-HK";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換廣東話 >>","0");
                        sendToSocket2("cantonese");

                    }
                    if(selectedItem.equals("菲律賓語")){
                        String timestrr = LocalDateTime.now().toString();
                        sendtocloud(" Staff changes to Filipino");
                        sendToDB(" Staff changes to Filipino");
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnJapanese.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));

                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        selectedLanguage="fil-PH";
                        //Toast.makeText(parent.getContext(), selectedLanguage, Toast.LENGTH_SHORT).show();

                        addMessageforchangelanguage("<< 切換菲律賓語 >>","0");
                        sendToSocket2("fil-PH");

                    }


                } else {
                    selectedText.setTextColor(Color.parseColor("#003D58")); // Revert to default color
                    languagebox.setBackgroundResource(R.drawable.rad_yellow);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        runnable = new Runnable() {
            @Override
            public void run() {
                int batteryLevel = getBatteryPercentage();
                String batterystatus =getChargingStatus();
                String batteryLevelfordb = String.valueOf(batteryLevel);
                sendTobatteryDB(deviceid+" "+batterystatus+"v.s"+versionName);
                sendTobatteryD2(deviceid+" "+batterystatus);
                apifordictionary();
                apifordictionary2pax();
                Log.e("MainActivity.this","battery123"+batteryLevelfordb);
                Log.e("MainActivity.this","myadress123" +SERVER_IP);
                Toast.makeText(MainActivity.this,"battery "+batteryLevel,Toast.LENGTH_SHORT).show();

                handler.postDelayed(this, 600000);
            }
        };

        // 啟動任務
        handler.post(runnable);

        spinnerlanguage();


        miclogo = findViewById(R.id.miclog);

        miclogo.setImageResource(img_micdisable);
        miclogo.setEnabled(false);


        spinnerQandA = findViewById(R.id.spinnerQandA);

        clearalllist.setBackgroundColor(Color.parseColor("#009183"));

        can1.setOnClickListener(v -> {
            if("1".equals(conversationstatus)){
                addMessage(fqaModels.get(0).getValue().replaceAll("@","\n"), "1");
                translateLanguage(fqaModels.get(0).getValue(),selectedLanguage);
            }
        });
        can2.setOnClickListener(v -> {
            if("1".equals(conversationstatus)){
                addMessage(fqaModels.get(1).getValue().replaceAll("@","\n"), "1");
                translateLanguage(fqaModels.get(1).getValue(),selectedLanguage);
            }


        });

        can3.setOnClickListener(v -> {
            if("1".equals(conversationstatus)){
                addMessage(fqaModels.get(2).getValue().replaceAll("@","\n"), "1");
                translateLanguage(fqaModels.get(2).getValue(),selectedLanguage);
            }


        });

        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

        btnEnglish.setTextColor(Color.WHITE);
        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

        // 設置初始按鈕背景和文字顏色
        //buttonStart.setBackgroundColor(Color.parseColor("#808080"));
        //buttonStart.setTextColor(Color.WHITE);

        textreceive.setTextColor(Color.BLUE);
        textViewResult2.setTextColor(Color.BLUE);

        // 初始化 Volley 的 RequestQueue
        requestQueue = Volley.newRequestQueue(this);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQUEST_RECORD_AUDIO_PERMISSION);
        }
        // 檢查並請求錄音權限
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQUEST_RECORD_AUDIO_PERMISSION);
        }
        new Thread(this::getIP).start();
        new Thread(this::startSocket).start();  //startServerForLanguage
        new Thread(this::startSocketlog).start();
        new Thread(this::startServerForLanguage).start();

        // 初始化 SpeechRecognizer
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-HK");
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true);

        // 設置 RecognitionListener
        speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {
                runOnUiThread(() -> textViewResult.setText("正在聆聽..."));
            }

            @Override
            public void onBeginningOfSpeech() {}

            @Override
            public void onRmsChanged(float rmsdB) {}

            @Override
            public void onBufferReceived(byte[] buffer) {}

            @Override
            public void onEndOfSpeech() {
                runOnUiThread(() -> textViewResult.setText("處理中..."));
            }

            @Override
            public void onError(int error) {
                String message;
                switch (error) {
                    case SpeechRecognizer.ERROR_NO_MATCH:
                        message = "未找到匹配";
                        break;
                    case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
                        message = "未檢測到語音";
                        break;
                    case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
                        message = "辨識器忙碌";
                        break;
                    default:
                        message = "發生錯誤: " + error;
                        break;
                }
                runOnUiThread(() -> {
                    textViewResult.setText(message);
                    if (isListening) {
                        speechRecognizer.startListening(speechRecognizerIntent);
                    }
                });
            }

            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                runOnUiThread(() -> {
                    if (matches != null && !matches.isEmpty()) {

                        String currentText = matches.get(0);
                        Log.e("MainActivity", "聲123123"+currentText);

                        if("1".equals(addornot)) {
                            Log.e("MainActivity", "transusing的" + TransModelsforusing.size());
                        }


                        for(int i=0;i<skeys.size();i++){
                            rules.put(skeys.get(i),svalues.get(i));
                        }
                        List<Map.Entry<String, String>> sortedRules2 = new ArrayList<>(rules.entrySet());
                        sortedRules2.sort((a, b) -> {
                            int lenA = a.getKey().length();
                            int lenB = b.getKey().length();

                            if (lenA != lenB) {

                                return Integer.compare(lenB, lenA);  // 注意：b長度 - a長度 → 長的排前面
                            } else {

                                if (a.getKey().equals("元")) return -1;
                                if (b.getKey().equals("元")) return 1;
                                if (a.getKey().equals("蚊")) return 1;
                                if (b.getKey().equals("蚊")) return -1;


                                return b.getKey().compareTo(a.getKey());
                            }
                        });


                        for (Map.Entry<String, String> entry : sortedRules2) {
                            currentText = currentText.replace(entry.getKey(), entry.getValue());
                        }

                        //for(int i = 0; i < skeys.size(); i++) {
                            //currentText=currentText.replaceAll(skeys.get(i),svalues.get(i));

                        //}

                        currentText=currentText.replaceAll("港港元","港元");
                        Log.e("MainActivity", "聲123123"+currentText);
                        addMessage(currentText, "1");

                        for(int i =0;i<TransModelsforusing.size();i++){
                            currentText=currentText.replaceAll(TransModelsforusing.get(i).getKey(),TransModelsforusing.get(i).getValue());
                        }


                        translateLanguagev3(currentText, selectedLanguage);

                    }

                    if (isListening) {
                        speechRecognizer.startListening(speechRecognizerIntent);
                    }
                });
            }

            @Override
            public void onPartialResults(Bundle partialResults) {
                ArrayList<String> partialMatches = partialResults.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                runOnUiThread(() -> {
                    if (partialMatches != null && !partialMatches.isEmpty()) {
                        if (isTextScrolling) {
                            isTextScrolling = false;
                            stringVoiceText1 = stringVoiceText2;
                            stringVoiceText2 = stringVoiceText3;
                            stringVoiceText3 = "";

                        }
                        stringVoicePartialText = partialMatches.get(0);

                        String displayText;
                        if (stringVoiceText1.isEmpty()) {
                            displayText = stringVoicePartialText;
                        } else if (stringVoiceText2.isEmpty()) {
                            displayText = stringVoiceText1 + ". " + stringVoicePartialText;
                        } else {
                            displayText = stringVoiceText1 + ". " + stringVoiceText2 + ". " + stringVoicePartialText;
                        }



                    }
                });

            }


            @Override
            public void onEvent(int eventType, Bundle params) {}
        });

        clearalllist.setOnClickListener(v->{
            Log.e("logforstart","logforstart");
            sendToSocket2("del all message");

             // remark
            if ("0".equals(conversationstatus)) {
                translateLanguage("請問有什麼幫到你",selectedLanguage);
                clearalllist.setEnabled(false);

                miclogo.setImageResource(img_micdisable);
                miclogo.setEnabled(false);


                if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.RECORD_AUDIO)
                        == PackageManager.PERMISSION_GRANTED) {
                    stringVoiceText1 = "";
                    stringVoiceText2 = "";


                    if(deviceid.contains("-AUTO")){
                        //Intent speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                        //speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-HK");
                        //speechRecognizer.startListening(speechRecognizerIntent);
                        //isListening = true;
                    }



                    clearalllist.setText("Tap to end conversation");
                    clearalllist.setBackgroundColor(Color.parseColor("#003D58"));
                    sendToSocket2("1on1");
                    addornot = "1";
                    conversationstatus = "1";
                    addMessage("請問有什麼幫到你","1");

                    //isListening = true;
                    //miclogo.setImageResource(imageB_Resource);
                    //sendToDB(deviceid);

                    new Handler().postDelayed(() -> {
                        clearalllist.setEnabled(true);


                    }, 800);
                    //Toast.makeText(MainActivity.this, "Mic On", Toast.LENGTH_SHORT).show();

                } else {
                    Toast.makeText(MainActivity.this, "音訊權限被拒絕", Toast.LENGTH_SHORT).show();
                }


            } else if("1".equals(conversationstatus)) {
                clearalllist.setEnabled(false);
                //speechRecognizer.stopListening();
                keystatus = "0";
                translatedText ="";
                miclogo.setImageResource(img_micdisable);
                miclogo.setEnabled(false);

                if (textreceive != null) {  // 添加空值檢查
                    textreceive.setText("");
                }
                textViewResult2.setText("");
                clearalllist.setText("Tap to start conversation");
                clearalllist.setBackgroundColor(Color.parseColor("#009183"));
                sendToSocket2("0off0");

                clearmessage();
                addornot="0";
                conversationstatus = "0";
                isListening = false;
                sendToSocket2("please rank");
                btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

                btnJapanese.setTextColor(Color.WHITE);
                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                btnKorean.setTextColor(Color.parseColor("#003D58"));
                selectedLanguage = "ja";
                btnJapanese.setBackgroundColor(Color.parseColor("#009183"));
                //Toast.makeText(MainActivity.this, "Mic Off", Toast.LENGTH_SHORT).show();
                languagebox.setSelection(0);
                //stafflogsender();

                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();
                sendtocloud("End of conversation");
                sendToDB("End of conversation");

                new Handler().postDelayed(() -> {
                    clearalllist.setEnabled(true);


                }, 7000); // 3000毫秒后执行

            }
            //isimageA=!isimageA;


        });



        Runnable  runnable2 = new Runnable() {
            @Override
            public void run() {
                LocalDateTime now = LocalDateTime.now();
                if(!(d1==null)){
                    long differenceInMinutes = Duration.between(d1, now).toMinutes();
                    if(differenceInMinutes>=1&&"1".equals(conversationstatus)){
                        d1 = null;
                        speechRecognizer.stopListening();

                        translatedText ="";
                        miclogo.setImageResource(img_micdisable);
                        miclogo.setEnabled(false);
                        if (textreceive != null) {  // 添加空值檢查
                            textreceive.setText("");
                        }
                        textViewResult2.setText("");
                        staffsidemic = "0";
                        isListening = false;
                        //sendtocloud("End of conversation");
                        sendToDB("End of conversation");

                        speechRecognizer.stopListening();
                        translatedText ="";
                        //miclogo.setImageResource(imageA_Resource);
                        if (textreceive != null) {  // 添加空值檢查
                            textreceive.setText("");
                        }
                        textViewResult2.setText("");
                        clearalllist.setText("Tap to start conversation");
                        clearalllist.setBackgroundColor(Color.parseColor("#009183"));
                        sendToSocket2("0off0");
                        clearmessage();
                        addornot="0";
                        conversationstatus = "0";
                        isListening = false;
                        sendToSocket2("please rank");
                        btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                        btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                        btnJapanese.setTextColor(Color.WHITE);
                        btnEnglish.setTextColor(Color.parseColor("#003D58"));
                        btnKorean.setTextColor(Color.parseColor("#003D58"));
                        selectedLanguage = "ja";
                        btnJapanese.setBackgroundColor(Color.parseColor("#009183"));
                        //Toast.makeText(MainActivity.this, "Mic Off", Toast.LENGTH_SHORT).show();
                        languagebox.setSelection(0);
                        //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();
                        Log.e("time check deni deni","demo time check");
                    }
                    Log.e("diff checker","check"+differenceInMinutes);
                }
                Log.e("time check","demo time check "+d1);
                if(!(d1==null)){
                    Log.e("timer is not null","time is not null");
                }
                handler.postDelayed(this, 20000);
            }
        };
        handler.post(runnable2);


        setupLanguageButtons();

        btnJapanese.setBackgroundColor(Color.parseColor("#009183"));
        if(deviceid != null){
            sendTobatteryDB(deviceid.replaceAll("-AUTO","").replaceAll("-PRESS","")+LocalDateTime.now().toString()+" << App start. v" + versionName + " >>"+strbat);
            sendTobatteryD2(deviceid.replaceAll("-AUTO","").replaceAll("-PRESS","")+LocalDateTime.now().toString()+" << App start. v" + versionName + " >>"+strbat);

        }

        languagebox.setSelection(0);

        btnJapanese.setTextColor(Color.WHITE);
        btnEnglish.setTextColor(Color.parseColor("#003D58"));
        btnKorean.setTextColor(Color.parseColor("#003D58"));

        selectedLanguage = "ja";
        //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();



        hideSystemUI();

        runnable11 = new Runnable() {
            @Override
            public void run() {
                rebootcount = rebootcount +1;
                Log.e("已時的counter","counter : " + String.valueOf(rebootcount));
                handler.postDelayed(this, 600000); //
            }
        };
        runnable22 = new Runnable() {
            @Override
            public void run() {

                Log.e("已檢查了","已檢查了 : " + String.valueOf(rebootcount));
                int currentHour = LocalDateTime.now().getHour();
                if (currentHour==4&&rebootcount>2){
                    System.exit(0);
                }
                Log.e("現時的時間是","現時的時間是"+String.valueOf(currentHour));

                handler.postDelayed(this, 60000); //
            }
        };


    }


    private void setupLanguageButtons() {
        Button btnEnglish = findViewById(R.id.btn_en);
        Button btnJapanese = findViewById(R.id.btn_ja);
        Button btnKorean = findViewById(R.id.btn_ko);


        btnEnglish.setOnClickListener(v -> {
            String timestr = LocalDateTime.now().toString();
            sendtocloud(" Staff changes to English");
            sendToDB(" Staff changes to English");
            btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
            btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
            btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

            btnEnglish.setTextColor(Color.WHITE);
            btnJapanese.setTextColor(Color.parseColor("#003D58"));
            btnKorean.setTextColor(Color.parseColor("#003D58"));

            selectedLanguage = "en";
            btnEnglish.setBackgroundColor(Color.parseColor("#009183"));
            languagebox.setSelection(0);



            //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();
            sendToSocket2("en");

        });

        btnJapanese.setOnClickListener(v -> {
            String timestr2 = LocalDateTime.now().toString();
            sendtocloud(" Staff changes to Japanese");
            sendToDB(" Staff changes to Japanese");
            btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
            btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
            btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
            apifordictionary();
            apifordictionary2pax();
            btnJapanese.setBackgroundColor(Color.parseColor("#009183"));

            languagebox.setSelection(0);

            btnJapanese.setTextColor(Color.WHITE);
            btnEnglish.setTextColor(Color.parseColor("#003D58"));
            btnKorean.setTextColor(Color.parseColor("#003D58"));

            selectedLanguage = "ja-JP";
            //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();
            sendToSocket2("ja");

        });

        btnKorean.setOnClickListener(v -> {
            String timestr3 = LocalDateTime.now().toString();
            sendtocloud(" Staff changes to korean");
            sendToDB(" Staff changes to korean");
            btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
            btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
            btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
            btnKorean.setBackgroundColor(Color.parseColor("#009183"));

            languagebox.setSelection(0);

            btnKorean.setTextColor(Color.WHITE);
            btnEnglish.setTextColor(Color.parseColor("#003D58"));
            btnJapanese.setTextColor(Color.parseColor("#003D58"));

            selectedLanguage = "ko-KR";
            //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();
            sendToSocket2("ko");

        });


    }
    //String url2 ="https://translation.googleapis.com/v3/projects/antares-278606/locations/{location}:translateText";
    private void translateLanguage(String text, String selectedLanguage) {


        String url = "https://translation.googleapis.com/language/translate/v2?key=AIzaSyCxsExtPVzq7F69diSIgDRoPuiBfP5IoWw";
        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("q", text);
            jsonBody.put("hl", "yue"); //
            jsonBody.put("sl", "yue"); //
            jsonBody.put("target", selectedLanguage);
            jsonBody.put("format", "text");

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                    Request.Method.POST, url, jsonBody,
                    response -> {
                        try {
                             translatedText = response.getJSONObject("data")
                                    .getJSONArray("translations")
                                    .getJSONObject(0)
                                    .getString("translatedText");
                            //translateResult.setText(translatedText);
                            sendToSocket(translatedText);

                            Log.e("logforstart123","logforstart123");
                            Log.d("傳送了transalte:","傳送了 :"+translatedText);


                        } catch (JSONException e) {
                            Log.e("JSONParse", "解析 JSON 錯誤: " + e.getMessage());
                            Toast.makeText(MainActivity.this, "解析翻譯回應錯誤", Toast.LENGTH_SHORT).show();
                        }
                    },
                    error -> {
                        Log.e("TranslateError", "錯誤: " + error.getMessage());
                        Toast.makeText(MainActivity.this, "翻譯失敗: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            requestQueue.add(jsonObjectRequest);

        } catch (JSONException e) {
            Log.e("JSONCreate", "創建 JSON 錯誤: " + e.getMessage());
            Toast.makeText(MainActivity.this, "創建翻譯請求錯誤", Toast.LENGTH_SHORT).show();
        }
    }

    private void translateLanguagev3(String text, String selectedLanguage) {
        // 1. 直接把 Service Account JSON 寫在這裡
        String serviceAccountJson = "{\n" +
                "  \"type\": \"service_account\",\n" +
                "  \"project_id\": \"antares-278606\",\n" +
                "  \"private_key_id\": \"172fa725e235d5514ca395773f748f42aaaa91cf\",\n" +
                "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCP9u26ZBMzGeRi\\nlfaQrR7scPIenVyR1HFjx2OEYpSdAIE5EFisfqNRl3MpbBGN2CaYl2V6aN9onVBT\\noSKcX1+Kg6ncKDVzBIWvPuoo0PnDYB5TY+ArWKbJuXCB5pyQRYLTNOpql50FIbOF\\n2NO/Bn4ZpvJDuLskHDv0oSzIfcZWgOW+dARVEv5QUV/3QQw4PhdaUMATGVOkN10A\\nm5RoQRFWfVgSYesnJr6GLYrM7xLugRsa6elZsVS8a2LuTnNUo4yECnaPEBwrpFIg\\n+kuq/74ekn9ybcCumKHZnxlEMw6n4BxTNy3/C4cMPlhU4LQblum+aMJTsWRb5had\\nQQTCLwjHAgMBAAECggEAKuZ5Eh2nUQeKtMwedR95wxinNfNLthM6FPNCVx1vTtfr\\nKh+SZRi5v2MjyLixBHVgjwEylscwqAKVAM7YOwP6uxKgKAB9aQB0e/QCIFahzxRS\\nBSSSlSguT5eojLU1e5KTOTAgGNKEUpan4h9qfhbHtgo3UHH4pnqZbT0oVLiSRY1i\\nLuny36+egodGFt4XVi6ydOIW7qlY7YInPkOhi/Rwuj+C7wvQEvBMnvquxlvTpQuK\\nNuqo0auLxAoIC2rR7Q7gxFUcXG7e5iwU1QrsvrBqTbPSI2S87yK+j85u2n7t65i+\\nR6VmBB2Ug4mxuLhpdmXqJ2r+dS+Kvjf2UifkBJuw8QKBgQDGVi27t5FfTMcbmf4D\\n8/6SKL6Mbyc4REtQHk6rHGQf1v3bCEQHmQfVashw1f7xRi9JKTjdc5Y7w9UpRBdT\\nabH1nefoqGQT4t7FUaatNANum5EqlpjTs3mMbdTb8EYNQbwqvwKcnoQfvT9l+e5R\\n82Mkb7M+ziwYpqxXAxVWIuNFNwKBgQC50fB9+/cima4BZ6XaiNFNofs6es0qlr8t\\nVAsfc9SmYMaAK/I8hmNyaeCZQL/7/7KW2iTgI4bjd9UckKLYRNtLXaHtA81lNyyH\\nhN4hpTXN1Dx1eeGLdn0RcSbBobABufJX28SnK2ftu8DbAPnJienl1oyXTmm/2et2\\n95kJVQwg8QKBgCTlo1xoqgKwpdncrATQP2uxaMF3bDRrgBdHjBsJDRdfR5qXzxAa\\nx/pMAz36kZMRG3rg0FNiTXCQ3fbvU+eQoiqvVZVSvkt0yTysE/Xk1z6cckUZ/xRj\\nLxmQ1SiVanLM59SL9FBurOW6rzCpbkyQmsEMhqwIbuunFiiZyj5b/yvBAoGAOTP+\\n09nQL4+duIL+1LKPtFVsMImDRVwYyEx6DBmtWfaqxORCcw1v6dXcNXFwaJRDlxra\\nhUGKkdXe/icsamVwGNhfM8aa4VDF3YYyl6rzUETIw+VcYIF+aPMrWip7M1zZ1OAr\\nvsam/NFywjifrMJPBdkxeJbECTJ9wSbhrrTGwhECgYEAtqPnzySf1QE67zdW8yLK\\nbBhb2SCS93J7zfC777Fqkvme+AVOJ2REtMXpRFf1kw6Tb82ml93tv0LZ4AUvaW3a\\n1I+I6VdEP+f+/W9H3k8bgK9m3tYCwmt41LRCw3t1wDLhBXE/09F4ZjbpvNzQkEYY\\n/YKV2KUXSrJKxl76opZwDyI=\\n-----END PRIVATE KEY-----\\n\",\n" +
                "  \"client_email\": \"translatev3@antares-278606.iam.gserviceaccount.com\",\n" +
                "  \"client_id\": \"101951238407033601325\",\n" +
                "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
                "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
                "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
                "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/translatev3%40antares-278606.iam.gserviceaccount.com\",\n" +
                "  \"universe_domain\": \"googleapis.com\"\n" +
                "}";

        // 2. 背景執行：取得 token + 翻譯
        new Thread(() -> {
            try {
                String accessToken = getAccessTokenFromJsonString(serviceAccountJson);
                if (accessToken == null) {
                    runOnUiThread(() -> Toast.makeText(this, "取得 token 失敗", Toast.LENGTH_SHORT).show());
                    return;
                }

                callTranslateV3(text, selectedLanguage, accessToken);

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(this, "翻譯錯誤: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
    // 取得 Access Token
    private String getAccessTokenFromJsonString(String jsonStr) throws Exception {
        JSONObject json = new JSONObject(jsonStr);
        String clientEmail = json.getString("client_email");
        String privateKeyPem = json.getString("private_key")
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replace("\\n", "\n").trim();

        byte[] keyBytes = Base64.decode(privateKeyPem, Base64.DEFAULT);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = kf.generatePrivate(spec);

        long now = System.currentTimeMillis() / 1000;
        String header = "{\"alg\":\"RS256\",\"typ\":\"JWT\"}";
        Map<String, Object> claim = new HashMap<>();
        claim.put("iss", clientEmail);
        claim.put("scope", "https://www.googleapis.com/auth/cloud-platform");
        claim.put("aud", "https://oauth2.googleapis.com/token");
        claim.put("iat", now);
        claim.put("exp", now + 3600);

        String header64 = Base64.encodeToString(header.getBytes(), Base64.URL_SAFE | Base64.NO_WRAP);
        String claim64 = Base64.encodeToString(new Gson().toJson(claim).getBytes(), Base64.URL_SAFE | Base64.NO_WRAP);
        String jwt = header64 + "." + claim64;

        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initSign(privateKey);
        sig.update(jwt.getBytes());
        String signature64 = Base64.encodeToString(sig.sign(), Base64.URL_SAFE | Base64.NO_WRAP);

        String assertion = jwt + "." + signature64;

        // 向 Google 換 token
        URL url = new URL("https://oauth2.googleapis.com/token");
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        String body = "grant_type=urn:ietf:params:oauth:grant-type:jwt-bearer&assertion=" + assertion;
        conn.getOutputStream().write(body.getBytes());

        if (conn.getResponseCode() != 200) return null;

        String resp = new String(conn.getInputStream().readAllBytes());
        JSONObject tokenResp = new JSONObject(resp);
        return tokenResp.getString("access_token");
    }

    // 真正呼叫 v3 API
    private void callTranslateV3(String text, String targetLang, String token) {
        String url = "https://translation.googleapis.com/v3/projects/antares-278606/locations/global:translateText";

        try {
            JSONObject payload = new JSONObject();
            JSONArray contents = new JSONArray();
            contents.put(text);
            payload.put("contents", contents);
            payload.put("targetLanguageCode", targetLang);
            payload.put("sourceLanguageCode", "yue");

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, payload,
                    response -> {
                        try {
                            JSONArray translations = response.getJSONArray("translations");
                            String result = translations.getJSONObject(0).getString("translatedText");
                            runOnUiThread(() -> {
                                //translateResult.setText(result);
                                if(result.contains("&#39;t")){
                                    sendToSocket(result.replaceAll("&#39;t","'t"));
                                }else{
                                    sendToSocket(result);
                                }

                                Log.d("翻譯成功", result);
                                //Toast.makeText(this, "result", Toast.LENGTH_SHORT).show();
                            });
                        } catch (Exception e) {
                            runOnUiThread(() -> Toast.makeText(this, "解析失敗", Toast.LENGTH_SHORT).show());
                        }
                    },
                    error -> {
                        String msg = error.getMessage() != null ? error.getMessage() : "未知錯誤";
                        Log.e("TranslateError", msg);
                        runOnUiThread(() -> Toast.makeText(this, "翻譯失敗: " + msg, Toast.LENGTH_SHORT).show());
                    }
            ) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer " + token);
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            requestQueue.add(request);

        } catch (Exception e) {
            runOnUiThread(() -> Toast.makeText(this, "請求錯誤", Toast.LENGTH_SHORT).show());
        }
    }



    private void sendToSocket(String message) {
        new Thread(() -> {
            try (Socket socket = new Socket(InetAddress.getByName(SERVER_IP), SERVER_PORT);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                out.println(message);
                Log.d("Socket", "已發送: " + message);
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Log.e("Socket", "發送消息錯誤: " + e.getMessage());
            }
        }).start();
    }

    private void sendToSocket2(String message) {
        new Thread(() -> {
            try (Socket socket = new Socket(InetAddress.getByName(SERVER_IP), SERVER_PORT2 );
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                out.println(message);
                Log.d("Socket", "已發送: 123 123 : " + message+SERVER_IP);
            } catch (Exception e) {
                Log.e("Socket", "發送消息錯誤: " + e.getMessage());
            }
        }).start();
    }

    private void hideSystemUI() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN //
        );
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideSystemUI();
        }
    }

    private void startSocket() {
        new Thread(() -> {
            ServerSocket serverSocket = null;
            try {
                serverSocket = new ServerSocket(MYOPEN_PORT);
                Log.d("SocketServer", "服務器已啟動在端口 " + MYOPEN_PORT);
                runOnUiThread(() -> Toast.makeText(MainActivity.this,
                        "服務器已啟動在端口 " + MYOPEN_PORT, Toast.LENGTH_SHORT).show());
                while (!isDestroyed()) {  // 檢查 Activity 是否銷毀
                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                        String message = in.readLine();
                        Log.d("SocketServer", "收到: " + message);
                        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show());
                        runOnUiThread(() -> {
                            if (textreceive != null) {  // 添加空值檢查
                                textreceive.setText(message);
                                if("1".equals(addornot)){
                                    String editstr= new String();
                                    editstr=message.replaceAll("隻章魚","張八達通");
                                    editstr = message.replaceAll("章魚","八達通");
                                    for(int i=0;i<pkeys.size();i++){
                                        rules.put(pkeys.get(i),pvalues.get(i));
                                    }
                                    List<Map.Entry<String, String>> sortedRules = new ArrayList<>(rules.entrySet());
                                    sortedRules.sort((a, b) -> Integer.compare(b.getKey().length(), a.getKey().length()));


                                    for (Map.Entry<String, String> entry : sortedRules) {
                                        editstr = editstr.replace(entry.getKey(), entry.getValue());
                                    }
                                    //for(int i=0;i<pkeys.size();i++){
                                        //editstr=editstr.replaceAll(pkeys.get(i),pvalues.get(i));
                                    //}
                                    addMessage(editstr,"0");
                                }

                            }
                        });
                    } catch (IOException e) {
                        Log.e("SocketServer", "處理客戶端錯誤: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                Log.e("SocketServer", "啟動服務器錯誤: " + e.getMessage());
            } finally {
                if (serverSocket != null && !serverSocket.isClosed()) {
                    try {
                        serverSocket.close();
                    } catch (IOException e) {
                        Log.e("SocketServer", "關閉服務器錯誤: " + e.getMessage());
                        Toast.makeText(this, "socket disconnect", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        }).start();
    }

    private void startSocketlog() {
        new Thread(() -> {
            ServerSocket serverSocket = null;
            try {
                serverSocket = new ServerSocket(Log_PORT);
                Log.d("SocketServer", "服務器已啟動在端口 " + Log_PORT);
                runOnUiThread(() -> Toast.makeText(MainActivity.this,
                        "服務器已啟動在端口 " + Log_PORT, Toast.LENGTH_SHORT).show());
                while (!isDestroyed()) {  // 檢查 Activity 是否銷毀
                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                        String message = in.readLine();
                        String [] paxxlogg = message.split("--");
                        paxlog = new ArrayList<>(Arrays.asList(paxxlogg));
                        Log.d("SocketServer", "收到List 是: " + message);


                    } catch (IOException e) {
                        Log.e("SocketServer", "處理客戶端錯誤: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                Log.e("SocketServer", "啟動服務器錯誤: " + e.getMessage());
            } finally {
                if (serverSocket != null && !serverSocket.isClosed()) {
                    try {
                        serverSocket.close();
                    } catch (IOException e) {
                        Log.e("SocketServer", "關閉服務器錯誤: " + e.getMessage());
                        Toast.makeText(this, "socket disconnect", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        }).start();
    }

    private void startServerForLanguage() {
        new Thread(() -> {
            Button btnEnglish = findViewById(R.id.btn_en);
            Button btnJapanese = findViewById(R.id.btn_ja);
            Button btnKorean = findViewById(R.id.btn_ko);

            try (ServerSocket serverSocket = new ServerSocket(passiveLanguageport)) {
                Log.d("SocketServer", "Server started on port " + passiveLanguageport + "用於被client controll language");
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "Server started on port " + passiveLanguageport, Toast.LENGTH_SHORT).show());

                while (true) {
                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                        String message = in.readLine();
                        Log.d("SocketServer", "Received on port " + passiveLanguageport + ": " + message);
                        runOnUiThread(() -> {

                            if (message.equals("en")) {
                                selectedLanguage = "en";
                                btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                                btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色


                                btnEnglish.setBackgroundColor(Color.parseColor("#009183"));
                                btnEnglish.setTextColor(Color.WHITE);
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                btnKorean.setTextColor(Color.parseColor("#003D58"));

                                languagebox.setSelection(0);

                                addMessageforchangelanguage("<< 切換英語 >>","0");
                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }




                            } else if (message.equals("ja")) {
                                selectedLanguage = "ja";
                                btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                                btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色


                                btnJapanese.setBackgroundColor(Color.parseColor("#009183"));
                                btnJapanese.setTextColor(Color.WHITE);

                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                languagebox.setSelection(0);

                                addMessageforchangelanguage("<< 切換日語 >>","0");
                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }else if (message.equals("ko")) {
                                selectedLanguage = "ko-KR";
                                btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

                                btnKorean.setTextColor(Color.WHITE);
                                btnKorean.setBackgroundColor(Color.parseColor("#009183")); //
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                languagebox.setSelection(0);

                                addMessageforchangelanguage("<< 切換韓語 >>","0");
                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("ar")) {
                                languagebox.setSelection(1);
                                selectedLanguage = "ar";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色b

                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));




                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }

                            else if (message.equals("de")) {
                                languagebox.setSelection(3);
                                selectedLanguage = "de";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                addMessageforchangelanguage("<< 切換德語 >>","0");


                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }

                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("fr")) {
                                languagebox.setSelection(2);
                                selectedLanguage = "fr-FR";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));


                                addMessageforchangelanguage("<< 切換法語 >>","0");
                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("hi")) {
                                languagebox.setSelection(4);
                                selectedLanguage = "hi";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));

                                addMessageforchangelanguage("<< 切換印度語 >>","0");

                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("id")) {
                                languagebox.setSelection(5);

                                selectedLanguage = "id";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));



                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }

                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("ms")) {
                                languagebox.setSelection(6);
                                selectedLanguage = "ms";
                                btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnJapanese.setTextColor(Color.parseColor("#003D58"));

                                addMessageforchangelanguage("<< 切換馬來西亞語 >>","0");

                                if("0".equals(conversationstatus)){
                                    clearalllist.performClick();
                                }

                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();


                            }
                            else if (message.equals("nl")) {
                                languagebox.setSelection(7);
                                selectedLanguage = "nl";
                                new Handler(Looper.getMainLooper()).postDelayed(() ->{
                                            btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                            btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                            btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                            btnKorean.setTextColor(Color.parseColor("#003D58"));
                                            btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                            btnJapanese.setTextColor(Color.parseColor("#003D58"));



                                            if("0".equals(conversationstatus)){
                                                clearalllist.performClick();
                                            }
                                            addMessageforchangelanguage("<< 切換荷蘭語 >>","0");
                                        },600);

                            }

                            else if (message.equals("ru")) {
                                languagebox.setSelection(8);
                                selectedLanguage = "ru";
                                new Handler(Looper.getMainLooper()).postDelayed(() ->{
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));



                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                    addMessageforchangelanguage("<< 切換俄語 >>","0");
                                },600);

                            }





                            else if (message.equals("th")) {

                                selectedLanguage = "th";
                                languagebox.setSelection(9);
                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));

                                            if("0".equals(conversationstatus)){
                                                clearalllist.performClick();
                                            }
                                            addMessageforchangelanguage("<< 切換泰語 >>","0");
                                        },600);

                            }
                            else if (message.equals("vi")) {
                                selectedLanguage = "vi";
                                languagebox.setSelection(10);
                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));


                                    addMessageforchangelanguage("<< 切換越南語 >>","0");
                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                        }, 600); }

                            else if (message.equals("es")) {
                                selectedLanguage = "es";
                                languagebox.setSelection(11);
                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));

                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                }, 600); }



                            else if (message.equals("zh")) {
                                selectedLanguage = "zh";
                                languagebox.setSelection(12);

                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                }, 600); }
                            else if (message.equals("cantonese")) {
                                selectedLanguage = "zh-HK";
                                languagebox.setSelection(13);

                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                }, 600); }

                            else if (message.equals("fil-PH")) {
                                selectedLanguage = "fil-PH";
                                languagebox.setSelection(14);

                                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                    btnEnglish.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnJapanese.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色
                                    btnKorean.setBackgroundColor(Color.parseColor("#D3D3D3")); // 浅灰色

                                    btnKorean.setTextColor(Color.parseColor("#003D58"));
                                    btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                    btnJapanese.setTextColor(Color.parseColor("#003D58"));
                                    if("0".equals(conversationstatus)){
                                        clearalllist.performClick();
                                    }
                                }, 600); }


                            else if(message.equals("ENABLE button")){
                                clearalllist.setEnabled(true);
                            }
                            else if (message.equals("client start up")){
                                Log.e("接收到","已收到 client start up");
                                //clearalllist.setEnabled(false);
                                speechRecognizer.stopListening();

                                translatedText ="";
                                //miclogo.setImageResource(imageA_Resource);
                                if (textreceive != null) {  // 添加空值檢查
                                    textreceive.setText("");
                                }
                                textViewResult2.setText("");
                                clearalllist.setText("Tap to start conversation");
                                clearalllist.setBackgroundColor(Color.parseColor("#009183"));

                                clearmessage();
                                addornot="0";
                                conversationstatus = "0";
                                isListening = false;
                                //sendToSocket2("please rank");
                                btnEnglish.setBackgroundColor(Color.parseColor("#BFBFBF"));
                                btnJapanese.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色
                                btnKorean.setBackgroundColor(Color.parseColor("#BFBFBF")); // 浅灰色

                                btnJapanese.setTextColor(Color.WHITE);
                                btnEnglish.setTextColor(Color.parseColor("#003D58"));
                                btnKorean.setTextColor(Color.parseColor("#003D58"));
                                selectedLanguage = "ja";
                                btnJapanese.setBackgroundColor(Color.parseColor("#009183"));
                                //Toast.makeText(MainActivity.this, "Mic Off", Toast.LENGTH_SHORT).show();
                                languagebox.setSelection(0);
                                //Toast.makeText(MainActivity.this, selectedLanguage, Toast.LENGTH_SHORT).show();

                            }
                        });
                    } catch (IOException e) {
                        Log.e("SocketServer", "Error in handling client on port " + passiveLanguageport + ": " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                Log.e("SocketServer", "Error starting server on port " + passiveLanguageport + ": " + e.getMessage());
            }
        }).start();
    }
    private void getIP() {
        new Thread(() -> {
            ServerSocket serverSocket = null;
            try {
                serverSocket = new ServerSocket(Startupportforclient);
                Log.d("SocketServer", "服务已启动在端口 " + Startupportforclient);

                while (!isDestroyed()) {  // 检查 Activity 是否销毁
                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                        String message = in.readLine();
                        if (message != null) {
                            SERVER_IP = message; // 将接收到的值赋给 SERVER_IP
                            Log.d("SocketServer", "接收到的 SERVER_IP: " + SERVER_IP);

                        }
                    } catch (IOException e) {
                        Log.e("SocketServer", "处理客户端错误: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                Log.e("SocketServer", "启动服务器错误: " + e.getMessage());
            } finally {
                if (serverSocket != null && !serverSocket.isClosed()) {
                    try {
                        serverSocket.close();
                    } catch (IOException e) {
                        Log.e("SocketServer", "关闭服务器错误: " + e.getMessage());
                    }
                }
            }
        }).start();
    }



    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "權限已授予", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "權限被拒絕", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void addMessage(String text, String selfOrNot) {


        messages.add(new Message(text, selfOrNot));


        adapter.notifyDataSetChanged(); // 刷新 RecyclerView
        recyclerView.scrollToPosition(messages.size() - 1);

        if("1".equals(selfOrNot)){
            String timestr = LocalDateTime.now().toString();
            sendtocloud(" [Staff :] "+" "+text);
            sendToDB(" [Staff :] "+" "+text);
            stafflog.add(timestr+" [Staff :] "+" "+text);
        }
        else{
            String timestr = LocalDateTime.now().toString();
            sendtocloud(" [Pax :] "+" "+text);
            sendToDB(" [Pax :] "+" "+text);
            stafflog.add(timestr+" [Pax :] "+" "+text);
        }

        d1=LocalDateTime.now();
    }
    private void addMessageforchangelanguage(String text, String selfOrNot) {
        if("1".equals(selfOrNot)){
            String timestr = LocalDateTime.now().toString();
            sendtocloud(" [Staff :] "+" "+text);
            sendToDB(" [Staff :] "+" "+text);
            stafflog.add(timestr+" [Staff :] "+" "+text);
        }
        else{
            String timestr1 = LocalDateTime.now().toString();
            sendtocloud(" [Pax :] "+" "+text);
            sendToDB(" [Pax :] "+" "+text);
            stafflog.add(timestr1+" [Staff :] "+" "+text);
        }
        messages.add(new Message(text, selfOrNot));
        d1=LocalDateTime.now();
        adapter.notifyDataSetChanged();
        recyclerView.scrollToPosition(messages.size() - 1);



    }

    private void clearmessage() {
        messages.clear();
        adapter.notifyDataSetChanged(); // 刷新 RecyclerView
        recyclerView.scrollToPosition(messages.size() - 1);

    }

    public void deleteLastMessage() {
        if (!messages.isEmpty()) {
            int index = messages.size() - 1;

            while (index >= 0) {
                Message lastMessage = messages.get(index);

                if (lastMessage.getSelfOrNot().equals("1")) {
                    lastMessage.setDeleted(true); // 设置删除标志
                    break; // 找到目标消息，退出循环
                }

                index--; // 移动到上一条消息
            }

            adapter.notifyDataSetChanged(); // 通知 Adapter 数据已更改
        }
    }

    private void loadQAMap() {
        // Construct the file path
        File documentsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
        File file = new File(documentsDir, "qa.txt");

        try (FileInputStream fis = new FileInputStream(file);
             InputStreamReader isr = new InputStreamReader(fis, "UTF-8"); // Specify UTF-8 encoding
             BufferedReader br = new BufferedReader(isr)) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    qaMap.put(key, value);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error reading qa.txt: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }

        setupSpinner();
    }


    private void setupSpinner() {
        List<String> question = new ArrayList<>();
        question.add("Frequent Q&A   ▼");
        question.addAll(qaMap.keySet()); // Add keys to the list

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this,
                R.layout.custom_spinner_item, // 默认 Spinner 样式
                question);

        // 3. 设置下拉列表的样式 (可选)
        arrayAdapter.setDropDownViewResource(R.layout.c2);

        // 4. 将 Adapter 设置给 Spinner
        spinnerQandA.setAdapter(arrayAdapter);

        spinnerQandA.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedQuestionKey = (String) parent.getItemAtPosition(position);


                if (qaMap.containsKey(selectedQuestionKey)) {
                    // 触发 addMessage 方法，selfOrNot 为 1
                    String selectedQuestionValue = qaMap.get(selectedQuestionKey);
                    Log.e("select","selectedQuestionValue : "+selectedQuestionValue.replaceAll("@","\n"));
                    addMessage(selectedQuestionValue.replaceAll("@","\n"), "1");

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }

    public static String getCurrentTime() {
        String formatime = formatDateTime(LocalDateTime.now());

        return formatime ;
    }
    private void sendToDB(String message) {
        new Thread(() -> {
            if(deviceid.contains("CUC-HOK-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57002);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb hk", "已發送: " + message);

                } catch (Exception e) {
                    Log.e("Sockettodb hk ", "發送消息錯誤: ", e);
                }
            }else if (deviceid.contains("CUC-AIR1-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57005);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb STAFF ", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb STAFF", "發送消息錯誤: ", e);
                }
            }else if (deviceid.contains("CUC-AIR2-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57006);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    // 清理訊息
                    String cleanedMessage = message != null ? message.trim() : "";
                    // 檢查訊息是否有效
                    if (cleanedMessage.isEmpty() ||
                            cleanedMessage.contains("Cookie: mstshash") ||
                            cleanedMessage.contains("/*?") ||
                            cleanedMessage.matches("[\\[\\]\\{\\},]") || // 過濾單獨的括號或逗號
                            cleanedMessage.contains("translate source") || // 過濾翻譯相關訊息
                            cleanedMessage.contains("\"time\": \"null\"")) {
                        Log.w("Sockettodb", "Ignored invalid message: " + cleanedMessage);
                        return;
                    }
                    out.println(cleanedMessage);
                    Log.d("Sockettodb", "Sent to DB: " + cleanedMessage);
                } catch (Exception e) {
                    Log.e("Sockettodb", "Error sending to DB: " + e.getMessage());
                }
            }else if (deviceid.contains("CUC-TEST-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57009);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb", "發送消息錯誤: ", e);
                }
            }
            else if (deviceid.contains("CUC-OCP-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57012);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb", "發送消息錯誤: ", e);
                }
            }

            else if (deviceid.contains("CUC-TST-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57014);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb", "發送消息錯誤: ", e);
                }
            }
            else if (deviceid.contains("CUC-CAB-STAFF")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57016);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb", "發送消息錯誤: ", e);
                }
            }
            else if (deviceid.contains("CUC-CEN-STAFF")||deviceid.equals("CEN")){
                try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57020);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    out.println(message);
                    Log.d("Sockettodb", "已發送: " + message);
                } catch (Exception e) {
                    Log.e("Sockettodb", "發送消息錯誤: ", e);
                }
            }

        }).start();
    }

    private void sendtocloud(String message){
        if(deviceid.contains("TEST-")){
            CompletableFuture.runAsync(() -> {
                String payload = "(staff)" + message;
                MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                RequestBody body = RequestBody.create(payload, mediaType);
                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url("https://testcuc-573965582201.asia-east1.run.app/test")
                        .post(body)
                        .build();

                int maxRetries = 1;  // 最多重試 1 次（總共發送 2 次）
                int attempt = 0;
                boolean success = false;

                while (attempt <= maxRetries && !success) {
                    attempt++;
                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";

                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud (第" + attempt + "次): " + payload + ", 響應: " + responseBody);
                            success = true;  // 成功則跳出循環
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗 (第" + attempt + "次)，狀態碼: " + response.code() + ", 響應: " + responseBody);
                            if (attempt <= maxRetries) {
                                Log.w("HttpToBatteryDB", "準備第 " + (attempt + 1) + " 次重試...");
                                // 可選：加入延遲，避免瞬間重試
                                Thread.sleep(1000);
                            }
                        }
                    } catch (Exception e) {
                        Log.e("HttpToBatteryDB", "發送消息錯誤 (第" + attempt + "次): ", e);
                        if (attempt <= maxRetries) {
                            Log.w("HttpToBatteryDB", "網絡異常，準備第 " + (attempt + 1) + " 次重試...");
                            try {
                                Thread.sleep(1000);  // 避免連續重試過快
                            } catch (InterruptedException ie) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }

                if (!success) {
                    Log.e("HttpToBatteryDB", "所有重試均失敗，最終放棄發送: " + payload);
                }
            });

        }
        if(deviceid.contains("CAB-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://cenetscab-573965582201.asia-east1.run.app/cab")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });

        }
        if(deviceid.contains("TST-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://cenetscab-573965582201.asia-east1.run.app/ets")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });

        }
        if(deviceid.contains("OCP-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://hokairocp-573965582201.asia-east1.run.app/ocpdata")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });
        }
        if(deviceid.contains("CEN-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://cenetscab-573965582201.asia-east1.run.app/censtaff")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });
        }
        if(deviceid.contains("TKO-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://tko-573965582201.asia-east1.run.app/tkodata")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "TKO已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDBTKO", "TKO發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });
        }
        if(deviceid.contains("AIR1-")){
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = "(staff)"+message;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("https://hokairocp-573965582201.asia-east1.run.app/air1data")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });
        }

    }

    private void sendTobatteryD2(String message) {
        new Thread(() -> {
            try (Socket socket = new Socket(InetAddress.getByName("antares.ksstec.com.hk"), 57004);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                String cleanedMessage = message != null ? message.trim() : "";
                // 檢查訊息是否有效
                if (cleanedMessage.isEmpty() ||
                        cleanedMessage.contains("Cookie: mstshash") ||
                        cleanedMessage.contains("/*?") ||
                        cleanedMessage.matches("[\\[\\]\\{\\},]") || // 過濾單獨的括號或逗號
                        cleanedMessage.contains("translate source") || // 過濾翻譯相關訊息
                        cleanedMessage.contains("translate replacement") || // 過濾翻譯相關訊息
                        cleanedMessage.contains("\"time\": \"null\"")) {
                    Log.w("Sockettodb", "Ignored invalid message: " + cleanedMessage);
                    return;
                }
                String formattedMessage = deviceid.replaceAll("-AUTO","").replaceAll("-PRESS","") + " " + LocalDateTime.now().toString() + " " + cleanedMessage;
                out.println(formattedMessage);
                Log.d("Sockettodb", "已發送: " + formattedMessage);
            } catch (Exception e) {
                Log.e("Sockettodb", "發送消息錯誤: " + e.getMessage(), e);
            }
        }).start();
    }
    private void sendTobatteryDB(String message) {
        CompletableFuture.runAsync(() -> {
            try {
                String payload = message;

                MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                RequestBody body = RequestBody.create(payload, mediaType);

                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url("https://battery-573965582201.asia-east1.run.app/battery")
                        .post(body)
                        .build();

                try (okhttp3.Response response = client.newCall(request).execute()) {
                    String responseBody = response.body() != null ? response.body().string() : "";
                    if (response.isSuccessful()) {
                        Log.d("123HttpToBatteryDB", "123HttpToBatteryDB已發送cloud: " + payload + ", 響應: " + responseBody);
                    } else {
                        Log.e("123HttpToBatteryDB", "發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                    }
                }
            } catch (Exception e) {
                Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
            }
        });
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dateTime.format(formatter);
    }

    private void startServerforlanguageboxdata() {
        new Thread(() -> {
            ServerSocket serverSocket = null;
            try {
                serverSocket = new ServerSocket(8810);
                Log.d("SocketServer", "服务已启动在端口 8810");

                while (!isDestroyed()) {  // 检查 Activity 是否销毁
                    try {
                        Socket clientSocket = serverSocket.accept();
                        handleClient(clientSocket);  // 处理客户端连接
                    } catch (IOException e) {
                        Log.e("SocketServer", "处理客户端错误: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                Log.e("SocketServer", "启动服务器错误: " + e.getMessage());
            } finally {
                if (serverSocket != null && !serverSocket.isClosed()) {
                    try {
                        serverSocket.close();
                    } catch (IOException e) {
                        Log.e("SocketServer", "关闭服务器错误: " + e.getMessage());
                    }
                }
            }
        }).start();
    }
    private static void handleClient(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

            String receivedString = in.readLine();

            // Process the received string
            processReceivedString(receivedString);

            // Update TextView on the main thread



            Log.d("SocketServerwhole", "Received string: " + receivedString);
        } catch (IOException e) {
            Log.e("SocketServer", "Error receiving string: ", e);
        }
    }

    private static void processReceivedString(String receivedString) {
        // Split the received string into lines


        String[] lines = receivedString.split(",,");

        Log.d("SocketServerlines", "長度為" + lines);

        // Iterate through each line and process it
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];

            // Split each line into key and value based on the "=" delimiter
            String[] parts = line.split("=", 2); // Limit to 2 parts to handle values with "="

            // Ensure that the line contains both a key and a value
            if (parts.length == 2) {
                String key = parts[0].trim(); // Trim whitespace from key
                String value = parts[1].trim(); // Trim whitespace from value

                // Create a new FqaModel object and set the key and value
                FqaModel fqaModel = new FqaModel();
                fqaModel.setKey(key);
                fqaModel.setValue(value);

                // Add the FqaModel object to the demolist
                demolist.add(fqaModel);

                Log.d("SocketServerlanguage", "Added to demolist: Key=" + key + ", Value=" + value);
                Log.d("SocketServerlanguage123", "Added to demolist的(1)=" + demolist.get(i).getKey());
            } else {
                Log.w("SocketServerlanguage", "Skipping invalid line: " + line);  // Log invalid lines
            }
        }for(int i=0;i<demolist.size();i++){
            //question.add(demolist.get(i).getKey());

        }


        // Optionally, log the contents of demolist for verification
        Log.d("SocketServer", "demolist size: " + demolist.size());
        for (FqaModel model : demolist) {
            Log.d("SocketServer", "Key: " + model.getKey() + ", Value: " + model.getValue());
        }
    }
    private void sendToSocketforlanguageboxdata(String message) {
        new Thread(() -> {
            try (Socket socket = new Socket(InetAddress.getByName("192.168.10.83"), 8825);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                out.println(message);
                Log.d("Socket", "已發送: " + message);
            } catch (Exception e) {
                Log.e("Socket", "發送消息錯誤: ", e);
            }
        }).start();
    }

    private void spinnerlanguage(){
        question.add("Frequent Q&A       ▼");



        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this,
                R.layout.customfqa, // 默认 Spinner 样式
                question);


        arrayAdapter.setDropDownViewResource(R.layout.c2);


        spinnerQandA.setAdapter(arrayAdapter);

        spinnerQandA.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedQuestion = (String) parent.getItemAtPosition(position);

                // 检查是否选择了 Q1, Q2 或 Q3
                if (!(selectedQuestion.equals("Frequent Q&A       ▼"))) {
                    if("1".equals(conversationstatus)){
                        selectedQuestion=fqaModels.get(position+2).getValue();
                        translateLanguage(fqaModels.get(position+2).getValue(),selectedLanguage);
                        addMessage(selectedQuestion.replaceAll("@","\n"), "1");
                        spinnerQandA.setSelection(0);
                    }
                    spinnerQandA.setSelection(0);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private  void api(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://antares.ksstec.com.hk:57001/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);



        Call<List<FqaModel>> call = apiService.getData();
        if("CUC-HOK-STAFF-PRESS".equals(deviceid)||"CUC-HOK-STAFF-AUTO".equals(deviceid)){
            call = apiService.getDatahk();
        } else if ("CUC-OCP-STAFF".equals(deviceid)||"CUC-OCP-STAFF-PRESS".equals(deviceid)||"CUC-OCP-STAFF-AUTO".equals(deviceid)) {
            call = apiService.getDataocp();
        }else if("CUC-TST-STAFF".equals(deviceid)){
            call = apiService.getDatatst();
        }else if("CUC-CAB-STAFF".equals(deviceid)){
            call = apiService.getDatacab();
        }else if("CUC-CEN-STAFF".equals(deviceid)){
            call = apiService.getDatacen();
        }
        call.enqueue(new Callback<List<FqaModel>>() {
            @Override
            public void onResponse(Call<List<FqaModel>> call, Response<List<FqaModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<FqaModel>f1 = response.body();
                    for (int i = 0; i < f1.size(); i++) {
                        Log.d("MainActivity", "f1的 " + f1.size());

                        fqaModels.add(f1.get(i));

                    }
                    Log.d("MainActivity", "fqamodels的 " + fqaModels.size());

                    can1.setText(fqaModels.get(0).getKey());

                    can2.setText(fqaModels.get(1).getKey());
                    can3.setText(fqaModels.get(2).getKey());
                    for(int i = 3;i<fqaModels.size();i++){
                        question.add(fqaModels.get(i).getKey());
                    }


                } else {
                    Log.e("MainActivity", "Response error: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<FqaModel>> call, Throwable t) {
                Log.e("MainActivity", "Error fetching data", t);
            }
        });
    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Log.e("MainActivity", "keycode key down " + String.valueOf(keyCode));
        Log.e("MainActivity", "keypppp "+String.valueOf(isKeyPressed));
        Log.e("MainActivity", "converstion "+conversationstatus);



        if (keyCode != 79) {
            return false;
        }

        long currentTime = System.currentTimeMillis();


        // Check if this press is within the gap duration of the last press
        pressCount++;
        Log.e("MainActivity", "delta time "+String.valueOf(currentTime - lastPressTime));
        if (currentTime - lastPressTime <= 150) {
            pressCount++;
        } else {
            pressCount = 1; // Reset to single press if gap is too long
        }

        lastPressTime = currentTime;
        Log.e("MainActivity", "micbutton- pressCount "+String.valueOf(pressCount));
        Log.e("MainActivity", "micbutton- keystatus "+String.valueOf(keystatus));

        // Set keystatus based on press count after press duration
        //resetRunnable = () -> {
        if (pressCount == 1) {
               isKeyPressed = true; // Single press
        } else if (pressCount == 3) {
               isKeyPressed = false; // Double press
        }

        if (keyCode == 79 && isKeyPressed&& "0".equals(keystatus)&&"1".equals(conversationstatus)) {

                Log.e("MainActivity", "keycode123 " + String.valueOf(keyCode));
                keystatus ="1";
                if (isimageA) {
                    miclogo.setImageResource(imageA_Resource);

                    stringVoiceText1 = "";
                    stringVoiceText2 = "";
                    addornot = "1";
                }
                    if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.RECORD_AUDIO)
                            == PackageManager.PERMISSION_GRANTED){
                        isListening = true;
                        Intent speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-HK");
                        speechRecognizer.startListening(speechRecognizerIntent);
                        Log.e("MainActivity", "keycode demo demo" );
                    }



                //Toast.makeText(this, "Key Down: KEYCODE_U", Toast.LENGTH_SHORT).show();
            return true; // 消費事件
        }
        if (keyCode == 79&& !isKeyPressed&&"1".equals(keystatus)&&"1".equals(conversationstatus)) {
            Log.e("MainActivity", "keycodeclose " + String.valueOf(keyCode));
            keystatus ="0";
            Log.e("MainActivity", "keycodecloseinside " + String.valueOf(keyCode));
            isListening = false;
            speechRecognizer.stopListening();
            miclogo.setImageResource(img_micdisable); // 恢復原始圖片
            isimageA = true;
            //Toast.makeText(this, "Key Down: KEYCODE_U", Toast.LENGTH_SHORT).show();
            return true; // 消費事件
        }
        return super.onKeyDown(keyCode, event);
    }




    private void api2() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://antares.ksstec.com.hk:57001/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        Call<List<TranslateList>> call = apiService.getData2();
        call.enqueue(new Callback<List<TranslateList>>() {
            @Override
            public void onResponse(Call<List<TranslateList>> call, Response<List<TranslateList>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<TranslateList> t1 = response.body();
                    for (int i = 0; i < t1.size(); i++) {
                        Log.d("MainActivity", "t1的 " + t1.size());
                        TransModels.add(t1.get(i));
                    }
                    //Log.d("MainActivity", "TranslateList的 " + TransModels.size());

                            TransModelsforusing=TransModels;
                    //Log.d("MainActivity", "TransModelsforusing的 " + TransModelsforusing.size());



                } else {
                    Log.e("MainActivity", "TranslateList的 Response error: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<TranslateList>> call, Throwable t) {
                Log.e("MainActivity", "Error fetching data", t);
            }
        });
    }



    private int getBatteryPercentage() {
        IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = registerReceiver(null, intentFilter);
        int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        return (int) ((level / (float) scale) * 100); // 計算百分比
    }
    private String getChargingStatus() {
        IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = registerReceiver(null, intentFilter);

        int status = batteryStatus.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1);

        // 計算電量百分比
        int batteryPercentage = (int) ((level / (float) scale) * 100);

        // 判斷充電狀態
        if (status == BatteryManager.BATTERY_STATUS_CHARGING) {
            return "Charging: " + batteryPercentage + "%";
        } else if (status == BatteryManager.BATTERY_STATUS_FULL) {
            return "Full: " + batteryPercentage + "%";
        } else {
            return "Discharging: " + batteryPercentage + "%";
        }
    }

    @Override
    public void onResume(){
        super.onResume();
        handler.post(runnable11);
        handler.post(runnable22);




    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable11);
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
    }
    private String readFile() {
        try (FileInputStream fis = openFileInput(FILE_NAME)) {
            byte[] data = new byte[fis.available()];
            fis.read(data);
            String text = new String(data);

            return  text;
        } catch (IOException e) {


        }return  null;
    }

    private void initializeFile() {
        File file = new File(getFilesDir(), FILE_NAME); // 獲取文件路徑

        if (!file.exists()) {
            //
            try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
                fos.write("0".getBytes());
            } catch (IOException e) {;
            }
        } else {
            // 文件存在，讀取當前數字並加 1
            try (FileInputStream fis = openFileInput(FILE_NAME)) {
                byte[] data = new byte[fis.available()];
                fis.read(data);
                String text = new String(data);
                int number = Integer.parseInt(text) + 1; // 將數字加一

                // 覆蓋文件內容
                try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
                    fos.write(String.valueOf(number).getBytes()); // 寫入新的數字
                } catch (IOException e) {

                }
            } catch (IOException e) {

            }
        }
    }

    private String readFile2() {
        try (FileInputStream fis = openFileInput(DEVICE_NAME)) {
            byte[] data = new byte[fis.available()];
            fis.read(data);
            String text = new String(data);



            return  text;
        } catch (IOException e) {
            e.printStackTrace();

        }return  null;
    }

    private void initializeFile2() {
        File file = new File(getFilesDir(), DEVICE_NAME);

        if (!file.exists()) {
            //
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Input Required");

            //
            final EditText input = new EditText(this);
            builder.setView(input);

            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String userInput = input.getText().toString();
                    deviceid=userInput;
                    //
                    try (FileOutputStream fos = openFileOutput(DEVICE_NAME, MODE_PRIVATE)) {
                        fos.write(userInput.getBytes());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });

            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel(); // 用戶選擇取消
                }
            });

            builder.show(); // 顯示對話框
        } else {
            // 如果文件存在，讀取文件內容（這一部分可以根據需要保留或修改）
            try (FileInputStream fis = openFileInput(DEVICE_NAME)) {
                byte[] data = new byte[fis.available()];
                fis.read(data);
                String text = new String(data);
                // 這裡可以執行其他操作，例如顯示讀取的內容
            } catch (IOException e) {
                e.printStackTrace();
            }
        }}


    public void setDailyAlarm(Context context) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, YourReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // 設置每天5點觸發
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(Calendar.HOUR_OF_DAY, 5);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);

        // 如果當前時間已經過了5點，設置為明天5點
        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_YEAR, 1);
        }

        // 設置重複鬧鐘
        alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                calendar.getTimeInMillis(),
                AlarmManager.INTERVAL_DAY,
                pendingIntent);
    }

    private String getAppVersionName() {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private double calculateRMS(short[] buffer, int read) {
        double sum = 0;
        for (int i = 0; i < read; i++) {
            sum += buffer[i] * buffer[i];
        }
        return Math.sqrt(sum / read);
    }
    private  void micfunctionOn(){
        miclogo.setImageResource(imageB_Resource);

        stringVoiceText1 = "";
        stringVoiceText2 = "";
        addornot = "1";

        Intent speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-HK");
        speechRecognizer.startListening(speechRecognizerIntent);
        isListening = true;
    }
    private  void micfunctionOff(){
        if (isListening) {
            //addornot = "0";
            speechRecognizer.stopListening(); // 停止語音識別

            isListening = false;

        }
        miclogo.setImageResource(imageA_Resource); // 恢復原始圖片
        isimageA = true;
    }

    private  void stafflogsender(){
        if(stafflog !=null && paxlog != null){
        String paxmessage = String.join("---",paxlog);
        String staffmessage = String.join("---",stafflog);
        String total = paxmessage+"@---pssp---@"+staffmessage;
            CompletableFuture.runAsync(() -> {
                try {
                    String payload = total;

                    MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
                    RequestBody body = RequestBody.create(payload, mediaType);

                    okhttp3.Request request = new okhttp3.Request.Builder()
                            .url("http://antares.ksstec.com.hk:57022/v2")
                            .post(body)
                            .build();

                    try (okhttp3.Response response = client.newCall(request).execute()) {
                        String responseBody = response.body() != null ? response.body().string() : "";
                        if (response.isSuccessful()) {
                            Log.d("HttpToBatteryDB", "HttpToBatteryDB已發送v2: " + payload + ", 響應: " + responseBody);
                        } else {
                            Log.e("HttpToBatteryDB", "v2發送失敗，狀態碼: " + response.code() + ", 響應: " + responseBody);
                        }
                    }
                } catch (Exception e) {
                    Log.e("HttpToBatteryDB", "發送消息錯誤: ", e);
                }
            });

        }
        stafflog.clear();
        paxlog.clear();
    }

    private  void apifordictionary(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://dictioncl-573965582201.asia-east1.run.app/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);



        Call<List<dictmodel>> call = apiService.getDict();

        call.enqueue(new Callback<List<dictmodel>>() {
            @Override
            public void onResponse(Call<List<dictmodel>> call, Response<List<dictmodel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<dictmodel>f1 = response.body();
                    Toast.makeText(MainActivity.this, "f1f1 diction的 "+ f1.size(), Toast.LENGTH_SHORT).show();
                    Toast.makeText(MainActivity.this, "f1f1 diction的 "+ f1.get(0).getId(), Toast.LENGTH_SHORT).show();
                    List<String> data1 = f1.get(0).getTranslatelist();
                    Toast.makeText(MainActivity.this, "data1 ing "+data1.size(), Toast.LENGTH_SHORT).show();
                    skeys.clear();
                    svalues.clear();
                    for (int i = 0; i < data1.size(); i++) {
                        String[] pairs = data1.get(i).split("=", 2);
                        if (pairs.length == 2) {
                            skeys.add(pairs[0]);
                            svalues.add(pairs[1]);
                        }

                    }
                    Toast.makeText(MainActivity.this, "test ing  this is diction 1", Toast.LENGTH_SHORT).show();

                    Toast.makeText(MainActivity.this, "test ing "+skeys.size(), Toast.LENGTH_SHORT).show();
                } else {
                    Log.e("MainActivity", "Response error: " + response.message());
                    Toast.makeText(MainActivity.this, "Response error: " + response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<dictmodel>> call, Throwable t) {
                Log.e("MainActivity", "Error fetching data", t);
            }
        });
    }

    private  void apifordictionary2pax(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://dictioncl-573965582201.asia-east1.run.app/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);



        Call<List<dictmodel>> call = apiService.getDictpax();

        call.enqueue(new Callback<List<dictmodel>>() {
            @Override
            public void onResponse(Call<List<dictmodel>> call, Response<List<dictmodel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<dictmodel>f1 = response.body();
                    Toast.makeText(MainActivity.this, "f1f1pax diction的 "+ f1.size(), Toast.LENGTH_SHORT).show();
                    Toast.makeText(MainActivity.this, "f1f1pax diction的 "+ f1.get(0).getId(), Toast.LENGTH_SHORT).show();
                    List<String> data1 = f1.get(0).getTranslatelist();
                    Toast.makeText(MainActivity.this, "data1pax ing "+data1.size(), Toast.LENGTH_SHORT).show();
                    pkeys.clear();
                    pvalues.clear();
                    for (int i = 0; i < data1.size(); i++) {
                        String[] pairs = data1.get(i).split("=", 2);
                        if (pairs.length == 2) {
                            pkeys.add(pairs[0]);
                            pvalues.add(pairs[1]);
                        }

                    }
                    Toast.makeText(MainActivity.this, "test ing ", Toast.LENGTH_SHORT).show();

                    Toast.makeText(MainActivity.this, "pkeystest ing "+pkeys.size(), Toast.LENGTH_SHORT).show();
                } else {
                    Log.e("MainActivity", "Response error: " + response.message());
                    Toast.makeText(MainActivity.this, "Response error: " + response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<dictmodel>> call, Throwable t) {
                Log.e("MainActivity", "Error fetching data", t);
            }
        });
    }

}