package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class x71 implements re, h46, isa, ze9, kc4 {
    public final byte a;
    public final s81 b;

    public x71(s81 s81Var, byte b) {
        this.a = b;
        this.b = s81Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        s81 s81Var = this.b;
        switch (b) {
            case 4:
                s81Var.A0(f);
                return;
            default:
                s81Var.H0();
                s81Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void a(int i) {
        nm.a4(this.b.b);
    }

    @Override
    public final void a0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ie0 ie0Var;
        s81 s81Var = this.b;
        ArrayList arrayList = s81Var.j0;
        if (s81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            n81 n81Var = (n81) arrayList.get(i);
            int i2 = 0;
            if (n81Var.a == 11 && (view instanceof ni2)) {
                int i3 = n81Var.f;
                if (i3 < 0) {
                    s81Var.P = !s81Var.P;
                    s81Var.I0(true);
                    s81Var.G0();
                    return;
                }
                boolean[] zArr = s81Var.d;
                if (i3 < 0) {
                    s81Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && s81Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        oy0.APP_ERROR.a();
                        nm.F3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = n81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((ni2) view).c(z, true);
                if (n81Var.i) {
                    while (true) {
                        if (i2 >= s81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = s81Var.b.getChildAt(i2);
                        if (childAt instanceof ni2) {
                            s81Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((n81) arrayList.get(U)).f < 0) {
                                ((ni2) childAt).c(s81Var.w0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                s81Var.G0();
            } else if (n81Var.c >= 0) {
                k46 k46Var = new k46(s81Var, view.getContext());
                m8 N = qk.N(s81Var, k46Var, view, f, f2);
                int i7 = ((n81) arrayList.get(i)).c;
                k46Var.g0 = i7;
                FrameLayout frameLayout = k46Var.l0;
                a8 a8Var = k46Var.c0;
                kd6 kd6Var = k46Var.a0;
                j46 j46Var = k46Var.f0;
                a8 a8Var2 = k46Var.d0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    j46Var.setVisibility(8);
                    kd6Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    j46Var.setVisibility(0);
                    kd6Var.setVisibility(0);
                }
                ArrayList d = k46Var.h0.d(i7);
                k46Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = k46Var.k0;
                if (isEmpty) {
                    hua huaVar = j46Var.a;
                    ie0 ie0Var2 = j46Var.b;
                    huaVar.l(ki6.M0(2131754468, null), false);
                    j46Var.a.setRightPadding(nm.M(8.0f));
                    ie0Var2.b(0, eVar.getCurrentAccount(), null);
                    ie0Var2.b(1, eVar.getCurrentAccount(), null);
                    ie0Var2.b(2, eVar.getCurrentAccount(), null);
                    ie0Var2.a(false);
                } else {
                    int min = Math.min(3, k46Var.j0.size());
                    j46Var.a.setRightPadding(nm.M((Math.max(0, min - 1) * 12) + 64));
                    j46Var.a.l(ki6.G(k46Var.j0.size(), "ExceptionShort", Integer.valueOf(k46Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        ie0Var = j46Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        ie0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((n71) k46Var.j0.get(i8)).a));
                        i8++;
                    }
                    ie0Var.a(false);
                }
                k46Var.b0.setVisibility(8);
                kd6Var.setVisibility(8);
                k46Var.g();
                k46Var.setParentWindow(N);
                k46Var.setCallback(new x71(s81Var, (byte) 1));
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        s81 s81Var = this.b;
        w81 w81Var = s81Var.h0;
        LongSparseArray longSparseArray = w81Var.c;
        l81 l81Var = new l81(0L);
        Iterator it = w81Var.j.iterator();
        while (it.hasNext()) {
            v81 v81Var = (v81) it.next();
            l81Var.a(v81Var, v81Var.d);
            l81 l81Var2 = (l81) longSparseArray.get(v81Var.b);
            if (l81Var2 != null) {
                l81Var2.b(v81Var);
                if (l81Var2.c <= 0) {
                    longSparseArray.remove(v81Var.b);
                    w81Var.b.remove(l81Var2);
                }
                ArrayList e = w81Var.e(v81Var.d);
                if (e != null) {
                    e.remove(v81Var);
                }
            }
        }
        if (l81Var.c > 0) {
            s81Var.n0(l81Var, null, null);
        }
        s81Var.h0.d();
        d81 d81Var = s81Var.Q;
        if (d81Var != null) {
            d81Var.d();
            s81Var.Q.f(false);
        }
        s81Var.I0(true);
        s81Var.G0();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
