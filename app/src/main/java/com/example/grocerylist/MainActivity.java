package com.example.grocerylist;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    List <String> items; //declared in MainActivity for easy access

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        items = new ArrayList<>();
        items.add("Brocolli");
        items.add("Noodles");
        EditText entry = findViewById(R.id.editTxt);
        Button btn = findViewById(R.id.button);
        ListView listView = findViewById(R.id.myListView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, // Context
                android.R.layout.simple_list_item_1, // Built-in layout for a single text item
                items // Data source
        );

        listView.setAdapter(adapter);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = String.valueOf(entry.getText());
                items.add(txt);
                adapter.notifyDataSetChanged(); //notify adapter that list has updated
            }
        });


    }
}