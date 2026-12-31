package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class wa6 extends BaseAdapter {
    public int a = -1;
    public final xa6 b;

    public wa6(xa6 xa6Var) {
        this.b = xa6Var;
        a();
    }

    public final void a() {
        p57 p57Var = this.b.c;
        t57 t57Var = p57Var.v;
        if (t57Var != null) {
            p57Var.i();
            ArrayList arrayList = p57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((t57) arrayList.get(i)) == t57Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final t57 getItem(int i) {
        p57 p57Var = this.b.c;
        p57Var.i();
        ArrayList arrayList = p57Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (t57) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        p57 p57Var = this.b.c;
        p57Var.i();
        int size = p57Var.j.size();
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
        ((l67) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
