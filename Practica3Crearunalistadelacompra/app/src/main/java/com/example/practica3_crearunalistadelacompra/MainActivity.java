package com.example.practica3_crearunalistadelacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText edtNombre;
    private EditText edtCantidad;
    private Spinner spinner;
    private ListView listViewCompra;
    private ArrayList<Item> lista;
    private ShoppingListAdapter adaptador;
    private String[] nombres;

    // Imagen predeterminada de cada opcion del Spinner.
    private int[] imagenes = {
            R.drawable.carrito,
            R.drawable.leche,
            R.drawable.pan,
            R.drawable.manzana,
            R.drawable.huevos
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        spinner = findViewById(R.id.spinnerProductos);
        listViewCompra = findViewById(R.id.listViewCompra);
        Button btnAgregar = findViewById(R.id.btnAgregar);

        lista = new ArrayList<Item>();
        adaptador = new ShoppingListAdapter(this, lista);
        listViewCompra.setAdapter(adaptador);

        // Configurar el Spinner.
        nombres = getResources().getStringArray(R.array.products);
        ProductSpinnerAdapter spinnerAdapter =
                new ProductSpinnerAdapter(this, nombres, imagenes);
        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view,
                                       int position, long id) {
                if (position == 0) {
                    edtNombre.setEnabled(true);
                    edtNombre.setText("");
                } else {
                    edtNombre.setText(nombres[position]);
                    edtNombre.setEnabled(false);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarArticulo();
            }
        });

        registerForContextMenu(listViewCompra);
    }

    private void agregarArticulo() {
        int posicion = spinner.getSelectedItemPosition();
        if (posicion < 0 || posicion >= nombres.length) {
            return;
        }

        String nombre;
        if (posicion == 0) {
            nombre = edtNombre.getText().toString().trim();
        } else {
            nombre = nombres[posicion];
        }
        String textoCantidad = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int cantidad = Integer.parseInt(textoCantidad);
            if (cantidad <= 0) {
                Toast.makeText(this, R.string.error_positive, Toast.LENGTH_SHORT).show();
                return;
            }

            int imagen = imagenes[posicion];
            Item item = new Item(nombre, cantidad, imagen);
            lista.add(item);
            adaptador.notifyDataSetChanged();

            if (posicion == 0) {
                edtNombre.setText("");
            }
            edtCantidad.setText("");
            Toast.makeText(this, R.string.added, Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_number, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_contextual, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuAgregar) {
            // Utilizar el mismo formulario que el boton Agregar.
            agregarArticulo();
            return true;
        }

        if (item.getItemId() == R.id.menuEliminar) {
            AdapterView.AdapterContextMenuInfo info =
                    (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
            if (info != null && info.position >= 0 && info.position < lista.size()) {
                lista.remove(info.position);
                adaptador.notifyDataSetChanged();
            }
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
