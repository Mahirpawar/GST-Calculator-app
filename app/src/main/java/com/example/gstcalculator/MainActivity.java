package com.example.gstcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText amt, f_amt, gst_amt;
    private TextView c_gst, s_gst,i_gst,or;
    private RadioGroup radioGroup;
    private float gst_rate = 0.0f;
    private boolean isUpdating = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        amt=findViewById(R.id.editTextText);
        f_amt=findViewById(R.id.editTextText2);
        gst_amt=findViewById(R.id.editTextText3);
        c_gst=findViewById(R.id.textView6);
        s_gst=findViewById(R.id.textView7);
        i_gst=findViewById(R.id.textView9);
        or=findViewById(R.id.textView10);
        radioGroup=findViewById(R.id.radioGroup);


        radioGroup.setOnCheckedChangeListener((group, checkedId) ->{

                    if (checkedId!=-1){
                        RadioButton selectedButton=findViewById(checkedId);
                        if (selectedButton!=null){
                            String gststr = selectedButton.getText().toString().replace("%", "").trim();
                            gst_rate = Float.parseFloat(gststr);

                        }
                    }
                }

                );


        amt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isUpdating) return;
                isUpdating=true;
                String amt_str=amt.getText().toString();
                float base_amount=amt_str.isEmpty()?0:Float.parseFloat(amt_str);
                if (base_amount>0){
                    float gst_value=base_amount*gst_rate/100f;
                    float final_value=base_amount+gst_value;

                    gst_amt.setText(String.format(Locale.getDefault(), "%.2f", gst_value));
                    f_amt.setText(String.format(Locale.getDefault(), "%.2f", final_value));
                    c_gst.setText(String.format(Locale.getDefault(), "₹%.2f", gst_value/2));
                    s_gst.setText(String.format(Locale.getDefault(), "₹%.2f", gst_value/2));
                    i_gst.setText(String.format(Locale.getDefault(), "₹%.2f", gst_value));
                    or.setText("or");

                }
                else {
                    gst_amt.setText("");
                    f_amt.setText("");
                    c_gst.setText("");
                    s_gst.setText("");
                    i_gst.setText("");
                }
                isUpdating=false;

            }
        });
        f_amt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if(isUpdating) return;
                isUpdating=true;

                String final_amt_str=f_amt.getText().toString();
                float final_amount=final_amt_str.isEmpty()?0:Float.parseFloat(final_amt_str);

                if(final_amount>0){
                    float base_value=final_amount/(1+gst_rate/100f);
                    float gst_value=final_amount-base_value;

                    amt.setText(String.format(Locale.getDefault(),"%.2f",base_value));
                    gst_amt.setText(String.format(Locale.getDefault(),"%.2f",gst_value));
                    c_gst.setText(String.format(Locale.getDefault(),"₹%.2f",gst_value/2));
                    s_gst.setText(String.format(Locale.getDefault(),"₹%.2f",gst_value/2));
                    i_gst.setText(String.format(Locale.getDefault(), "₹%.2f", gst_value));
                    or.setText("or");
                }
                else {
                    amt.setText("");
                    gst_amt.setText("");
                    c_gst.setText("");
                    s_gst.setText("");
                    i_gst.setText("");
                }
                isUpdating=false;
            }
        });

        gst_amt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if(isUpdating) return;
                isUpdating=true;

                String gst_amount_str=gst_amt.getText().toString();
                float gst_amount=gst_amount_str.isEmpty()?0:Float.parseFloat(gst_amount_str);

                if(gst_amount>0){
                    float base_value=gst_amount*100f/gst_rate;
                    float final_value=base_value+gst_amount;

                    amt.setText(String.format(Locale.getDefault(),"%.2f",base_value));
                    f_amt.setText(String.format(Locale.getDefault(),"%.2f",final_value));
                    c_gst.setText(String.format(Locale.getDefault(),"₹%.2f",gst_amount/2));
                    s_gst.setText(String.format(Locale.getDefault(),"₹%.2f",gst_amount/2));
                    i_gst.setText(String.format(Locale.getDefault(), "₹%.2f", gst_amount));
                    or.setText("or");
                }
                else {
                    amt.setText("");
                    gst_amt.setText("");
                    c_gst.setText("");
                    s_gst.setText("");
                    i_gst.setText("");
                }
                isUpdating=false;
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public  void  clear(View view){
        amt.setText("");
        gst_amt.setText("");
        c_gst.setText("");
        s_gst.setText("");
        i_gst.setText("");
        or.setText("");
        radioGroup.clearCheck();
        gst_rate = 0.0f;
    }
}