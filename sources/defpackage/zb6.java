package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class zb6 extends BaseAdapter {
    public int a = -1;
    public final ac6 b;

    public zb6(ac6 ac6Var) {
        this.b = ac6Var;
        a();
    }

    public final void a() {
        u67 u67Var = this.b.c;
        y67 y67Var = u67Var.v;
        if (y67Var != null) {
            u67Var.i();
            ArrayList arrayList = u67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((y67) arrayList.get(i)) == y67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final y67 getItem(int i) {
        u67 u67Var = this.b.c;
        u67Var.i();
        ArrayList arrayList = u67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (y67) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        u67 u67Var = this.b.c;
        u67Var.i();
        int size = u67Var.j.size();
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
        ((q77) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
