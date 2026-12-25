package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class xrc {
    public final int a;

    public xrc() {
        int i = yrc.K;
        yrc.K = i + 1;
        this.a = i;
    }

    public static void h(xrc xrcVar) {
        if (yrc.M == null) {
            yrc.M = new HashMap();
        }
        if (yrc.L == null) {
            yrc.L = new LongSparseArray();
        }
        Class<?> cls = xrcVar.getClass();
        if (!yrc.M.containsKey(cls)) {
            yrc.M.put(cls, xrcVar);
            yrc.L.put(xrcVar.a, xrcVar);
        }
    }

    public boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.K(yrcVar2);
    }

    public View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        o5 o5Var = new o5(i, z6cVar, context);
        o5Var.setLayoutParams(eff.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.L(yrcVar2);
    }

    public boolean f() {
        return !(this instanceof j0a);
    }

    public boolean g() {
        return this instanceof g52;
    }

    public void a(un9 un9Var, View view, yrc yrcVar) {
    }

    public void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
    }
}
