package com.example.phamngocanhkhoibai1lab8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class MonAnAdapter extends BaseAdapter {

    private final Context context;
    private final int layout;
    private final List<MonAn> listMonAn;

    public MonAnAdapter(Context context, int layout, List<MonAn> listMonAn) {
        this.context = context;
        this.layout = layout;
        this.listMonAn = listMonAn;
    }

    @Override
    public int getCount() {
        return listMonAn.size();
    }

    @Override
    public Object getItem(int position) {
        return listMonAn.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private static class ViewHolder {
        ImageView imgHinh;
        TextView txtTen, txtMoTa, txtGia;
        ImageButton btnEdit, btnDelete;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(layout, parent, false);

            holder = new ViewHolder();
            holder.imgHinh = convertView.findViewById(R.id.imgHinh);
            holder.txtTen = convertView.findViewById(R.id.txtTen);
            holder.txtMoTa = convertView.findViewById(R.id.txtMoTa);
            holder.txtGia = convertView.findViewById(R.id.txtGia);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        MonAn monAn = listMonAn.get(position);
        holder.txtTen.setText(monAn.getTen());
        holder.txtMoTa.setText(monAn.getMoTa());
        holder.txtGia.setText(monAn.getGia());
        holder.imgHinh.setImageResource(monAn.getHinh());

        // Theo đề bài, các nút chưa cần xử lý chức năng

        return convertView;
    }
}


