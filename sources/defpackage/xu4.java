package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class xu4 extends ArrayAdapter {
    public final dv4 a;

    public xu4(dv4 dv4Var, Context context) {
        super(context, 0);
        this.a = dv4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        dv4 dv4Var = this.a;
        cv4 cv4Var = dv4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = dv4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = cv4Var.b;
            if (cv4Var.e.Q.j != null) {
                z = true;
            }
            fv4.e(view, menuItem, z);
        } else {
            fv4 fv4Var = cv4Var.e.Q;
            Context context = cv4Var.d;
            ru4 ru4Var = fv4.p;
            view = fv4Var.b(context, menuItem, true, false, false);
            int i3 = cv4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
