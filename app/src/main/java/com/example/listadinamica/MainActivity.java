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

public class MainActivity extends AppCompatActivity {

    EditText nom,ap,am,ed,aler,tel,nseguro,dir,col;
    Button agregar, limpiar;
    Toolbar toolbar;
    SharedPreferences archivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        nom=findViewById(R.id.ed_nombre);
        ap=findViewById(R.id.ed_apep);
        am=findViewById(R.id.ed_apem);
        ed=findViewById(R.id.ed_edad);
        aler=findViewById(R.id.ed_alergias);
        tel=findViewById(R.id.ed_telefono);
        nseguro=findViewById(R.id.ed_no_sc);
        dir=findViewById(R.id.ed_direccion);
        col=findViewById(R.id.ed_colonia);
        agregar=findViewById(R.id.b_agregar);
        limpiar=findViewById(R.id.b_limpiar);

        archivo=this.getSharedPreferences("sesion", Context.MODE_PRIVATE);

        agregar.setOnClickListener(new View.OnClickListener() {//Metodo que utiliza el boton para atenderlo
            @Override
            public void onClick(View view) {//Metodo para que al hacer clic se realice la accion señalada
                onclick_agregar();
            }
        });

        limpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onclick_limpiar();
            }
        });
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
                Toast.makeText(this, "Esta en la pantalla de Registro", Toast.LENGTH_LONG).show();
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
                Intent actualizar = new Intent(this,modificar.class);
                if(informacion.Lista_paciente.size()==0){
                    Toast.makeText(this, "Ingrese un paciente", Toast.LENGTH_SHORT).show();
                }else{
                    startActivity(actualizar);
                }
            break;
            case R.id.bote:
                Intent borrar = new Intent(this,eliminar.class);
                if(informacion.Lista_paciente.size()==0){
                    Toast.makeText(this, "Ingrese un paciente", Toast.LENGTH_SHORT).show();
                }else{
                    startActivity(borrar);
                }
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

    private void onclick_limpiar() {
        Toast.makeText(this, "Se limpio la pantalla", Toast.LENGTH_LONG).show();
        nom.setText("");
        ap.setText("");
        am.setText("");
        ed.setText("");
        aler.setText("");
        tel.setText("");
        nseguro.setText("");
        dir.setText("");
        col.setText("");
    }

    private void onclick_agregar() {
        if(nom.getText().toString().equals("")||ap.getText().toString().equals("")||am.getText().toString().equals("")||ed.getText().toString().equals("")||
                aler.getText().toString().equals("")||tel.getText().toString().equals("")||nseguro.getText().toString().equals("")||
                dir.getText().toString().equals("")||col.getText().toString().equals("")){
            Toast.makeText(this, "Rellene todos los espacios", Toast.LENGTH_LONG).show();
        }
        else {
            Toast.makeText(this, "Se agrego un paciente", Toast.LENGTH_LONG).show();
            Paciente persona = new Paciente();
            persona.setNombre(nom.getText().toString());//Metodo que obtiene la informacion de cada EditText
            persona.setApaterno(ap.getText().toString());
            persona.setAmaterno(am.getText().toString());
            persona.setEdad(ed.getText().toString());
            persona.setAlergias(aler.getText().toString());
            persona.setTelefono(tel.getText().toString());
            persona.setNo_Seguro(nseguro.getText().toString());
            persona.setDireccion(dir.getText().toString());
            persona.setColonia(col.getText().toString());

            informacion.Lista_paciente.add(persona);//Metodo que agrega un elemento a la lista de pacientes a partir del objeto persona
        }
    }
}