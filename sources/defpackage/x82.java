package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class x82 extends vf9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = wkc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(aa9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        if (i != 0 && i != 2) {
            return this.r.size();
        }
        return 1;
    }

    @Override
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override
    public final View T(int i, View view) {
        return null;
    }

    @Override
    public final boolean V(int i, int i2, bh9 bh9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, bh9 bh9Var) {
        if (bh9Var.f == 0) {
            v99 v99Var = (v99) bh9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof z99) {
                z99 z99Var = (z99) O;
                v99Var.a(z99Var, null, z);
                v99Var.d.a(this.x.N.contains(Integer.valueOf(z99Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(aa9.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View v99Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                v99Var = new View(context);
                v99Var.setTag(-33024);
            } else {
                v99Var = new View(context);
                v99Var.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                v99Var.setTag(-33024);
            }
        } else {
            v99Var = new v99(this.x.c, context, false);
        }
        return new bh9(v99Var);
    }
}
