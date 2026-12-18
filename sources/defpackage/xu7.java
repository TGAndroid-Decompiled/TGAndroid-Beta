package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class xu7 extends sn9 {
    public final byte a;
    public final Object b;

    public xu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        t19 t19Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cm.w1(((zu7) obj).S1.getEditText());
                    return;
                }
                return;
            case 1:
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 17:
            case 20:
            case 21:
            default:
                return;
            case 2:
                if (i == 1) {
                    cm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    cm.w1(((so8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                jy8 jy8Var = (jy8) obj;
                dy8 dy8Var = jy8Var.k1;
                if (i == 0) {
                    int M = cm.M(13.0f);
                    int i3 = jy8Var.x1;
                    int i4 = jy8Var.u0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && dy8Var.canScrollVertically(1) && (lm9Var = (lm9) dy8Var.N(0)) != null) {
                        View view2 = lm9Var.a;
                        if (view2.getTop() > cm.M(7.0f)) {
                            dy8Var.C0(0, view2.getTop() - cm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cm.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.j0 > 0.5f ? 1 : (premiumPreviewFragment.j0 == 0.5f ? 0 : -1));
                    bn9 bn9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        bn9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        return;
                    }
                    if (bn9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.C0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                g09 g09Var = (g09) obj;
                if (i == 1) {
                    g09Var.p3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        t19 t19Var2 = (t19) g09Var.getChildAt(i6);
                        if (t19Var == null || t19Var2.a > t19Var.a) {
                            t19Var = t19Var2;
                        }
                    }
                    if (t19Var != null) {
                        g09Var.G1(t19Var, true);
                        g09Var.p3 = false;
                        g09Var.C0(0, t19Var.getTop() - ((g09Var.getMeasuredHeight() - t19Var.getMeasuredHeight()) / 2), cm.H);
                    }
                    g09Var.H1();
                    return;
                }
                cm.r(g09Var.q3);
                return;
            case 10:
                if (i == 0) {
                    ((rf9) obj).w = false;
                    return;
                }
                return;
            case 12:
                bn9 bn9Var2 = (bn9) obj;
                boolean z2 = bn9Var2.x2;
                if (i == 0) {
                    if (z2) {
                        bn9Var2.x2 = false;
                        v18.e().k(102, 512);
                    }
                } else if (!z2 && bn9Var2.z1) {
                    bn9Var2.x2 = true;
                    v18.e().k(101, 512);
                }
                if (i != 0 && bn9Var2.P1 != null) {
                    f15 f15Var = bn9Var2.g1;
                    if (f15Var != null) {
                        cm.r(f15Var);
                        bn9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        bn9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    bn9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = bn9Var2.P1;
                    bn9Var2.r1(view3, 0.0f, 0.0f, false);
                    bn9Var2.P1 = null;
                    bn9Var2.u1(view3, null);
                    bn9Var2.R1 = false;
                }
                sn9 sn9Var = bn9Var2.c1;
                if (sn9Var != null) {
                    sn9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                bn9Var2.M1 = z;
                if (z) {
                    bn9Var2.N1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    it9 it9Var = (it9) obj;
                    if (it9Var.h != null) {
                        int h = (zh0.h(it9Var.J) - it9Var.J) - ((a.getCurrentActionBarHeight() - cm.M(46.0f)) / 2);
                        float f = it9Var.H;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    it9Var.h.D0(i2, 200, i83.h);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                if (i == 1) {
                    cm.w1(((au9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                rca rcaVar = (rca) obj;
                if (i == 1) {
                    cm.w1(rcaVar.J.getCurrentFocus());
                }
                rcaVar.a();
                return;
            case 19:
                if (i == 0) {
                    mia miaVar = (mia) obj;
                    if (miaVar.c2) {
                        miaVar.c2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    cm.w1(((nja) obj).S1.getEditText());
                    return;
                }
                return;
            case 23:
                uka ukaVar = (uka) obj;
                if (i == 0) {
                    ukaVar.c0 = true;
                    ukaVar.invalidate();
                }
                if (i == 1) {
                    ukaVar.c0 = false;
                    lq lqVar = ukaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lqVar.c).cancel();
                        lqVar.c = null;
                    }
                    cm.w1(ukaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    ata ataVar = (ata) obj;
                    if (ataVar.I != null) {
                        g3b g3bVar = ataVar.d;
                        if (g3bVar == null || !g3bVar.x()) {
                            float f3 = ataVar.c0;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                qsc qscVar = ataVar.c;
                                if (i7 >= 0) {
                                    qscVar.C0(0, (int) (-(ataVar.e0 - ataVar.d0)), i83.h);
                                    return;
                                } else {
                                    qscVar.C0(0, (int) Math.ceil(ataVar.d0 - ataVar.f0), i83.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
