package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zi0 {
    public final ka5 a;
    public final hb5 b;
    public final ko0 c;
    public final ko0 d;
    public final ko0 e;
    public final ib5 f;
    public final ko0 g;
    public final z95 h;
    public final lb5 i;
    public final lb5 j;
    public Runnable k;
    public final cb5 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public jv5 p;

    public zi0(ka5 ka5Var, ha5 ha5Var) {
        this.a = ka5Var;
        ka5Var.a = new wg0(this, (byte) 2);
        hb5 hb5Var = new hb5();
        this.b = hb5Var;
        hb5Var.a(ha5Var.i());
        ka5Var.G.add(new ia5(hb5Var, ha5Var));
        this.d = new ko0(hb5Var, hb5Var, hb5Var);
        if (Build.VERSION.SDK_INT >= 31) {
            z95 z95Var = new z95();
            this.h = z95Var;
            lb5 lb5Var = new lb5(hb5Var);
            lb5Var.f = hb5Var;
            lb5Var.h = z95Var.d(2);
            this.i = lb5Var;
            lb5 lb5Var2 = new lb5(hb5Var);
            this.j = lb5Var2;
            lb5Var2.f = hb5Var;
            lb5Var2.h = z95Var.d(3);
            ko0 ko0Var = new ko0(lb5Var, lb5Var2, hb5Var);
            this.c = ko0Var;
            ko0Var.j = ka5Var;
            ko0Var.k = true;
            ib5 ib5Var = new ib5(lb5Var, lb5Var2);
            this.f = ib5Var;
            ko0 ko0Var2 = new ko0(lb5Var2, lb5Var2, hb5Var);
            this.g = ko0Var2;
            ko0Var2.j = ka5Var;
            ko0 ko0Var3 = new ko0(ib5Var, lb5Var2, hb5Var);
            this.e = ko0Var3;
            ko0Var3.j = ka5Var;
            ko0Var3.k = true;
            this.l = z95Var.d(1);
            return;
        }
        this.l = jb5.a;
        this.h = null;
        this.i = null;
        this.j = null;
        ko0 ko0Var4 = new ko0(hb5Var, hb5Var, hb5Var);
        this.c = ko0Var4;
        ko0Var4.j = ka5Var;
        this.f = null;
        this.e = ko0Var4;
        this.g = ko0Var4;
    }

    public static qa5 a(ka5 ka5Var, cb5 cb5Var, hb5 hb5Var, View view) {
        qa5 qa5Var = new qa5(cb5Var);
        ra5 ra5Var = new ra5(cn.M(32.0f));
        ra5 ra5Var2 = new ra5(cn.M(56.0f));
        ra5 ra5Var3 = new ra5(cn.M(48.0f));
        if (qa5Var.y != 1) {
            qa5Var.y = 1;
            qa5Var.w = true;
            qa5Var.x = true;
            qa5Var.invalidateSelf();
        }
        qa5Var.K = hb5Var;
        qa5Var.w = true;
        qa5Var.updateColors();
        qa5Var.invalidateSelf();
        qa5Var.M = (short) 160;
        hb5 hb5Var2 = qa5Var.K;
        if (hb5Var2 != null) {
            qa5Var.L = l8c.q1(0.627451f, hb5Var2.b);
        }
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.H = ra5Var;
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.I = ra5Var2;
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.O = (short) 210;
        hb5 hb5Var3 = qa5Var.K;
        if (hb5Var3 != null) {
            qa5Var.N = l8c.q1(0.8235294f, hb5Var3.b);
        }
        qa5Var.x = true;
        qa5Var.invalidateSelf();
        qa5Var.J = ra5Var3;
        qa5Var.x = true;
        qa5Var.invalidateSelf();
        ka5Var.c.add(new ja5(view, qa5Var));
        return qa5Var;
    }

    public static qa5 c(ka5 ka5Var, cb5 cb5Var, hb5 hb5Var, View view, int i, int i2, int i3) {
        qa5 qa5Var = new qa5(cb5Var);
        if (qa5Var.y != 4) {
            qa5Var.y = 4;
            qa5Var.w = true;
            qa5Var.x = true;
            qa5Var.invalidateSelf();
        }
        qa5Var.K = hb5Var;
        qa5Var.w = true;
        qa5Var.updateColors();
        qa5Var.invalidateSelf();
        qa5Var.M = (short) 160;
        hb5 hb5Var2 = qa5Var.K;
        if (hb5Var2 != null) {
            qa5Var.L = l8c.q1(0.627451f, hb5Var2.b);
        }
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.H = new ra5(i);
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.I = new ra5(i2);
        qa5Var.w = true;
        qa5Var.invalidateSelf();
        qa5Var.O = (short) 210;
        hb5 hb5Var3 = qa5Var.K;
        if (hb5Var3 != null) {
            qa5Var.N = l8c.q1(0.8235294f, hb5Var3.b);
        }
        qa5Var.x = true;
        qa5Var.invalidateSelf();
        qa5Var.J = new ra5(i3);
        qa5Var.x = true;
        qa5Var.invalidateSelf();
        ka5Var.c.add(new ja5(view, qa5Var));
        return qa5Var;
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

    public final qa5 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final qa5 d(View view) {
        return c(this.a, this.l, this.b, view, cn.M(28.0f), cn.M(40.0f), cn.M(30.0f));
    }

    public final lb5 e() {
        if (ka5.f().a) {
            return this.j;
        }
        return null;
    }

    public final lb5 f() {
        if (ka5.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, uo9 uo9Var, View view, h8c h8cVar) {
        this.n = frameLayout;
        this.o = uo9Var;
        uo9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new yi0(uo9Var, frameLayout, (byte) 1);
        this.a.b(uo9Var);
        uo9Var.setClipToPadding(false);
        l(frameLayout, view, h8cVar);
    }

    public final void k(FrameLayout frameLayout, View view, h8c h8cVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, h8cVar);
    }

    public final void l(FrameLayout frameLayout, View view, h8c h8cVar) {
        if (view != null) {
            cn.F2(view);
            frameLayout.addView(view, mgf.e(-1, -2, 48));
            boolean z = view instanceof v4b;
            ko0 ko0Var = this.c;
            if (z) {
                v4b v4bVar = (v4b) view;
                v4bVar.setExtraHeight(cn.M(6.0f));
                no0 m = fie.m(h8cVar);
                v4bVar.d0 = ko0Var;
                v4bVar.e0 = m;
                v4bVar.C();
                v4bVar.E0 = this.e;
                v4bVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(cn.M(6.0f));
                aVar.X0 = true;
                aVar.T(ko0Var, fie.m(h8cVar), false);
            }
        }
    }
}
