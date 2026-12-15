package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class yhc {
    public final int a;

    public yhc() {
        int i = zhc.K;
        zhc.K = i + 1;
        this.a = i;
    }

    public static void h(yhc yhcVar) {
        if (zhc.M == null) {
            zhc.M = new HashMap();
        }
        if (zhc.L == null) {
            zhc.L = new LongSparseArray();
        }
        Class<?> cls = yhcVar.getClass();
        if (!zhc.M.containsKey(cls)) {
            zhc.M.put(cls, yhcVar);
            zhc.L.put(yhcVar.a, yhcVar);
        }
    }

    public boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.K(zhcVar2);
    }

    public View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        o5 o5Var = new o5(i, rxbVar, context);
        o5Var.setLayoutParams(x2f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.L(zhcVar2);
    }

    public boolean f() {
        return !(this instanceof qs9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(ag9 ag9Var, View view, zhc zhcVar) {
    }

    public void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
    }
}
