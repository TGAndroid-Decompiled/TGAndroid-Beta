package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class x82 extends yf9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = dlc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(da9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, eh9 eh9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        if (eh9Var.f == 0) {
            y99 y99Var = (y99) eh9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ca9) {
                ca9 ca9Var = (ca9) O;
                y99Var.a(ca9Var, null, z);
                y99Var.d.a(this.x.N.contains(Integer.valueOf(ca9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(da9.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                y99Var = new View(context);
                y99Var.setTag(-33024);
            } else {
                y99Var = new View(context);
                y99Var.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                y99Var.setTag(-33024);
            }
        } else {
            y99Var = new y99(this.x.c, context, false);
        }
        return new eh9(y99Var);
    }
}
