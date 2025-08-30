package com.example.registrationform;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    String[] loc={"Bangalore","Mumbai","Chennai","Mysore","Mangalore","Delhi"};

    String gender,selected_city;

    EditText name;
    RadioGroup rg;
    RadioButton male;
    Button button;
    TextView result;
    AutoCompleteTextView city_autocomplete;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button=findViewById(R.id.button);
        name=findViewById(R.id.name_input);
        city_autocomplete=findViewById(R.id.city_input);
        rg=findViewById(R.id.radiogroup);
button=findViewById(R.id.button);
result=findViewById(R.id.result);

rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        male=findViewById(checkedId);
        gender=male.getText().toString();
    }
});

ArrayAdapter<String> location=new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line,loc);
city_autocomplete.setAdapter(location);
city_autocomplete.setThreshold(1);




button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String n=name.getText().toString();
        selected_city=city_autocomplete.getText().toString();
        result.setText(n+"\n"+gender+"\n"+selected_city);
    }
});

    }
}