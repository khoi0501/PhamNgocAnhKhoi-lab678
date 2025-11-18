package com.example.phamngocanhkhoilab7bai1;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnToast;
    private Button btnDialog;
    private Button btnColoredSelector;
    private Button btnColoredSelectorDisabled;
    private View contentContainer;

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

        initViews();
        setupInteractions();
    }

    private void initViews() {
        btnToast = findViewById(R.id.btnToast);
        btnDialog = findViewById(R.id.btnDialog);
        btnColoredSelector = findViewById(R.id.btnColoredSelector);
        btnColoredSelectorDisabled = findViewById(R.id.btnColoredSelectorDisabled);
        contentContainer = findViewById(R.id.contentContainer);
    }

    private void setupInteractions() {
        btnToast.setOnClickListener(v -> {
            highlightBottomButtons(btnToast);
            showCustomToast();
        });

        btnDialog.setOnClickListener(v -> {
            highlightBottomButtons(btnDialog);
            showCustomDialog();
        });

        View.OnClickListener selectorClickListener = v -> highlightSelectorButtons((Button) v);
        btnColoredSelector.setOnClickListener(selectorClickListener);
        btnColoredSelectorDisabled.setOnClickListener(selectorClickListener);

        contentContainer.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                boolean outsideBottomButtons = !isPointInside(btnToast, event) && !isPointInside(btnDialog, event);
                boolean outsideSelectorButtons = !isPointInside(btnColoredSelector, event)
                        && !isPointInside(btnColoredSelectorDisabled, event);
                if (outsideBottomButtons) {
                    highlightBottomButtons(null);
                }
                if (outsideSelectorButtons) {
                    highlightSelectorButtons(null);
                }
            }
            return false;
        });
    }

    private void showCustomToast() {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.layout_custom_toast, null);

        Toast toast = new Toast(this);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 180);
        toast.show();
    }

    private void showCustomDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.layout_custom_dialog);

        Button btnAccept = dialog.findViewById(R.id.btnDialogAccept);
        Button btnCancel = dialog.findViewById(R.id.btnDialogCancel);
        EditText edtUsername = dialog.findViewById(R.id.edtUsername);
        EditText edtPassword = dialog.findViewById(R.id.edtPassword);

        btnAccept.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Xin chào " + edtUsername.getText().toString(),
                    Toast.LENGTH_SHORT
            ).show();
            dialog.dismiss();
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        dialog.setOnDismissListener((DialogInterface d) -> highlightBottomButtons(null));

        dialog.show();
    }

    private void highlightBottomButtons(Button activeButton) {
        btnToast.setSelected(false);
        btnDialog.setSelected(false);
        if (activeButton != null) {
            activeButton.setSelected(true);
        }
    }

    private void highlightSelectorButtons(Button activeButton) {
        btnColoredSelector.setSelected(false);
        btnColoredSelectorDisabled.setSelected(false);
        if (activeButton != null) {
            activeButton.setSelected(true);
        }
    }

    private boolean isPointInside(View target, MotionEvent event) {
        if (target == null || target.getVisibility() != View.VISIBLE) {
            return false;
        }
        int[] location = new int[2];
        target.getLocationOnScreen(location);
        Rect rect = new Rect(
                location[0],
                location[1],
                location[0] + target.getWidth(),
                location[1] + target.getHeight()
        );
        return rect.contains((int) event.getRawX(), (int) event.getRawY());
    }
}