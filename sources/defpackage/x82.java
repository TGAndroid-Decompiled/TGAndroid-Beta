package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class x82 extends te9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = djc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(z89.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, zf9 zf9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, zf9 zf9Var) {
        if (zf9Var.f == 0) {
            u89 u89Var = (u89) zf9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof y89) {
                y89 y89Var = (y89) O;
                u89Var.a(y89Var, null, z);
                u89Var.d.a(this.x.N.contains(Integer.valueOf(y89Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(z89.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View u89Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                u89Var = new View(context);
                u89Var.setTag(-33024);
            } else {
                u89Var = new View(context);
                u89Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
                u89Var.setTag(-33024);
            }
        } else {
            u89Var = new u89(this.x.c, context, false);
        }
        return new zf9(u89Var);
    }
}
