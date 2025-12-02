package adaptadores;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.listadinamica.R;
import com.example.listadinamica.carta;

import Global.informacion;

public class adaptador extends RecyclerView.Adapter<adaptador.Miactivity> {//Clase que se utiliza para diseñar un adaptador personalizado para la RecyclerView
    //extends: esta heredando
    //La clase Miactivity es la vista que se utilizará para representar los elementos
public Context context;//objeto que se utiliza para que la clase adaptador pueda acceder a los recursos y servicios del sistema de Android que son necesarios para su funcionamiento

    public adaptador(Context context){//Constructor que se utiliza para inicializar la instancia de la clase adaptador con el objeto de Context proporcionado
        this.context=context;
    }

    @Override
    public adaptador.Miactivity onCreateViewHolder(ViewGroup parent, int viewType) {//se llama cuando se necesita crear un nuevo item para representar un elemento del RecyclerView
        View v = View.inflate(context,R.layout.v_holder,null);
        //Se infla la vista v_holder utilizando el método View.inflate(), para poder desplegar los elementos de otra Activity
        Miactivity objeto = new Miactivity(v);//Se crea un objeto de la clase Miactivity, que se utiliza para mantener una referencia a la vista v_holder y
        //devolverla como resultado de esta función. La vista inflada se pasa como parámetro al constructor de la clase Miactivity
        return objeto;
    }

    @Override
    public void onBindViewHolder(adaptador.Miactivity miniactivity, int position) {//Metodo que vincula los datos y poder mostrarlo en el RecyclerView
        final int pos = position;//manda al final de la lista

        miniactivity.nombre.setText(informacion.Lista_paciente.get(position).getNombre());//Se toman los datos de la lista dinamica, que es la de los pacientes para mostrarlos en pantalla
        miniactivity.appaterno.setText(informacion.Lista_paciente.get(position).getApaterno());//Se toman los datos del nombre y el apellido para mostrarlos, de acuerdo a la posicion de los mismos
        miniactivity.nombre.setOnClickListener(new View.OnClickListener() {//Se agrega el metodo listener para poder hacer clic en el nombre
            @Override
            public void onClick(View v) {
                Intent card = new Intent(context, carta.class);//Por medio de un Intent se manda los datos de la posicion seleccionada para mostrarlos en otra Activity
                card.putExtra("pos",pos);//La Activity tendra un CardView
                context.startActivity(card);
            }
        });
    }

    @Override
    public int getItemCount() {//Metodo que devuelve el número de elementos en la lista de pacientes, para que se puedan visualizar
        return informacion.Lista_paciente.size();//Metodo que devuelve el tamaño de la lista dinamica
    }

    public class Miactivity extends RecyclerView.ViewHolder{
        public TextView nombre,appaterno;
        public Miactivity(View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.txt_nombre);
            appaterno=itemView.findViewById(R.id.txt_apep);
        }
    }
}
