package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wr7 extends ue9 {
    public final byte a;
    public final Object b;

    public wr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        a aVar;
        View view;
        byte b = this.a;
        zs8 zs8Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    ul.v1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    ul.v1(((zf8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                rp8 rp8Var = (rp8) obj;
                lp8 lp8Var = rp8Var.h1;
                if (i == 0) {
                    int M = ul.M(13.0f);
                    int i2 = rp8Var.u1;
                    int i3 = rp8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && lp8Var.canScrollVertically(1) && (md9Var = (md9) lp8Var.L(0)) != null) {
                        View view2 = md9Var.a;
                        if (view2.getTop() > ul.M(7.0f)) {
                            lp8Var.A0(0, view2.getTop() - ul.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = ul.M(16.0f) + aVar.getBottom();
                    int i4 = (premiumPreviewFragment.g0 > 0.5f ? 1 : (premiumPreviewFragment.g0 == 0.5f ? 0 : -1));
                    ce9 ce9Var = premiumPreviewFragment.a;
                    if (i4 > 0) {
                        ce9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        return;
                    }
                    if (ce9Var.getLayoutManager() != null) {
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
            case 6:
                nr8 nr8Var = (nr8) obj;
                if (i == 1) {
                    nr8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                        zs8 zs8Var2 = (zs8) nr8Var.getChildAt(i5);
                        if (zs8Var == null || zs8Var2.a > zs8Var.a) {
                            zs8Var = zs8Var2;
                        }
                    }
                    if (zs8Var != null) {
                        nr8Var.G1(zs8Var, true);
                        nr8Var.m3 = false;
                        nr8Var.A0(0, zs8Var.getTop() - ((nr8Var.getMeasuredHeight() - zs8Var.getMeasuredHeight()) / 2), ul.H);
                    }
                    nr8Var.H1();
                    return;
                }
                ul.r(nr8Var.n3);
                return;
            case 7:
            case 8:
            case 10:
            case 12:
            case 13:
            case 14:
            case 16:
            case 19:
            case 20:
            default:
                return;
            case 9:
                if (i == 0) {
                    ((s69) obj).w = false;
                    return;
                }
                return;
            case 11:
                ce9 ce9Var2 = (ce9) obj;
                boolean z2 = ce9Var2.u2;
                if (i == 0) {
                    if (z2) {
                        ce9Var2.u2 = false;
                        yt7.e().k(102, 512);
                    }
                } else if (!z2 && ce9Var2.w1) {
                    ce9Var2.u2 = true;
                    yt7.e().k(101, 512);
                }
                if (i != 0 && ce9Var2.M1 != null) {
                    iw4 iw4Var = ce9Var2.d1;
                    if (iw4Var != null) {
                        ul.r(iw4Var);
                        ce9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ce9Var2.L1.G(obtain);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    ce9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = ce9Var2.M1;
                    ce9Var2.r1(view3, 0.0f, 0.0f, false);
                    ce9Var2.M1 = null;
                    ce9Var2.u1(view3, null);
                    ce9Var2.O1 = false;
                }
                ue9 ue9Var = ce9Var2.Z0;
                if (ue9Var != null) {
                    ue9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                ce9Var2.J1 = z;
                if (z) {
                    ce9Var2.K1 = true;
                    return;
                }
                return;
            case 15:
                if (i == 1) {
                    ul.v1(((gl9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 17:
                c3a c3aVar = (c3a) obj;
                if (i == 1) {
                    ul.v1(c3aVar.G.getCurrentFocus());
                }
                c3aVar.a();
                return;
            case 18:
                if (i == 0) {
                    v8a v8aVar = (v8a) obj;
                    if (v8aVar.Z1) {
                        v8aVar.Z1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    ul.v1(((w9a) obj).P1.getEditText());
                    return;
                }
                return;
            case 22:
                cba cbaVar = (cba) obj;
                if (i == 0) {
                    cbaVar.W = true;
                    cbaVar.invalidate();
                }
                if (i == 1) {
                    cbaVar.W = false;
                    cq cqVar = cbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) cqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) cqVar.c).cancel();
                        cqVar.c = null;
                    }
                    ul.v1(cbaVar);
                    return;
                }
                return;
            case 23:
                if (i == 0) {
                    yia yiaVar = (yia) obj;
                    if (yiaVar.F != null) {
                        hta htaVar = yiaVar.d;
                        if (htaVar == null || !htaVar.x()) {
                            float f = yiaVar.Y;
                            if (f > 0.0f && f < 1.0f) {
                                int i6 = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
                                mhc mhcVar = yiaVar.c;
                                if (i6 >= 0) {
                                    mhcVar.A0(0, (int) (-(yiaVar.a0 - yiaVar.Z)), n63.h);
                                    return;
                                } else {
                                    mhcVar.A0(0, (int) Math.ceil(yiaVar.Z - yiaVar.b0), n63.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
