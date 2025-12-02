package com.example.listadinamica;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import Global.informacion;
import Pojo.Paciente;

public class modificar extends AppCompatActivity {

    EditText nombre,apep,apem,edad,alerg,tel,nseguro,dir,col;
    Button anterior,actualizar,siguiente;
    Toolbar toolbar;
    SharedPreferences archivo;
    int pos=0;
    int i=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar);

        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        nombre=findViewById(R.id.ed_nom);
        apep=findViewById(R.id.ed_ap);
        apem=findViewById(R.id.ed_am);
        edad=findViewById(R.id.ed_ed);
        alerg=findViewById(R.id.ed_aler);
        tel=findViewById(R.id.ed_tel);
        nseguro=findViewById(R.id.ed_numsc);
        dir=findViewById(R.id.ed_dir);
        col=findViewById(R.id.ed_col);
        anterior=findViewById(R.id.b_ant);
        actualizar=findViewById(R.id.b_act);
        siguiente=findViewById(R.id.b_sig);

        archivo=this.getSharedPreferences("sesion", Context.MODE_PRIVATE);

        anterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onclick_anterior();
            }
        });

        actualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onclick_actualizar();
            }
        });

        siguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onclick_siguiente();
            }
        });

        mostrar();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);//Metodo para poder utilizar mas de un xml en un mismo java, y poder desplegarlo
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
                startActivity(lista);
                break;
            case R.id.i_modificar:
                Toast.makeText(this, "Esta en la pantalla de modificar", Toast.LENGTH_SHORT).show();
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

    private void onclick_siguiente() {
        if(informacion.Lista_paciente.size()==1){
            Toast.makeText(this, "Solo hay un paciente ingresado", Toast.LENGTH_SHORT).show();
        } else if(i<informacion.Lista_paciente.size()-1){
            pos++;
            i++;
            mostrar();
            Toast.makeText(this, "Información del siguiente paciente", Toast.LENGTH_SHORT).show();
        }else if(i==informacion.Lista_paciente.size()-1){
            pos=0;
            i=0;
            mostrar();
            Toast.makeText(this, "Información del primer paciente", Toast.LENGTH_SHORT).show();
        }
    }

    private void onclick_actualizar() {
        if(nombre.getText().toString().equals("")||apep.getText().toString().equals("")||apem.getText().toString().equals("")||edad.getText().toString().equals("")||
                alerg.getText().toString().equals("")||tel.getText().toString().equals("")||nseguro.getText().toString().equals("")||
                dir.getText().toString().equals("")||col.getText().toString().equals("")){
            Toast.makeText(this, "Rellene todos los espacios", Toast.LENGTH_LONG).show();
        }
        else {
            Toast.makeText(this, "Se actualizo la información del paciente", Toast.LENGTH_LONG).show();
            Paciente persona = new Paciente();
            persona.setNombre(nombre.getText().toString());//Metodo que obtiene la informacion de cada EditText
            persona.setApaterno(apep.getText().toString());
            persona.setAmaterno(apem.getText().toString());
            persona.setEdad(edad.getText().toString());
            persona.setAlergias(alerg.getText().toString());
            persona.setTelefono(tel.getText().toString());
            persona.setNo_Seguro(nseguro.getText().toString());
            persona.setDireccion(dir.getText().toString());
            persona.setColonia(col.getText().toString());

            informacion.Lista_paciente.set(pos,persona);
        }
    }

    private void onclick_anterior() {
        if(informacion.Lista_paciente.size()==1){
            Toast.makeText(this, "Solo hay un paciente ingresado", Toast.LENGTH_SHORT).show();
        } else if(i<informacion.Lista_paciente.size()-1 && i==0){
            pos=informacion.Lista_paciente.size()-1;
            i=informacion.Lista_paciente.size()-1;
            mostrar();
            Toast.makeText(this, "Información del anterior paciente", Toast.LENGTH_SHORT).show();
        }else if(i<=informacion.Lista_paciente.size() && i!=0){
            pos--;
            if(pos!=0) {
                i--;
                mostrar();
                Toast.makeText(this, "Información del anterior paciente", Toast.LENGTH_SHORT).show();
            }else {
                i = 0;
                mostrar();
                Toast.makeText(this, "Información del primer paciente", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void mostrar() {
        nombre.setText(informacion.Lista_paciente.get(pos).getNombre());
        apep.setText(informacion.Lista_paciente.get(pos).getApaterno());
        apem.setText(informacion.Lista_paciente.get(pos).getAmaterno());
        edad.setText(informacion.Lista_paciente.get(pos).getEdad());
        alerg.setText(informacion.Lista_paciente.get(pos).getAlergias());
        tel.setText(informacion.Lista_paciente.get(pos).getTelefono());
        nseguro.setText(informacion.Lista_paciente.get(pos).getNo_Seguro());
        dir.setText(informacion.Lista_paciente.get(pos).getDireccion());
        col.setText(informacion.Lista_paciente.get(pos).getColonia());
    }
}