package com.example.listadinamica;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import Global.informacion;
import adaptadores.adaptador;

public class lista_dinamica extends AppCompatActivity {

    RecyclerView rv;//Es un objeto o componente que se utiliza para mostrar grandes conjuntos de datos en una lista
    //Puede contener elementos de cualquier tipo, es mas flexible y personalizable
    // los elementos de lista pueden ser creados y reciclados dinámicamente según sea necesario,
    // lo que reduce la cantidad de memoria necesaria para mostrar grandes conjuntos de datos
    Toolbar toolbar;
    SharedPreferences archivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_dinamica);
        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        rv = findViewById(R.id.rv_lista);

        adaptador av = new adaptador(this);//Crea a partir de un constructor una nueva instancia del adaptador llamado adaptador y lo asigna a una variable de instancia av.

        LinearLayoutManager llm = new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        //Se utiliza para administrar el diseño de la lista de elementos en una orientación vertical y no invertida, y lo asigna a una variable de instancia llm a partir de un constructor.
        rv.setLayoutManager(llm);// Establece el administrador de diseño llm en el RecyclerView rv.
        rv.setAdapter(av);//Establece el adaptador av en el RecyclerView rv, lo que permite que los elementos de la lista sean creados y mostrados en la pantalla.

        archivo=this.getSharedPreferences("sesion", Context.MODE_PRIVATE);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.i_registro:
                finish();
                break;
            case R.id.i_lista:
                Toast.makeText(this, "Esta en la pantalla de Lista", Toast.LENGTH_LONG).show();
                break;
            case R.id.i_modificar:
                Intent actualizar = new Intent(this,modificar.class);
                startActivity(actualizar);
                break;
            case R.id.bote:
                Intent borrar = new Intent(this,eliminar.class);
                startActivity(borrar);
                break;
            case R.id.i_dlogin:
                Toast.makeText(this, "Ha cerrado su sesión", Toast.LENGTH_SHORT).show();
                if(archivo.contains("id")){
                    SharedPreferences.Editor editor = archivo.edit();
                    editor.remove("id");
                    /*editor.remove("contra");
                    editor.remove("valido");*/
                    editor.commit();
                    Intent fin = new Intent(this, login.class);
                    startActivity(fin);
                    finish();
                }
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}