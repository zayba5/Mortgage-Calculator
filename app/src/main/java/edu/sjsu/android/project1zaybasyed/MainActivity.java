package edu.sjsu.android.project1zaybasyed;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.sjsu.android.project1zaybasyed.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int myMargin = (int) getResources().getDimension(R.dimen.large_margin);
            v.setPadding(myMargin, systemBars.top, myMargin, systemBars.bottom - myMargin);
            return insets;
        });

        binding.seekBar.setOnSeekBarChangeListener(new SeekbarAdapter() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                binding.rateText.setText(getString(R.string.rate_label, progress / 10.0));
                reset();
            }
        });

        binding.radioGroup.setOnCheckedChangeListener((group, checkedId) -> reset());
        binding.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> reset());
        binding.principleInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                reset();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.calBtn.setOnClickListener(this::calculate);
        binding.uninstallBtn.setOnClickListener(v -> uninstall());
    }

    void calculate(View view) {
        String pString = binding.principleInput.getText().toString();
        if (!isValid(pString)) {
            binding.resultText.setText(R.string.invalid_input);
            Toast.makeText(this, R.string.invalid_input, Toast.LENGTH_SHORT).show();
            return;
        }
        double principle = Double.parseDouble(pString);
        double interest = binding.seekBar.getProgress() / 10.0;
        int years = getYears();
        boolean tax = binding.checkBox.isChecked();
        double result = Calculator.calculate(principle, interest, years, tax);
        binding.resultText.setText(getString(R.string.result, result));
    }

    int getYears() {
        if (binding.r15.isChecked()) return 15;
        else if (binding.r20.isChecked()) return 20;
        else return 30;
    }

    private boolean isValid(String input) {
        return input.matches("^\\d+(\\.\\d{1,2})?$") && !input.isEmpty();
    }

    private void reset() {
        binding.resultText.setText(R.string.press_calculate);
    }

    private void uninstall() {
        Intent intent = new Intent(Intent.ACTION_DELETE);
        intent.setData(Uri.parse("package:" + getPackageName()));
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == R.id.action_language) {
            Intent intent = new Intent(android.provider.Settings.ACTION_LOCALE_SETTINGS);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}
