package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class xo4 extends ArrayAdapter {
    public final dp4 a;

    public xo4(dp4 dp4Var, Context context) {
        super(context, 0);
        this.a = dp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        dp4 dp4Var = this.a;
        cp4 cp4Var = dp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = dp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = cp4Var.b;
            if (cp4Var.e.Q.j != null) {
                z = true;
            }
            fp4.e(view, menuItem, z);
        } else {
            fp4 fp4Var = cp4Var.e.Q;
            Context context = cp4Var.d;
            so4 so4Var = fp4.p;
            view = fp4Var.b(context, menuItem, true, false, false);
            int i3 = cp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
