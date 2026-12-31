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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class zoe extends e65 implements ss7 {
    public FrameLayout V;
    public b1g W;
    public m2b X;
    public ona Y;
    public ti8 Z;
    public View a0;
    public zn0 b0;
    public zn0 c0;
    public zn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public ti8 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public xo p0;
    public LinearLayout q0;
    public k61 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final ocb j0 = new ocb(this, (byte) 10);

    public zoe() {
        boolean z;
        a.t();
        if (!n21.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override
    public final void A0(float f) {
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void B0() {
        boolean z;
        super.B0();
        ona onaVar = this.Y;
        if (onaVar != null && onaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.T >= 0) {
            this.U -= rb9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.Y != null && rb9Var.getLayoutParams() != null) {
            int z = c50.z(48.0f, this.f0, -pm.M(8.0f));
            int z2 = c50.z(48.0f, this.g0, -pm.M(8.0f));
            pm.A3(this.c, 0, z, 0, z2);
            rb9 rb9Var2 = this.c;
            int i = -z;
            rb9Var2.setPadding(rb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void L0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        rb9 rb9Var;
        ona onaVar = this.Y;
        if (onaVar != null && onaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() != null) {
            l0b v = l0b.v(this.currentAccount, true);
            aff affVar = new aff(-2);
            affVar.c = (wb) super.v0(getParentActivity());
            arrayList.add(affVar);
            arrayList.add(aff.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !q65.c(this.currentAccount)) {
                arrayList.add(aff.E(rf6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (K) {
                if (!z2 || q65.c(this.currentAccount)) {
                    arrayList.add(aff.E(null));
                }
                this.e0 = arrayList.size();
                arrayList.add(aff.n(this.Z, -2));
                if (z && (rb9Var = this.c) != null) {
                    ocb ocbVar = this.j0;
                    rb9Var.removeCallbacks(ocbVar);
                    this.c.post(ocbVar);
                    return;
                }
                return;
            }
            arrayList.add(aff.m(this.k0));
        }
    }

    public final void M0(int i) {
        aff G;
        zb zbVar = this.v0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.v0.O(true);
            } else if (i2 == -2) {
                l0b.v(this.currentAccount, true).r();
                i15.c1(true, gl0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                l0b.v(this.currentAccount, true).V();
                this.v0.O(true);
            } else if (i2 == -4) {
                if (gg7.w1(this.currentAccount).B2()) {
                    rzg.b(this.currentAccount);
                } else {
                    presentFragment(new mh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void N0() {
        eyc eycVar;
        boolean z = true;
        l0b v = l0b.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        xxc m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) n2b.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        xo xoVar = this.p0;
        if (i > 0) {
            xoVar.setText("≈" + wj0.h().e(i, "USD"));
        } else {
            xoVar.setText(rf6.M0(2131742098, null));
        }
        int i2 = 0;
        rrd j = qu0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.u0) {
            if (j == null || (eycVar = j.status) == null || !zbi.c(eycVar.overall_revenue)) {
                z = false;
            }
            if (this.t0 == z) {
                return;
            }
            this.t0 = z;
            this.q0.animate().cancel();
            LinearLayout linearLayout = this.q0;
            if (!z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.q0;
            float f = 1.0f;
            if (z) {
                linearLayout2.setAlpha(0.0f);
                this.q0.animate().alpha(1.0f).start();
                return;
            }
            if (!z) {
                f = 0.0f;
            }
            linearLayout2.setAlpha(f);
        }
    }

    public final void O0() {
        if (this.a0 == null) {
            return;
        }
        int M = pm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        P0();
    }

    public final void P0() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.b0;
        float f2 = 0.0f;
        if (zn0Var == null) {
            f = 0.0f;
        } else {
            f = zn0Var.e;
        }
        zn0 zn0Var2 = this.c0;
        if (zn0Var2 != null) {
            f2 = zn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * pm.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.K = false;
        this.I = pm.M(238.0f);
        ona onaVar = new ona(context);
        this.Y = onaVar;
        onaVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
                i3 = 0;
            } else {
                i3 = pm.m;
            }
            this.f0 = i3;
            this.g0 = pm.n;
        }
        this.Y.setGeometry(new w6b(this, (byte) 2));
        this.Y.A(-c50.z(48.0f, this.f0, -pm.M(8.0f)), -c50.z(48.0f, this.g0, -pm.M(8.0f)));
        ona onaVar2 = this.Y;
        onaVar2.getClass();
        this.Z = new ti8((byte) 12, context, onaVar2);
        this.X = new m2b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new ti8((byte) 17, context, this);
        super.createView(context);
        d65 d65Var = this.s;
        getBaseSimpleGlass().j(d65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new wh0(this, new l1b(d65Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        ona onaVar3 = this.Y;
        onaVar3.addView(this.a0, onaVar3.indexOfChild(tabsContainer), g2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        voe voeVar = new voe(this, (byte) 1);
        t43 t43Var = t43.h;
        zn0 zn0Var = new zn0(0, voeVar, t43Var, 380L, false);
        this.b0 = zn0Var;
        this.c0 = new zn0(1, new voe(this, (byte) 2), t43Var, 380L, false);
        this.d0 = new zn0(2, new voe(this, (byte) 3), t43Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        zn0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new pma(this, (byte) 10));
        O0();
        cn0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        tabsContainer.setBackground(c);
        fo5 fo5Var2 = this.parentLayout;
        if (fo5Var2 != null && ((ActionBarLayout) fo5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        b1g b1gVar = new b1g(170, context, false);
        this.W = b1gVar;
        b1gVar.setStarParticlesView(this.e);
        this.V.addView(this.W, g2i.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = rf6.M0(2131749170, null);
        if (q65.c(this.currentAccount)) {
            i = 2131749171;
        } else {
            i = 2131749172;
        }
        q0(M0, pm.I2(pm.S2(rf6.M0(i, null), -1, 0, new ch1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnItemClickListener(new t39(this, (byte) 21));
        this.s.addView(new zl4(getParentActivity()), g2i.c(-1.0f, -1));
        l0b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(20.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        bwe.U(this.o0, ave.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        fn2 fn2Var = new fn2(2131231971, 0);
        fn2Var.d = false;
        fn2Var.L = 0.5f;
        fn2Var.M = 0.5f;
        fn2Var.r = -pm.M(3.0f);
        fn2Var.s = 0.0f;
        this.n0.setSpan(fn2Var, 0, 1, 33);
        this.m0.addView(this.o0, g2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        xo xoVar2 = new xo(getParentActivity(), false, false, false);
        this.p0 = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(rf6.M0(2131742098, null));
        bwe.U(this.p0, ave.t6, this.resourceProvider);
        this.m0.addView(this.p0, g2i.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = q65.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            k61 k61Var = new k61(this.resourceProvider, getParentActivity(), true);
            k61Var.setRoundRadius(24);
            this.r0 = k61Var;
            k61Var.i(rf6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) {
                public final zoe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    zoe zoeVar = this.b;
                    switch (b) {
                        case 0:
                            k61 k61Var2 = zoeVar.r0;
                            if (k61Var2 != null && !k61Var2.U) {
                                k61Var2.setLoading(true);
                                int currentAccount = zoeVar.getCurrentAccount();
                                ye2 ye2Var = new ye2(k61Var2, zoeVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLObject();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new h65(ye2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            zoeVar.presentFragment(new gu0(1, zoeVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(this.r0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            k61 k61Var2 = new k61(this.resourceProvider, getParentActivity(), true);
            k61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new fn2(2131231987, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131743455, null));
            k61Var2.i(spannableStringBuilder, false, true);
            k61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final zoe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    zoe zoeVar = this.b;
                    switch (b) {
                        case 0:
                            k61 k61Var22 = zoeVar.r0;
                            if (k61Var22 != null && !k61Var22.U) {
                                k61Var22.setLoading(true);
                                int currentAccount = zoeVar.getCurrentAccount();
                                ye2 ye2Var = new ye2(k61Var22, zoeVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLObject();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new h65(ye2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            zoeVar.presentFragment(new gu0(1, zoeVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(k61Var2, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, g2i.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        LinearLayout linearLayout3 = this.q0;
        if (this.t0) {
            f = 1.0f;
        }
        linearLayout3.setAlpha(f);
        LinearLayout linearLayout4 = this.q0;
        if (this.t0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout4.setVisibility(i2);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.B3) {
            B0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == ws7.F3) {
            l0b v = l0b.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                B0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
            }
        } else if (i == ws7.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == ws7.E3) {
            N0();
        } else if (i == ws7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return ave.v0(null, ave.c5, false);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ona onaVar = this.Y;
        if (onaVar == null || motionEvent == null || onaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        ona onaVar;
        super.o0();
        if (this.i0 && (onaVar = this.Y) != null && this.e0 != -1) {
            onaVar.a();
        }
        this.i0 = false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.B3);
        ws7.f(this.currentAccount).b(this, ws7.E3);
        ws7.f(this.currentAccount).b(this, ws7.F3);
        ws7.f(this.currentAccount).b(this, ws7.G3);
        ws7.f(this.currentAccount).b(this, ws7.I3);
        l0b.v(this.currentAccount, true).Q(true);
        l0b.v(this.currentAccount, true).P();
        qu0.g(this.currentAccount).j(getUserConfig().e(), true);
        l0b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rb9 rb9Var = this.c;
        if (rb9Var != null) {
            rb9Var.removeCallbacks(this.j0);
        }
        ws7.f(this.currentAccount).n(this, ws7.B3);
        ws7.f(this.currentAccount).n(this, ws7.E3);
        ws7.f(this.currentAccount).n(this, ws7.F3);
        ws7.f(this.currentAccount).n(this, ws7.G3);
        ws7.f(this.currentAccount).n(this, ws7.I3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setPaused(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, g2i.c(-1.0f, -1));
        this.Y.v(this.c, new voe(this, (byte) 0));
        ona onaVar = this.Y;
        m2b m2bVar = this.X;
        urf viewPager = m2bVar.getViewPager();
        m2b m2bVar2 = this.X;
        Objects.requireNonNull(m2bVar2);
        onaVar.y(m2bVar, viewPager, new i9b(m2bVar2, (byte) 6));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new j2b(this, (byte) 5), getResourceProvider(), (byte) 6);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final l86 s0(Context context) {
        ona onaVar = this.Y;
        onaVar.getClass();
        return new wf2((Object) onaVar, (byte) 5);
    }

    @Override
    public final gya t0() {
        return new xoe(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final View v0(Context context) {
        throw null;
    }

    @Override
    public final float x0() {
        rb9 rb9Var = this.c;
        if (rb9Var == null) {
            return 0.0f;
        }
        return rb9Var.getY();
    }

    @Override
    public final View y0() {
        return this.Y;
    }

    @Override
    public final void z0(boolean z) {
        zn0 zn0Var = this.d0;
        if (zn0Var != null && zn0Var.f != z) {
            zn0Var.a(z, true);
        }
    }
}
