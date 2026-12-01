package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class wl0 {
    public final c25 a;
    public final c25 b;
    public final c25 c;
    public int d;
    public int e;
    public kd9 f;
    public kd9 g;
    public aoc h;
    public ViewGroup i;
    public k15 j;
    public boolean k;

    public wl0(c25 c25Var, c25 c25Var2, c25 c25Var3) {
        this.a = c25Var;
        this.b = c25Var2;
        this.c = c25Var3;
    }

    public final ul0 a(View view) {
        return c(view, null, false);
    }

    public final ul0 b(View view, ml0 ml0Var) {
        return c(view, ml0Var, false);
    }

    public ul0 c(View view, ml0 ml0Var, boolean z) {
        ul0 ul0Var;
        c25 c25Var = this.c;
        c25 c25Var2 = this.a;
        c25 c25Var3 = this.b;
        if (c25Var2 == c25Var3 && c25Var3 == c25Var) {
            if (c25Var2 instanceof vl0) {
                ul0Var = ((vl0) c25Var2).b();
            } else {
                ul0Var = new ul0(c25Var2, c25Var2, c25Var2);
            }
        } else {
            ul0 ul0Var2 = new ul0(c25Var2, c25Var3, c25Var);
            if (c25Var2 instanceof vl0) {
                ((vl0) c25Var2).c(ul0Var2);
            }
            if (c25Var3 != c25Var2 && (c25Var3 instanceof vl0)) {
                ((vl0) c25Var3).c(ul0Var2);
            }
            if (c25Var != c25Var2 && c25Var != c25Var3 && (c25Var instanceof vl0)) {
                ((vl0) c25Var).c(ul0Var2);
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
        kd9 kd9Var = this.g;
        if (kd9Var != null && view != null) {
            kd9Var.add(view);
        }
        k15 k15Var = this.j;
        if (k15Var != null && view != null) {
            k15Var.c.add(new j15(view, ul0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(ul0Var, new WeakReference(view), (byte) 17), z);
        }
        kd9 kd9Var2 = this.f;
        if (kd9Var2 != null) {
            kd9Var2.add(ul0Var);
        }
        return ul0Var;
    }

    public final void d() {
        kd9 kd9Var = this.g;
        if (kd9Var != null) {
            Iterator it = kd9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(aoc aocVar, ViewGroup viewGroup) {
        this.h = aocVar;
        this.i = viewGroup;
    }
}
