package com.example.puppalatedogfood.UserPackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.DataBaseHelper;
import com.example.puppalatedogfood.R;

import java.util.ArrayList;
import java.util.List;

public class Search_users extends AppCompatActivity {

    private SearchView searchView;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private DataBaseHelper dbHelper;
    private List<String> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_users);


        searchView = findViewById(R.id.searchView);
        listView = findViewById(R.id.listView);
        dbHelper = new DataBaseHelper(this);
        userList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userList);
        listView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchUsers(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchUsers(newText);
                return true;
            }
        });
    }

    private void searchUsers(String query) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("users",
                new String[]{"firstname", "lastname", "email", "address", "usertype"},
                "firstname LIKE ? OR lastname LIKE ? OR email LIKE ? OR address LIKE ? OR usertype LIKE ?",
                new String[]{"%" + query + "%", "%" + query + "%", "%" + query + "%", "%" + query + "%", "%" + query + "%"},
                null, null, null);

        userList.clear();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String firstName = cursor.getString(cursor.getColumnIndexOrThrow("firstname"));
                String lastName = cursor.getString(cursor.getColumnIndexOrThrow("lastname"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
                String userType = cursor.getString(cursor.getColumnIndexOrThrow("usertype"));
                userList.add("Name: " + firstName + " " + lastName + "\nEmail: " + email + "\nAddress: " + address + "\nUser Type: " + userType);
            }
            cursor.close();
        }

        if (userList.isEmpty()) {
            Toast.makeText(this, "No users found", Toast.LENGTH_SHORT).show();
        }

        adapter.notifyDataSetChanged();
    }
}