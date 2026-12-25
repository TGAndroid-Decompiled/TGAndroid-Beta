package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class ye7 extends BaseAdapter {
    public final bf7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public ye7(bf7 bf7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = bf7Var;
        this.f = i;
        a();
    }

    public final void a() {
        bf7 bf7Var = this.a;
        ff7 ff7Var = bf7Var.v;
        if (ff7Var != null) {
            bf7Var.i();
            ArrayList arrayList = bf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ff7) arrayList.get(i)) == ff7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final ff7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        bf7 bf7Var = this.a;
        if (z) {
            bf7Var.i();
            l = bf7Var.j;
        } else {
            l = bf7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ff7) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        bf7 bf7Var = this.a;
        if (z) {
            bf7Var.i();
            l = bf7Var.j;
        } else {
            l = bf7Var.l();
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
        xf7 xf7Var = (xf7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        xf7Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
