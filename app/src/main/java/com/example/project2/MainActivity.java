package com.example.project2;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    MaterialToolbar toolbar;
    NavigationView navView;
    ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hubungkan komponen XML ke Java
        drawerLayout = findViewById(R.id.drawerLayout);
        toolbar = findViewById(R.id.topAppBar);
        navView = findViewById(R.id.navView);

        setSupportActionBar(toolbar);

        // Mengaktifkan Tombol Menu Samping
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Logika ketika menu samping diklik
        navView.setNavigationItemSelectedListener(item -> {
            handleMenu(item);
            drawerLayout.closeDrawers();
            return true;
        });

        // PENGATURAN TAB LAYOUT (Sesuai Materi)
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        tabLayout.addTab(tabLayout.newTab().setText("Tab 1"));
        tabLayout.addTab(tabLayout.newTab().setText("Tab 2"));
        tabLayout.addTab(tabLayout.newTab().setText("Tab 3"));

        // PENGATURAN VIEW PAGER
        ViewPager viewPager = findViewById(R.id.pager);

        // Di sini kita panggil fragment manager biasa biar gak eror
        pageradapter adapter = new pageradapter(getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);

        // Biar kalau layar digeser, tab atasnya ikut berubah
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (toggle.onOptionsItemSelected(item)) return true;
        handleMenu(item);
        return true;
    }

    private void handleMenu(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_menu1) {
            showSearchDialog();
        } else if (id == R.id.action_menu2) {
            showTimePickerDialog();
        } else if (id == R.id.action_menu3) {
            Toast.makeText(this, "Membuka Menu 3", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    private void showSearchDialog() {
        final EditText input = new EditText(this);
        input.setHint("Ketik yang ingin dicari...");

        new AlertDialog.Builder(this)
                .setTitle("Search Google")
                .setView(input)
                .setPositiveButton("Cari", (d, w) -> {
                    String query = input.getText().toString().trim();
                    if (!query.isEmpty()) {
                        String url = "https://www.google.com/search?q=" + query;
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));
                        startActivity(intent);
                    } else {
                        Toast.makeText(this, "Isi dulu kata kuncinya!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showTimePickerDialog() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(this, (v, h, m) -> {
            String time = String.format(Locale.getDefault(), "%02d:%02d", h, m);
            Toast.makeText(this, "Waktu terpilih: " + time, Toast.LENGTH_SHORT).show();
        }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
    }
}