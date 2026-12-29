package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
public final class y71 implements re, i46, bua, rg9, lc4 {
    public final byte a;
    public final t81 b;

    public y71(t81 t81Var, byte b) {
        this.a = b;
        this.b = t81Var;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        t81 t81Var = this.b;
        switch (b) {
            case 4:
                t81Var.A0(f);
                return;
            default:
                t81Var.H0();
                t81Var.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void V(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void a(int i) {
        nm.a4(this.b.b);
    }

    @Override
    public final int b() {
        return this.b.V;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ie0 ie0Var;
        t81 t81Var = this.b;
        ArrayList arrayList = t81Var.j0;
        if (t81Var.getParentActivity() != null && i >= 0 && i < arrayList.size()) {
            o81 o81Var = (o81) arrayList.get(i);
            int i2 = 0;
            if (o81Var.a == 11 && (view instanceof oi2)) {
                int i3 = o81Var.f;
                if (i3 < 0) {
                    t81Var.P = !t81Var.P;
                    t81Var.I0(true);
                    t81Var.G0();
                    return;
                }
                boolean[] zArr = t81Var.d;
                if (i3 < 0) {
                    t81Var.E0(view);
                    return;
                }
                if (zArr[i3]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < 10; i5++) {
                        if (zArr[i5] && t81Var.D0(i5) > 0) {
                            i4++;
                        }
                    }
                    if (i4 <= 1) {
                        oy0.APP_ERROR.a();
                        nm.F3(-3.0f, view, null);
                        return;
                    }
                }
                int i6 = o81Var.f;
                boolean z = !zArr[i6];
                zArr[i6] = z;
                ((oi2) view).c(z, true);
                if (o81Var.i) {
                    while (true) {
                        if (i2 >= t81Var.b.getChildCount()) {
                            break;
                        }
                        View childAt = t81Var.b.getChildAt(i2);
                        if (childAt instanceof oi2) {
                            t81Var.b.getClass();
                            int U = RecyclerView.U(childAt);
                            if (U >= 0 && U < arrayList.size() && ((o81) arrayList.get(U)).f < 0) {
                                ((oi2) childAt).c(t81Var.w0(), true);
                                break;
                            }
                        }
                        i2++;
                    }
                }
                t81Var.G0();
            } else if (o81Var.c >= 0) {
                l46 l46Var = new l46(t81Var, view.getContext());
                m8 N = qk.N(t81Var, l46Var, view, f, f2);
                int i7 = ((o81) arrayList.get(i)).c;
                l46Var.g0 = i7;
                FrameLayout frameLayout = l46Var.l0;
                a8 a8Var = l46Var.c0;
                od6 od6Var = l46Var.a0;
                k46 k46Var = l46Var.f0;
                a8 a8Var2 = l46Var.d0;
                if (i7 == 3) {
                    a8Var2.setVisibility(0);
                    a8Var.setVisibility(8);
                    frameLayout.setVisibility(8);
                    k46Var.setVisibility(8);
                    od6Var.setVisibility(8);
                } else {
                    a8Var2.setVisibility(8);
                    a8Var.setVisibility(0);
                    frameLayout.setVisibility(0);
                    k46Var.setVisibility(0);
                    od6Var.setVisibility(0);
                }
                ArrayList d = l46Var.h0.d(i7);
                l46Var.j0 = d;
                boolean isEmpty = d.isEmpty();
                e eVar = l46Var.k0;
                if (isEmpty) {
                    bwa bwaVar = k46Var.a;
                    ie0 ie0Var2 = k46Var.b;
                    bwaVar.l(fj6.M0(2131754468, null), false);
                    k46Var.a.setRightPadding(nm.M(8.0f));
                    ie0Var2.b(0, eVar.getCurrentAccount(), null);
                    ie0Var2.b(1, eVar.getCurrentAccount(), null);
                    ie0Var2.b(2, eVar.getCurrentAccount(), null);
                    ie0Var2.a(false);
                } else {
                    int min = Math.min(3, l46Var.j0.size());
                    k46Var.a.setRightPadding(nm.M((Math.max(0, min - 1) * 12) + 64));
                    k46Var.a.l(fj6.G(l46Var.j0.size(), "ExceptionShort", Integer.valueOf(l46Var.j0.size())), false);
                    int i8 = 0;
                    while (true) {
                        ie0Var = k46Var.b;
                        if (i8 >= min) {
                            break;
                        }
                        ie0Var.b(i8, eVar.getCurrentAccount(), eVar.getMessagesController().f2(((o71) l46Var.j0.get(i8)).a));
                        i8++;
                    }
                    ie0Var.a(false);
                }
                l46Var.b0.setVisibility(8);
                od6Var.setVisibility(8);
                l46Var.g();
                l46Var.setParentWindow(N);
                l46Var.setCallback(new y71(t81Var, (byte) 1));
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        t81 t81Var = this.b;
        x81 x81Var = t81Var.h0;
        LongSparseArray longSparseArray = x81Var.c;
        m81 m81Var = new m81(0L);
        Iterator it = x81Var.j.iterator();
        while (it.hasNext()) {
            w81 w81Var = (w81) it.next();
            m81Var.a(w81Var, w81Var.d);
            m81 m81Var2 = (m81) longSparseArray.get(w81Var.b);
            if (m81Var2 != null) {
                m81Var2.b(w81Var);
                if (m81Var2.c <= 0) {
                    longSparseArray.remove(w81Var.b);
                    x81Var.b.remove(m81Var2);
                }
                ArrayList e = x81Var.e(w81Var.d);
                if (e != null) {
                    e.remove(w81Var);
                }
            }
        }
        if (m81Var.c > 0) {
            t81Var.n0(m81Var, null, null);
        }
        t81Var.h0.d();
        e81 e81Var = t81Var.Q;
        if (e81Var != null) {
            e81Var.d();
            t81Var.Q.f(false);
        }
        t81Var.I0(true);
        t81Var.G0();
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
