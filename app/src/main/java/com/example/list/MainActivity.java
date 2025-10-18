package com.example.list;

import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView myListView;
    private String[] names;
    private int[] icons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myListView = findViewById(R.id.lv);

        names = getResources().getStringArray(R.array.user_names);

        TypedArray typedArray = getResources().obtainTypedArray(R.array.user_icons);
        icons = new int[typedArray.length()];
        for (int i = 0; i < typedArray.length(); i++) {
            icons[i] = typedArray.getResourceId(i, -1);
        }
        typedArray.recycle();

        myListView.setAdapter(new MyBaseAdapter());
    }

    class MyBaseAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return names.length;
        }

        @Override
        public Object getItem(int position) {
            return names[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = View.inflate(MainActivity.this, R.layout.list_item, null);
            TextView mTextView = view.findViewById(R.id.tv_list);
            ImageView imageView = view.findViewById(R.id.image);

            mTextView.setText(names[position]);
            imageView.setImageResource(icons[position]);

            return view;
        }
    }
}