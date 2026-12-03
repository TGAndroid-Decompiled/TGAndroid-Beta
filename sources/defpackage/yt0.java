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
public final class yt0 extends e implements zr7 {
    public final gk1 E;
    public final gk1 F;
    public final gk1 G;
    public final gk1 H;
    public final gk1 I;
    public final gk1 J;
    public final SpannableStringBuilder K;
    public d5b L;
    public FrameLayout M;
    public FrameLayout N;
    public voc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public un U;
    public un V;
    public ut0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public vt0 a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public a61 c0;
    public t92 d;
    public final mo2[] d0;
    public pfc e;
    public u1 e0;
    public mqa f;
    public RelativeSizeSpan f0;
    public un g0;
    public xv8 h;
    public un h0;
    public a61 i0;
    public double j0;
    public t31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public a7b p0;
    public a7b q0;
    public View r;
    public DecimalFormat r0;
    public cn0 s;
    public SpannableStringBuilder s0;
    public final kt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public a7b y;

    public yt0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = gk1.a("XTR", of6.M0(2131752934, null));
        this.F = gk1.a("XTR", of6.M0(2131752932, null));
        this.G = gk1.a("XTR", of6.M0(2131752931, null));
        this.H = gk1.a("TON", of6.M0(2131753009, null));
        this.I = gk1.a("TON", of6.M0(2131753008, null));
        this.J = gk1.a("TON", of6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new mo2[1];
        this.t0 = new kt0(this, (byte) 0);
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
            iu0.g(this.currentAccount).r(j);
            if (!z) {
                iu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            iu0 g = iu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = of6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().l4.A2.f());
        } else {
            M0 = of6.M0(2131752930, null);
        }
        this.K = ol.E2(ol.O2(M0, -1, 0, new kt0(this, (byte) 2), null), true);
    }

    public static int b0(yt0 yt0Var) {
        return yt0Var.currentAccount;
    }

    public static int c0(yt0 yt0Var) {
        return yt0Var.currentAccount;
    }

    public static rtb d0(yt0 yt0Var) {
        return yt0Var.resourceProvider;
    }

    public static int e0(yt0 yt0Var) {
        return yt0Var.currentAccount;
    }

    public static int l0(yt0 yt0Var) {
        return yt0Var.currentAccount;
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
        return of6.a0(null, null, 2131747036, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        d5b d5bVar;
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
            mqa mqaVar = new mqa(context);
            this.f = mqaVar;
            mqaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new uu2(this));
            mqa mqaVar2 = this.f;
            mqaVar2.getClass();
            this.h = new xv8((byte) 8, context, mqaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(wtb.a7));
        this.d = new t92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(lhc.r(X1));
        boolean z2 = this.a;
        ara araVar = this.simpleActionBar;
        if (!z2) {
            araVar.setSubtitle(of6.M0(2131752922, null));
        } else {
            araVar.setSubtitle(of6.M0(2131752921, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            d5bVar = new d5b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            d5bVar = null;
        }
        this.L = d5bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            pc9 pc9Var = new pc9(context, this.resourceProvider, this.f);
            this.O = pc9Var;
            pc9Var.setAdapter(new wt0(this, context, pc9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
            this.N.addView(pc9Var.k(-2, true), sye.e(-1, 48, 48));
            this.M.addView(pc9Var, sye.c(-1.0f, -1));
        } else if (d5bVar != null) {
            this.O = d5bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = wtb.d6;
        uub.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar = new un(context, false, true, true);
        this.U = unVar;
        unVar.setTypeface(ol.o());
        un unVar2 = this.U;
        int i4 = wtb.G6;
        uub.U(unVar2, i4, getResourceProvider());
        this.U.setTextSize(ol.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar3 = new un(context, true, true, true);
        this.V = unVar3;
        unVar3.setGravity(17);
        un unVar4 = this.V;
        int i5 = wtb.y6;
        uub.U(unVar4, i5, getResourceProvider());
        this.V.setTextSize(ol.M(14.0f));
        this.R.addView(this.V, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ut0 ut0Var = new ut0((byte) 0, context, this);
        this.W = ut0Var;
        ut0Var.setText(of6.M0(2131752926, null));
        this.W.setLeftPadding(ol.M(36.0f));
        vt0 vt0Var = new vt0(context, (byte) 0);
        this.a0 = vt0Var;
        vt0Var.setFocusable(false);
        uub.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(ol.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = ol.M(16.0f);
        this.a0.setPadding(ol.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        uub.C(this.a0, wtb.lg, getResourceProvider());
        uub.y(this.a0, wtb.mg, getResourceProvider());
        vt0 vt0Var2 = this.a0;
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vt0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new rt0(this, (byte) 0));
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
        ubVar.setEnabled(yg7.s1(this.currentAccount).l4.d3.f);
        this.b0.i(of6.M0(2131752942, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final yt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                yt0 yt0Var = this.b;
                switch (b) {
                    case 0:
                        yt0Var.z0();
                        return;
                    default:
                        yt0Var.q0(view3);
                        return;
                }
            }
        });
        a61 a61Var = new a61(getResourceProvider(), context, true);
        a61Var.setRoundRadius(24);
        this.c0 = a61Var;
        a61Var.setEnabled(true);
        this.c0.i(of6.M0(2131748117, null), false, true);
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
        this.e0.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar5 = new un(context, false, true, true);
        this.g0 = unVar5;
        unVar5.setTypeface(ol.o());
        uub.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(ol.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar6 = new un(context, true, true, true);
        this.h0 = unVar6;
        unVar6.setGravity(17);
        uub.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(ol.M(14.0f));
        this.e0.addView(this.h0, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        a61 a61Var2 = new a61(this.resourceProvider, context, true);
        a61Var2.setRoundRadius(24);
        this.i0 = a61Var2;
        a61Var2.setEnabled(yg7.s1(this.currentAccount).l4.d3.f);
        a61 a61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748118;
        } else {
            i2 = 2131748094;
        }
        a61Var3.i(of6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final yt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                yt0 yt0Var = this.b;
                switch (b) {
                    case 0:
                        yt0Var.z0();
                        return;
                    default:
                        yt0Var.q0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        pfc pfcVar = new pfc(this, new ot0(this, (byte) 1), new lt0(this), new on0(this, (byte) 5));
        this.e = pfcVar;
        pfcVar.y1();
        pfc pfcVar2 = this.e;
        pfcVar2.g3.r = false;
        pfcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        mqa mqaVar3 = this.f;
        pfc pfcVar3 = this.e;
        if (mqaVar3 != null) {
            getParentActivity();
            eh2 eh2Var = new eh2((Object) mqaVar3, (byte) 5);
            pfcVar3.f3 = eh2Var;
            pfcVar3.setLayoutManager(eh2Var);
            this.f.v(this.e, new lt0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new lt0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(pfcVar3, sye.c(-1.0f, -1));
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
        cn0 cn0Var = new cn0(0, new lt0(this), j63.h, 380L, false);
        this.s = cn0Var;
        mqa mqaVar4 = this.f;
        if (mqaVar4 != null && mqaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        cn0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            d5b d5bVar2 = this.L;
            d25 d25Var = this.glassEngine;
            if (d5bVar2 != null) {
                d5bVar2.setGlassEngine(d25Var);
            } else {
                d25Var.c(this.O);
            }
            getBaseSimpleGlass().o = new bh0(this, new rd(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            gm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(h0e.l(this.resourceProvider));
            c.r(ol.M(9.66f));
            c.s(ol.M(18.0f));
            frameLayout6.setBackground(c);
        }
        ol.C2(this.d.e);
        frameLayout2.addView(this.d.e, sye.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ol.B(wtb.w0(null, wtb.d6, false)) <= 0.721f) {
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
        voc vocVar = this.O;
        if (vocVar != null && vocVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void m0() {
        if (this.e != null) {
            int i = 0;
            ol.w3(this.d.e, 0, ((a.getCurrentActionBarHeight() - ol.M(42.0f)) / 2) + this.mSystemInsets.b, ol.M(6.0f), 0);
            pfc pfcVar = this.e;
            eu5 eu5Var = this.mSystemInsets;
            ch0.i(pfcVar, eu5Var.b, eu5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                mqa mqaVar = this.f;
                mqaVar.C();
                mqaVar.requestLayout();
                mqaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = ol.M(44.0f);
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
        pl1 pl1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(this.b, false);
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
            a7b g0 = o7b.g0(h.revenue_graph, of6.M0(2131752936, null), 2, false);
            this.y = g0;
            if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                a7b a7bVar = this.y;
                a7bVar.h = true;
                ((ol1) a7bVar.d.d.get(0)).g = wtb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            w0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            pfc pfcVar = this.e;
            if (pfcVar != null) {
                mqa mqaVar = this.f;
                if (mqaVar != null && mqaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                kfc kfcVar = pfcVar.g3;
                if (mqaVar == null) {
                    z2 = true;
                }
                kfcVar.O(z2);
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
        iu0 g = iu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(bec.h(2, this.u0, this.y));
            arrayList.add(bec.C(-1, null));
            arrayList.add(bec.b(of6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                gk1 gk1Var = this.E;
                gk1Var.a = false;
                gk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                gk1Var.i = starsAmount3;
                gk1Var.h = "XTR";
                gk1Var.f = "USD";
                double d = this.j0;
                gk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                gk1 gk1Var2 = this.F;
                gk1Var2.a = false;
                gk1Var2.g = true;
                gk1Var2.i = tL_starsRevenueStatus2.current_balance;
                gk1Var2.h = "XTR";
                gk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                gk1Var2.f = "USD";
                gk1 gk1Var3 = this.G;
                gk1Var3.a = false;
                gk1Var3.g = true;
                gk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                gk1Var3.h = "XTR";
                gk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                gk1Var3.f = "USD";
                w0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(bec.w(this.E));
            arrayList.add(bec.w(this.F));
            arrayList.add(bec.w(this.G));
            if (this.c) {
                i5 = 2131745360;
            } else {
                i5 = 2131752933;
            }
            arrayList.add(bec.C(-2, of6.M0(i5, null)));
            arrayList.add(bec.b(of6.M0(2131752945, null)));
            arrayList.add(bec.j(1, this.R));
            arrayList.add(bec.C(-3, this.K));
            if (!this.c) {
                if (getMessagesController().l4.M2.f) {
                    arrayList.add(yb.i(2, wtb.v0(wtb.lk, this.resourceProvider), ua2.b0(of6.M0(2131753130, null)), of6.M0(2131753131, null)));
                    arrayList.add(bec.C(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(bec.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = ol.E2(ol.O2(of6.a0(null, null, 2131753021, 50), -1, 3, new kt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(bec.g(spannableStringBuilder));
            }
            a7b a7bVar = this.p0;
            if (a7bVar == null && j2 != null) {
                a7bVar = o7b.g0(j2.top_hours_graph, of6.M0(2131753023, null), 0, false);
                this.p0 = a7bVar;
                if (a7bVar != null) {
                    a7bVar.n = true;
                }
            }
            if (a7bVar != null && !a7bVar.l) {
                arrayList.add(bec.h(5, this.u0, a7bVar));
                arrayList.add(bec.C(-1, null));
            }
            a7b a7bVar2 = this.q0;
            if (a7bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                a7bVar2 = o7b.g0(statsGraph, of6.M0(2131753022, null), 2, false);
                this.q0 = a7bVar2;
            } else {
                i = 2;
            }
            if (a7bVar2 != null && !a7bVar2.l) {
                arrayList.add(bec.h(i, this.u0, a7bVar2));
                arrayList.add(bec.C(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                gk1 gk1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                gk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                gk1Var4.e = (long) (d3 * d2 * 100.0d);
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jk1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + aj0.h().e(j, "USD"));
                this.H.f = "USD";
                gk1 gk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                gk1Var5.d = j4;
                gk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                gk1Var5.f = "USD";
                gk1 gk1Var6 = this.J;
                gk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                gk1Var6.d = j5;
                gk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                gk1Var6.f = "USD";
                this.o0 = true;
                a61 a61Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                a61Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(bec.b(of6.M0(2131753010, null)));
                arrayList.add(bec.w(this.H));
                arrayList.add(bec.w(this.I));
                arrayList.add(bec.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = ol.E2(ol.O2(of6.M0(2131753006, null), -1, 3, new kt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(bec.C(-4, spannableStringBuilder3));
            }
            arrayList.add(bec.b(of6.M0(2131753027, null)));
            arrayList.add(bec.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (yg7.s1(this.currentAccount).l4.d3.f) {
                    i2 = 2131753026;
                } else {
                    i2 = 2131753024;
                }
                spannableStringBuilder4 = ol.E2(ol.O2(of6.M0(i2, null), -1, 3, new kt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(bec.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(bec.n(this.h, -2));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        ds7.f(this.currentAccount).n(this, ds7.D3);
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
            t92 t92Var = this.d;
            if (t92Var != null) {
                t92Var.i(wtb.w0(null, wtb.Fj, false), wtb.w0(null, wtb.Gj, false));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = xgc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new pt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void q0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && i55.c(this.currentAccount)) {
                i55.g(this, this.H.d, new ot0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.a0 = (byte) 1;
            twoStepVerificationActivity.c0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.x0(new mt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            a61 a61Var = this.c0;
            if (!a61Var.R) {
                a61Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = yg7.s1(this.currentAccount).j1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new xl(this, context, (byte) 5));
            }
        }
    }

    public final void s0() {
        showDialog(jk1.J(this.resourceProvider, getParentActivity(), true));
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gc7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                }
                b41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = of6.M0(2131751254, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = wtb.j5;
            uub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (of6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ol.T2(of6.M0(2131742408, null)));
            linearLayout.addView(textView, sye.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231630);
            if (of6.a0) {
                i2 = ol.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = ol.M(9.0f);
            if (of6.a0) {
                M = 0;
            } else {
                M = ol.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            uub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (of6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(ol.T2(of6.M0(2131751257, null)));
            if (of6.a0) {
                linearLayout2.addView(textView2, sye.o(-1, -2));
                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, sye.o(-2, -2));
                linearLayout2.addView(textView2, sye.o(-1, -2));
            }
            LinearLayout m = wt2.m(activity, 0);
            linearLayout.addView(m, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231630);
            if (of6.a0) {
                i4 = ol.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = ol.M(9.0f);
            if (of6.a0) {
                M2 = 0;
            } else {
                M2 = ol.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            uub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            uub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (of6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(ol.T2(of6.M0(2131751256, null)));
            if (of6.a0) {
                m.addView(textView3, sye.o(-1, -2));
                i6 = 5;
                m.addView(imageView2, sye.r(-2, -2, 5));
            } else {
                i6 = 5;
                m.addView(imageView2, sye.o(-2, -2));
                m.addView(textView3, sye.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(of6.M0(2131751248, null), new lt0(this));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                uub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (of6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                cn9.q(textView4, i7 | 48, null, 2131751255);
                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(of6.M0(2131747545, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(pdVar);
                return;
            } else {
                showDialog(pdVar);
                return;
            }
        }
        twoStepVerificationActivity.t0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            k11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            k11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void u0() {
        long j;
        t31.e();
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().l4.A2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().l4.A2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        vt0 vt0Var = this.a0;
        vt0Var.setSelection(vt0Var.getText().length());
        this.X = false;
        kt0 kt0Var = this.t0;
        ol.r(kt0Var);
        kt0Var.run();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(bec becVar) {
        boolean I = becVar.I(y4b.class);
        Object obj = becVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            rtb resourceProvider = getResourceProvider();
            e5b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) becVar.H, this.b, this.resourceProvider);
        } else if (becVar.d == 2) {
            presentFragment(new oh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e5b.b1(false, TextUtils.concat("XTR ", e5b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + aj0.h().e(j, "USD"));
            ut0 ut0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ut0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                vt0 vt0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                vt0Var.setText(Long.toString(j2));
                vt0 vt0Var2 = this.a0;
                vt0Var2.setSelection(vt0Var2.getText().length());
                this.X = false;
                ub ubVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                ubVar.setEnabled(z);
            }
            this.Q = i;
            kt0 kt0Var = this.t0;
            ol.r(kt0Var);
            kt0Var.run();
        }
    }

    public final void y0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.s;
        float f2 = 0.0f;
        if (cn0Var == null) {
            f = 0.0f;
        } else {
            f = cn0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * ol.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (ubVar.e0 && !ubVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = b41.b0(this).Q(2131624289, 36, ol.T2(of6.a0(null, null, 2131752925, x0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().l4.A2.f()) {
                b41.b0(this).M(getParentActivity().getResources().getDrawable(2131232779).mutate(), ol.O2(of6.G((int) getMessagesController().l4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new kt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                nt0 nt0Var = new nt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = nt0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.x0(new mt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }
}
