package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class wi0 {
    public final ea5 a;
    public final bb5 b;
    public final go0 c;
    public final go0 d;
    public final go0 e;
    public final cb5 f;
    public final go0 g;
    public final t95 h;
    public final fb5 i;
    public final fb5 j;
    public Runnable k;
    public final wa5 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public av5 p;

    public wi0(ea5 ea5Var, ba5 ba5Var) {
        this.a = ea5Var;
        ea5Var.a = new tg0(this, (byte) 2);
        bb5 bb5Var = new bb5();
        this.b = bb5Var;
        bb5Var.a(ba5Var.c());
        ea5Var.G.add(new ca5(bb5Var, ba5Var));
        this.d = new go0(bb5Var, bb5Var, bb5Var);
        if (Build.VERSION.SDK_INT >= 31) {
            t95 t95Var = new t95();
            this.h = t95Var;
            fb5 fb5Var = new fb5(bb5Var);
            fb5Var.f = bb5Var;
            fb5Var.h = t95Var.d(2);
            this.i = fb5Var;
            fb5 fb5Var2 = new fb5(bb5Var);
            this.j = fb5Var2;
            fb5Var2.f = bb5Var;
            fb5Var2.h = t95Var.d(3);
            go0 go0Var = new go0(fb5Var, fb5Var2, bb5Var);
            this.c = go0Var;
            go0Var.j = ea5Var;
            go0Var.k = true;
            cb5 cb5Var = new cb5(fb5Var, fb5Var2);
            this.f = cb5Var;
            go0 go0Var2 = new go0(fb5Var2, fb5Var2, bb5Var);
            this.g = go0Var2;
            go0Var2.j = ea5Var;
            go0 go0Var3 = new go0(cb5Var, fb5Var2, bb5Var);
            this.e = go0Var3;
            go0Var3.j = ea5Var;
            go0Var3.k = true;
            this.l = t95Var.d(1);
            return;
        }
        this.l = db5.a;
        this.h = null;
        this.i = null;
        this.j = null;
        go0 go0Var4 = new go0(bb5Var, bb5Var, bb5Var);
        this.c = go0Var4;
        go0Var4.j = ea5Var;
        this.f = null;
        this.e = go0Var4;
        this.g = go0Var4;
    }

    public static ka5 a(ea5 ea5Var, wa5 wa5Var, bb5 bb5Var, View view) {
        ka5 ka5Var = new ka5(wa5Var);
        la5 la5Var = new la5(an.M(32.0f));
        la5 la5Var2 = new la5(an.M(56.0f));
        la5 la5Var3 = new la5(an.M(48.0f));
        if (ka5Var.y != 1) {
            ka5Var.y = 1;
            ka5Var.w = true;
            ka5Var.x = true;
            ka5Var.invalidateSelf();
        }
        ka5Var.K = bb5Var;
        ka5Var.w = true;
        ka5Var.updateColors();
        ka5Var.invalidateSelf();
        ka5Var.M = (short) 160;
        bb5 bb5Var2 = ka5Var.K;
        if (bb5Var2 != null) {
            ka5Var.L = ord.q1(0.627451f, bb5Var2.b);
        }
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.H = la5Var;
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.I = la5Var2;
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.O = (short) 210;
        bb5 bb5Var3 = ka5Var.K;
        if (bb5Var3 != null) {
            ka5Var.N = ord.q1(0.8235294f, bb5Var3.b);
        }
        ka5Var.x = true;
        ka5Var.invalidateSelf();
        ka5Var.J = la5Var3;
        ka5Var.x = true;
        ka5Var.invalidateSelf();
        ea5Var.c.add(new da5(view, ka5Var));
        return ka5Var;
    }

    public static ka5 c(ea5 ea5Var, wa5 wa5Var, bb5 bb5Var, View view, int i, int i2, int i3) {
        ka5 ka5Var = new ka5(wa5Var);
        if (ka5Var.y != 4) {
            ka5Var.y = 4;
            ka5Var.w = true;
            ka5Var.x = true;
            ka5Var.invalidateSelf();
        }
        ka5Var.K = bb5Var;
        ka5Var.w = true;
        ka5Var.updateColors();
        ka5Var.invalidateSelf();
        ka5Var.M = (short) 160;
        bb5 bb5Var2 = ka5Var.K;
        if (bb5Var2 != null) {
            ka5Var.L = ord.q1(0.627451f, bb5Var2.b);
        }
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.H = new la5(i);
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.I = new la5(i2);
        ka5Var.w = true;
        ka5Var.invalidateSelf();
        ka5Var.O = (short) 210;
        bb5 bb5Var3 = ka5Var.K;
        if (bb5Var3 != null) {
            ka5Var.N = ord.q1(0.8235294f, bb5Var3.b);
        }
        ka5Var.x = true;
        ka5Var.invalidateSelf();
        ka5Var.J = new la5(i3);
        ka5Var.x = true;
        ka5Var.invalidateSelf();
        ea5Var.c.add(new da5(view, ka5Var));
        return ka5Var;
    }

    public static int g(int i) {
        return Math.max(an.M(8.0f), an.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return an.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - an.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        an.A3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final ka5 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final ka5 d(View view) {
        return c(this.a, this.l, this.b, view, an.M(28.0f), an.M(40.0f), an.M(30.0f));
    }

    public final fb5 e() {
        if (ea5.f().a) {
            return this.j;
        }
        return null;
    }

    public final fb5 f() {
        if (ea5.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, oo9 oo9Var, View view, krd krdVar) {
        this.n = frameLayout;
        this.o = oo9Var;
        oo9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new vi0(oo9Var, frameLayout, (byte) 1);
        this.a.b(oo9Var);
        oo9Var.setClipToPadding(false);
        l(frameLayout, view, krdVar);
    }

    public final void k(FrameLayout frameLayout, View view, krd krdVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, krdVar);
    }

    public final void l(FrameLayout frameLayout, View view, krd krdVar) {
        if (view != null) {
            an.F2(view);
            frameLayout.addView(view, tzg.e(-1, -2, 48));
            boolean z = view instanceof n4b;
            go0 go0Var = this.c;
            if (z) {
                n4b n4bVar = (n4b) view;
                n4bVar.setExtraHeight(an.M(6.0f));
                jo0 m = r1g.m(krdVar);
                n4bVar.d0 = go0Var;
                n4bVar.e0 = m;
                n4bVar.C();
                n4bVar.E0 = this.e;
                n4bVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(an.M(6.0f));
                aVar.X0 = true;
                aVar.U(go0Var, r1g.m(krdVar), false);
            }
        }
    }
}
