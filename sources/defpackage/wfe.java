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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class wfe extends z85 implements ax7 {
    public FrameLayout V;
    public btf W;
    public k9b X;
    public fua Y;
    public vv8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public vv8 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public vo p0;
    public LinearLayout q0;
    public w61 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public xb v0;
    public int e0 = -1;
    public final vib j0 = new vib(this, (byte) 13);

    public wfe() {
        boolean z;
        a.t();
        if (!z21.a()) {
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
        fo0 fo0Var = this.d0;
        if (fo0Var != null && fo0Var.f != z) {
            fo0Var.a(z, true);
        }
    }

    @Override
    public final void B0(float f) {
        btf btfVar = this.W;
        if (btfVar != null) {
            btfVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void C0() {
        boolean z;
        super.C0();
        fua fuaVar = this.Y;
        if (fuaVar != null && fuaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.T >= 0) {
            this.U -= ch9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.Y != null && ch9Var.getLayoutParams() != null) {
            int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
            int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
            nm.A3(this.c, 0, z, 0, z2);
            ch9 ch9Var2 = this.c;
            int i = -z;
            ch9Var2.setPadding(ch9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void L0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        ch9 ch9Var;
        fua fuaVar = this.Y;
        if (fuaVar != null && fuaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() != null) {
            h7b v = h7b.v(this.currentAccount, true);
            v6f v6fVar = new v6f(-2);
            v6fVar.c = (ub) super.w0(getParentActivity());
            arrayList.add(v6fVar);
            arrayList.add(v6f.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !l95.c(this.currentAccount)) {
                arrayList.add(v6f.E(fj6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (K) {
                if (!z2 || l95.c(this.currentAccount)) {
                    arrayList.add(v6f.E(null));
                }
                this.e0 = arrayList.size();
                arrayList.add(v6f.n(this.Z, -2));
                if (z && (ch9Var = this.c) != null) {
                    vib vibVar = this.j0;
                    ch9Var.removeCallbacks(vibVar);
                    this.c.post(vibVar);
                    return;
                }
                return;
            }
            arrayList.add(v6f.m(this.k0));
        }
    }

    public final void M0(int i) {
        v6f G;
        xb xbVar = this.v0;
        if (xbVar != null && (G = xbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.v0.O(true);
            } else if (i2 == -2) {
                h7b.v(this.currentAccount, true).r();
                a45.c1(true, ml0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                h7b.v(this.currentAccount, true).V();
                this.v0.O(true);
            } else if (i2 == -4) {
                if (mk7.w1(this.currentAccount).B2()) {
                    csg.b(this.currentAccount);
                } else {
                    presentFragment(new bi1(getUserConfig().e()));
                }
            }
        }
    }

    public final void N0() {
        htc htcVar;
        boolean z = true;
        h7b v = h7b.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) l9b.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        vo voVar = this.p0;
        if (i > 0) {
            voVar.setText("≈" + ck0.h().e(i, "USD"));
        } else {
            voVar.setText(fj6.M0(2131742100, null));
        }
        int i2 = 0;
        yid j = bv0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.u0) {
            if (j == null || (htcVar = j.status) == null || !htcVar.overall_revenue.positive()) {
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
        int M = nm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        fo0 fo0Var = this.b0;
        float f2 = 0.0f;
        if (fo0Var == null) {
            f = 0.0f;
        } else {
            f = fo0Var.e;
        }
        fo0 fo0Var2 = this.c0;
        if (fo0Var2 != null) {
            f2 = fo0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * nm.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.K = false;
        this.I = nm.M(238.0f);
        fua fuaVar = new fua(context);
        this.Y = fuaVar;
        fuaVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
                i3 = 0;
            } else {
                i3 = nm.m;
            }
            this.f0 = i3;
            this.g0 = nm.n;
        }
        this.Y.setGeometry(new q8b(this, (byte) 3));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        fua fuaVar2 = this.Y;
        fuaVar2.getClass();
        this.Z = new vv8((byte) 10, context, fuaVar2);
        this.X = new k9b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new vv8((byte) 15, context, this);
        super.createView(context);
        y85 y85Var = this.s;
        getBaseSimpleGlass().j(y85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new h8b(y85Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        fua fuaVar3 = this.Y;
        fuaVar3.addView(this.a0, fuaVar3.indexOfChild(tabsContainer), euh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        sfe sfeVar = new sfe(this, (byte) 1);
        i63 i63Var = i63.h;
        fo0 fo0Var = new fo0(0, sfeVar, i63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new sfe(this, (byte) 2), i63Var, 380L, false);
        this.d0 = new fo0(2, new sfe(this, (byte) 3), i63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        fo0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new aua(this, (byte) 9));
        O0();
        in0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        tabsContainer.setBackground(c);
        lr5 lr5Var2 = this.parentLayout;
        if (lr5Var2 != null && ((ActionBarLayout) lr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        btf btfVar = new btf(170, context, false);
        this.W = btfVar;
        btfVar.setStarParticlesView(this.e);
        this.V.addView(this.W, euh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = fj6.M0(2131749170, null);
        if (l95.c(this.currentAccount)) {
            i = 2131749171;
        } else {
            i = 2131749172;
        }
        r0(M0, nm.I2(nm.S2(fj6.M0(i, null), -1, 0, new rh1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63Var);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 21));
        this.s.addView(new mo4(getParentActivity()), euh.c(-1.0f, -1));
        h7b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(20.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        ane.U(this.o0, yle.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        to2 to2Var = new to2(2131231971, 0);
        to2Var.d = false;
        to2Var.L = 0.5f;
        to2Var.M = 0.5f;
        to2Var.r = -nm.M(3.0f);
        to2Var.s = 0.0f;
        this.n0.setSpan(to2Var, 0, 1, 33);
        this.m0.addView(this.o0, euh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        vo voVar2 = new vo(getParentActivity(), false, false, false);
        this.p0 = voVar2;
        voVar2.setTextSize(nm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(fj6.M0(2131742100, null));
        ane.U(this.p0, yle.t6, this.resourceProvider);
        this.m0.addView(this.p0, euh.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = l95.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            w61 w61Var = new w61(this.resourceProvider, getParentActivity(), true);
            w61Var.setRoundRadius(24);
            this.r0 = w61Var;
            w61Var.i(fj6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) {
                public final wfe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    wfe wfeVar = this.b;
                    switch (b) {
                        case 0:
                            w61 w61Var2 = wfeVar.r0;
                            if (w61Var2 != null && !w61Var2.U) {
                                w61Var2.setLoading(true);
                                int currentAccount = wfeVar.getCurrentAccount();
                                kg2 kg2Var = new kg2(w61Var2, wfeVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLObject();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new c95(kg2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            wfeVar.presentFragment(new ru0(1, wfeVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(this.r0, euh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            w61 w61Var2 = new w61(this.resourceProvider, getParentActivity(), true);
            w61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new to2(2131231987, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131743457, null));
            w61Var2.i(spannableStringBuilder, false, true);
            w61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final wfe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    wfe wfeVar = this.b;
                    switch (b) {
                        case 0:
                            w61 w61Var22 = wfeVar.r0;
                            if (w61Var22 != null && !w61Var22.U) {
                                w61Var22.setLoading(true);
                                int currentAccount = wfeVar.getCurrentAccount();
                                kg2 kg2Var = new kg2(w61Var22, wfeVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLObject();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new c95(kg2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            wfeVar.presentFragment(new ru0(1, wfeVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(w61Var2, euh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, euh.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        xb xbVar = this.v0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.B3) {
            C0();
            xb xbVar = this.v0;
            if (xbVar != null) {
                xbVar.O(true);
            }
            p0();
        } else if (i == ex7.F3) {
            h7b v = h7b.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                xb xbVar2 = this.v0;
                if (xbVar2 != null) {
                    xbVar2.O(false);
                }
                p0();
            }
        } else if (i == ex7.G3) {
            xb xbVar3 = this.v0;
            if (xbVar3 != null) {
                xbVar3.O(true);
            }
        } else if (i == ex7.E3) {
            N0();
        } else if (i == ex7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return yle.v0(null, yle.c5, false);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fua fuaVar = this.Y;
        if (fuaVar == null || motionEvent == null || fuaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.B3);
        ex7.f(this.currentAccount).b(this, ex7.E3);
        ex7.f(this.currentAccount).b(this, ex7.F3);
        ex7.f(this.currentAccount).b(this, ex7.G3);
        ex7.f(this.currentAccount).b(this, ex7.I3);
        h7b.v(this.currentAccount, true).Q(true);
        h7b.v(this.currentAccount, true).P();
        bv0.g(this.currentAccount).j(getUserConfig().e(), true);
        h7b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ch9 ch9Var = this.c;
        if (ch9Var != null) {
            ch9Var.removeCallbacks(this.j0);
        }
        ex7.f(this.currentAccount).n(this, ex7.B3);
        ex7.f(this.currentAccount).n(this, ex7.E3);
        ex7.f(this.currentAccount).n(this, ex7.F3);
        ex7.f(this.currentAccount).n(this, ex7.G3);
        ex7.f(this.currentAccount).n(this, ex7.I3);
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
        btf btfVar = this.W;
        if (btfVar != null) {
            btfVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        btf btfVar = this.W;
        if (btfVar != null) {
            btfVar.setPaused(false);
        }
    }

    @Override
    public final void p0() {
        fua fuaVar;
        super.p0();
        if (this.i0 && (fuaVar = this.Y) != null && this.e0 != -1) {
            fuaVar.a();
        }
        this.i0 = false;
    }

    @Override
    public final void q0() {
        this.s.addView(this.Y, euh.c(-1.0f, -1));
        this.Y.v(this.c, new sfe(this, (byte) 0));
        fua fuaVar = this.Y;
        k9b k9bVar = this.X;
        qjf viewPager = k9bVar.getViewPager();
        k9b k9bVar2 = this.X;
        Objects.requireNonNull(k9bVar2);
        fuaVar.y(k9bVar, viewPager, new tlb(k9bVar2, (byte) 5));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new h9b(this, (byte) 5), getResourceProvider(), (byte) 6);
        this.v0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override
    public final xb6 t0(Context context) {
        fua fuaVar = this.Y;
        fuaVar.getClass();
        return new jh2((Object) fuaVar, (byte) 5);
    }

    @Override
    public final c5b u0() {
        return new ufe(getParentActivity(), 75, 1);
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
        ch9 ch9Var = this.c;
        if (ch9Var == null) {
            return 0.0f;
        }
        return ch9Var.getY();
    }

    @Override
    public final View z0() {
        return this.Y;
    }
}
