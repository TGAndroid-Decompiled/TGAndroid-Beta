package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class yq0 extends j11 implements r28 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public jp0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final p8 k2;
    public zl2 l2;
    public int m2;
    public xp0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final pq0 s2;

    public yq0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.R1 = new ArrayList();
        if (mq0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.S1 = asList;
        if (mq0.j()) {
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
        int i = nq0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = ee8.w;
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
        this.s2 = new pq0(this, (byte) 0);
        this.o2 = prepaidGiveaway;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = nq0.w;
            this.b2 = 3;
        }
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        un9 un9Var = this.m1;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(68.0f));
        this.m1.setOnScrollListener(new Object());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        jp0 jp0Var = this.a2;
        ArrayList arrayList = this.R1;
        un9 un9Var2 = this.m1;
        qq0 qq0Var = new qq0(this);
        qq0 qq0Var2 = new qq0(this);
        qq0 qq0Var3 = new qq0(this);
        jp0Var.e = arrayList;
        jp0Var.w = O0;
        jp0Var.f = un9Var2;
        jp0Var.h = qq0Var;
        jp0Var.n = qq0Var2;
        jp0Var.s = qq0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new wq0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, eff.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        mq0.l(this.a, O0, new rq0(this, (byte) 5));
        v28.f(this.a).b(this, v28.D3);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jp0 jp0Var = new jp0(this.K0);
        this.a2 = jp0Var;
        return jp0Var;
    }

    @Override
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = nq0.w;
        if (i == 1) {
            return uo6.M0(2131749369, null);
        }
        return uo6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = nq0.w;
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
        int i2 = nq0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = mq0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = mq0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = zfb.v(this.a, false).s();
        if (s != null) {
            for (int i = 0; i < s.size(); i++) {
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i);
                if (tL_starsGiveawayOption != null && tL_starsGiveawayOption.stars == j) {
                    return tL_starsGiveawayOption;
                }
            }
            return null;
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = nq0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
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
        p8 p8Var = this.k2;
        if (Z0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            p8Var.a(mq0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.c2;
        int i2 = nq0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = mq0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        d81 d81Var = p8Var.a;
        d81Var.k();
        d81Var.setShowZero(true);
        d81Var.setEnabled(z2);
        d81Var.c(h, z);
        d81Var.i(uo6.M0(2131749369, null), z, true);
        f8c.h(d7c.b5, p8Var.c, p8Var.b);
    }

    public final void b1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq0.b1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un9 un9Var;
        if (i == v28.D3 && (un9Var = this.m1) != null && un9Var.K) {
            b1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        xp0 xp0Var = this.n2;
        if (xp0Var != null) {
            xp0Var.run();
        }
        v28.f(this.a).n(this, v28.D3);
    }
}
