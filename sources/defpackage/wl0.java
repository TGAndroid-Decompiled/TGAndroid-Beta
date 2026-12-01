package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class wl0 {
    public final b25 a;
    public final b25 b;
    public final b25 c;
    public int d;
    public int e;
    public ld9 f;
    public ld9 g;
    public eoc h;
    public ViewGroup i;
    public j15 j;
    public boolean k;

    public wl0(b25 b25Var, b25 b25Var2, b25 b25Var3) {
        this.a = b25Var;
        this.b = b25Var2;
        this.c = b25Var3;
    }

    public final ul0 a(View view) {
        return c(view, null, false);
    }

    public final ul0 b(View view, ml0 ml0Var) {
        return c(view, ml0Var, false);
    }

    public ul0 c(View view, ml0 ml0Var, boolean z) {
        ul0 ul0Var;
        b25 b25Var = this.c;
        b25 b25Var2 = this.a;
        b25 b25Var3 = this.b;
        if (b25Var2 == b25Var3 && b25Var3 == b25Var) {
            if (b25Var2 instanceof vl0) {
                ul0Var = ((vl0) b25Var2).b();
            } else {
                ul0Var = new ul0(b25Var2, b25Var2, b25Var2);
            }
        } else {
            ul0 ul0Var2 = new ul0(b25Var2, b25Var3, b25Var);
            if (b25Var2 instanceof vl0) {
                ((vl0) b25Var2).c(ul0Var2);
            }
            if (b25Var3 != b25Var2 && (b25Var3 instanceof vl0)) {
                ((vl0) b25Var3).c(ul0Var2);
            }
            if (b25Var != b25Var2 && b25Var != b25Var3 && (b25Var instanceof vl0)) {
                ((vl0) b25Var).c(ul0Var2);
            }
            ul0Var = ul0Var2;
        }
        if (this.k && !ul0Var.Y) {
            ul0Var.Y = true;
            ul0Var.b0 = true;
        }
        ul0Var.q(ml0Var);
        int i = this.d;
        int i2 = this.e;
        ul0Var.L = i;
        ul0Var.M = i2;
        ld9 ld9Var = this.g;
        if (ld9Var != null && view != null) {
            ld9Var.add(view);
        }
        j15 j15Var = this.j;
        if (j15Var != null && view != null) {
            j15Var.c.add(new i15(view, ul0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(ul0Var, new WeakReference(view), (byte) 17), z);
        }
        ld9 ld9Var2 = this.f;
        if (ld9Var2 != null) {
            ld9Var2.add(ul0Var);
        }
        return ul0Var;
    }

    public final void d() {
        ld9 ld9Var = this.g;
        if (ld9Var != null) {
            Iterator it = ld9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(eoc eocVar, ViewGroup viewGroup) {
        this.h = eocVar;
        this.i = viewGroup;
    }
}
