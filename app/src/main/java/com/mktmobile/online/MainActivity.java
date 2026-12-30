package com.mktmobile.online;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);

        FrameLayout root = new FrameLayout(this);

        ImageView background = new ImageView(this);
        background.setImageResource(R.drawable.mkt_menu_bg);
        background.setScaleType(ImageView.ScaleType.CENTER_CROP);
        root.addView(background, new FrameLayout.LayoutParams(-1, -1));

        View shade = new View(this);
        shade.setBackground(new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0x55000000, 0x99000000, 0x55000000}));
        root.addView(shade, new FrameLayout.LayoutParams(-1, -1));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER);
        content.setPadding(dp(24), dp(8), dp(24), dp(8));
        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(
                -1, -1, Gravity.CENTER);
        root.addView(content, contentParams);

        TextView title = new TextView(this);
        title.setText("MKT MOBILE");
        title.setTextColor(Color.WHITE);
        title.setTextSize(34);
        title.setTypeface(Typeface.create("sans-serif-condensed", Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        title.setShadowLayer(dp(8), 0, dp(2), 0xCC000000);
        content.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("O N L I N E");
        subtitle.setTextColor(Color.rgb(232, 65, 53));
        subtitle.setTextSize(13);
        subtitle.setTypeface(Typeface.DEFAULT_BOLD);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.bottomMargin = dp(14);
        content.addView(subtitle, subParams);

        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(
                Math.min(dp(330), getResources().getDisplayMetrics().widthPixels / 2), -2);
        content.addView(menu, menuParams);

        addMenuButton(menu, "SINGLE PLAYER", "Одиночная игра");
        addMenuButton(menu, "MODS", "Графические модификации");
        addMenuButton(menu, "ONLINE", "Сетевые бои появятся позже");
        addMenuButton(menu, "SETTINGS", "Настройки приложения");

        TextView footer = new TextView(this);
        footer.setText("MORTAL KOMBAT TRILOGY  •  MOBILE PROJECT");
        footer.setTextColor(0xCCFFFFFF);
        footer.setTextSize(9);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, -2);
        footerParams.topMargin = dp(12);
        content.addView(footer, footerParams);

        setContentView(root);
    }

    private void addMenuButton(LinearLayout parent, String label, String message) {
        TextView button = new TextView(this);
        button.setText(label);
        button.setTextColor(Color.WHITE);
        button.setTextSize(15);
        button.setTypeface(Typeface.create("sans-serif-condensed", Typeface.BOLD));
        button.setGravity(Gravity.CENTER);
        button.setLetterSpacing(0.08f);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0xB8141115);
        bg.setCornerRadius(dp(5));
        bg.setStroke(dp(1), 0xFFD34A3F);
        button.setBackground(bg);
        button.setPadding(dp(16), dp(9), dp(16), dp(9));
        button.setClickable(true);
        button.setFocusable(true);
        button.setOnClickListener(v ->
                Toast.makeText(this, message + " — следующий этап разработки", Toast.LENGTH_SHORT).show());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(42));
        params.bottomMargin = dp(7);
        parent.addView(button, params);
    }
}
