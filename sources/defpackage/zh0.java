package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zh0 {
    public final b95 a;
    public final y95 b;
    public final jn0 c;
    public final jn0 d;
    public final jn0 e;
    public final z95 f;
    public final jn0 g;
    public final q85 h;
    public final ca5 i;
    public final ca5 j;
    public Runnable k;
    public final t95 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public cu5 p;

    public zh0(b95 b95Var, y85 y85Var) {
        this.a = b95Var;
        b95Var.a = new xh0(this, (byte) 0);
        y95 y95Var = new y95();
        this.b = y95Var;
        y95Var.a(y85Var.h());
        b95Var.G.add(new z85(y95Var, y85Var));
        this.d = new jn0(y95Var, y95Var, y95Var);
        if (Build.VERSION.SDK_INT >= 31) {
            q85 q85Var = new q85();
            this.h = q85Var;
            ca5 ca5Var = new ca5(y95Var);
            ca5Var.f = y95Var;
            ca5Var.h = q85Var.d(2);
            this.i = ca5Var;
            ca5 ca5Var2 = new ca5(y95Var);
            this.j = ca5Var2;
            ca5Var2.f = y95Var;
            ca5Var2.h = q85Var.d(3);
            jn0 jn0Var = new jn0(ca5Var, ca5Var2, y95Var);
            this.c = jn0Var;
            jn0Var.j = b95Var;
            jn0Var.k = true;
            z95 z95Var = new z95(ca5Var, ca5Var2);
            this.f = z95Var;
            jn0 jn0Var2 = new jn0(ca5Var2, ca5Var2, y95Var);
            this.g = jn0Var2;
            jn0Var2.j = b95Var;
            jn0 jn0Var3 = new jn0(z95Var, ca5Var2, y95Var);
            this.e = jn0Var3;
            jn0Var3.j = b95Var;
            jn0Var3.k = true;
            this.l = q85Var.d(1);
            return;
        }
        this.l = aa5.a;
        this.h = null;
        this.i = null;
        this.j = null;
        jn0 jn0Var4 = new jn0(y95Var, y95Var, y95Var);
        this.c = jn0Var4;
        jn0Var4.j = b95Var;
        this.f = null;
        this.e = jn0Var4;
        this.g = jn0Var4;
    }

    public static h95 a(b95 b95Var, t95 t95Var, y95 y95Var, View view) {
        h95 h95Var = new h95(t95Var);
        i95 i95Var = new i95(cm.M(32.0f));
        i95 i95Var2 = new i95(cm.M(56.0f));
        i95 i95Var3 = new i95(cm.M(48.0f));
        if (h95Var.y != 1) {
            h95Var.y = 1;
            h95Var.w = true;
            h95Var.x = true;
            h95Var.invalidateSelf();
        }
        h95Var.K = y95Var;
        h95Var.w = true;
        h95Var.updateColors();
        h95Var.invalidateSelf();
        h95Var.M = (short) 160;
        y95 y95Var2 = h95Var.K;
        if (y95Var2 != null) {
            h95Var.L = j6c.p1(0.627451f, y95Var2.b);
        }
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.H = i95Var;
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.I = i95Var2;
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.O = (short) 210;
        y95 y95Var3 = h95Var.K;
        if (y95Var3 != null) {
            h95Var.N = j6c.p1(0.8235294f, y95Var3.b);
        }
        h95Var.x = true;
        h95Var.invalidateSelf();
        h95Var.J = i95Var3;
        h95Var.x = true;
        h95Var.invalidateSelf();
        b95Var.c.add(new a95(view, h95Var));
        return h95Var;
    }

    public static h95 c(b95 b95Var, t95 t95Var, y95 y95Var, View view, int i, int i2, int i3) {
        h95 h95Var = new h95(t95Var);
        if (h95Var.y != 4) {
            h95Var.y = 4;
            h95Var.w = true;
            h95Var.x = true;
            h95Var.invalidateSelf();
        }
        h95Var.K = y95Var;
        h95Var.w = true;
        h95Var.updateColors();
        h95Var.invalidateSelf();
        h95Var.M = (short) 160;
        y95 y95Var2 = h95Var.K;
        if (y95Var2 != null) {
            h95Var.L = j6c.p1(0.627451f, y95Var2.b);
        }
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.H = new i95(i);
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.I = new i95(i2);
        h95Var.w = true;
        h95Var.invalidateSelf();
        h95Var.O = (short) 210;
        y95 y95Var3 = h95Var.K;
        if (y95Var3 != null) {
            h95Var.N = j6c.p1(0.8235294f, y95Var3.b);
        }
        h95Var.x = true;
        h95Var.invalidateSelf();
        h95Var.J = new i95(i3);
        h95Var.x = true;
        h95Var.invalidateSelf();
        b95Var.c.add(new a95(view, h95Var));
        return h95Var;
    }

    public static int g(int i) {
        return Math.max(cm.M(8.0f), cm.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return cm.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - cm.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        cm.y3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final h95 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final h95 d(View view) {
        return c(this.a, this.l, this.b, view, cm.M(28.0f), cm.M(40.0f), cm.M(30.0f));
    }

    public final ca5 e() {
        if (b95.f().a) {
            return this.j;
        }
        return null;
    }

    public final ca5 f() {
        if (b95.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, bn9 bn9Var, View view, f6c f6cVar) {
        this.n = frameLayout;
        this.o = bn9Var;
        bn9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new yh0(bn9Var, frameLayout, (byte) 1);
        this.a.b(bn9Var);
        bn9Var.setClipToPadding(false);
        l(frameLayout, view, f6cVar);
    }

    public final void k(FrameLayout frameLayout, View view, f6c f6cVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, f6cVar);
    }

    public final void l(FrameLayout frameLayout, View view, f6c f6cVar) {
        if (view != null) {
            cm.E2(view);
            frameLayout.addView(view, zdf.e(-1, -2, 48));
            boolean z = view instanceof z2b;
            jn0 jn0Var = this.c;
            if (z) {
                z2b z2bVar = (z2b) view;
                z2bVar.setExtraHeight(cm.M(6.0f));
                nn0 l = pfe.l(f6cVar);
                z2bVar.d0 = jn0Var;
                z2bVar.e0 = l;
                z2bVar.A();
                z2bVar.E0 = this.e;
                z2bVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(cm.M(6.0f));
                aVar.X0 = true;
                aVar.S(jn0Var, pfe.l(f6cVar), false);
            }
        }
    }
}
