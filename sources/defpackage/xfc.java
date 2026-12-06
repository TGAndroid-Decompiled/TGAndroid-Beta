package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class xfc {
    public final int a;

    public xfc() {
        int i = yfc.K;
        yfc.K = i + 1;
        this.a = i;
    }

    public static void h(xfc xfcVar) {
        if (yfc.M == null) {
            yfc.M = new HashMap();
        }
        if (yfc.L == null) {
            yfc.L = new LongSparseArray();
        }
        Class<?> cls = xfcVar.getClass();
        if (!yfc.M.containsKey(cls)) {
            yfc.M.put(cls, xfcVar);
            yfc.L.put(xfcVar.a, xfcVar);
        }
    }

    public boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.J(yfcVar2);
    }

    public View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        o5 o5Var = new o5(i, nvbVar, context);
        o5Var.setLayoutParams(n0f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.K(yfcVar2);
    }

    public boolean f() {
        return !(this instanceof xq9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(ce9 ce9Var, View view, yfc yfcVar) {
    }

    public void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
    }
}
