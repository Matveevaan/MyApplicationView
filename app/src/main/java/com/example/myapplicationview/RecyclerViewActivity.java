package com.example.myapplicationview;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnimalAdapter adapter;
    private List<Animal> animalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recyclerview);

        initAnimalList();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AnimalAdapter(animalList, new AnimalAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Animal animal) {
                Toast.makeText(RecyclerViewActivity.this,
                        "Выбрано: " + animal.getName() + " (" + animal.getType() + ")",
                        Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);
    }

    private void initAnimalList() {
        animalList = new ArrayList<>();
        animalList.add(new Animal("Лев", "Млекопитающее", "🦁"));
        animalList.add(new Animal("Слон", "Млекопитающее", "🐘"));
        animalList.add(new Animal("Орёл", "Птица", "🦅"));
        animalList.add(new Animal("Дельфин", "Млекопитающее", "🐬"));
        animalList.add(new Animal("Крокодил", "Пресмыкающееся", "🐊"));
        animalList.add(new Animal("Пингвин", "Птица", "🐧"));
        animalList.add(new Animal("Змея", "Пресмыкающееся", "🐍"));
        animalList.add(new Animal("Акула", "Рыба", "🦈"));
        animalList.add(new Animal("Медведь", "Млекопитающее", "🐻"));
        animalList.add(new Animal("Жираф", "Млекопитающее", "🦒"));
    }
}