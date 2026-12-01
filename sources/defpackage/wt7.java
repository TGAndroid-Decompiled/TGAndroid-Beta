package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wt7 extends pc9 {
    public final byte a;
    public final Object b;

    public wt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        a aVar;
        View view;
        byte b = this.a;
        uq8 uq8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    gl.u1(((ud8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                mn8 mn8Var = (mn8) obj;
                gn8 gn8Var = mn8Var.h1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = mn8Var.u1;
                    int i3 = mn8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && gn8Var.canScrollVertically(1) && (eb9Var = (eb9) gn8Var.L(0)) != null) {
                        View view2 = eb9Var.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            gn8Var.A0(0, view2.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = gl.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    ub9 ub9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        ub9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (ub9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.A0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ip8 ip8Var = (ip8) obj;
                if (i == 1) {
                    ip8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        uq8 uq8Var2 = (uq8) ip8Var.getChildAt(i5);
                        if (uq8Var == null || uq8Var2.a > uq8Var.a) {
                            uq8Var = uq8Var2;
                        }
                    }
                    if (uq8Var != null) {
                        ip8Var.F1(uq8Var, true);
                        ip8Var.l3 = false;
                        ip8Var.A0(0, uq8Var.getTop() - ((ip8Var.getMeasuredHeight() - uq8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    ip8Var.G1();
                    return;
                }
                gl.r(ip8Var.m3);
                return;
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 15:
            case 18:
            case 19:
            default:
                return;
            case 8:
                if (i == 0) {
                    ((j49) obj).w = false;
                    return;
                }
                return;
            case 10:
                ub9 ub9Var2 = (ub9) obj;
                boolean z2 = ub9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        ub9Var2.u2 = false;
                        or7.e().k(100, 512);
                    }
                } else if (!z2 && ub9Var2.w1) {
                    ub9Var2.u2 = true;
                    or7.e().k(99, 512);
                }
                if (i != 0 && ub9Var2.M1 != null) {
                    av4 av4Var = ub9Var2.d1;
                    if (av4Var != null) {
                        gl.r(av4Var);
                        ub9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ub9Var2.L1.W(obtain);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    ub9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = ub9Var2.M1;
                    ub9Var2.q1(view3, 0.0f, 0.0f, false);
                    ub9Var2.M1 = null;
                    ub9Var2.t1(view3, null);
                    ub9Var2.O1 = false;
                }
                pc9 pc9Var = ub9Var2.Z0;
                if (pc9Var != null) {
                    pc9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                ub9Var2.J1 = z;
                if (z) {
                    ub9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    gl.u1(((zi9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 16:
                v0a v0aVar = (v0a) obj;
                if (i == 1) {
                    gl.u1(v0aVar.G.getCurrentFocus());
                }
                v0aVar.a();
                return;
            case 17:
                if (i == 0) {
                    m6a m6aVar = (m6a) obj;
                    if (m6aVar.Z1) {
                        m6aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    gl.u1(((p7a) obj).P1.getEditText());
                    return;
                }
                return;
            case 21:
                v8a v8aVar = (v8a) obj;
                if (i == 0) {
                    v8aVar.W = true;
                    v8aVar.invalidate();
                }
                if (i == 1) {
                    v8aVar.W = false;
                    jp jpVar = v8aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jpVar.c).cancel();
                        jpVar.c = null;
                    }
                    gl.u1(v8aVar);
                    return;
                }
                return;
            case 22:
                if (i == 0) {
                    rga rgaVar = (rga) obj;
                    if (rgaVar.F != null) {
                        sqa sqaVar = rgaVar.d;
                        if (sqaVar == null || !sqaVar.x()) {
                            float f = rgaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                vec vecVar = rgaVar.c;
                                if (i6 >= 0) {
                                    vecVar.A0(0, (int) (-(rgaVar.a0 - rgaVar.Z)), q53.h);
                                    return;
                                } else {
                                    vecVar.A0(0, (int) Math.ceil(rgaVar.Z - rgaVar.b0), q53.h);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r11, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
