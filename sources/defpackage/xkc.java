package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class xkc {
    public final int a;

    public xkc() {
        int i = ykc.K;
        ykc.K = i + 1;
        this.a = i;
    }

    public static void h(xkc xkcVar) {
        if (ykc.M == null) {
            ykc.M = new HashMap();
        }
        if (ykc.L == null) {
            ykc.L = new LongSparseArray();
        }
        Class<?> cls = xkcVar.getClass();
        if (!ykc.M.containsKey(cls)) {
            ykc.M.put(cls, xkcVar);
            ykc.L.put(xkcVar.a, xkcVar);
        }
    }

    public boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.K(ykcVar2);
    }

    public View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        o5 o5Var = new o5(i, k0cVar, context);
        o5Var.setLayoutParams(n6f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.L(ykcVar2);
    }

    public boolean f() {
        return !(this instanceof ru9);
    }

    public boolean g() {
        return this instanceof c32;
    }

    public void a(bi9 bi9Var, View view, ykc ykcVar) {
    }

    public void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
    }
}
