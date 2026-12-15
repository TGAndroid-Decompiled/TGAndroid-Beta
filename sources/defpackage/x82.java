package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class x82 extends bg9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = ilc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(ga9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, hh9 hh9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, hh9 hh9Var) {
        if (hh9Var.f == 0) {
            ba9 ba9Var = (ba9) hh9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof fa9) {
                fa9 fa9Var = (fa9) O;
                ba9Var.a(fa9Var, null, z);
                ba9Var.d.a(this.x.N.contains(Integer.valueOf(fa9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(ga9.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ba9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                ba9Var = new View(context);
                ba9Var.setTag(-33024);
            } else {
                ba9Var = new View(context);
                ba9Var.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                ba9Var.setTag(-33024);
            }
        } else {
            ba9Var = new ba9(this.x.c, context, false);
        }
        return new hh9(ba9Var);
    }
}
