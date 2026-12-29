package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class wq4 extends ArrayAdapter {
    public final cr4 a;

    public wq4(cr4 cr4Var, Context context) {
        super(context, 0);
        this.a = cr4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        cr4 cr4Var = this.a;
        br4 br4Var = cr4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = cr4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = br4Var.b;
            if (br4Var.e.Q.j != null) {
                z = true;
            }
            er4.e(view, menuItem, z);
        } else {
            er4 er4Var = br4Var.e.Q;
            Context context = br4Var.d;
            qq4 qq4Var = er4.p;
            view = er4Var.b(context, menuItem, true, false, false);
            int i3 = br4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
