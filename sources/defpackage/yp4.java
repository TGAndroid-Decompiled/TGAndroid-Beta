package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class yp4 extends ArrayAdapter {
    public final eq4 a;

    public yp4(eq4 eq4Var, Context context) {
        super(context, 0);
        this.a = eq4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        eq4 eq4Var = this.a;
        dq4 dq4Var = eq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = eq4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = dq4Var.b;
            if (dq4Var.e.Q.j != null) {
                z = true;
            }
            gq4.e(view, menuItem, z);
        } else {
            gq4 gq4Var = dq4Var.e.Q;
            Context context = dq4Var.d;
            sp4 sp4Var = gq4.p;
            view = gq4Var.b(context, menuItem, true, false, false);
            int i3 = dq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
