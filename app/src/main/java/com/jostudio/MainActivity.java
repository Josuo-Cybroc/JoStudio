
package com.jostudio;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(18, 18, 18));

        TextView title = new TextView(this);
        title.setText("JoStudio");
        title.setTextColor(Color.WHITE);
        title.setTextSize(32);

        TextView info = new TextView(this);
        info.setText("Welcome to JoStudio Android");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(16);

        layout.addView(title);
        layout.addView(info);

        setContentView(layout);
    }
}
