package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class zbc {
    public final int a;

    public zbc() {
        int i = acc.K;
        acc.K = i + 1;
        this.a = i;
    }

    public static void h(zbc zbcVar) {
        if (acc.M == null) {
            acc.M = new HashMap();
        }
        if (acc.L == null) {
            acc.L = new LongSparseArray();
        }
        Class<?> cls = zbcVar.getClass();
        if (!acc.M.containsKey(cls)) {
            acc.M.put(cls, zbcVar);
            acc.L.put(zbcVar.a, zbcVar);
        }
    }

    public boolean c(acc accVar, acc accVar2) {
        return accVar.I(accVar2);
    }

    public View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        o5 o5Var = new o5(i, trbVar, context);
        o5Var.setLayoutParams(rwe.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(acc accVar, acc accVar2) {
        return accVar.J(accVar2);
    }

    public boolean f() {
        return !(this instanceof nn9);
    }

    public boolean g() {
        return this instanceof a22;
    }

    public void a(ra9 ra9Var, View view, acc accVar) {
    }

    public void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
    }
}
