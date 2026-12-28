package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class yp0 extends d01 implements uv7 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final tub V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public ko0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final n8 k2;
    public fj2 l2;
    public int m2;
    public yo0 n2;
    public final gkc o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final pp0 s2;

    public yp0(e eVar, long j, gkc gkcVar) {
        super(eVar, false);
        List asList;
        List asList2;
        this.R1 = new ArrayList();
        if (mp0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.S1 = asList;
        if (mp0.j()) {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.T1 = asList2;
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = np0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = f78.w;
        this.d2 = 0;
        this.f2 = 12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime() + 259200000);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.g2 = calendar.getTimeInMillis();
        this.h2 = 2;
        this.i2 = 2;
        this.p2 = "";
        this.r2 = true;
        this.s2 = new pp0(this, (byte) 0);
        this.o2 = gkcVar;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (gkcVar instanceof ikc) {
            int i4 = np0.w;
            this.b2 = 3;
        }
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        kf9 kf9Var = this.m1;
        int i5 = this.v0;
        kf9Var.setPadding(i5, 0, i5, nm.M(68.0f));
        this.m1.setOnScrollListener(new Object());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        ko0 ko0Var = this.a2;
        ArrayList arrayList = this.R1;
        kf9 kf9Var2 = this.m1;
        qp0 qp0Var = new qp0(this);
        qp0 qp0Var2 = new qp0(this);
        qp0 qp0Var3 = new qp0(this);
        ko0Var.e = arrayList;
        ko0Var.w = O0;
        ko0Var.f = kf9Var2;
        ko0Var.h = qp0Var;
        ko0Var.n = qp0Var2;
        ko0Var.s = qp0Var3;
        b1(false, false);
        n8 n8Var = new n8(getContext(), this.K0);
        this.k2 = n8Var;
        n8Var.setOnClickListener(new wp0(this, gkcVar, j, eVar));
        a1(false);
        this.b.addView(n8Var, nqh.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        mp0.l(this.a, O0, new rp0(this, (byte) 0));
        yv7.f(this.a).b(this, yv7.D3);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        ko0 ko0Var = new ko0(this.K0);
        this.a2 = ko0Var;
        return ko0Var;
    }

    @Override
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = np0.w;
        if (i == 1) {
            return ki6.M0(2131749369, null);
        }
        return ki6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        mqc X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                nqc nqcVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(nqcVar.users))) {
                    arrayList.add(Integer.valueOf(nqcVar.users));
                    arrayList2.add(Long.valueOf(nqcVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List Y0 = Y0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= Y0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= Y0.size()) {
            return 0;
        }
        return ((Integer) Y0.get(this.i2)).intValue();
    }

    public final int W0() {
        int V0;
        int h;
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = mp0.h();
        } else {
            mqc X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = mp0.h();
        }
        return h * V0;
    }

    public final mqc X0(long j) {
        ArrayList s = o5b.v(this.a, false).s();
        if (s != null) {
            for (int i = 0; i < s.size(); i++) {
                mqc mqcVar = (mqc) s.get(i);
                if (mqcVar != null && mqcVar.stars == j) {
                    return mqcVar;
                }
            }
            return null;
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        mqc X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                nqc nqcVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(nqcVar.users))) {
                    arrayList.add(Integer.valueOf(nqcVar.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Z0() {
        if (this.o2 != null) {
            return true;
        }
        return false;
    }

    public final void a1(boolean z) {
        boolean z2;
        boolean Z0 = Z0();
        n8 n8Var = this.k2;
        if (Z0) {
            gkc gkcVar = this.o2;
            if (gkcVar instanceof ikc) {
                n8Var.a(gkcVar.quantity, z);
                return;
            }
            n8Var.a(mp0.h() * gkcVar.quantity, z);
            return;
        }
        int i = this.c2;
        int i2 = np0.w;
        if (i == 0) {
            n8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = mp0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        n8Var.e = true;
        v61 v61Var = n8Var.a;
        v61Var.k();
        v61Var.setShowZero(true);
        v61Var.setEnabled(z2);
        v61Var.c(h, z);
        v61Var.i(ki6.M0(2131749369, null), z, true);
        cke.h(aje.b5, n8Var.c, n8Var.b);
    }

    public final void b1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp0.b1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kf9 kf9Var;
        if (i == yv7.D3 && (kf9Var = this.m1) != null && kf9Var.K) {
            b1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        yo0 yo0Var = this.n2;
        if (yo0Var != null) {
            yo0Var.run();
        }
        yv7.f(this.a).n(this, yv7.D3);
    }
}
