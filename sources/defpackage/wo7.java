package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wo7 extends rg9 {
    public final byte a;
    public final Object b;

    public wo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        vu8 vu8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((yo7) obj).P1.getEditText());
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
                    bm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    bm.w1(((wh8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                mr8 mr8Var = (mr8) obj;
                gr8 gr8Var = mr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = mr8Var.u1;
                    int i4 = mr8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && gr8Var.canScrollVertically(1) && (kf9Var = (kf9) gr8Var.M(0)) != null) {
                        View view2 = kf9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            gr8Var.B0(0, view2.getTop() - bm.M(7.0f), null);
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
                    int M2 = bm.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    ag9 ag9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        ag9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (ag9Var.getLayoutManager() != null) {
                        view = premiumPreviewFragment.a.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null && view.getTop() < 0) {
                        premiumPreviewFragment.a.B0(0, view.getTop(), null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                it8 it8Var = (it8) obj;
                if (i == 1) {
                    it8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        vu8 vu8Var2 = (vu8) it8Var.getChildAt(i6);
                        if (vu8Var == null || vu8Var2.a > vu8Var.a) {
                            vu8Var = vu8Var2;
                        }
                    }
                    if (vu8Var != null) {
                        it8Var.G1(vu8Var, true);
                        it8Var.m3 = false;
                        it8Var.B0(0, vu8Var.getTop() - ((it8Var.getMeasuredHeight() - vu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    it8Var.H1();
                    return;
                }
                bm.r(it8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((q89) obj).w = false;
                    return;
                }
                return;
            case 12:
                ag9 ag9Var2 = (ag9) obj;
                boolean z2 = ag9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        ag9Var2.u2 = false;
                        ov7.e().k(102, 512);
                    }
                } else if (!z2 && ag9Var2.w1) {
                    ag9Var2.u2 = true;
                    ov7.e().k(101, 512);
                }
                if (i != 0 && ag9Var2.M1 != null) {
                    yw4 yw4Var = ag9Var2.d1;
                    if (yw4Var != null) {
                        bm.r(yw4Var);
                        ag9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ag9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    ag9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = ag9Var2.M1;
                    ag9Var2.r1(view3, 0.0f, 0.0f, false);
                    ag9Var2.M1 = null;
                    ag9Var2.u1(view3, null);
                    ag9Var2.O1 = false;
                }
                rg9 rg9Var = ag9Var2.Z0;
                if (rg9Var != null) {
                    rg9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                ag9Var2.J1 = z;
                if (z) {
                    ag9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    em9 em9Var = (em9) obj;
                    if (em9Var.h != null) {
                        int h = (oh0.h(em9Var.G) - em9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = em9Var.E;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    em9Var.h.C0(i2, 200, f73.h);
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
                    bm.w1(((vm9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                u4a u4aVar = (u4a) obj;
                if (i == 1) {
                    bm.w1(u4aVar.G.getCurrentFocus());
                }
                u4aVar.a();
                return;
            case 19:
                if (i == 0) {
                    naa naaVar = (naa) obj;
                    if (naaVar.Z1) {
                        naaVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.w1(((oba) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                uca ucaVar = (uca) obj;
                if (i == 0) {
                    ucaVar.W = true;
                    ucaVar.invalidate();
                }
                if (i == 1) {
                    ucaVar.W = false;
                    kq kqVar = ucaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(ucaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    wka wkaVar = (wka) obj;
                    if (wkaVar.F != null) {
                        fva fvaVar = wkaVar.d;
                        if (fvaVar == null || !fvaVar.x()) {
                            float f3 = wkaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                pjc pjcVar = wkaVar.c;
                                if (i7 >= 0) {
                                    pjcVar.B0(0, (int) (-(wkaVar.b0 - wkaVar.a0)), f73.h);
                                    return;
                                } else {
                                    pjcVar.B0(0, (int) Math.ceil(wkaVar.a0 - wkaVar.c0), f73.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
