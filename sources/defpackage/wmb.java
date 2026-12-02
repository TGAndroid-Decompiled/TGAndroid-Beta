package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class wmb extends b45 implements kr7 {
    public FrameLayout S;
    public jxc T;
    public l4b U;
    public xpa V;
    public iv8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public iv8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public hn m0;
    public LinearLayout n0;
    public o51 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public vb s0;
    public int b0 = -1;
    public final pbb g0 = new pbb(this, (byte) 18);

    public wmb() {
        boolean z;
        a.t();
        if (!r11.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void C0() {
        G0();
        ub9 ub9Var = this.c;
        if (ub9Var != null && this.V != null && ub9Var.getLayoutParams() != null) {
            int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            ub9 ub9Var2 = this.c;
            int i = -y;
            ub9Var2.setPadding(ub9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void D0(ArrayList arrayList, qec qecVar) {
        boolean z;
        ub9 ub9Var;
        xpa xpaVar = this.V;
        if (xpaVar != null && xpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            j2b v = j2b.v(this.currentAccount, true);
            hdc hdcVar = new hdc(-2);
            hdcVar.c = (sb) super.o0(getParentActivity());
            arrayList.add(hdcVar);
            arrayList.add(hdc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !o45.c(this.currentAccount)) {
                arrayList.add(hdc.D(ue6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || o45.c(this.currentAccount)) {
                    arrayList.add(hdc.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(hdc.n(this.W, -2));
                if (z && (ub9Var = this.c) != null) {
                    pbb pbbVar = this.g0;
                    ub9Var.removeCallbacks(pbbVar);
                    this.c.post(pbbVar);
                    return;
                }
                return;
            }
            arrayList.add(hdc.m(this.h0));
        }
    }

    public final void E0(int i) {
        hdc G;
        vb vbVar = this.s0;
        if (vbVar != null && (G = vbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                j2b.v(this.currentAccount, true).r();
                pz4.a1(true, ak0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                j2b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (fg7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new bh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        j2b v = j2b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) m4b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        hn hnVar = this.m0;
        if (i > 0) {
            hnVar.setText("≈" + ni0.h().e(i, "USD"));
        } else {
            hnVar.setText(ue6.M0(2131742334, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = wt0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.r0) {
            if (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
                z = false;
            }
            if (this.q0 == z) {
                return;
            }
            this.q0 = z;
            this.n0.animate().cancel();
            LinearLayout linearLayout = this.n0;
            if (!z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.n0;
            float f = 1.0f;
            if (z) {
                linearLayout2.setAlpha(0.0f);
                this.n0.animate().alpha(1.0f).start();
                return;
            }
            if (!z) {
                f = 0.0f;
            }
            linearLayout2.setAlpha(f);
        }
    }

    public final void G0() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        H0();
    }

    public final void H0() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.Y;
        float f2 = 0.0f;
        if (qm0Var == null) {
            f = 0.0f;
        } else {
            f = qm0Var.e;
        }
        qm0 qm0Var2 = this.Z;
        if (qm0Var2 != null) {
            f2 = qm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        this.H = false;
        this.F = gl.M(238.0f);
        xpa xpaVar = new xpa(context);
        this.V = xpaVar;
        xpaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
                i2 = 0;
            } else {
                i2 = gl.m;
            }
            this.c0 = i2;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new jc9(this, (byte) 17));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        xpa xpaVar2 = this.V;
        xpaVar2.getClass();
        int i3 = 8;
        this.W = new iv8((byte) 8, context, xpaVar2);
        this.U = new l4b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new iv8((byte) 14, context, this);
        super.createView(context);
        a45 a45Var = this.s;
        getBaseSimpleGlass().j(a45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new j3b(a45Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        xpa xpaVar3 = this.V;
        xpaVar3.addView(this.X, xpaVar3.indexOfChild(tabsContainer), vxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        smb smbVar = new smb(this, (byte) 1);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, smbVar, q53Var, 380L, false);
        this.Y = qm0Var;
        this.Z = new qm0(1, new smb(this, (byte) 2), q53Var, 380L, false);
        this.a0 = new qm0(2, new smb(this, (byte) 3), q53Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        qm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new x5b(this, (byte) 2));
        G0();
        ul0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(izd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        tabsContainer.setBackground(c);
        wn5 wn5Var2 = this.parentLayout;
        if (wn5Var2 != null && ((ActionBarLayout) wn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        jxc jxcVar = new jxc(170, context, false);
        this.T = jxcVar;
        jxcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, vxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = ue6.M0(2131749274, null);
        if (o45.c(this.currentAccount)) {
            i = 2131749275;
        } else {
            i = 2131749276;
        }
        j0(M0, gl.E2(gl.O2(ue6.M0(i, null), -1, 0, new lg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new l89(this, (byte) 19));
        this.s.addView(new rl4(getParentActivity()), vxe.c(-1.0f, -1));
        j2b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(20.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        cub.U(this.l0, etb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        zn2 zn2Var = new zn2(2131231964, 0);
        zn2Var.d = false;
        zn2Var.I = 0.5f;
        zn2Var.J = 0.5f;
        zn2Var.r = -gl.M(3.0f);
        zn2Var.s = 0.0f;
        this.k0.setSpan(zn2Var, 0, 1, 33);
        this.j0.addView(this.l0, vxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        hn hnVar2 = new hn(getParentActivity(), false, false, false);
        this.m0 = hnVar2;
        hnVar2.setTextSize(gl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(ue6.M0(2131742334, null));
        cub.U(this.m0, etb.z6, this.resourceProvider);
        this.j0.addView(this.m0, vxe.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = o45.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var.setRoundRadius(24);
            this.o0 = o51Var;
            o51Var.i(ue6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final wmb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    wmb wmbVar = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var2 = wmbVar.o0;
                            if (o51Var2 != null && !o51Var2.R) {
                                o51Var2.setLoading(true);
                                int currentAccount = wmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var2, wmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            wmbVar.presentFragment(new mt0(1, wmbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, vxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new zn2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131743684, null));
            o51Var2.i(spannableStringBuilder, false, true);
            o51Var2.setOnClickListener(new View.OnClickListener(this) {
                public final wmb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    wmb wmbVar = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var22 = wmbVar.o0;
                            if (o51Var22 != null && !o51Var22.R) {
                                o51Var22.setLoading(true);
                                int currentAccount = wmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var22, wmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            wmbVar.presentFragment(new mt0(1, wmbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(o51Var2, vxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, vxe.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        LinearLayout linearLayout3 = this.n0;
        if (this.q0) {
            f = 1.0f;
        }
        linearLayout3.setAlpha(f);
        LinearLayout linearLayout4 = this.n0;
        if (this.q0) {
            i3 = 0;
        }
        linearLayout4.setVisibility(i3);
        F0();
        vb vbVar = this.s0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.w3) {
            u0();
            vb vbVar = this.s0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            h0();
        } else if (i == or7.A3) {
            j2b v = j2b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                vb vbVar2 = this.s0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                h0();
            }
        } else if (i == or7.B3) {
            vb vbVar3 = this.s0;
            if (vbVar3 != null) {
                vbVar3.O(true);
            }
        } else if (i == or7.z3) {
            F0();
        } else if (i == or7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return etb.w0(null, etb.i5, false);
    }

    @Override
    public final void h0() {
        xpa xpaVar;
        super.h0();
        if (this.f0 && (xpaVar = this.V) != null && this.b0 != -1) {
            xpaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, vxe.c(-1.0f, -1));
        this.V.v(this.c, new smb(this, (byte) 0));
        xpa xpaVar = this.V;
        l4b l4bVar = this.U;
        boc viewPager = l4bVar.getViewPager();
        l4b l4bVar2 = this.U;
        Objects.requireNonNull(l4bVar2);
        xpaVar.y(l4bVar, viewPager, new ioa(l4bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        xpa xpaVar = this.V;
        if (xpaVar == null || motionEvent == null || xpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final cc9 k0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new h9b(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final a86 l0(Context context) {
        xpa xpaVar = this.V;
        xpaVar.getClass();
        return new rg2((Object) xpaVar, (byte) 5);
    }

    @Override
    public final e0b m0() {
        return new umb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.w3);
        or7.f(this.currentAccount).b(this, or7.z3);
        or7.f(this.currentAccount).b(this, or7.A3);
        or7.f(this.currentAccount).b(this, or7.B3);
        or7.f(this.currentAccount).b(this, or7.D3);
        j2b.v(this.currentAccount, true).Q(true);
        j2b.v(this.currentAccount, true).P();
        wt0.g(this.currentAccount).j(getUserConfig().e(), true);
        j2b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ub9 ub9Var = this.c;
        if (ub9Var != null) {
            ub9Var.removeCallbacks(this.g0);
        }
        or7.f(this.currentAccount).n(this, or7.w3);
        or7.f(this.currentAccount).n(this, or7.z3);
        or7.f(this.currentAccount).n(this, or7.A3);
        or7.f(this.currentAccount).n(this, or7.B3);
        or7.f(this.currentAccount).n(this, or7.D3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        C0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        jxc jxcVar = this.T;
        if (jxcVar != null) {
            jxcVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jxc jxcVar = this.T;
        if (jxcVar != null) {
            jxcVar.setPaused(false);
        }
    }

    @Override
    public final float q0() {
        ub9 ub9Var = this.c;
        if (ub9Var == null) {
            return 0.0f;
        }
        return ub9Var.getY();
    }

    @Override
    public final View r0() {
        return this.V;
    }

    @Override
    public final void s0(boolean z) {
        qm0 qm0Var = this.a0;
        if (qm0Var != null && qm0Var.f != z) {
            qm0Var.a(z, true);
        }
    }

    @Override
    public final void t0(float f) {
        jxc jxcVar = this.T;
        if (jxcVar != null) {
            jxcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void u0() {
        boolean z;
        super.u0();
        xpa xpaVar = this.V;
        if (xpaVar != null && xpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ub9 ub9Var = this.c;
        if (ub9Var != null && this.Q >= 0) {
            this.R -= ub9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean z0() {
        return true;
    }
}
