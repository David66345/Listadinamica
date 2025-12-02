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
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import Global.informacion;
import Pojo.Paciente;
import adaptadores.adaptador;
import adaptadores.adaptador2;

public class eliminar extends AppCompatActivity {

    Button elim;
    Toolbar toolbar;
    RecyclerView rv_eliminar;
    SharedPreferences archivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eliminar);
        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        rv_eliminar = findViewById(R.id.rv_eliminar);
        elim = findViewById(R.id.b_eliminar);

        adaptador2 ave = new adaptador2(this);

        LinearLayoutManager llm_e = new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        rv_eliminar.setLayoutManager(llm_e);
        rv_eliminar.setAdapter(ave);

        elim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onclick_eliminar();
            }
        });

        archivo=this.getSharedPreferences("sesion", Context.MODE_PRIVATE);
    }

    private void onclick_eliminar() {
        if(informacion.Lista_paciente.size()==0){
            Toast.makeText(this, "No hay pacientes a eliminar", Toast.LENGTH_SHORT).show();
            finish();
        } else if(informacion.Lista_eliminar.size()==0){
            Toast.makeText(this, "No selecciono ningún registro", Toast.LENGTH_SHORT).show();
        } else{
            for(int i=0;i<informacion.Lista_eliminar.size();i++){
                Paciente persona = informacion.Lista_eliminar.get(i);
                informacion.Lista_paciente.remove(persona);
            }
            informacion.Lista_eliminar.clear();

            rv_eliminar.getAdapter().notifyDataSetChanged();//notificar cambios al adaptador
            Toast.makeText(this, "Se han eliminado los registros de pacientes", Toast.LENGTH_SHORT).show();
        }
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
                Intent registro = new Intent(this, MainActivity.class);
                startActivity(registro);
                break;
            case R.id.i_lista:
                Intent lista = new Intent(this, lista_dinamica.class);
                if(informacion.Lista_paciente.size()==0){
                    Toast.makeText(this, "Ingrese un paciente", Toast.LENGTH_SHORT).show();
                }else{
                    startActivity(lista);
                }
                break;
            case R.id.i_modificar:
                Intent actualizar = new Intent(this, modificar.class);
                if(informacion.Lista_paciente.size()==0){
                    Toast.makeText(this, "Ingrese un paciente", Toast.LENGTH_SHORT).show();
                }else{
                    startActivity(actualizar);
                }
                break;
            case R.id.bote:
                Toast.makeText(this, "Esta en la pantalla de eliminar", Toast.LENGTH_SHORT).show();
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