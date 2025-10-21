package com.example.sununit;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView text=findViewById(R.id.textView);
        TextView text2=findViewById(R.id.textView2);
        EditText edit=findViewById(R.id.editText);
        Button b=findViewById(R.id.button);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input=edit.getText().toString();

                //convert string to double
                double kilos=Double.parseDouble(input);

                //convert kilos to pounds
                double pounds=(conversion(kilos));
                //displaying a conversion
                text2.setText(""+pounds);


            }
        });

    }
    public double conversion(double kilos)
    {
        return kilos*2.20;
    }

}