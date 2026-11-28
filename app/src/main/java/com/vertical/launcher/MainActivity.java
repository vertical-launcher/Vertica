package com.vertical.launcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(12, 12, 14);
    private final int PANEL = Color.rgb(25, 25, 29);
    private final int RED = Color.rgb(190, 24, 38);
    private final int WHITE = Color.rgb(245, 245, 247);
    private final int MUTED = Color.rgb(165, 165, 172);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        buildScreen();
    }

    private GradientDrawable rounded(
            int color,
            int radiusDp,
            int strokeColor) {

        GradientDrawable d = new GradientDrawable();

        d.setColor(color);

        d.setCornerRadius(
            radiusDp * getResources()
            .getDisplayMetrics().density
        );

        if (strokeColor != Color.TRANSPARENT) {
            d.setStroke(1, strokeColor);
        }

        return d;
    }

    private TextView text(
            String value,
            int size,
            int color,
            boolean bold) {

        TextView t = new TextView(this);

        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);

        t.setTypeface(
            Typeface.DEFAULT,
            bold ? Typeface.BOLD : Typeface.NORMAL
        );

        return t;
    }

    private void buildScreen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        int pad = dp(22);

        page.setPadding(
            pad,
            dp(24),
            pad,
            dp(28)
        );

        scroll.addView(page);

        // HEADER

        LinearLayout header = new LinearLayout(this);

        header.setGravity(Gravity.CENTER_VERTICAL);

        ImageView mark = new ImageView(this);

        mark.setImageResource(
            com.vertical.launcher.R.drawable.vertical_logo
        );

        mark.setScaleType(ImageView.ScaleType.FIT_CENTER);

        header.addView(
            mark,
            new LinearLayout.LayoutParams(dp(52), dp(52))
        );

        LinearLayout brand = new LinearLayout(this);

        brand.setOrientation(LinearLayout.VERTICAL);
        brand.setPadding(dp(12), 0, 0, 0);

        brand.addView(
            text("VERTICAL", 19, WHITE, true)
        );

        brand.addView(
            text("LAUNCHER", 11, RED, true)
        );

        header.addView(
            brand,
            new LinearLayout.LayoutParams(0, -2, 1)
        );

        TextView menu = text("⋮", 30, WHITE, true);

        menu.setGravity(Gravity.CENTER);

        header.addView(
            menu,
            new LinearLayout.LayoutParams(dp(36), dp(48))
        );

        menu.setOnClickListener(v -> showAbout());

        page.addView(header);

        // MAIN TITLE

        TextView eyebrow = text(
            "YOUR WORLD. YOUR WAY.",
            11,
            RED,
            true
        );

        eyebrow.setPadding(0, dp(34), 0, dp(8));

        page.addView(eyebrow);

        page.addView(
            text("Ready to play?", 30, WHITE, true)
        );

        TextView subtitle = text(
            "A clean home for your Minecraft experience.",
            14,
            MUTED,
            false
        );

        LinearLayout.LayoutParams subLp =
            new LinearLayout.LayoutParams(-1, -2);

        subLp.topMargin = dp(7);

        page.addView(subtitle, subLp);

        // HERO PANEL

        LinearLayout hero = new LinearLayout(this);

        hero.setOrientation(LinearLayout.VERTICAL);

        hero.setPadding(
            dp(20),
            dp(22),
            dp(20),
            dp(20)
        );

        hero.setBackground(
            rounded(
                Color.rgb(35, 18, 22),
                20,
                Color.rgb(92, 26, 37)
            )
        );

        LinearLayout.LayoutParams heroLp =
            new LinearLayout.LayoutParams(-1, -2);

        heroLp.topMargin = dp(28);

        page.addView(hero, heroLp);

        hero.addView(
            text("VERTICAL EDITION", 11, RED, true)
        );

        TextView big = text(
            "MINECRAFT",
            27,
            WHITE,
            true
        );

        big.setPadding(0, dp(10), 0, dp(4));

        hero.addView(big);

        hero.addView(
            text(
                "Choose a game profile and configure your setup.",
                13,
                MUTED,
                false
            )
        );

        // VERSION SELECTOR

        TextView versionLabel = text(
            "GAME VERSION",
            11,
            MUTED,
            true
        );

        LinearLayout.LayoutParams labelLp =
            new LinearLayout.LayoutParams(-1, -2);

        labelLp.topMargin = dp(25);

        hero.addView(versionLabel, labelLp);

        Spinner versions = new Spinner(this);

        String[] choices = {
            "Select version",
            "Release 1.21.x",
            "Release 1.20.4",
            "Release 1.19.4"
        };

        ArrayAdapter<String> adapter =
            new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                choices
            );

        versions.setAdapter(adapter);

        versions.setBackground(
            rounded(
                Color.rgb(48, 39, 43),
                12,
                Color.rgb(100, 48, 56)
            )
        );

        LinearLayout.LayoutParams spinnerLp =
            new LinearLayout.LayoutParams(-1, dp(50));

        spinnerLp.topMargin = dp(8);

        hero.addView(versions, spinnerLp);

        // PLAY BUTTON

        Button play = new Button(this);

        play.setText("PLAY  →");
        play.setTextColor(WHITE);
        play.setTextSize(15);

        play.setTypeface(
            Typeface.DEFAULT,
            Typeface.BOLD
        );

        play.setAllCaps(false);

        play.setBackground(
            rounded(RED, 14, Color.TRANSPARENT)
        );

        LinearLayout.LayoutParams playLp =
            new LinearLayout.LayoutParams(-1, dp(54));

        playLp.topMargin = dp(18);

        hero.addView(play, playLp);

        play.setOnClickListener(v -> {

            if (versions.getSelectedItemPosition() == 0) {

                Toast.makeText(
                    this,
                    "Choose a version first.",
                    Toast.LENGTH_SHORT
                ).show();

            } else {

                new AlertDialog.Builder(this)
                    .setTitle("Game runtime required")
                    .setMessage(
                        "This starter project contains the " +
                        "Vertical Launcher interface. To play " +
                        "Minecraft Java on Android, connect a " +
                        "compatible runtime and sign in with " +
                        "an authorized Microsoft account. " +
                        "This app does not bypass account " +
                        "ownership or authentication."
                    )
                    .setPositiveButton("Got it", null)
                    .show();
            }
        });

        // QUICK SETTINGS

        LinearLayout settings = new LinearLayout(this);

        settings.setOrientation(LinearLayout.VERTICAL);

        settings.setPadding(
            dp(18),
            dp(17),
            dp(18),
            dp(17)
        );

        settings.setBackground(
            rounded(
                PANEL,
                17,
                Color.rgb(48, 48, 54)
            )
        );

        LinearLayout.LayoutParams settingsLp =
            new LinearLayout.LayoutParams(-1, -2);

        settingsLp.topMargin = dp(18);

        page.addView(settings, settingsLp);

        settings.addView(
            text("QUICK SETTINGS", 12, RED, true)
        );

        TextView ram = text(
            "Memory allocation",
            16,
            WHITE,
            true
        );

        LinearLayout.LayoutParams ramLp =
            new LinearLayout.LayoutParams(-1, -2);

        ramLp.topMargin = dp(14);

        settings.addView(ram, ramLp);

        settings.addView(
            text(
                "Configure this in your compatible game runtime.",
                13,
                MUTED,
                false
            )
        );

        // ABOUT BUTTON

        Button setup = new Button(this);

        setup.setText("ABOUT THIS LAUNCHER");
        setup.setAllCaps(false);
        setup.setTextColor(WHITE);

        setup.setBackground(
            rounded(
                Color.rgb(40, 40, 45),
                12,
                Color.rgb(65, 65, 72)
            )
        );

        LinearLayout.LayoutParams setupLp =
            new LinearLayout.LayoutParams(-1, dp(48));

        setupLp.topMargin = dp(18);

        page.addView(setup, setupLp);

        setup.setOnClickListener(v -> showAbout());

        // FOOTER

        TextView footer = text(
            "VERTICAL LAUNCHER  •  VERSION 1.0",
            10,
            MUTED,
            true
        );

        footer.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams footLp =
            new LinearLayout.LayoutParams(-1, -2);

        footLp.topMargin = dp(26);

        page.addView(footer, footLp);

        setContentView(scroll);
    }

    private void showAbout() {

        new AlertDialog.Builder(this)
            .setTitle("Vertical Launcher")
            .setMessage(
                "An original black and deep-red launcher UI prototype. " +
                "Game downloading, Microsoft sign-in, and runtime " +
                "integration are not included yet."
            )
            .setPositiveButton("Close", null)
            .show();
    }

    private int dp(int value) {

        return (int) (
            value *
            getResources().getDisplayMetrics().density
            + 0.5f
        );
    }
}