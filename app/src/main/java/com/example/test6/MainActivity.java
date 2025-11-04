package com.example.test6;


import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.example.nestedrecyclerusers.OnUserClickListener;


public class MainActivity extends AppCompatActivity implements OnUserClickListener {

    private List<group> groups;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvOuter = findViewById(R.id.rv_outer);
        rvOuter.setLayoutManager(new LinearLayoutManager(this));

        groups = getSampleData();
        OuterAdapter adapter = new OuterAdapter(groups, this);
        rvOuter.setAdapter(adapter);
    }

    private List<group> getSampleData() {
        List<group> list = new ArrayList<>();

        list.add(new group("دوستان", Arrays.asList(
                new user("علی", 25), new user("سارا", 22), new user("رضا", 28)
        )));

        list.add(new group("همکاران", Arrays.asList(
                new user("مینا", 30), new user("حسین", 35), new user("فاطمه", 29), new user("امیر", 32)
        )));

        list.add(new group("خانواده", Arrays.asList(
                new user("پدر", 55), new user("مادر", 50), new user("برادر", 20)
        )));

        return list;
    }

    @Override
    public void onUserClick(int groupPosition, int userPosition, user user) {
        String groupName = groups.get(groupPosition).getGroupName();
        Toast.makeText(this, groupName + " → " + user.getName() + " (سن: " + user.getAge() + ")", Toast.LENGTH_SHORT).show();
    }

}