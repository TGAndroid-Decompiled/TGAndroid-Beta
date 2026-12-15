package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class wd9 {
    public static wd9 B;
    public static wd9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final ud9 b;
    public final ud9 c;
    public final ud9 d;
    public final FrameLayout e;
    public final wd9 f;
    public float g;
    public float h;
    public final td9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final ae9 p;
    public float q;
    public float r;
    public boolean s;
    public final kd9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public wd9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.md9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.ae9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, md9, android.view.View, android.view.View, float, float, ae9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        wd9 wd9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                wd9Var = B;
            } else {
                wd9Var = C;
            }
            if (wd9Var != null) {
                if (z) {
                    wd9Var.c();
                } else {
                    wd9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.md9 r15, defpackage.rg0 r16, android.view.View r17, float r18, float r19, defpackage.ae9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd9.d(org.telegram.ui.ActionBar.e, md9, rg0, android.view.View, float, float, ae9, int, int):void");
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        wd9 wd9Var = B;
        if (wd9Var != null) {
            wd9Var.s = true;
            wd9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        wd9 wd9Var2 = C;
        if (wd9Var2 != null) {
            View view = wd9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(wd9Var2.p);
            } else if (view instanceof lm1) {
                ((lm1) view).a0.b(wd9Var2.p);
            }
        }
    }

    public static void g() {
        wd9 wd9Var = C;
        if (wd9Var != null && !wd9Var.s) {
            wd9Var.s = true;
            wd9Var.y = System.currentTimeMillis();
            if (C.a == 1 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                View view = C.v;
                if (view != null) {
                    view.performHapticFeedback(3);
                }
            }
        }
    }

    public final void c() {
        try {
            boolean z = this.w;
            td9 td9Var = this.i;
            if (z) {
                this.k.removeView(td9Var);
            } else {
                bm.E2(td9Var);
            }
        } catch (Exception unused) {
        }
    }
}
