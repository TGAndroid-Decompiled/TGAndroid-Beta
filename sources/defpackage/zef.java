package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class zef {
    public final int a;

    public zef() {
        int i = aff.K;
        aff.K = i + 1;
        this.a = i;
    }

    public static void h(zef zefVar) {
        if (aff.M == null) {
            aff.M = new HashMap();
        }
        if (aff.L == null) {
            aff.L = new LongSparseArray();
        }
        Class<?> cls = zefVar.getClass();
        if (!aff.M.containsKey(cls)) {
            aff.M.put(cls, zefVar);
            aff.L.put(zefVar.a, zefVar);
        }
    }

    public boolean c(aff affVar, aff affVar2) {
        return affVar.K(affVar2);
    }

    public View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        p5 p5Var = new p5(i, wueVar, context);
        p5Var.setLayoutParams(g2i.c(-2.0f, -1));
        return p5Var;
    }

    public boolean e(aff affVar, aff affVar2) {
        return affVar.L(affVar2);
    }

    public boolean f() {
        return !(this instanceof wn9);
    }

    public boolean g() {
        return this instanceof a22;
    }

    public void a(rb9 rb9Var, View view, aff affVar) {
    }

    public void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
    }
}
