package com.efa.fitness;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

final class SportAdapter extends ArrayAdapter<SportActivity> {
    private final int[] categoryNames = {
            R.string.category_strength, R.string.category_endurance,
            R.string.category_team, R.string.category_wellness
    };

    SportAdapter(Context context, List<SportActivity> activities) {
        super(context, 0, activities);
    }

    @Override
    public View getView(int position, View reusable, ViewGroup parent) {
        View view = reusable != null ? reusable : LayoutInflater.from(getContext())
                .inflate(R.layout.item_activity, parent, false);
        SportActivity activity = getItem(position);
        if (activity != null) {
            ((TextView) view.findViewById(R.id.itemName)).setText(activity.name);
            ((TextView) view.findViewById(R.id.itemDescription)).setText(activity.description);
            ((TextView) view.findViewById(R.id.itemCategory))
                    .setText(categoryNames[activity.categoryIndex]);
        }
        return view;
    }
}
