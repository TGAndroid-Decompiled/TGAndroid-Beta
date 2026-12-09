package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class z82 extends cf9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final c92 x;

    public z82(c92 c92Var, Context context) {
        this.x = c92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = njc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(i99.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, ig9 ig9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        if (ig9Var.f == 0) {
            d99 d99Var = (d99) ig9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof h99) {
                h99 h99Var = (h99) O;
                d99Var.a(h99Var, null, z);
                d99Var.d.a(this.x.N.contains(Integer.valueOf(h99Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(i99.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View d99Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                d99Var = new View(context);
                d99Var.setTag(-33024);
            } else {
                d99Var = new View(context);
                d99Var.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                d99Var.setTag(-33024);
            }
        } else {
            d99Var = new d99(this.x.c, context, false);
        }
        return new ig9(d99Var);
    }
}
