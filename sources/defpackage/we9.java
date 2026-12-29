package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class we9 {
    public static we9 B;
    public static we9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final ue9 b;
    public final ue9 c;
    public final ue9 d;
    public final FrameLayout e;
    public final we9 f;
    public float g;
    public float h;
    public final te9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final af9 p;
    public float q;
    public float r;
    public boolean s;
    public final le9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public we9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.ne9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.af9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, ne9, android.view.View, android.view.View, float, float, af9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        we9 we9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                we9Var = B;
            } else {
                we9Var = C;
            }
            if (we9Var != null) {
                if (z) {
                    we9Var.c();
                } else {
                    we9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.ne9 r15, defpackage.hh0 r16, android.view.View r17, float r18, float r19, defpackage.af9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we9.d(org.telegram.ui.ActionBar.e, ne9, hh0, android.view.View, float, float, af9, int, int):void");
    }

    public static int e() {
        return (int) ((nm.M(40.0f) * 2.0f) / nm.p);
    }

    public static void f() {
        we9 we9Var = B;
        if (we9Var != null) {
            we9Var.s = true;
            we9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        we9 we9Var2 = C;
        if (we9Var2 != null) {
            View view = we9Var2.v;
            if (view instanceof pd2) {
                ((pd2) view).R.b(we9Var2.p);
            } else if (view instanceof pm1) {
                ((pm1) view).d0.b(we9Var2.p);
            }
        }
    }

    public static void g() {
        we9 we9Var = C;
        if (we9Var != null && !we9Var.s) {
            we9Var.s = true;
            we9Var.y = System.currentTimeMillis();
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
            te9 te9Var = this.i;
            if (z) {
                this.k.removeView(te9Var);
            } else {
                nm.F2(te9Var);
            }
        } catch (Exception unused) {
        }
    }
}
