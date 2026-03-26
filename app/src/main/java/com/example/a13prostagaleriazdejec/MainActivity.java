package com.example.a13prostagaleriazdejec;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private int _currentImageIndex = 0;
    private boolean _doLoop = false;
    private List<Integer> _imageDrawables;
    private ImageView _ivMain;
    private TextView _tvImageNumber;

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        List<ImageView> imageViews = new ArrayList<ImageView>(Arrays.asList(
//            findViewById(R.id.ivMain),
//            findViewById(R.id.iv1),
//            findViewById(R.id.iv2),
//            findViewById(R.id.iv3),
//            findViewById(R.id.iv4),
//            findViewById(R.id.iv5),
//            findViewById(R.id.iv6)
//        ));

        CheckBox cbDoLoop = findViewById(R.id.cbDoLoop);
        Button btnNextImage = findViewById(R.id.btnNext);
        Button btnPrevImage = findViewById(R.id.btnPrev);

        _tvImageNumber = findViewById(R.id.tvImageNumber);
        _imageDrawables = new ArrayList<>(Arrays.asList(
            R.drawable.flowers,
            R.drawable.forest,
            R.drawable.river,
            R.drawable.sky,
            R.drawable.tucan,
            R.drawable.whale
        ));
        _ivMain = findViewById(R.id.ivMain);

        cbDoLoop.setOnCheckedChangeListener((buttonView, isChecked) -> _doLoop = isChecked);
        btnNextImage.setOnClickListener(v -> updateImage(1));
        btnPrevImage.setOnClickListener(v -> updateImage(-1));
        _ivMain.setOnClickListener(v -> {
            Intent intent = new Intent(this, ImageActivity.class);
            intent.putExtra("imageRes", _imageDrawables.get(_currentImageIndex));
            startActivity(intent);
        });
    }

    @SuppressLint({"DefaultLocale", "UseCompatLoadingForDrawables"})
    private void updateImage(int step)
    {
        final int newIndex = _currentImageIndex + step;

        if (newIndex < 0) {
            if (_doLoop)
                _currentImageIndex = _imageDrawables.size() - 1;
        }
        else if (newIndex >= _imageDrawables.size()) {
            if (_doLoop)
                _currentImageIndex = 0;
        }
        else
            _currentImageIndex = newIndex;

        _tvImageNumber.setText(String.format("%d z %d", _currentImageIndex + 1, _imageDrawables.size()));


        _ivMain.setImageDrawable(getDrawable(_imageDrawables.get(_currentImageIndex)));
    }
}