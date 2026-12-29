package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class w04 extends dz0 implements ax7 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final uz3 m1;
    public final vz3 n1;
    public final os1 o1;
    public final v04 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public jz4 v1;
    public float w1;
    public qbf x1;
    public r51 y1;
    public vbf z1;

    public w04(ule uleVar, Context context, boolean z, boolean z2) {
        super(1, uleVar, context, true);
        int i;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new TLRPC.Document();
        this.n1 = new TLRPC.Document();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(yle.u0(yle.b5, uleVar));
        this.u1 = this.I0;
        this.w = true;
        w0(false);
        this.b = new xz3(this, context);
        os1 os1Var = new os1((byte) 2, context, this);
        this.o1 = os1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        os1Var.b = i;
        os1Var.setAdapter(new wz3(this, z, context));
        this.b.addView(os1Var, euh.e(-1, -1, 87));
        new o46(this.b, false, new tz3(this, (byte) 0));
        if (!z) {
            v04 v04Var = new v04(context);
            this.p1 = v04Var;
            v04Var.K = new tz3(this, (byte) 1);
            v04Var.J = os1Var.b;
            v04Var.invalidate();
            this.b.addView(v04Var, euh.e(-1, -2, 87));
        }
        ex7.f(this.a).b(this, ex7.z0);
        ex7.f(this.a).b(this, ex7.D0);
        boolean z3 = ug4.j;
        if (!z) {
            zz6.e0(this.a).E(5);
            zz6.e0(this.a).z();
            zz6.e0(this.a).Z0(true, true, false, 0);
        }
        zz6.e0(this.a).E(0);
        zz6.e0(this.a).Z0(false, true, false, 0);
        zz6.e0(this.a).Z0(false, true, false, 2);
        zz6.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        View[] viewPages;
        p04 p04Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(ib.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof l04) {
                p04 p04Var2 = ((l04) view).f;
                if (p04Var2 != null) {
                    nm.x1(p04Var2.e);
                }
            } else if ((view instanceof f04) && (p04Var = ((f04) view).d) != null) {
                nm.x1(p04Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new l23(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void E0() {
        boolean z;
        ArrayList arrayList = this.A1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u04 u04Var = (u04) obj;
            boolean A0 = u04Var.f.A0(6);
            ArrayList arrayList2 = u04Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((q04) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (i2 < 0) {
                z = false;
            }
            if (A0 != z) {
                if (A0) {
                    arrayList2.add(size2, new r04(u04Var, 6, 2131231196, fj6.M0(2131743859, null)));
                } else {
                    arrayList2.remove(i2);
                }
                u04Var.requestLayout();
                u04Var.invalidate();
            }
        }
    }

    public final void F0(vbf vbfVar) {
        View[] viewPages;
        this.z1 = vbfVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof l04) {
                k04 k04Var = ((l04) view).c;
                if (k04Var.L == null) {
                    k04Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return nm.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = ex7.z0;
        int i4 = ex7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof l04) {
                    l04 l04Var = (l04) view;
                    if (i == i4 || ((l04Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (l04Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        k04 k04Var = l04Var.c;
                        if (k04Var.L == null) {
                            k04Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.z0);
        ex7.f(this.a).n(this, ex7.D0);
        C0();
        super.dismiss();
        boolean z = ug4.j;
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = yle.u0(yle.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        if (this.o1.getTranslationY() >= ((int) this.q1)) {
            return true;
        }
        return false;
    }

    public boolean z0(Integer num) {
        return true;
    }
}
