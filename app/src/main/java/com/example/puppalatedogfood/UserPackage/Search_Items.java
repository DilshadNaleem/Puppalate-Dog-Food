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

import com.example.puppalatedogfood.DataBaseHelper;
import com.example.puppalatedogfood.R;

import java.util.ArrayList;
import java.util.List;

public class Search_Items extends AppCompatActivity {
    private SearchView searchView;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private DataBaseHelper dbHelper;
    private List<String> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_items);

        searchView = findViewById(R.id.searchView);
        listView = findViewById(R.id.listView);
        dbHelper = new DataBaseHelper(this);
        itemList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchItems(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchItems(newText);
                return true;
            }
        });
    }

    private void searchItems(String query) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("item",
                new String[]{"itemname", "itemprice", "quantity"},
                "itemname LIKE ? OR itemprice LIKE ? OR quantity LIKE ?",
                new String[]{"%" + query + "%", "%" + query + "%", "%" + query + "%"},
                null, null, null);

        itemList.clear();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String itemName = cursor.getString(cursor.getColumnIndexOrThrow("itemname"));
                String itemPrice = cursor.getString(cursor.getColumnIndexOrThrow("itemprice"));
                String quantity = cursor.getString(cursor.getColumnIndexOrThrow("quantity"));
                itemList.add("Name: " + itemName + "\nPrice: " + itemPrice + "\nQuantity: " + quantity);
            }
            cursor.close();
        }

        if (itemList.isEmpty()) {
            Toast.makeText(this, "No items found", Toast.LENGTH_SHORT).show();
        }

        adapter.notifyDataSetChanged();
    }
}
