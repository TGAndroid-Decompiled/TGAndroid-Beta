package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class zo7 extends ug9 {
    public final byte a;
    public final Object b;

    public zo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        nf9 nf9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        yu8 yu8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((bp7) obj).P1.getEditText());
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
                    bm.w1(((zh8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                pr8 pr8Var = (pr8) obj;
                jr8 jr8Var = pr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i3 = pr8Var.u1;
                    int i4 = pr8Var.r0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && jr8Var.canScrollVertically(1) && (nf9Var = (nf9) jr8Var.M(0)) != null) {
                        View view2 = nf9Var.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            jr8Var.B0(0, view2.getTop() - bm.M(7.0f), null);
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
                    dg9 dg9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        dg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (dg9Var.getLayoutManager() != null) {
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
                lt8 lt8Var = (lt8) obj;
                if (i == 1) {
                    lt8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        yu8 yu8Var2 = (yu8) lt8Var.getChildAt(i6);
                        if (yu8Var == null || yu8Var2.a > yu8Var.a) {
                            yu8Var = yu8Var2;
                        }
                    }
                    if (yu8Var != null) {
                        lt8Var.G1(yu8Var, true);
                        lt8Var.m3 = false;
                        lt8Var.B0(0, yu8Var.getTop() - ((lt8Var.getMeasuredHeight() - yu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    lt8Var.H1();
                    return;
                }
                bm.r(lt8Var.n3);
                return;
            case 10:
                if (i == 0) {
                    ((t89) obj).w = false;
                    return;
                }
                return;
            case 12:
                dg9 dg9Var2 = (dg9) obj;
                boolean z2 = dg9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        dg9Var2.u2 = false;
                        rv7.e().k(102, 512);
                    }
                } else if (!z2 && dg9Var2.w1) {
                    dg9Var2.u2 = true;
                    rv7.e().k(101, 512);
                }
                if (i != 0 && dg9Var2.M1 != null) {
                    ax4 ax4Var = dg9Var2.d1;
                    if (ax4Var != null) {
                        bm.r(ax4Var);
                        dg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        dg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    dg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = dg9Var2.M1;
                    dg9Var2.r1(view3, 0.0f, 0.0f, false);
                    dg9Var2.M1 = null;
                    dg9Var2.u1(view3, null);
                    dg9Var2.O1 = false;
                }
                ug9 ug9Var = dg9Var2.Z0;
                if (ug9Var != null) {
                    ug9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                dg9Var2.J1 = z;
                if (z) {
                    dg9Var2.K1 = true;
                    return;
                }
                return;
            case 14:
                if (i == 0) {
                    hm9 hm9Var = (hm9) obj;
                    if (hm9Var.h != null) {
                        int h = (oh0.h(hm9Var.G) - hm9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f = hm9Var.E;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    hm9Var.h.C0(i2, 200, f73.h);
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
                    bm.w1(((ym9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 18:
                x4a x4aVar = (x4a) obj;
                if (i == 1) {
                    bm.w1(x4aVar.G.getCurrentFocus());
                }
                x4aVar.a();
                return;
            case 19:
                if (i == 0) {
                    qaa qaaVar = (qaa) obj;
                    if (qaaVar.Z1) {
                        qaaVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    bm.w1(((rba) obj).P1.getEditText());
                    return;
                }
                return;
            case 23:
                xca xcaVar = (xca) obj;
                if (i == 0) {
                    xcaVar.W = true;
                    xcaVar.invalidate();
                }
                if (i == 1) {
                    xcaVar.W = false;
                    kq kqVar = xcaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(xcaVar);
                    return;
                }
                return;
            case 24:
                if (i == 0) {
                    zka zkaVar = (zka) obj;
                    if (zkaVar.F != null) {
                        iva ivaVar = zkaVar.d;
                        if (ivaVar == null || !ivaVar.x()) {
                            float f3 = zkaVar.Z;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                wjc wjcVar = zkaVar.c;
                                if (i7 >= 0) {
                                    wjcVar.B0(0, (int) (-(zkaVar.b0 - zkaVar.a0)), f73.h);
                                    return;
                                } else {
                                    wjcVar.B0(0, (int) Math.ceil(zkaVar.a0 - zkaVar.c0), f73.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
