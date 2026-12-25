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
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class x0c extends ed5 implements r28 {
    public FrameLayout V;
    public ded W;
    public dib X;
    public s2b Y;
    public a79 Z;
    public View a0;
    public ep0 b0;
    public ep0 c0;
    public ep0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public a79 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public kp p0;
    public LinearLayout q0;
    public d81 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final tsb j0 = new tsb(this, (byte) 10);

    public x0c() {
        boolean z;
        a.t();
        if (!e41.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override
    public final void A0(boolean z) {
        ep0 ep0Var = this.d0;
        if (ep0Var != null && ep0Var.f != z) {
            ep0Var.a(z, true);
        }
    }

    @Override
    public final void B0(float f) {
        ded dedVar = this.W;
        if (dedVar != null) {
            dedVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void C0() {
        boolean z;
        super.C0();
        s2b s2bVar = this.Y;
        if (s2bVar != null && s2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        un9 un9Var = this.c;
        if (un9Var != null && this.T >= 0) {
            this.U -= un9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        un9 un9Var = this.c;
        if (un9Var != null && this.Y != null && un9Var.getLayoutParams() != null) {
            int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
            int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
            cn.z3(this.c, 0, z, 0, z2);
            un9 un9Var2 = this.c;
            int i = -z;
            un9Var2.setPadding(un9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void L0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        un9 un9Var;
        s2b s2bVar = this.Y;
        if (s2bVar != null && s2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() != null) {
            zfb v = zfb.v(this.currentAccount, true);
            yrc yrcVar = new yrc(-2);
            yrcVar.c = (wb) super.w0(getParentActivity());
            arrayList.add(yrcVar);
            arrayList.add(yrc.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !qd5.c(this.currentAccount)) {
                arrayList.add(yrc.E(uo6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (K) {
                if (!z2 || qd5.c(this.currentAccount)) {
                    arrayList.add(yrc.E(null));
                }
                this.e0 = arrayList.size();
                arrayList.add(yrc.n(this.Z, -2));
                if (z && (un9Var = this.c) != null) {
                    tsb tsbVar = this.j0;
                    un9Var.removeCallbacks(tsbVar);
                    this.c.post(tsbVar);
                    return;
                }
                return;
            }
            arrayList.add(yrc.m(this.k0));
        }
    }

    public final void M0(int i) {
        yrc G;
        zb zbVar = this.v0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.v0.O(true);
            } else if (i2 == -2) {
                zfb.v(this.currentAccount, true).r();
                e85.c1(true, km0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                zfb.v(this.currentAccount, true).V();
                this.v0.O(true);
            } else if (i2 == -4) {
                if (cq7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new pj1(getUserConfig().e()));
                }
            }
        }
    }

    public final void N0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        zfb v = zfb.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) eib.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        kp kpVar = this.p0;
        if (i > 0) {
            kpVar.setText("≈" + yk0.h().e(i, "USD"));
        } else {
            kpVar.setText(uo6.M0(2131742135, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = fw0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.u0) {
            if (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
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
        int M = cn.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        ep0 ep0Var = this.b0;
        float f2 = 0.0f;
        if (ep0Var == null) {
            f = 0.0f;
        } else {
            f = ep0Var.e;
        }
        ep0 ep0Var2 = this.c0;
        if (ep0Var2 != null) {
            f2 = ep0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.K = false;
        this.I = cn.M(238.0f);
        s2b s2bVar = new s2b(context);
        this.Y = s2bVar;
        s2bVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
                i3 = 0;
            } else {
                i3 = cn.m;
            }
            this.f0 = i3;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new ef9(this, (byte) 20));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s2b s2bVar2 = this.Y;
        s2bVar2.getClass();
        this.Z = new a79((byte) 9, context, s2bVar2);
        this.X = new dib(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new a79((byte) 14, context, this);
        super.createView(context);
        dd5 dd5Var = this.s;
        getBaseSimpleGlass().j(dd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new zgb(dd5Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        s2b s2bVar3 = this.Y;
        s2bVar3.addView(this.a0, s2bVar3.indexOfChild(tabsContainer), eff.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        t0c t0cVar = new t0c(this, (byte) 1);
        k93 k93Var = k93.h;
        ep0 ep0Var = new ep0(0, t0cVar, k93Var, 380L, false);
        this.b0 = ep0Var;
        this.c0 = new ep0(1, new t0c(this, (byte) 2), k93Var, 380L, false);
        this.d0 = new ep0(2, new t0c(this, (byte) 3), k93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        ep0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new wbb(this, (byte) 5));
        O0();
        ho0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        tabsContainer.setBackground(c);
        dx5 dx5Var2 = this.parentLayout;
        if (dx5Var2 != null && ((ActionBarLayout) dx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        ded dedVar = new ded(170, context, false);
        this.W = dedVar;
        dedVar.setStarParticlesView(this.e);
        this.V.addView(this.W, eff.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = uo6.M0(2131749170, null);
        if (qd5.c(this.currentAccount)) {
            i = 2131749171;
        } else {
            i = 2131749172;
        }
        q0(M0, cn.H2(cn.R2(uo6.M0(i, null), -1, 0, new zi1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93Var);
        rh3Var.n(350L);
        this.c.setItemAnimator(rh3Var);
        this.c.setOnItemClickListener(new nf9(this, (byte) 21));
        this.s.addView(new ns4(getParentActivity()), eff.c(-1.0f, -1));
        zfb.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(20.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        f8c.U(this.o0, d7c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        nr2 nr2Var = new nr2(2131231971, 0);
        nr2Var.d = false;
        nr2Var.L = 0.5f;
        nr2Var.M = 0.5f;
        nr2Var.r = -cn.M(3.0f);
        nr2Var.s = 0.0f;
        this.n0.setSpan(nr2Var, 0, 1, 33);
        this.m0.addView(this.o0, eff.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        kp kpVar2 = new kp(getParentActivity(), false, false, false);
        this.p0 = kpVar2;
        kpVar2.setTextSize(cn.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(uo6.M0(2131742135, null));
        f8c.U(this.p0, d7c.t6, this.resourceProvider);
        this.m0.addView(this.p0, eff.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = qd5.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            d81 d81Var = new d81(this.resourceProvider, getParentActivity(), true);
            d81Var.setRoundRadius(24);
            this.r0 = d81Var;
            d81Var.i(uo6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) {
                public final x0c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    x0c x0cVar = this.b;
                    switch (b) {
                        case 0:
                            d81 d81Var2 = x0cVar.r0;
                            if (d81Var2 != null && !d81Var2.U) {
                                d81Var2.setLoading(true);
                                int currentAccount = x0cVar.getCurrentAccount();
                                cj2 cj2Var = new cj2(d81Var2, x0cVar, (byte) 16);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new hd5(cj2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            x0cVar.presentFragment(new vv0(1, x0cVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(this.r0, eff.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            d81 d81Var2 = new d81(this.resourceProvider, getParentActivity(), true);
            d81Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new nr2(2131231987, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131743491, null));
            d81Var2.i(spannableStringBuilder, false, true);
            d81Var2.setOnClickListener(new View.OnClickListener(this) {
                public final x0c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    x0c x0cVar = this.b;
                    switch (b) {
                        case 0:
                            d81 d81Var22 = x0cVar.r0;
                            if (d81Var22 != null && !d81Var22.U) {
                                d81Var22.setLoading(true);
                                int currentAccount = x0cVar.getCurrentAccount();
                                cj2 cj2Var = new cj2(d81Var22, x0cVar, (byte) 16);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new hd5(cj2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            x0cVar.presentFragment(new vv0(1, x0cVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(d81Var2, eff.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, eff.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == v28.B3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == v28.F3) {
            zfb v = zfb.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
            }
        } else if (i == v28.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == v28.E3) {
            N0();
        } else if (i == v28.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return d7c.v0(null, d7c.c5, false);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s2b s2bVar = this.Y;
        if (s2bVar == null || motionEvent == null || s2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        s2b s2bVar;
        super.o0();
        if (this.i0 && (s2bVar = this.Y) != null && this.e0 != -1) {
            s2bVar.a();
        }
        this.i0 = false;
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.B3);
        v28.f(this.currentAccount).b(this, v28.E3);
        v28.f(this.currentAccount).b(this, v28.F3);
        v28.f(this.currentAccount).b(this, v28.G3);
        v28.f(this.currentAccount).b(this, v28.I3);
        zfb.v(this.currentAccount, true).Q(true);
        zfb.v(this.currentAccount, true).P();
        fw0.g(this.currentAccount).j(getUserConfig().e(), true);
        zfb.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        un9 un9Var = this.c;
        if (un9Var != null) {
            un9Var.removeCallbacks(this.j0);
        }
        v28.f(this.currentAccount).n(this, v28.B3);
        v28.f(this.currentAccount).n(this, v28.E3);
        v28.f(this.currentAccount).n(this, v28.F3);
        v28.f(this.currentAccount).n(this, v28.G3);
        v28.f(this.currentAccount).n(this, v28.I3);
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
        ded dedVar = this.W;
        if (dedVar != null) {
            dedVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ded dedVar = this.W;
        if (dedVar != null) {
            dedVar.setPaused(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, eff.c(-1.0f, -1));
        this.Y.v(this.c, new t0c(this, (byte) 0));
        s2b s2bVar = this.Y;
        dib dibVar = this.X;
        o4d viewPager = dibVar.getViewPager();
        dib dibVar2 = this.X;
        Objects.requireNonNull(dibVar2);
        s2bVar.y(dibVar, viewPager, new p0c(dibVar2, (byte) 2));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override
    public final zn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new aib(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final bi6 s0(Context context) {
        s2b s2bVar = this.Y;
        s2bVar.getClass();
        return new bk2((Object) s2bVar, (byte) 5);
    }

    @Override
    public final udb t0() {
        return new v0c(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    @Override
    public final float y0() {
        un9 un9Var = this.c;
        if (un9Var == null) {
            return 0.0f;
        }
        return un9Var.getY();
    }

    @Override
    public final View z0() {
        return this.Y;
    }
}
