package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wj7 extends lo9 {
    public final byte a;
    public final Object b;

    public wj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        a aVar;
        View view;
        int i2;
        byte b = this.a;
        g29 g29Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                if (i == 1) {
                    cn.x1(((wv7) obj).S1.getEditText());
                    return;
                }
                return;
            case 2:
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 18:
            case 21:
            case 22:
            default:
                return;
            case 3:
                if (i == 1) {
                    cn.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    cn.x1(((gp8) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                xy8 xy8Var = (xy8) obj;
                qy8 qy8Var = xy8Var.k1;
                if (i == 0) {
                    int M = cn.M(13.0f);
                    int i3 = xy8Var.x1;
                    int i4 = xy8Var.u0;
                    if (((i3 - i4) - M) + i4 < a.getCurrentActionBarHeight() && qy8Var.canScrollVertically(1) && (en9Var = (en9) qy8Var.N(0)) != null) {
                        View view2 = en9Var.a;
                        if (view2.getTop() > cn.M(7.0f)) {
                            qy8Var.C0(0, view2.getTop() - cn.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cn.M(16.0f) + aVar.getBottom();
                    int i5 = (premiumPreviewFragment.j0 > 0.5f ? 1 : (premiumPreviewFragment.j0 == 0.5f ? 0 : -1));
                    un9 un9Var = premiumPreviewFragment.a;
                    if (i5 > 0) {
                        un9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        return;
                    }
                    if (un9Var.getLayoutManager() != null) {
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
            case 8:
                u09 u09Var = (u09) obj;
                if (i == 1) {
                    u09Var.o3 = true;
                }
                if (i == 0) {
                    for (int i6 = 0; i6 < recyclerView.getChildCount(); i6++) {
                        g29 g29Var2 = (g29) u09Var.getChildAt(i6);
                        if (g29Var == null || g29Var2.a > g29Var.a) {
                            g29Var = g29Var2;
                        }
                    }
                    if (g29Var != null) {
                        u09Var.I1(g29Var, true);
                        u09Var.o3 = false;
                        u09Var.C0(0, g29Var.getTop() - ((u09Var.getMeasuredHeight() - g29Var.getMeasuredHeight()) / 2), cn.H);
                    }
                    u09Var.J1();
                    return;
                }
                cn.r(u09Var.p3);
                return;
            case 11:
                if (i == 0) {
                    ((lg9) obj).w = false;
                    return;
                }
                return;
            case 13:
                un9 un9Var2 = (un9) obj;
                boolean z2 = un9Var2.x2;
                if (i == 0) {
                    if (z2) {
                        un9Var2.x2 = false;
                        v28.e().k(102, 512);
                    }
                } else if (!z2 && un9Var2.z1) {
                    un9Var2.x2 = true;
                    v28.e().k(101, 512);
                }
                if (i != 0 && un9Var2.P1 != null) {
                    i25 i25Var = un9Var2.g1;
                    if (i25Var != null) {
                        cn.r(i25Var);
                        un9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        un9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    un9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view3 = un9Var2.P1;
                    un9Var2.s1(view3, 0.0f, 0.0f, false);
                    un9Var2.P1 = null;
                    un9Var2.v1(view3, null);
                    un9Var2.R1 = false;
                }
                lo9 lo9Var = un9Var2.c1;
                if (lo9Var != null) {
                    lo9Var.a(recyclerView, i);
                }
                z = (i == 1 || i == 2) ? true : true;
                un9Var2.M1 = z;
                if (z) {
                    un9Var2.N1 = true;
                    return;
                }
                return;
            case 15:
                if (i == 0) {
                    zt9 zt9Var = (zt9) obj;
                    if (zt9Var.h != null) {
                        int h = (zi0.h(zt9Var.J) - zt9Var.J) - ((a.getCurrentActionBarHeight() - cn.M(46.0f)) / 2);
                        float f = zt9Var.H;
                        if (f > 0.0f) {
                            float f2 = h;
                            if (f < f2) {
                                if (f > f2 / 2.0f) {
                                    i2 = Math.round(f2 - f);
                                } else {
                                    i2 = -Math.round(f);
                                }
                                if (i2 != 0) {
                                    zt9Var.h.D0(i2, 200, k93.h);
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
            case 17:
                if (i == 1) {
                    cn.x1(((ru9) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 19:
                gda gdaVar = (gda) obj;
                if (i == 1) {
                    cn.x1(gdaVar.J.getCurrentFocus());
                }
                gdaVar.a();
                return;
            case 20:
                if (i == 0) {
                    cja cjaVar = (cja) obj;
                    if (cjaVar.c2) {
                        cjaVar.c2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 23:
                if (i == 1) {
                    cn.x1(((fka) obj).S1.getEditText());
                    return;
                }
                return;
            case 24:
                mla mlaVar = (mla) obj;
                if (i == 0) {
                    mlaVar.c0 = true;
                    mlaVar.invalidate();
                }
                if (i == 1) {
                    mlaVar.c0 = false;
                    lr lrVar = mlaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lrVar.c).cancel();
                        lrVar.c = null;
                    }
                    cn.x1(mlaVar);
                    return;
                }
                return;
            case 25:
                if (i == 0) {
                    rta rtaVar = (rta) obj;
                    if (rtaVar.I != null) {
                        c4b c4bVar = rtaVar.d;
                        if (c4bVar == null || !c4bVar.x()) {
                            float f3 = rtaVar.b0;
                            if (f3 > 0.0f && f3 < 1.0f) {
                                int i7 = (f3 > 0.5f ? 1 : (f3 == 0.5f ? 0 : -1));
                                ptc ptcVar = rtaVar.c;
                                if (i7 >= 0) {
                                    ptcVar.C0(0, (int) (-(rtaVar.d0 - rtaVar.c0)), k93.h);
                                    return;
                                } else {
                                    ptcVar.C0(0, (int) Math.ceil(rtaVar.c0 - rtaVar.e0), k93.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj7.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
