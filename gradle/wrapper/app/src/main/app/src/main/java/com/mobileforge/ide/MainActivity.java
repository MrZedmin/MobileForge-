package com.mobileforge.ide;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout lay = new LinearLayout(this);
        lay.setOrientation(LinearLayout.VERTICAL);
        lay.setBackgroundColor(0xFF000000);

        TextView title = new TextView(this);
        title.setText("Mobile Forge IDE v0.1");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(28);
        title.setPadding(20, 40, 20, 20);
        lay.addView(title);

        EditText editor = new EditText(this);
        editor.setHint("// Code your app here");
        editor.setTextColor(0xFFFFFFFF);
        editor.setHintTextColor(0xFF888888);
        editor.setBackgroundColor(0xFF1E1E1E);
        editor.setTextSize(18);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LayoutParams.MATCH_PARENT, 0, 1f);
        params.setMargins(20, 0, 20, 20);
        editor.setLayoutParams(params);
        lay.addView(editor);

        Button forge = new Button(this);
        forge.setText("FORGE APK");
        forge.setTextSize(20);
        forge.setOnClickListener(v -> Toast.makeText(this, "Self-forge coming soon", Toast.LENGTH_SHORT).show());
        lay.addView(forge);

        setContentView(lay);
    }
}
