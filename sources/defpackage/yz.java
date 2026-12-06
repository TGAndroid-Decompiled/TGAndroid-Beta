package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yz extends rz0 implements lz4 {
    public final long O1;
    public final yfc P1;
    public final lf0 Q1;
    public final wb R1;
    public final d03 S1;
    public final sz T1;
    public final ku U1;
    public final ku V1;
    public final ku W1;
    public final vj5 X1;
    public final ao Y1;
    public final wz Z1;
    public final wz[] a2;
    public final FrameLayout b2;
    public iz4 c2;
    public final xz d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final ro2[] i2;
    public um j2;
    public final in0 k2;
    public final in0 l2;
    public final ro2[] m2;
    public boolean n2;
    public hhc o2;
    public boolean p2;
    public boolean q2;

    public yz(Context context, nvb nvbVar, xz xzVar, iz4 iz4Var) {
        super(context, null, false, false, 2, nvbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new wz[3];
        this.h2 = true;
        this.i2 = new ro2[1];
        mz mzVar = new mz(this);
        n63 n63Var = n63.h;
        this.k2 = new in0(0, mzVar, n63Var, 380L, false);
        this.l2 = new in0(0, new mz(this), n63Var, 380L, false);
        this.m2 = new ro2[1];
        this.c2 = iz4Var;
        this.d2 = xzVar;
        long j2 = iz4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        iz4 l = mz4.c(this.a).l(j2, this);
        this.S1 = new d03(new mz(this));
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        F();
        j00.T0(this.k1, context, nvbVar, l.d);
        TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(uic.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = yfc.j(-1, linearLayout);
        sz szVar = new sz(this, context, nvbVar);
        this.T1 = szVar;
        szVar.P = true;
        this.c2.e();
        iz4 iz4Var2 = this.c2;
        long j3 = iz4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = iz4Var2.f.bid_levels.get(0).amount;
        } else {
            j = 0;
        }
        if (j > 100000) {
            i = ((((int) j) * 3) / 2000) * 1000;
        } else if (j > 30000) {
            i = 100000;
        } else {
            i = 50000;
        }
        int i2 = 15;
        int[] iArr = {50, 100, 500, 1000, 2000, 5000, 7500, 10000, 25000, 50000, 100000, 500000, 1000000, 5000000, 10000000};
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i4 = iArr[i3];
            if (i4 < 50) {
                z2 = true;
            } else {
                z2 = i4 == 50 ? false : z2;
                if (i4 > i) {
                    arrayList2.add(Integer.valueOf(i));
                    break;
                }
                arrayList2.add(Integer.valueOf(i4));
                if (iArr[i3] == i) {
                    break;
                }
            }
            i3++;
            i2 = 15;
        }
        if (z2) {
            arrayList2.add(0, 50);
        }
        if (arrayList2.size() < 2) {
            arrayList2.clear();
            arrayList2.add(1);
            arrayList2.add(10000);
        }
        int[] iArr2 = new int[arrayList2.size()];
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            iArr2[i5] = ((Integer) arrayList2.get(i5)).intValue();
        }
        sz szVar2 = this.T1;
        szVar2.f0 = iArr2;
        linearLayout.addView(szVar2, n0f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ku kuVar = new ku(context, nvbVar, (byte) 1);
        this.U1 = kuVar;
        int M = ul.M(12.0f);
        int i6 = svb.a7;
        int w0 = svb.w0(i6, this.H0);
        int k = qo2.k(svb.w0(svb.i6, this.H0), svb.w0(i6, this.H0));
        kg0 i0 = svb.i0(M, M, M, M, w0, k, k);
        mwb M2 = qwb.M(i6);
        kuVar.setBackground(i0);
        qwb.j(kuVar, i0, M2, null, nvbVar);
        kuVar.setOnClickListener(new nz(this, (byte) 2));
        ((TextView) kuVar.c).setText(fg6.M0(2131750329, null));
        ku kuVar2 = new ku(context, nvbVar, (byte) 1);
        this.V1 = kuVar2;
        ShapeDrawable b0 = svb.b0(ul.M(12.0f), svb.w0(i6, this.H0));
        mwb M3 = qwb.M(i6);
        kuVar2.setBackground(b0);
        qwb.j(kuVar2, b0, M3, null, nvbVar);
        ((TextView) kuVar2.c).setText(fg6.M0(2131750327, null));
        ku kuVar3 = new ku(context, nvbVar, (byte) 1);
        this.W1 = kuVar3;
        ShapeDrawable b02 = svb.b0(ul.M(12.0f), svb.w0(i6, this.H0));
        mwb M4 = qwb.M(i6);
        kuVar3.setBackground(b02);
        qwb.j(kuVar3, b02, M4, null, nvbVar);
        ((TextView) kuVar3.c).setText(fg6.M0(2131750330, null));
        linearLayout2.addView(kuVar, n0f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), n0f.l(0.0f, 10, -1));
        linearLayout2.addView(kuVar2, n0f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), n0f.l(0.0f, 10, -1));
        linearLayout2.addView(kuVar3, n0f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, n0f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            db6 db6Var = new db6(context, nvbVar);
            db6Var.setGravity(17);
            db6Var.setTextSize(1, 16.0f);
            int i7 = svb.J6;
            qwb.X(db6Var, i7, nvbVar);
            qwb.G(db6Var, i7, nvbVar);
            db6Var.setOnClickListener(new c0(this, new boolean[1], nvbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new um(l.c, db6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            db6Var.setText(TextUtils.concat(ul.G2(fg6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, ul.M(2.6666667f), ul.M(1.0f))));
            b7f.b(db6Var, 0.02f, 1.5f);
            linearLayout.addView(db6Var, n0f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = svb.L6;
        vj5 vj5Var = new vj5(context, i8, 21, 0, 0, false, true, nvbVar);
        this.X1 = vj5Var;
        linearLayout.addView(vj5Var, n0f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        ao aoVar = new ao(context, false, false, false);
        this.Y1 = aoVar;
        aoVar.setTextSize(ul.M(12.5f));
        aoVar.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        aoVar.setSizeableBackground(svb.Z(0, 0, 9, 9));
        aoVar.setHideBackgroundIfEmpty(true);
        vj5Var.setOnWidthUpdateListener(new c1(this, (byte) 29));
        vj5Var.addView(aoVar, n0f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        wz wzVar = new wz(context, nvbVar);
        this.Z1 = wzVar;
        ao aoVar2 = wzVar.b;
        qwb.q(aoVar2);
        aoVar2.setTextColor(svb.w0(i8, this.H0));
        wzVar.b(X1);
        linearLayout.addView(wzVar, n0f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        vj5 vj5Var2 = new vj5(context, i8, 21, 15, 0, false, false, nvbVar);
        vj5Var2.setText(fg6.M0(2131750274, null));
        linearLayout.addView(vj5Var2, n0f.o(-1, -2));
        int i9 = 0;
        while (true) {
            wz[] wzVarArr = this.a2;
            if (i9 >= wzVarArr.length) {
                break;
            }
            wzVarArr[i9] = new wz(context, nvbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(svb.M0(false));
            wz wzVar2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            wzVar2.f = z;
            wzVar2.setOnClickListener(new b20((byte) 1));
            linearLayout.addView(this.a2[i9], n0f.o(-1, -2));
            i9 = i10;
        }
        wb wbVar = new wb(context, true, nvbVar, (byte) 1);
        this.R1 = wbVar;
        wbVar.f();
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(wbVar, d);
        ce9 ce9Var = this.j1;
        int i13 = this.s0;
        ce9Var.setPadding(i13, 0, i13, ul.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        sz szVar3 = this.T1;
        if (i14 > 0) {
            szVar3.setValue((int) j4);
        } else {
            szVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        lf0 lf0Var = new lf0(this.a, nvbVar, context);
        this.Q1 = lf0Var;
        lf0Var.setScaleX(0.6f);
        lf0Var.setScaleY(0.6f);
        lf0Var.setAlpha(0.0f);
        lf0Var.setEnabled(false);
        lf0Var.setClickable(false);
        this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new pz(context, nvbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, n0f.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131750298, null);
    }

    public final void T0() {
        boolean z;
        float f;
        if (this.n2 && !this.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.p2 != z) {
            this.p2 = z;
            lf0 lf0Var = this.Q1;
            if (lf0Var != null) {
                lf0Var.setEnabled(z);
                lf0Var.setClickable(z);
                ViewPropertyAnimator animate = lf0Var.animate();
                float f2 = 0.6f;
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.6f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!z) {
                    f3 = 0.0f;
                }
                er8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        sz szVar = this.T1;
        int value = szVar.getValue();
        if (szVar.getProgress() > 0.99f) {
            szVar.g(fg6.M0(2131750276, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            szVar.g(fg6.M0(2131750271, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                szVar.g("+".concat(fg6.E(j3, ',')));
            } else {
                szVar.g(null);
            }
        } else {
            szVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(nk5.b(this.a, i, 3), nk5.b(this.a, i, 4), true);
        b1(this.n2);
        c1(this.n2);
        Y0(this.n2);
        U0();
    }

    public final void W0(int i) {
        long j;
        if (this.q2) {
            return;
        }
        long j2 = this.c2.e.bid_amount;
        if (j2 > 0) {
            j = i - j2;
        } else {
            j = i;
        }
        long j3 = j;
        if (x4b.v(this.a, false).e && x4b.v(this.a, false).n(null, false, false).amount < j3) {
            new q6b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        mz4.c(this.a).k(this.O1, this.d2, i, new oz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + ul.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        wb wbVar = this.R1;
        if (i == 0) {
            wbVar.i(fg6.M0(2131747506, null), z, true);
            wbVar.setOnClickListener(new nz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        ro2[] ro2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            wbVar.i(c7b.Z0(false, fg6.a0(null, null, 2131750292, fg6.E(value - j, ',')), ro2VarArr), z, true);
        } else {
            wbVar.i(c7b.Z0(false, fg6.a0(null, null, 2131750293, fg6.E(value, ',')), ro2VarArr), z, true);
        }
        wbVar.setOnClickListener(new nz(this, (byte) 1));
    }

    public final void Z0() {
        int f = qo2.f(this.k2.e, qo2.f(this.l2.e, svb.w0(svb.L6, this.H0), svb.w0(svb.q7, this.H0)), svb.w0(svb.jk, this.H0));
        this.X1.setTextColor(f);
        ao aoVar = this.Y1;
        aoVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (svb.H1(aoVar.getSizeableBackground(), svb.r1(0.15f, f), false)) {
            aoVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        ao aoVar = (ao) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = ul.k0(i2);
        } else {
            i0 = ul.i0(i2, true);
        }
        aoVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        iz4 iz4Var = this.c2;
        int i2 = iz4Var.i;
        int c = iz4Var.c(ConnectionsManager.getInstance(iz4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        wz wzVar = this.Z1;
        wzVar.d.c(c7b.b1(false, "⭐️".concat(fg6.E((int) max, ',')), 0.78f, wzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        wzVar.a(c, false, z);
        iz4 iz4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var2.f;
        ao aoVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && iz4Var2.d.title != null && iz4Var2.d() == 1) {
            iz4 iz4Var3 = this.c2;
            iz4Var3.getClass();
            if (!iz4Var3.g(ConnectionsManager.getInstance(uic.t0).getCurrentTime())) {
                iz4 iz4Var4 = this.c2;
                if (iz4Var4.f.last_gift_num + c <= iz4Var4.d.availability_total) {
                    aoVar.setText(this.c2.d.title + " #" + fg6.E(i, ','));
                    return;
                }
            }
        }
        aoVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        vj5 vj5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            vj5Var.c(fg6.M0(2131750325, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                vj5Var.c(fg6.M0(2131750323, null), z);
            } else if (d == 3) {
                vj5Var.c(fg6.M0(2131750323, null), z);
            } else if (d == 1) {
                vj5Var.c(fg6.M0(2131750322, null), z);
                z2 = false;
                z3 = true;
            } else {
                vj5Var.c(fg6.M0(2131750325, null), z);
            }
            this.k2.a(z3, z);
            this.l2.a(z2, z);
        }
        z2 = false;
        this.k2.a(z3, z);
        this.l2.a(z2, z);
    }

    public final void d1(boolean z) {
        String p0;
        e Q;
        int i;
        ao aoVar = (ao) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = fg6.E(e, ',');
        } else {
            p0 = ul.p0((int) e, 1000000);
        }
        sb.append(p0);
        aoVar.c(c7b.b1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            iz4 iz4Var = this.c2;
            d03 d03Var = this.S1;
            if (g) {
                long max = Math.max(0, iz4Var.f.start_date - currentTime);
                d03Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, iz4Var.f.next_round_at - currentTime);
                d03Var.a(max2);
                a1(max2, z);
            }
            um umVar = this.j2;
            ku kuVar = this.W1;
            if (umVar == null && this.c2.d.sticker != null) {
                this.j2 = new um(this.c2.d.sticker.id, ((ao) kuVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) fg6.E(this.c2.f.gifts_left, ','));
            ((ao) kuVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            iz4 iz4Var2 = this.c2;
            iz4Var2.getClass();
            if (iz4Var2.g(ConnectionsManager.getInstance(uic.t0).getCurrentTime())) {
                i = 2131750326;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750328;
                } else {
                    i = 2131750327;
                }
            }
            textView.setText(fg6.M0(i, null));
            wz[] wzVarArr = this.a2;
            int min = Math.min(wzVarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = qh7.s1(this.a).X1(l);
                    if (X1 != null) {
                        wzVarArr[i2].b(X1);
                    }
                    wz wzVar = wzVarArr[i2];
                    wzVar.d.c(c7b.b1(false, "⭐️".concat(fg6.E((int) this.c2.b(i3), ',')), 0.78f, wzVar.e), z, true);
                    wzVarArr[i2].setOnClickListener(new qz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        iz4 iz4Var3 = this.c2;
        sz szVar = this.T1;
        szVar.setStarsTop(iz4Var3.b(iz4Var3.d.gifts_per_round) + 1);
        szVar.setTopText(fg6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = ai3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                gw1 ga = gw1.ga(j2);
                ga.whenFullyVisible(new rz(ga, (byte) 0));
                Q.presentFragment(ga);
                Runnable runnable = this.e2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.f2 = n;
        }
        this.g2 = j;
        this.h2 = false;
    }

    @Override
    public final void dismiss() {
        mz4.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override
    public final void g0() {
        this.n2 = false;
        T0();
        z31.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        T0();
        z31.a(this.c, new tz((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void r(iz4 iz4Var) {
        this.c2 = iz4Var;
        d1(this.n2);
    }
}
