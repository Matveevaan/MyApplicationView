package com.example.myapplicationview;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ListViewActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listview);

        String[] animals = {
                "Лев", "Слон", "Орёл", "Дельфин",
                "Крокодил", "Пингвин", "Змея", "Акула",
                "Медведь", "Жираф", "Тигр", "Волк"
        };

        listView = findViewById(R.id.listView);

        adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                android.R.id.text1,
                animals
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String animalName = animals[position];
            Toast.makeText(ListViewActivity.this,
                    "Выбрано животное: " + animalName,
                    Toast.LENGTH_SHORT).show();
        });
    }
}
