package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class zd6 extends BaseAdapter {
    public int a = -1;
    public final ae6 b;

    public zd6(ae6 ae6Var) {
        this.b = ae6Var;
        a();
    }

    public final void a() {
        h87 h87Var = this.b.c;
        l87 l87Var = h87Var.v;
        if (l87Var != null) {
            h87Var.i();
            ArrayList arrayList = h87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((l87) arrayList.get(i)) == l87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final l87 getItem(int i) {
        h87 h87Var = this.b.c;
        h87Var.i();
        ArrayList arrayList = h87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (l87) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        h87 h87Var = this.b.c;
        h87Var.i();
        int size = h87Var.j.size();
        if (this.a < 0) {
            return size;
        }
        return size - 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(2131492880, viewGroup, false);
        }
        ((d97) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
