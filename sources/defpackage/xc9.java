package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class xc9 {
    public static xc9 B;
    public static xc9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final vc9 b;
    public final vc9 c;
    public final vc9 d;
    public final FrameLayout e;
    public final xc9 f;
    public float g;
    public float h;
    public final uc9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final bd9 p;
    public float q;
    public float r;
    public boolean s;
    public final lc9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public xc9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.nc9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.bd9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, nc9, android.view.View, android.view.View, float, float, bd9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        xc9 xc9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                xc9Var = B;
            } else {
                xc9Var = C;
            }
            if (xc9Var != null) {
                if (z) {
                    xc9Var.c();
                } else {
                    xc9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.nc9 r15, defpackage.rg0 r16, android.view.View r17, float r18, float r19, defpackage.bd9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc9.d(org.telegram.ui.ActionBar.e, nc9, rg0, android.view.View, float, float, bd9, int, int):void");
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        xc9 xc9Var = B;
        if (xc9Var != null) {
            xc9Var.s = true;
            xc9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        xc9 xc9Var2 = C;
        if (xc9Var2 != null) {
            View view = xc9Var2.v;
            if (view instanceof vd2) {
                ((vd2) view).N.b(xc9Var2.p);
            } else if (view instanceof pm1) {
                ((pm1) view).E0.b(xc9Var2.p);
            }
        }
    }

    public static void g() {
        xc9 xc9Var = C;
        if (xc9Var != null && !xc9Var.s) {
            xc9Var.s = true;
            xc9Var.y = System.currentTimeMillis();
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
            uc9 uc9Var = this.i;
            if (z) {
                this.k.removeView(uc9Var);
            } else {
                bm.E2(uc9Var);
            }
        } catch (Exception unused) {
        }
    }
}
