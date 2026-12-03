package com.example.practica3_crearunalistadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Item> lista;

    public ShoppingListAdapter(Context context, ArrayList<Item> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Item getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_shopping, parent, false);
        }
        ImageView imagen = convertView.findViewById(R.id.imgProducto);
        TextView nombre = convertView.findViewById(R.id.txtNombre);
        TextView cantidad = convertView.findViewById(R.id.txtCantidad);
        Button eliminar = convertView.findViewById(R.id.btnEliminar);
        final Item item = getItem(position);

        imagen.setImageResource(item.getImagen());
        nombre.setText(item.getNombre());
        cantidad.setText(context.getString(R.string.quantity_format, item.getCantidad()));

        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.remove(item);
                notifyDataSetChanged();
            }
        });
        return convertView;
    }
}
