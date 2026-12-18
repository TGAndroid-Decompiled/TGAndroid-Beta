package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class yqc {
    public final int a;

    public yqc() {
        int i = zqc.K;
        zqc.K = i + 1;
        this.a = i;
    }

    public static void h(yqc yqcVar) {
        if (zqc.M == null) {
            zqc.M = new HashMap();
        }
        if (zqc.L == null) {
            zqc.L = new LongSparseArray();
        }
        Class<?> cls = yqcVar.getClass();
        if (!zqc.M.containsKey(cls)) {
            zqc.M.put(cls, yqcVar);
            zqc.L.put(yqcVar.a, yqcVar);
        }
    }

    public boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.K(zqcVar2);
    }

    public View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        o5 o5Var = new o5(i, f6cVar, context);
        o5Var.setLayoutParams(zdf.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.L(zqcVar2);
    }

    public boolean f() {
        return !(this instanceof tz9);
    }

    public boolean g() {
        return this instanceof l42;
    }

    public void a(bn9 bn9Var, View view, zqc zqcVar) {
    }

    public void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
    }
}
