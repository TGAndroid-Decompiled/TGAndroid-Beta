package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class wo4 extends ArrayAdapter {
    public final cp4 a;

    public wo4(cp4 cp4Var, Context context) {
        super(context, 0);
        this.a = cp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        cp4 cp4Var = this.a;
        bp4 bp4Var = cp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = cp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = bp4Var.b;
            if (bp4Var.e.Q.j != null) {
                z = true;
            }
            ep4.e(view, menuItem, z);
        } else {
            ep4 ep4Var = bp4Var.e.Q;
            Context context = bp4Var.d;
            ro4 ro4Var = ep4.p;
            view = ep4Var.b(context, menuItem, true, false, false);
            int i3 = bp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
