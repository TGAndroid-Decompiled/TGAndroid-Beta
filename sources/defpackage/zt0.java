package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zt0 extends e implements as7 {
    public final hk1 E;
    public final hk1 F;
    public final hk1 G;
    public final hk1 H;
    public final hk1 I;
    public final hk1 J;
    public final SpannableStringBuilder K;
    public e5b L;
    public FrameLayout M;
    public FrameLayout N;
    public woc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public vn U;
    public vn V;
    public vt0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public wt0 a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public b61 c0;
    public u92 d;
    public final no2[] d0;
    public qfc e;
    public u1 e0;
    public nqa f;
    public RelativeSizeSpan f0;
    public vn g0;
    public yv8 h;
    public vn h0;
    public b61 i0;
    public double j0;
    public u31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public b7b p0;
    public b7b q0;
    public View r;
    public DecimalFormat r0;
    public dn0 s;
    public SpannableStringBuilder s0;
    public final lt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public b7b y;

    public zt0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = hk1.a("XTR", qf6.M0(2131752934, null));
        this.F = hk1.a("XTR", qf6.M0(2131752932, null));
        this.G = hk1.a("XTR", qf6.M0(2131752931, null));
        this.H = hk1.a("TON", qf6.M0(2131753009, null));
        this.I = hk1.a("TON", qf6.M0(2131753008, null));
        this.J = hk1.a("TON", qf6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new no2[1];
        this.t0 = new lt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        if (j == getUserConfig().e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (i == 0) {
            ju0.g(this.currentAccount).r(j);
            if (!z) {
                ju0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            ju0 g = ju0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = qf6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.A2.f());
        } else {
            M0 = qf6.M0(2131752930, null);
        }
        this.K = pl.F2(pl.P2(M0, -1, 0, new lt0(this, (byte) 2), null), true);
    }

    public static int b0(zt0 zt0Var) {
        return zt0Var.currentAccount;
    }

    public static int c0(zt0 zt0Var) {
        return zt0Var.currentAccount;
    }

    public static stb d0(zt0 zt0Var) {
        return zt0Var.resourceProvider;
    }

    public static int e0(zt0 zt0Var) {
        return zt0Var.currentAccount;
    }

    public static int l0(zt0 zt0Var) {
        return zt0Var.currentAccount;
    }

    public static String x0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            if (i4 == 0) {
                return String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7));
            }
            return String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return qf6.a0(null, null, 2131747036, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        e5b e5bVar;
        int i;
        int i2;
        View view;
        boolean z;
        View view2;
        if (!this.a && this.c) {
            this.f = null;
            this.h = null;
            frameLayout = new FrameLayout(context);
        } else {
            nqa nqaVar = new nqa(context);
            this.f = nqaVar;
            nqaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new vu2(this));
            nqa nqaVar2 = this.f;
            nqaVar2.getClass();
            this.h = new yv8((byte) 8, context, nqaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(wtb.a7));
        this.d = new u92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(mhc.r(X1));
        boolean z2 = this.a;
        bra braVar = this.simpleActionBar;
        if (!z2) {
            braVar.setSubtitle(qf6.M0(2131752922, null));
        } else {
            braVar.setSubtitle(qf6.M0(2131752921, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            e5bVar = new e5b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            e5bVar = null;
        }
        this.L = e5bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            qc9 qc9Var = new qc9(context, this.resourceProvider, this.f);
            this.O = qc9Var;
            qc9Var.setAdapter(new xt0(this, context, qc9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            this.N.addView(qc9Var.k(-2, true), sye.e(-1, 48, 48));
            this.M.addView(qc9Var, sye.c(-1.0f, -1));
        } else if (e5bVar != null) {
            this.O = e5bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = wtb.d6;
        uub.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar = new vn(context, false, true, true);
        this.U = vnVar;
        vnVar.setTypeface(pl.o());
        vn vnVar2 = this.U;
        int i4 = wtb.G6;
        uub.U(vnVar2, i4, getResourceProvider());
        this.U.setTextSize(pl.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, sye.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar3 = new vn(context, true, true, true);
        this.V = vnVar3;
        vnVar3.setGravity(17);
        vn vnVar4 = this.V;
        int i5 = wtb.y6;
        uub.U(vnVar4, i5, getResourceProvider());
        this.V.setTextSize(pl.M(14.0f));
        this.R.addView(this.V, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        vt0 vt0Var = new vt0((byte) 0, context, this);
        this.W = vt0Var;
        vt0Var.setText(qf6.M0(2131752926, null));
        this.W.setLeftPadding(pl.M(36.0f));
        wt0 wt0Var = new wt0(context, (byte) 0);
        this.a0 = wt0Var;
        wt0Var.setFocusable(false);
        uub.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(pl.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = pl.M(16.0f);
        this.a0.setPadding(pl.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        uub.C(this.a0, wtb.lg, getResourceProvider());
        uub.y(this.a0, wtb.mg, getResourceProvider());
        wt0 wt0Var2 = this.a0;
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wt0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new st0(this, (byte) 0));
        this.a0.addTextChangedListener(new b7(this, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232779);
        linearLayout.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, sye.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, sye.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, (byte) 3));
        this.R.addView(this.W, sye.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        ub ubVar = new ub(context, true, getResourceProvider(), (byte) 3);
        ubVar.setRoundRadius(24);
        this.b0 = ubVar;
        ubVar.setEnabled(ah7.s1(this.currentAccount).n4.d3.f);
        this.b0.i(qf6.M0(2131752942, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final zt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                zt0 zt0Var = this.b;
                switch (b) {
                    case 0:
                        zt0Var.z0();
                        return;
                    default:
                        zt0Var.q0(view3);
                        return;
                }
            }
        });
        b61 b61Var = new b61(getResourceProvider(), context, true);
        b61Var.setRoundRadius(24);
        this.c0 = b61Var;
        b61Var.setEnabled(true);
        this.c0.i(qf6.M0(2131748117, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, sye.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), sye.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, sye.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        uub.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar5 = new vn(context, false, true, true);
        this.g0 = vnVar5;
        vnVar5.setTypeface(pl.o());
        uub.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(pl.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, sye.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar6 = new vn(context, true, true, true);
        this.h0 = vnVar6;
        vnVar6.setGravity(17);
        uub.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(pl.M(14.0f));
        this.e0.addView(this.h0, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        b61 b61Var2 = new b61(this.resourceProvider, context, true);
        b61Var2.setRoundRadius(24);
        this.i0 = b61Var2;
        b61Var2.setEnabled(ah7.s1(this.currentAccount).n4.d3.f);
        b61 b61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748118;
        } else {
            i2 = 2131748094;
        }
        b61Var3.i(qf6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final zt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                zt0 zt0Var = this.b;
                switch (b) {
                    case 0:
                        zt0Var.z0();
                        return;
                    default:
                        zt0Var.q0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        qfc qfcVar = new qfc(this, new pt0(this, (byte) 1), new mt0(this), new pn0(this, (byte) 5));
        this.e = qfcVar;
        qfcVar.y1();
        qfc qfcVar2 = this.e;
        qfcVar2.g3.r = false;
        qfcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        nqa nqaVar3 = this.f;
        qfc qfcVar3 = this.e;
        if (nqaVar3 != null) {
            getParentActivity();
            fh2 fh2Var = new fh2((Object) nqaVar3, (byte) 5);
            qfcVar3.f3 = fh2Var;
            qfcVar3.setLayoutManager(fh2Var);
            this.f.v(this.e, new mt0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new mt0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(qfcVar3, sye.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().j(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.N;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), sye.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        dn0 dn0Var = new dn0(0, new mt0(this), k63.h, 380L, false);
        this.s = dn0Var;
        nqa nqaVar4 = this.f;
        if (nqaVar4 != null && nqaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            e5b e5bVar2 = this.L;
            f25 f25Var = this.glassEngine;
            if (e5bVar2 != null) {
                e5bVar2.setGlassEngine(f25Var);
            } else {
                f25Var.c(this.O);
            }
            getBaseSimpleGlass().o = new ch0(this, new sd(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            hm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(h0e.l(this.resourceProvider));
            c.r(pl.M(9.66f));
            c.s(pl.M(18.0f));
            frameLayout6.setBackground(c);
        }
        pl.D2(this.d.e);
        frameLayout2.addView(this.d.e, sye.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (pl.B(wtb.w0(null, wtb.d6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        woc wocVar = this.O;
        if (wocVar != null && wocVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void m0() {
        if (this.e != null) {
            int i = 0;
            pl.x3(this.d.e, 0, ((a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
            qfc qfcVar = this.e;
            gu5 gu5Var = this.mSystemInsets;
            dh0.i(qfcVar, gu5Var.b, gu5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                nqa nqaVar = this.f;
                nqaVar.C();
                nqaVar.requestLayout();
                nqaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = pl.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                y0();
            }
        }
    }

    public final void n0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        ql1 ql1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if (h == null) {
                tL_starsRevenueStatus2 = null;
            } else {
                tL_starsRevenueStatus2 = h.status;
            }
            if (tL_starsRevenueStatus2 == this.x) {
                return;
            }
        }
        this.w = h;
        if (h == null) {
            tL_starsRevenueStatus = null;
        } else {
            tL_starsRevenueStatus = h.status;
        }
        this.x = tL_starsRevenueStatus;
        if (h != null) {
            this.j0 = h.usd_rate;
            b7b g0 = p7b.g0(h.revenue_graph, qf6.M0(2131752936, null), 2, false);
            this.y = g0;
            if (g0 != null && (ql1Var = g0.d) != null && (arrayList = ql1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                b7b b7bVar = this.y;
                b7bVar.h = true;
                ((pl1) b7bVar.d.d.get(0)).g = wtb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            w0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            qfc qfcVar = this.e;
            if (qfcVar != null) {
                nqa nqaVar = this.f;
                if (nqaVar != null && nqaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                lfc lfcVar = qfcVar.g3;
                if (nqaVar == null) {
                    z2 = true;
                }
                lfcVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void o0(ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        long j;
        int i3;
        int i4;
        int i5;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i6;
        this.n = -1;
        ju0 g = ju0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(cec.h(2, this.u0, this.y));
            arrayList.add(cec.C(-1, null));
            arrayList.add(cec.b(qf6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                hk1 hk1Var = this.E;
                hk1Var.a = false;
                hk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                hk1Var.i = starsAmount3;
                hk1Var.h = "XTR";
                hk1Var.f = "USD";
                double d = this.j0;
                hk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                hk1 hk1Var2 = this.F;
                hk1Var2.a = false;
                hk1Var2.g = true;
                hk1Var2.i = tL_starsRevenueStatus2.current_balance;
                hk1Var2.h = "XTR";
                hk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                hk1Var2.f = "USD";
                hk1 hk1Var3 = this.G;
                hk1Var3.a = false;
                hk1Var3.g = true;
                hk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                hk1Var3.h = "XTR";
                hk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                hk1Var3.f = "USD";
                w0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(cec.w(this.E));
            arrayList.add(cec.w(this.F));
            arrayList.add(cec.w(this.G));
            if (this.c) {
                i5 = 2131745358;
            } else {
                i5 = 2131752933;
            }
            arrayList.add(cec.C(-2, qf6.M0(i5, null)));
            arrayList.add(cec.b(qf6.M0(2131752945, null)));
            arrayList.add(cec.j(1, this.R));
            arrayList.add(cec.C(-3, this.K));
            if (!this.c) {
                if (getMessagesController().n4.M2.f) {
                    arrayList.add(yb.i(2, wtb.v0(wtb.lk, this.resourceProvider), va2.b0(qf6.M0(2131753130, null)), qf6.M0(2131753131, null)));
                    arrayList.add(cec.C(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(cec.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pl.F2(pl.P2(qf6.a0(null, null, 2131753021, 50), -1, 3, new lt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(cec.g(spannableStringBuilder));
            }
            b7b b7bVar = this.p0;
            if (b7bVar == null && j2 != null) {
                b7bVar = p7b.g0(j2.top_hours_graph, qf6.M0(2131753023, null), 0, false);
                this.p0 = b7bVar;
                if (b7bVar != null) {
                    b7bVar.n = true;
                }
            }
            if (b7bVar != null && !b7bVar.l) {
                arrayList.add(cec.h(5, this.u0, b7bVar));
                arrayList.add(cec.C(-1, null));
            }
            b7b b7bVar2 = this.q0;
            if (b7bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                b7bVar2 = p7b.g0(statsGraph, qf6.M0(2131753022, null), 2, false);
                this.q0 = b7bVar2;
            } else {
                i = 2;
            }
            if (b7bVar2 != null && !b7bVar2.l) {
                arrayList.add(cec.h(i, this.u0, b7bVar2));
                arrayList.add(cec.C(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                hk1 hk1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                hk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                hk1Var4.e = (long) (d3 * d2 * 100.0d);
                if (this.r0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.r0 = decimalFormat;
                    i3 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.r0.setMaximumFractionDigits(6);
                    this.r0.setGroupingUsed(false);
                } else {
                    i3 = 2;
                }
                DecimalFormat decimalFormat2 = this.r0;
                if (d3 <= 1.5d) {
                    i3 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i3);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kk1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + bj0.h().e(j, "USD"));
                this.H.f = "USD";
                hk1 hk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                hk1Var5.d = j4;
                hk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                hk1Var5.f = "USD";
                hk1 hk1Var6 = this.J;
                hk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                hk1Var6.d = j5;
                hk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                hk1Var6.f = "USD";
                this.o0 = true;
                b61 b61Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                b61Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(cec.b(qf6.M0(2131753010, null)));
                arrayList.add(cec.w(this.H));
                arrayList.add(cec.w(this.I));
                arrayList.add(cec.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pl.F2(pl.P2(qf6.M0(2131753006, null), -1, 3, new lt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(cec.C(-4, spannableStringBuilder3));
            }
            arrayList.add(cec.b(qf6.M0(2131753027, null)));
            arrayList.add(cec.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (ah7.s1(this.currentAccount).n4.d3.f) {
                    i2 = 2131753026;
                } else {
                    i2 = 2131753024;
                }
                spannableStringBuilder4 = pl.F2(pl.P2(qf6.M0(i2, null), -1, 3, new lt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(cec.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(cec.n(this.h, -2));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        es7.f(this.currentAccount).n(this, es7.D3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        m0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            u92 u92Var = this.d;
            if (u92Var != null) {
                u92Var.i(wtb.w0(null, wtb.Fj, false), wtb.w0(null, wtb.Gj, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = ygc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ah7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ah7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new qt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void q0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && k55.c(this.currentAccount)) {
                k55.g(this, this.H.d, new pt0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.a0 = (byte) 1;
            twoStepVerificationActivity.c0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.x0(new nt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            b61 b61Var = this.c0;
            if (!b61Var.R) {
                b61Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = ah7.s1(this.currentAccount).j1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new yl(this, context, (byte) 5));
            }
        }
    }

    public final void s0() {
        showDialog(kk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (tL_error != null) {
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new hc7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                }
                c41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = qf6.M0(2131751254, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = wtb.j5;
            uub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(pl.U2(qf6.M0(2131742406, null)));
            linearLayout.addView(textView, sye.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231630);
            if (qf6.a0) {
                i2 = pl.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = pl.M(9.0f);
            if (qf6.a0) {
                M = 0;
            } else {
                M = pl.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            uub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(pl.U2(qf6.M0(2131751257, null)));
            if (qf6.a0) {
                linearLayout2.addView(textView2, sye.o(-1, -2));
                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, sye.o(-2, -2));
                linearLayout2.addView(textView2, sye.o(-1, -2));
            }
            LinearLayout l = zt2.l(activity, 0);
            linearLayout.addView(l, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231630);
            if (qf6.a0) {
                i4 = pl.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = pl.M(9.0f);
            if (qf6.a0) {
                M2 = 0;
            } else {
                M2 = pl.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            uub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            uub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (qf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(pl.U2(qf6.M0(2131751256, null)));
            if (qf6.a0) {
                l.addView(textView3, sye.o(-1, -2));
                i6 = 5;
                l.addView(imageView2, sye.r(-2, -2, 5));
            } else {
                i6 = 5;
                l.addView(imageView2, sye.o(-2, -2));
                l.addView(textView3, sye.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(qf6.M0(2131751248, null), new mt0(this));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                uub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (qf6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                ep9.p(textView4, i7 | 48, null, 2131751255);
                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(qf6.M0(2131747545, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(qdVar);
                return;
            } else {
                showDialog(qdVar);
                return;
            }
        }
        twoStepVerificationActivity.t0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            l11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            l11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void u0() {
        long j;
        u31.e();
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().n4.A2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.A2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        wt0 wt0Var = this.a0;
        wt0Var.setSelection(wt0Var.getText().length());
        this.X = false;
        lt0 lt0Var = this.t0;
        pl.r(lt0Var);
        lt0Var.run();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(cec cecVar) {
        boolean I = cecVar.I(z4b.class);
        Object obj = cecVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            stb resourceProvider = getResourceProvider();
            f5b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            kk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) cecVar.H, this.b, this.resourceProvider);
        } else if (cecVar.d == 2) {
            presentFragment(new ph1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f5b.b1(false, TextUtils.concat("XTR ", f5b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + bj0.h().e(j, "USD"));
            vt0 vt0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            vt0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                wt0 wt0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                wt0Var.setText(Long.toString(j2));
                wt0 wt0Var2 = this.a0;
                wt0Var2.setSelection(wt0Var2.getText().length());
                this.X = false;
                ub ubVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                ubVar.setEnabled(z);
            }
            this.Q = i;
            lt0 lt0Var = this.t0;
            pl.r(lt0Var);
            lt0Var.run();
        }
    }

    public final void y0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        dn0 dn0Var = this.s;
        float f2 = 0.0f;
        if (dn0Var == null) {
            f = 0.0f;
        } else {
            f = dn0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * pl.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (ubVar.e0 && !ubVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = c41.b0(this).Q(2131624289, 36, pl.U2(qf6.a0(null, null, 2131752925, x0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().n4.A2.f()) {
                c41.b0(this).M(getParentActivity().getResources().getDrawable(2131232779).mutate(), pl.P2(qf6.G((int) getMessagesController().n4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new lt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ot0 ot0Var = new ot0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ot0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.x0(new nt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }
}
