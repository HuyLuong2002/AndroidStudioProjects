package custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.assignment4.R;
import model.Division;

import java.util.ArrayList;

public class CustomAdapterDivision extends ArrayAdapter<Division> {

    private ArrayList<Division> list_division = new ArrayList<>();

    public CustomAdapterDivision(@NonNull Context context, int resource, @NonNull ArrayList<Division> objects) {
        super(context, resource, objects);
        this.list_division = objects;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = null;
        //inflate layout
        if (view == null) {
            LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(com.example.assignment4.R.layout.my_list_division, parent, false); //với layout_my_list_item là cái sườn để ráp dô listview
        }
        //view holder
        TextView id = view.findViewById(R.id.idDivision);
        TextView name = view.findViewById(R.id.nameDivision);

        if (view != null) {
            id.setText(list_division.get(position).getOcdId());
            name.setText(list_division.get(position).getOcdName());
        }
        return view;
    }
}

