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
public final class zp0 extends k01 implements r18 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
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
    public final p8 k2;
    public o97 l2;
    public int m2;
    public yo0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final qp0 s2;

    public zp0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.R1 = new ArrayList();
        if (np0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.S1 = asList;
        if (np0.j()) {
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
        int i = op0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = pd8.w;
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
        this.s2 = new qp0(this, (byte) 0);
        this.o2 = prepaidGiveaway;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        R0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = op0.w;
            this.b2 = 3;
        }
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        bn9 bn9Var = this.m1;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(68.0f));
        this.m1.setOnScrollListener(new Object());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
        this.V1 = M0;
        ko0 ko0Var = this.a2;
        ArrayList arrayList = this.R1;
        bn9 bn9Var2 = this.m1;
        rp0 rp0Var = new rp0(this);
        rp0 rp0Var2 = new rp0(this);
        rp0 rp0Var3 = new rp0(this);
        ko0Var.e = arrayList;
        ko0Var.w = M0;
        ko0Var.f = bn9Var2;
        ko0Var.h = rp0Var;
        ko0Var.n = rp0Var2;
        ko0Var.s = rp0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new xp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, zdf.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        np0.l(this.a, M0, new sp0(this, (byte) 5));
        v18.f(this.a).b(this, v18.A3);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ko0 ko0Var = new ko0(this.K0);
        this.a2 = ko0Var;
        return ko0Var;
    }

    @Override
    public final CharSequence E0() {
        int i = this.c2;
        int i2 = op0.w;
        if (i == 1) {
            return on6.M0(2131749412, null);
        }
        return on6.a0("BoostingStartGiveaway", null, 2131753180, new Object[0]);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList T0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(j);
        if (W0 != null) {
            for (int i = 0; i < W0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int U0() {
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List X0 = X0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= X0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= X0.size()) {
            return 0;
        }
        return ((Integer) X0.get(this.i2)).intValue();
    }

    public final int V0() {
        int U0;
        int h;
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            U0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = np0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.j2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = np0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = afb.v(this.a, false).s();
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

    public final List X0() {
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(this.j2);
        if (W0 != null) {
            for (int i3 = 0; i3 < W0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Y0() {
        if (this.o2 != null) {
            return true;
        }
        return false;
    }

    public final void Z0(boolean z) {
        boolean z2;
        boolean Y0 = Y0();
        p8 p8Var = this.k2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            p8Var.a(np0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.c2;
        int i2 = op0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = np0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        f71 f71Var = p8Var.a;
        f71Var.k();
        f71Var.setShowZero(true);
        f71Var.setEnabled(z2);
        f71Var.c(h, z);
        f71Var.i(on6.M0(2131749412, null), z, true);
        m7c.h(j6c.b5, p8Var.c, p8Var.b);
    }

    public final void a1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp0.a1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        if (i == v18.A3 && (bn9Var = this.m1) != null && bn9Var.K) {
            a1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        yo0 yo0Var = this.n2;
        if (yo0Var != null) {
            yo0Var.run();
        }
        v18.f(this.a).n(this, v18.A3);
    }
}
