package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class z57 extends BaseAdapter {
    public final c67 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public z57(c67 c67Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = c67Var;
        this.f = i;
        a();
    }

    public final void a() {
        c67 c67Var = this.a;
        g67 g67Var = c67Var.v;
        if (g67Var != null) {
            c67Var.i();
            ArrayList arrayList = c67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((g67) arrayList.get(i)) == g67Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final g67 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        c67 c67Var = this.a;
        if (z) {
            c67Var.i();
            l = c67Var.j;
        } else {
            l = c67Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (g67) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        c67 c67Var = this.a;
        if (z) {
            c67Var.i();
            l = c67Var.j;
        } else {
            l = c67Var.l();
        }
        if (this.b < 0) {
            return l.size();
        }
        return l.size() - 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i3 = getItem(i).b;
        int i4 = i - 1;
        if (i4 >= 0) {
            i2 = getItem(i4).b;
        } else {
            i2 = i3;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i3 != i2) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        y67 y67Var = (y67) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        y67Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
