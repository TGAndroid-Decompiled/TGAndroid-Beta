package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
public final class x10 implements rwb {
    public final byte a;
    public final Object b;

    public x10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(float f) {
        byte b = this.a;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l30) obj).z0();
                return;
            case 1:
                hh3 hh3Var = ((d81) obj).a0;
                if (hh3Var != null) {
                    hh3Var.o0(svb.x0(null, svb.h5, false));
                    return;
                }
                return;
            case 2:
                ((gw1) obj).xb();
                return;
            case 3:
                ((h62) obj).e0();
                return;
            case 4:
                ((ze2) obj).h.f();
                return;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(svb.w0(svb.G6, pVar.e0));
                svb.C1(svb.w0(svb.I5, pVar.e0), t7Var.getBackground());
                t7Var.O(svb.w0(svb.E8, pVar.e0), false);
                t7Var.O(svb.w0(svb.F8, pVar.e0), true);
                t7Var.I(svb.w0(svb.G8, pVar.e0));
                return;
            case 6:
                xl3 xl3Var = (xl3) obj;
                el3 el3Var = xl3Var.D0;
                if (el3Var != null) {
                    s6 actionMode = el3Var.getActionMode();
                    if (actionMode != null) {
                        qwb.h(svb.w8, xl3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = xl3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(xl3Var.getThemedColor(svb.y8), PorterDuff.Mode.SRC_IN));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((l55) obj).x0();
                return;
            case 8:
                ((hw5) obj).a0(true);
                return;
            case 9:
                ((im6) obj).P1();
                return;
            case 10:
                ((to6) obj).d0();
                return;
            case 11:
                ((tb7) obj).c0();
                return;
            case 12:
                ((wa8) obj).J0();
                return;
            case 13:
                ((rp8) obj).C0();
                return;
            case 14:
                ((PremiumPreviewFragment) obj).z0();
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).Q3();
                return;
            case 16:
                ((nb9) obj).b.f();
                return;
            case 17:
                n4a n4aVar = ((el3) obj).A0;
                if (n4aVar != null) {
                    n4aVar.setTextColor(svb.x0(null, svb.y8, false));
                    return;
                }
                return;
            case 18:
                ((Runnable) obj).run();
                return;
            case 19:
                ((l9b) obj).s0();
                return;
            case 20:
                ((icb) obj).M0(false);
                return;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof gs) {
                        ((gs) childAt).getAdapter().f();
                    } else if (childAt instanceof z98) {
                        ((z98) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof gs) {
                        ((gs) Q).getAdapter().f();
                    } else if (Q instanceof z98) {
                        ((z98) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof gs) {
                        ((gs) X).getAdapter().f();
                    } else if (X instanceof z98) {
                        ((z98) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof gs) {
                        ((gs) P).getAdapter().f();
                    } else if (P instanceof z98) {
                        ((z98) P).updateColors();
                    }
                }
                return;
            case 22:
                ((jyb) obj).S0();
                return;
            case 23:
                ((v4c) obj).Z();
                return;
            default:
                ((vdc) obj).d();
                return;
        }
    }

    private final void A(float f) {
    }

    private final void c(float f) {
    }

    private final void d(float f) {
    }

    private final void e(float f) {
    }

    private final void f(float f) {
    }

    private final void g(float f) {
    }

    private final void h(float f) {
    }

    private final void i(float f) {
    }

    private final void j(float f) {
    }

    private final void k(float f) {
    }

    private final void l(float f) {
    }

    private final void m(float f) {
    }

    private final void n(float f) {
    }

    private final void o(float f) {
    }

    private final void p(float f) {
    }

    private final void q(float f) {
    }

    private final void r(float f) {
    }

    private final void s(float f) {
    }

    private final void t(float f) {
    }

    private final void u(float f) {
    }

    private final void v(float f) {
    }

    private final void w(float f) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
