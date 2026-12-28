package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zj2 implements bff {
    public final byte a;
    public int b;
    public final View c;

    public zj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override
    public final void a(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                k09 k09Var = (k09) this.c;
                ProfileActivity profileActivity = k09Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                k09Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        nm.i3(new qy8(k09Var, (byte) 3), 500L);
                        return;
                    } else {
                        k09Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        c65 c65Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((s19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                c65Var = ((e) ((k09) view).n).glassEngine;
                c65Var.g();
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    d();
                }
                this.b = i;
                return;
            default:
                return;
        }
    }

    public final void d() {
        s19 s19Var = (s19) this.c;
        if (s19Var.A0 != null) {
            int currentItem = s19Var.getCurrentItem();
            int k = s19Var.A0.k(currentItem) + s19Var.A0.j();
            if (currentItem != k) {
                s19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
