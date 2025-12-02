package adaptadores;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listadinamica.R;

import Global.informacion;

public class adaptador2 extends RecyclerView.Adapter<adaptador2.Miactividad> {

    public Context context;

    public adaptador2(Context context){//Constructor que se utiliza para inicializar la instancia de la clase adaptador con el objeto de Context proporcionado
        this.context=context;
    }


    @NonNull
    @Override
    public adaptador2.Miactividad onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = View.inflate(context, R.layout.v_eliminar,null);
        Miactividad objeto = new Miactividad(v);
        return objeto;
    }

    @Override
    public void onBindViewHolder(@NonNull adaptador2.Miactividad miniactividad, int position) {
        final int pos = position;

        miniactividad.nombre.setText(informacion.Lista_paciente.get(position).getNombre());
        miniactividad.apaterno.setText(informacion.Lista_paciente.get(position).getApaterno());
        miniactividad.caja.setChecked(false);
        miniactividad.caja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(((CheckBox)v).isChecked()){
                    informacion.Lista_eliminar.add(informacion.Lista_paciente.get(pos));
                }else if(!((CheckBox)v).isChecked()){
                    informacion.Lista_eliminar.remove(informacion.Lista_paciente.get(pos));
                }else{
                    informacion.Lista_paciente.remove(informacion.Lista_paciente.get(pos));
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return informacion.Lista_paciente.size();
    }

    public class Miactividad extends RecyclerView.ViewHolder {

        public TextView nombre,apaterno;
        public CheckBox caja;

        public Miactividad(@NonNull View itemView) {
            super(itemView);

            nombre = itemView.findViewById(R.id.txt_nom);
            apaterno=itemView.findViewById(R.id.txt_ape);
            caja = itemView.findViewById(R.id.checkBox);
        }
    }
}
