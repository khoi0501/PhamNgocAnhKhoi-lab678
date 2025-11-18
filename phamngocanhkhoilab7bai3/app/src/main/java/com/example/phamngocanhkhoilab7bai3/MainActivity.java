package com.example.phamngocanhkhoilab7bai3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private SeekBar redSeekBar;
    private SeekBar greenSeekBar;
    private SeekBar blueSeekBar;
    private TextView redValueText;
    private TextView greenValueText;
    private TextView blueValueText;
    private View rgbPreview;
    private View cmyPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rgbPreview = findViewById(R.id.rgbPreview);
        cmyPreview = findViewById(R.id.cmyPreview);

        ColorControl redControl = initControl(R.id.redControl, R.string.red_label);
        ColorControl greenControl = initControl(R.id.greenControl, R.string.green_label);
        ColorControl blueControl = initControl(R.id.blueControl, R.string.blue_label);

        redSeekBar = redControl.seekBar;
        greenSeekBar = greenControl.seekBar;
        blueSeekBar = blueControl.seekBar;
        redValueText = redControl.valueText;
        greenValueText = greenControl.valueText;
        blueValueText = blueControl.valueText;

        updateColors();
    }

    private ColorControl initControl(int rootId, int labelRes) {
        View root = findViewById(rootId);
        TextView labelText = root.findViewById(R.id.labelText);
        TextView valueText = root.findViewById(R.id.valueText);
        SeekBar seekBar = root.findViewById(R.id.colorSeekBar);

        labelText.setText(labelRes);
        seekBar.setOnSeekBarChangeListener(seekBarChangeListener);
        seekBar.setProgress(128);
        valueText.setText(String.valueOf(seekBar.getProgress()));

        return new ColorControl(seekBar, valueText);
    }

    private final SeekBar.OnSeekBarChangeListener seekBarChangeListener = new SeekBar.OnSeekBarChangeListener() {
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (seekBar == redSeekBar) {
                redValueText.setText(String.valueOf(progress));
            } else if (seekBar == greenSeekBar) {
                greenValueText.setText(String.valueOf(progress));
            } else if (seekBar == blueSeekBar) {
                blueValueText.setText(String.valueOf(progress));
            }
            updateColors();
        }

        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
            // no-op
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
            // no-op
        }
    };

    private void updateColors() {
        if (redSeekBar == null || greenSeekBar == null || blueSeekBar == null) {
            return;
        }

        int r = redSeekBar.getProgress();
        int g = greenSeekBar.getProgress();
        int b = blueSeekBar.getProgress();

        redValueText.setText(String.valueOf(r));
        greenValueText.setText(String.valueOf(g));
        blueValueText.setText(String.valueOf(b));

        int rgbColor = Color.rgb(r, g, b);
        int cmyColor = Color.rgb(255 - r, 255 - g, 255 - b);

        rgbPreview.setBackgroundColor(rgbColor);
        cmyPreview.setBackgroundColor(cmyColor);
    }

    private static class ColorControl {
        private final SeekBar seekBar;
        private final TextView valueText;

        private ColorControl(SeekBar seekBar, TextView valueText) {
            this.seekBar = seekBar;
            this.valueText = valueText;
        }
    }
}