package com.example.nealalim;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ShoppingListAdapter adapter;
    private RecyclerView recyclerView;
    private EditText etItemName;
    private TabLayout tabLayout;
    private RadioGroup rgCategory;
    private TextView tvSummary;
    private TextView tvEmptyState;
    private String currentCategory = "Market";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        dbHelper = new DatabaseHelper(this);
        
        etItemName = findViewById(R.id.etItemName);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnClearList = findViewById(R.id.btnClearList);
        Button btnClearCompleted = findViewById(R.id.btnClearCompleted);
        recyclerView = findViewById(R.id.recyclerView);
        tabLayout = findViewById(R.id.tabLayout);
        rgCategory = findViewById(R.id.rgCategory);
        tvSummary = findViewById(R.id.tvSummary);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadItems();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentCategory = tab.getText().toString();
                rgCategory.check(currentCategory.equals("Market") ? R.id.rbMarket : R.id.rbPazar);
                loadItems();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        btnAdd.setOnClickListener(v -> {
            addItem();
        });

        etItemName.setOnEditorActionListener((v, actionId, event) -> {
            boolean isEnter = event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP;
            if (isEnter || actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                addItem();
                return true;
            }
            return false;
        });

        rgCategory.setOnCheckedChangeListener((group, checkedId) -> {
            String selectedCategory = checkedId == R.id.rbMarket ? "Market" : "Pazar";
            if (!selectedCategory.equals(currentCategory)) {
                currentCategory = selectedCategory;
                int tabIndex = currentCategory.equals("Market") ? 0 : 1;
                TabLayout.Tab tab = tabLayout.getTabAt(tabIndex);
                if (tab != null) {
                    tab.select();
                } else {
                    loadItems();
                }
            }
        });

        btnClearList.setOnClickListener(v -> {
            showClearListConfirmation();
        });

        btnClearCompleted.setOnClickListener(v -> {
            dbHelper.deleteCompletedItems(currentCategory);
            loadItems();
            Toast.makeText(this, R.string.completed_items_cleared, Toast.LENGTH_SHORT).show();
        });
    }

    private void addItem() {
        String itemName = etItemName.getText().toString().trim();
        if (itemName.isEmpty()) {
            Toast.makeText(this, R.string.empty_item_warning, Toast.LENGTH_SHORT).show();
            return;
        }

        String category = rgCategory.getCheckedRadioButtonId() == R.id.rbMarket ? "Market" : "Pazar";
        dbHelper.insertItem(itemName, category);
        etItemName.setText("");
        loadItems();
    }
    
    private void loadItems() {
        List<ShoppingItem> allItems = dbHelper.getAllItems();
        List<ShoppingItem> filteredList = new ArrayList<>();
        int completedCount = 0;
        
        for (ShoppingItem item : allItems) {
            if (item.getCategory() != null && item.getCategory().equals(currentCategory)) {
                filteredList.add(item);
                if (item.isChecked()) {
                    completedCount++;
                }
            }
        }

        if (adapter == null) {
            adapter = new ShoppingListAdapter(filteredList, dbHelper, new ShoppingListAdapter.OnItemActionListener() {
                @Override
                public void onDeleteItem(ShoppingItem item) {
                    dbHelper.deleteItem(item.getId());
                    loadItems();
                }

                @Override
                public void onItemChanged() {
                    loadItems();
                }
            });
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateList(filteredList);
        }

        int totalCount = filteredList.size();
        int remainingCount = totalCount - completedCount;
        tvSummary.setText(getString(R.string.list_summary, currentCategory, remainingCount, totalCount));
        boolean isEmpty = filteredList.isEmpty();
        recyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        tvEmptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
    }

    private void showClearListConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.clear_list_title)
                .setMessage(R.string.clear_list_message)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.clear, (dialog, which) -> {
                    dbHelper.deleteAllItems();
                    android.content.Intent intent = new android.content.Intent(MainActivity.this, WelcomeActivity.class);
                    startActivity(intent);
                    finish();
                })
                .show();
    }
}
