package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xa2 extends po9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final ab2 x;

    public xa2(ab2 ab2Var, Context context) {
        this.x = ab2Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = hwc.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(vi9.f(i).e());
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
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
    public final boolean V(int i, int i2, vp9 vp9Var) {
        if (i != 0 && i != 2 && i2 < this.r.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        if (vp9Var.f == 0) {
            qi9 qi9Var = (qi9) vp9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ui9) {
                ui9 ui9Var = (ui9) O;
                qi9Var.a(ui9Var, null, z);
                qi9Var.d.a(this.x.Q.contains(Integer.valueOf(ui9Var.a)), false);
            }
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(vi9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View qi9Var;
        Context context = this.w;
        if (i != 0) {
            if (i != 1) {
                qi9Var = new View(context);
                qi9Var.setTag(-33024);
            } else {
                qi9Var = new View(context);
                qi9Var.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                qi9Var.setTag(-33024);
            }
        } else {
            qi9Var = new qi9(this.x.c, context, false);
        }
        return new vp9(qi9Var);
    }
}
