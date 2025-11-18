package com.example.phamngocanhkhoiluyentap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MyListViewAdapter extends BaseAdapter {

    private final ArrayList<Product> list;

    public MyListViewAdapter(ArrayList<Product> list) {
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view;
        if (convertView == null) {
            view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.row, parent, false);
        } else {
            view = convertView;
        }

        Product product = (Product) getItem(position);

        ImageView img = view.findViewById(R.id.imgRow);
        TextView txtTitle = view.findViewById(R.id.txtTitle);
        TextView txtContent = view.findViewById(R.id.txtContent);

        img.setImageResource(product.image);
        txtTitle.setText(product.title);
        txtContent.setText(product.content);

        return view;
    }
}


