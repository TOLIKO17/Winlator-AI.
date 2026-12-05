
package com.tolik017.winlatorai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int PICK_FILE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 30, 25, 30);
        root.setBackgroundColor(Color.rgb(13, 17, 28));

        TextView title = new TextView(this);
        title.setText("WINLATOR AI");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        root.addView(title);

        TextView version = new TextView(this);
        version.setText("VERSION 11.0");
        version.setTextSize(16);
        version.setTextColor(Color.rgb(0, 200, 150));
        version.setGravity(Gravity.CENTER);

        root.addView(version);

        TextView description = new TextView(this);
        description.setText(
            "\nWindows Emulator for Android\n\n" +
            "Запускай компьютерные программы\n" +
            "и игры на своём телефоне!"
        );
        description.setTextSize(17);
        description.setTextColor(Color.WHITE);
        description.setGravity(Gravity.CENTER);

        root.addView(description);

        Button choose = new Button(this);
        choose.setText("ВЫБРАТЬ EXE-ФАЙЛ");

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            );

        params.topMargin = 40;
        root.addView(choose, params);

        choose.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("*/*");
            startActivityForResult(intent, PICK_FILE);
        });

        TextView status = new TextView(this);
        status.setText("\nStatus: Ready");
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);

        root.addView(status);

        setContentView(root);
    }

    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE &&
            resultCode == RESULT_OK && data != null) {

            Uri file = data.getData();

            Toast.makeText(
                this,
                "Файл выбран!",
                Toast.LENGTH_LONG
            ).show();
        }
    }
}
