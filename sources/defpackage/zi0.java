package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zi0 {
    public final ia5 a;
    public final fb5 b;
    public final jo0 c;
    public final jo0 d;
    public final jo0 e;
    public final gb5 f;
    public final jo0 g;
    public final x95 h;
    public final jb5 i;
    public final jb5 j;
    public Runnable k;
    public final ab5 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public fv5 p;

    public zi0(ia5 ia5Var, fa5 fa5Var) {
        this.a = ia5Var;
        ia5Var.a = new wg0(this, (byte) 2);
        fb5 fb5Var = new fb5();
        this.b = fb5Var;
        fb5Var.a(fa5Var.i());
        ia5Var.G.add(new ga5(fb5Var, fa5Var));
        this.d = new jo0(fb5Var, fb5Var, fb5Var);
        if (Build.VERSION.SDK_INT >= 31) {
            x95 x95Var = new x95();
            this.h = x95Var;
            jb5 jb5Var = new jb5(fb5Var);
            jb5Var.f = fb5Var;
            jb5Var.h = x95Var.d(2);
            this.i = jb5Var;
            jb5 jb5Var2 = new jb5(fb5Var);
            this.j = jb5Var2;
            jb5Var2.f = fb5Var;
            jb5Var2.h = x95Var.d(3);
            jo0 jo0Var = new jo0(jb5Var, jb5Var2, fb5Var);
            this.c = jo0Var;
            jo0Var.j = ia5Var;
            jo0Var.k = true;
            gb5 gb5Var = new gb5(jb5Var, jb5Var2);
            this.f = gb5Var;
            jo0 jo0Var2 = new jo0(jb5Var2, jb5Var2, fb5Var);
            this.g = jo0Var2;
            jo0Var2.j = ia5Var;
            jo0 jo0Var3 = new jo0(gb5Var, jb5Var2, fb5Var);
            this.e = jo0Var3;
            jo0Var3.j = ia5Var;
            jo0Var3.k = true;
            this.l = x95Var.d(1);
            return;
        }
        this.l = hb5.a;
        this.h = null;
        this.i = null;
        this.j = null;
        jo0 jo0Var4 = new jo0(fb5Var, fb5Var, fb5Var);
        this.c = jo0Var4;
        jo0Var4.j = ia5Var;
        this.f = null;
        this.e = jo0Var4;
        this.g = jo0Var4;
    }

    public static oa5 a(ia5 ia5Var, ab5 ab5Var, fb5 fb5Var, View view) {
        oa5 oa5Var = new oa5(ab5Var);
        pa5 pa5Var = new pa5(cn.M(32.0f));
        pa5 pa5Var2 = new pa5(cn.M(56.0f));
        pa5 pa5Var3 = new pa5(cn.M(48.0f));
        if (oa5Var.y != 1) {
            oa5Var.y = 1;
            oa5Var.w = true;
            oa5Var.x = true;
            oa5Var.invalidateSelf();
        }
        oa5Var.K = fb5Var;
        oa5Var.w = true;
        oa5Var.updateColors();
        oa5Var.invalidateSelf();
        oa5Var.M = (short) 160;
        fb5 fb5Var2 = oa5Var.K;
        if (fb5Var2 != null) {
            oa5Var.L = d7c.q1(0.627451f, fb5Var2.b);
        }
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.H = pa5Var;
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.I = pa5Var2;
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.O = (short) 210;
        fb5 fb5Var3 = oa5Var.K;
        if (fb5Var3 != null) {
            oa5Var.N = d7c.q1(0.8235294f, fb5Var3.b);
        }
        oa5Var.x = true;
        oa5Var.invalidateSelf();
        oa5Var.J = pa5Var3;
        oa5Var.x = true;
        oa5Var.invalidateSelf();
        ia5Var.c.add(new ha5(view, oa5Var));
        return oa5Var;
    }

    public static oa5 c(ia5 ia5Var, ab5 ab5Var, fb5 fb5Var, View view, int i, int i2, int i3) {
        oa5 oa5Var = new oa5(ab5Var);
        if (oa5Var.y != 4) {
            oa5Var.y = 4;
            oa5Var.w = true;
            oa5Var.x = true;
            oa5Var.invalidateSelf();
        }
        oa5Var.K = fb5Var;
        oa5Var.w = true;
        oa5Var.updateColors();
        oa5Var.invalidateSelf();
        oa5Var.M = (short) 160;
        fb5 fb5Var2 = oa5Var.K;
        if (fb5Var2 != null) {
            oa5Var.L = d7c.q1(0.627451f, fb5Var2.b);
        }
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.H = new pa5(i);
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.I = new pa5(i2);
        oa5Var.w = true;
        oa5Var.invalidateSelf();
        oa5Var.O = (short) 210;
        fb5 fb5Var3 = oa5Var.K;
        if (fb5Var3 != null) {
            oa5Var.N = d7c.q1(0.8235294f, fb5Var3.b);
        }
        oa5Var.x = true;
        oa5Var.invalidateSelf();
        oa5Var.J = new pa5(i3);
        oa5Var.x = true;
        oa5Var.invalidateSelf();
        ia5Var.c.add(new ha5(view, oa5Var));
        return oa5Var;
    }

    public static int g(int i) {
        return Math.max(cn.M(8.0f), cn.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return cn.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - cn.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        cn.z3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final oa5 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final oa5 d(View view) {
        return c(this.a, this.l, this.b, view, cn.M(28.0f), cn.M(40.0f), cn.M(30.0f));
    }

    public final jb5 e() {
        if (ia5.f().a) {
            return this.j;
        }
        return null;
    }

    public final jb5 f() {
        if (ia5.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, un9 un9Var, View view, z6c z6cVar) {
        this.n = frameLayout;
        this.o = un9Var;
        un9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new yi0(un9Var, frameLayout, (byte) 1);
        this.a.b(un9Var);
        un9Var.setClipToPadding(false);
        l(frameLayout, view, z6cVar);
    }

    public final void k(FrameLayout frameLayout, View view, z6c z6cVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, z6cVar);
    }

    public final void l(FrameLayout frameLayout, View view, z6c z6cVar) {
        if (view != null) {
            cn.F2(view);
            frameLayout.addView(view, eff.e(-1, -2, 48));
            boolean z = view instanceof v3b;
            jo0 jo0Var = this.c;
            if (z) {
                v3b v3bVar = (v3b) view;
                v3bVar.setExtraHeight(cn.M(6.0f));
                mo0 m = che.m(z6cVar);
                v3bVar.d0 = jo0Var;
                v3bVar.e0 = m;
                v3bVar.D();
                v3bVar.E0 = this.e;
                v3bVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(cn.M(6.0f));
                aVar.X0 = true;
                aVar.U(jo0Var, che.m(z6cVar), false);
            }
        }
    }
}
