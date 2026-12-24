package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class zu4 extends ArrayAdapter {
    public final fv4 a;

    public zu4(fv4 fv4Var, Context context) {
        super(context, 0);
        this.a = fv4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        fv4 fv4Var = this.a;
        ev4 ev4Var = fv4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = fv4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = ev4Var.b;
            if (ev4Var.e.Q.j != null) {
                z = true;
            }
            hv4.e(view, menuItem, z);
        } else {
            hv4 hv4Var = ev4Var.e.Q;
            Context context = ev4Var.d;
            tu4 tu4Var = hv4.p;
            view = hv4Var.b(context, menuItem, true, false, false);
            int i3 = ev4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
