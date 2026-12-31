package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class xh0 {
    public final j35 a;
    public final g45 b;
    public final en0 c;
    public final en0 d;
    public final en0 e;
    public final h45 f;
    public final en0 g;
    public final y25 h;
    public final k45 i;
    public final k45 j;
    public Runnable k;
    public final b45 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public hm5 p;

    public xh0(j35 j35Var, g35 g35Var) {
        this.a = j35Var;
        j35Var.a = new uf0(this, (byte) 2);
        g45 g45Var = new g45();
        this.b = g45Var;
        g45Var.a(g35Var.h());
        j35Var.G.add(new h35(g45Var, g35Var));
        this.d = new en0(g45Var, g45Var, g45Var);
        if (Build.VERSION.SDK_INT >= 31) {
            y25 y25Var = new y25();
            this.h = y25Var;
            k45 k45Var = new k45(g45Var);
            k45Var.f = g45Var;
            k45Var.h = y25Var.d(2);
            this.i = k45Var;
            k45 k45Var2 = new k45(g45Var);
            this.j = k45Var2;
            k45Var2.f = g45Var;
            k45Var2.h = y25Var.d(3);
            en0 en0Var = new en0(k45Var, k45Var2, g45Var);
            this.c = en0Var;
            en0Var.j = j35Var;
            en0Var.k = true;
            h45 h45Var = new h45(k45Var, k45Var2);
            this.f = h45Var;
            en0 en0Var2 = new en0(k45Var2, k45Var2, g45Var);
            this.g = en0Var2;
            en0Var2.j = j35Var;
            en0 en0Var3 = new en0(h45Var, k45Var2, g45Var);
            this.e = en0Var3;
            en0Var3.j = j35Var;
            en0Var3.k = true;
            this.l = y25Var.d(1);
            return;
        }
        this.l = i45.a;
        this.h = null;
        this.i = null;
        this.j = null;
        en0 en0Var4 = new en0(g45Var, g45Var, g45Var);
        this.c = en0Var4;
        en0Var4.j = j35Var;
        this.f = null;
        this.e = en0Var4;
        this.g = en0Var4;
    }

    public static p35 a(j35 j35Var, b45 b45Var, g45 g45Var, View view) {
        p35 p35Var = new p35(b45Var);
        q35 q35Var = new q35(pm.M(32.0f));
        q35 q35Var2 = new q35(pm.M(56.0f));
        q35 q35Var3 = new q35(pm.M(48.0f));
        if (p35Var.y != 1) {
            p35Var.y = 1;
            p35Var.w = true;
            p35Var.x = true;
            p35Var.invalidateSelf();
        }
        p35Var.K = g45Var;
        p35Var.w = true;
        p35Var.updateColors();
        p35Var.invalidateSelf();
        p35Var.M = (short) 160;
        g45 g45Var2 = p35Var.K;
        if (g45Var2 != null) {
            p35Var.L = ave.q1(0.627451f, g45Var2.b);
        }
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.H = q35Var;
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.I = q35Var2;
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.O = (short) 210;
        g45 g45Var3 = p35Var.K;
        if (g45Var3 != null) {
            p35Var.N = ave.q1(0.8235294f, g45Var3.b);
        }
        p35Var.x = true;
        p35Var.invalidateSelf();
        p35Var.J = q35Var3;
        p35Var.x = true;
        p35Var.invalidateSelf();
        j35Var.c.add(new i35(view, p35Var));
        return p35Var;
    }

    public static p35 c(j35 j35Var, b45 b45Var, g45 g45Var, View view, int i, int i2, int i3) {
        p35 p35Var = new p35(b45Var);
        if (p35Var.y != 4) {
            p35Var.y = 4;
            p35Var.w = true;
            p35Var.x = true;
            p35Var.invalidateSelf();
        }
        p35Var.K = g45Var;
        p35Var.w = true;
        p35Var.updateColors();
        p35Var.invalidateSelf();
        p35Var.M = (short) 160;
        g45 g45Var2 = p35Var.K;
        if (g45Var2 != null) {
            p35Var.L = ave.q1(0.627451f, g45Var2.b);
        }
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.H = new q35(i);
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.I = new q35(i2);
        p35Var.w = true;
        p35Var.invalidateSelf();
        p35Var.O = (short) 210;
        g45 g45Var3 = p35Var.K;
        if (g45Var3 != null) {
            p35Var.N = ave.q1(0.8235294f, g45Var3.b);
        }
        p35Var.x = true;
        p35Var.invalidateSelf();
        p35Var.J = new q35(i3);
        p35Var.x = true;
        p35Var.invalidateSelf();
        j35Var.c.add(new i35(view, p35Var));
        return p35Var;
    }

    public static int g(int i) {
        return Math.max(pm.M(8.0f), pm.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return pm.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - pm.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        pm.A3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final p35 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final p35 d(View view) {
        return c(this.a, this.l, this.b, view, pm.M(28.0f), pm.M(40.0f), pm.M(30.0f));
    }

    public final k45 e() {
        if (j35.f().a) {
            return this.j;
        }
        return null;
    }

    public final k45 f() {
        if (j35.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, rb9 rb9Var, View view, wue wueVar) {
        this.n = frameLayout;
        this.o = rb9Var;
        rb9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new wh0(rb9Var, frameLayout, (byte) 1);
        this.a.b(rb9Var);
        rb9Var.setClipToPadding(false);
        l(frameLayout, view, wueVar);
    }

    public final void k(FrameLayout frameLayout, View view, wue wueVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, wueVar);
    }

    public final void l(FrameLayout frameLayout, View view, wue wueVar) {
        if (view != null) {
            pm.F2(view);
            frameLayout.addView(view, g2i.e(-1, -2, 48));
            boolean z = view instanceof poa;
            en0 en0Var = this.c;
            if (z) {
                poa poaVar = (poa) view;
                poaVar.setExtraHeight(pm.M(6.0f));
                hn0 m = u3h.m(wueVar);
                poaVar.d0 = en0Var;
                poaVar.e0 = m;
                poaVar.C();
                poaVar.E0 = this.e;
                poaVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(pm.M(6.0f));
                aVar.X0 = true;
                aVar.U(en0Var, u3h.m(wueVar), false);
            }
        }
    }
}
