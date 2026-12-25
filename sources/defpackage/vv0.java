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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueWithdrawalUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vv0 extends e implements r28 {
    public final km1 H;
    public final km1 I;
    public final km1 J;
    public final km1 K;
    public final km1 L;
    public final km1 M;
    public final SpannableStringBuilder N;
    public dib O;
    public FrameLayout P;
    public FrameLayout Q;
    public o4d R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public kp X;
    public kp Y;
    public sv0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public cc2 d;
    public ad d0;
    public ptc e;
    public xb e0;
    public s2b f;
    public d81 f0;
    public final nr2[] g0;
    public a79 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public kp j0;
    public kp k0;
    public d81 l0;
    public double m0;
    public int n;
    public u51 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public ep0 s;
    public zjb s0;
    public zjb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public final iv0 w0;
    public TLRPC.TL_starsRevenueStatus x;
    public final int x0;
    public zjb y;

    public vv0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.H = km1.a("XTR", uo6.M0(2131752904, null));
        this.I = km1.a("XTR", uo6.M0(2131752902, null));
        this.J = km1.a("XTR", uo6.M0(2131752901, null));
        this.K = km1.a("TON", uo6.M0(2131752979, null));
        this.L = km1.a("TON", uo6.M0(2131752978, null));
        this.M = km1.a("TON", uo6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new nr2[1];
        this.w0 = new iv0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        if (j == getUserConfig().e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (i == 0) {
            fw0.g(this.currentAccount).r(j);
            if (!z) {
                fw0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            fw0 g = fw0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = uo6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.F2.f());
        } else {
            M0 = uo6.M0(2131752900, null);
        }
        this.N = cn.H2(cn.R2(M0, -1, 0, new iv0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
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
        return uo6.a0(null, null, 2131746887, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public static int i0(vv0 vv0Var) {
        return vv0Var.currentAccount;
    }

    public static int j0(vv0 vv0Var) {
        return vv0Var.currentAccount;
    }

    public static z6c k0(vv0 vv0Var) {
        return vv0Var.resourceProvider;
    }

    public static int l0(vv0 vv0Var) {
        return vv0Var.currentAccount;
    }

    public static int s0(vv0 vv0Var) {
        return vv0Var.currentAccount;
    }

    public final void A0() {
        showDialog(nm1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new gl7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                }
                b61.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = uo6.M0(2131751220, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = d7c.d5;
            f8c.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cn.W2(uo6.M0(2131742210, null)));
            linearLayout.addView(textView, eff.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231633);
            if (uo6.a0) {
                i2 = cn.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = cn.M(9.0f);
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            f8c.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(cn.W2(uo6.M0(2131751223, null)));
            if (uo6.a0) {
                linearLayout2.addView(textView2, eff.o(-1, -2));
                linearLayout2.addView(imageView, eff.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, eff.o(-2, -2));
                linearLayout2.addView(textView2, eff.o(-1, -2));
            }
            LinearLayout m = pl4.m(activity, 0);
            linearLayout.addView(m, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231633);
            if (uo6.a0) {
                i4 = cn.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = cn.M(9.0f);
            if (uo6.a0) {
                M2 = 0;
            } else {
                M2 = cn.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            f8c.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            f8c.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (uo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(cn.W2(uo6.M0(2131751222, null)));
            if (uo6.a0) {
                m.addView(textView3, eff.o(-1, -2));
                i6 = 5;
                m.addView(imageView2, eff.r(-2, -2, 5));
            } else {
                i6 = 5;
                m.addView(imageView2, eff.o(-2, -2));
                m.addView(textView3, eff.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(uo6.M0(2131751214, null), new jv0(this));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                f8c.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (uo6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                hd9.p(textView4, i7 | 48, null, 2131751221);
                linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(uo6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(efVar);
                return;
            } else {
                showDialog(efVar);
                return;
            }
        }
        twoStepVerificationActivity.B0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            k31.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.b0 = true;
            k31.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void C0() {
        long j;
        u51.e();
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().r4.F2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.F2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        ad adVar = this.d0;
        adVar.setSelection(adVar.getText().length());
        this.a0 = false;
        iv0 iv0Var = this.w0;
        cn.r(iv0Var);
        iv0Var.run();
    }

    public final void D0(yrc yrcVar) {
        boolean J = yrcVar.J(xhb.class);
        Object obj = yrcVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            z6c resourceProvider = getResourceProvider();
            eib.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            nm1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) yrcVar.H, this.b, this.resourceProvider);
        } else if (yrcVar.d == 2) {
            presentFragment(new pj1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.X != null && this.Y != null) {
            long j = (long) (this.m0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(eib.j1(false, TextUtils.concat("XTR ", eib.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
            }
            this.X.setText(spannableStringBuilder);
            this.Y.setText("≈" + yk0.h().e(j, "USD"));
            sv0 sv0Var = this.Z;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            sv0Var.setVisibility(i2);
            if (this.b0) {
                this.a0 = true;
                ad adVar = this.d0;
                long j2 = starsAmount.amount;
                this.c0 = j2;
                adVar.setText(Long.toString(j2));
                ad adVar2 = this.d0;
                adVar2.setSelection(adVar2.getText().length());
                this.a0 = false;
                xb xbVar = this.e0;
                if (this.c0 > 0) {
                    z = true;
                }
                xbVar.setEnabled(z);
            }
            this.T = i;
            iv0 iv0Var = this.w0;
            cn.r(iv0Var);
            iv0Var.run();
        }
    }

    public final void G0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        ep0 ep0Var = this.s;
        float f2 = 0.0f;
        if (ep0Var == null) {
            f = 0.0f;
        } else {
            f = ep0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * cn.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (xbVar.h0 && !xbVar.U) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.T > currentTime) {
                this.n0 = b61.b0(this).Q(2131624304, 36, cn.W2(uo6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            } else if (this.c0 < getMessagesController().r4.F2.f()) {
                b61.b0(this).M(getParentActivity().getResources().getDrawable(2131232791).mutate(), cn.R2(uo6.G((int) getMessagesController().r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new iv0(this, (byte) 1), null)).j();
            } else {
                long j = this.c0;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                lv0 lv0Var = new lv0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = lv0Var;
                this.e0.setLoading(true);
                twoStepVerificationActivity.F0(new kv0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        dib dibVar;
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
            s2b s2bVar = new s2b(context);
            this.f = s2bVar;
            s2bVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new ob5(this));
            s2b s2bVar2 = this.f;
            s2bVar2.getClass();
            this.h = new a79((byte) 9, context, s2bVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(d7c.U6));
        this.d = new cc2(context, null, false, getResourceProvider());
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(lvc.r(b2));
        boolean z2 = this.a;
        v3b v3bVar = this.simpleActionBar;
        if (!z2) {
            v3bVar.setSubtitle(uo6.M0(2131752892, null));
        } else {
            v3bVar.setSubtitle(uo6.M0(2131752891, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            dibVar = new dib(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            dibVar = null;
        }
        this.O = dibVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.P = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.P.setClipToPadding(false);
            xn9 xn9Var = new xn9(context, this.resourceProvider, this.f);
            this.R = xn9Var;
            xn9Var.setAdapter(new tv0(this, context, xn9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.Q = frameLayout4;
            frameLayout4.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            this.Q.addView(xn9Var.m(-2, true), eff.e(-1, 48, 48));
            this.P.addView(xn9Var, eff.c(-1.0f, -1));
        } else if (dibVar != null) {
            this.R = dibVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1((byte) 1, context, false);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i3 = d7c.X5;
        f8c.h(i3, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar = new kp(context, false, true, true);
        this.X = kpVar;
        kpVar.setTypeface(cn.o());
        kp kpVar2 = this.X;
        int i4 = d7c.A6;
        f8c.U(kpVar2, i4, getResourceProvider());
        this.X.setTextSize(cn.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, eff.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar3 = new kp(context, true, true, true);
        this.Y = kpVar3;
        kpVar3.setGravity(17);
        kp kpVar4 = this.Y;
        int i5 = d7c.s6;
        f8c.U(kpVar4, i5, getResourceProvider());
        this.Y.setTextSize(cn.M(14.0f));
        this.U.addView(this.Y, eff.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        sv0 sv0Var = new sv0((byte) 0, context, this);
        this.Z = sv0Var;
        sv0Var.setText(uo6.M0(2131752896, null));
        this.Z.setLeftPadding(cn.M(36.0f));
        ad adVar = new ad(context, (byte) 1);
        this.d0 = adVar;
        adVar.setFocusable(false);
        f8c.X(this.d0, i4, getResourceProvider());
        this.d0.setCursorSize(cn.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = cn.M(16.0f);
        this.d0.setPadding(cn.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        f8c.C(this.d0, d7c.fg, getResourceProvider());
        f8c.y(this.d0, d7c.gg, getResourceProvider());
        ad adVar2 = this.d0;
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        adVar2.setGravity(i);
        this.d0.setOnFocusChangeListener(new pv0(this, (byte) 0));
        this.d0.addTextChangedListener(new d7(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, eff.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, eff.p(-1, -2, 1.0f, 119));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, eff.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new t6(this, (byte) 3));
        this.U.addView(this.Z, eff.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(cq7.w1(this.currentAccount).r4.i3.f);
        this.e0.i(uo6.M0(2131752912, null), false, true);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final vv0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                vv0 vv0Var = this.b;
                switch (b) {
                    case 0:
                        vv0Var.H0();
                        return;
                    default:
                        vv0Var.y0(view3);
                        return;
                }
            }
        });
        d81 d81Var = new d81(getResourceProvider(), context, true);
        d81Var.setRoundRadius(24);
        this.f0 = d81Var;
        d81Var.setEnabled(true);
        this.f0.i(uo6.M0(2131748008, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, eff.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.V.addView(new Space(context), eff.p(8, 48, 0.0f, 119));
            this.V.addView(this.f0, eff.p(-1, 48, 1.0f, 119));
        }
        this.U.addView(this.V, eff.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, false);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        f8c.h(i3, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar5 = new kp(context, false, true, true);
        this.j0 = kpVar5;
        kpVar5.setTypeface(cn.o());
        f8c.U(this.j0, i4, this.resourceProvider);
        this.j0.setTextSize(cn.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, eff.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar6 = new kp(context, true, true, true);
        this.k0 = kpVar6;
        kpVar6.setGravity(17);
        f8c.U(this.k0, i5, this.resourceProvider);
        this.k0.setTextSize(cn.M(14.0f));
        this.h0.addView(this.k0, eff.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        d81 d81Var2 = new d81(this.resourceProvider, context, true);
        d81Var2.setRoundRadius(24);
        this.l0 = d81Var2;
        d81Var2.setEnabled(cq7.w1(this.currentAccount).r4.i3.f);
        d81 d81Var3 = this.l0;
        if (this.c) {
            i2 = 2131748009;
        } else {
            i2 = 2131747985;
        }
        d81Var3.i(uo6.M0(i2, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) {
            public final vv0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                vv0 vv0Var = this.b;
                switch (b) {
                    case 0:
                        vv0Var.H0();
                        return;
                    default:
                        vv0Var.y0(view3);
                        return;
                }
            }
        });
        this.h0.addView(this.l0, eff.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        ptc ptcVar = new ptc(this, new mv0(this, (byte) 1), new jv0(this), new oo0(this, (byte) 7));
        this.e = ptcVar;
        ptcVar.z1();
        ptc ptcVar2 = this.e;
        ptcVar2.j3.r = false;
        ptcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        s2b s2bVar3 = this.f;
        ptc ptcVar3 = this.e;
        if (s2bVar3 != null) {
            getParentActivity();
            bk2 bk2Var = new bk2((Object) s2bVar3, (byte) 5);
            ptcVar3.i3 = bk2Var;
            ptcVar3.setLayoutManager(bk2Var);
            this.f.v(this.e, new jv0(this));
            if (this.a) {
                view2 = this.P;
            } else {
                view2 = this.O;
            }
            this.f.y(view2, this.R, new jv0(this));
            FrameLayout frameLayout5 = this.Q;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(ptcVar3, eff.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().j(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.Q;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), eff.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        ep0 ep0Var = new ep0(0, new jv0(this), k93.h, 380L, false);
        this.s = ep0Var;
        s2b s2bVar4 = this.f;
        if (s2bVar4 != null && s2bVar4.i0) {
            z = true;
        } else {
            z = false;
        }
        ep0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            dib dibVar2 = this.O;
            ia5 ia5Var = this.glassEngine;
            if (dibVar2 != null) {
                dibVar2.setGlassEngine(ia5Var);
            } else {
                ia5Var.c(this.R);
            }
            getBaseSimpleGlass().p = new yi0(this, new gf(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.Q;
            ho0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(che.m(this.resourceProvider));
            c.r(cn.M(9.66f));
            c.s(cn.M(18.0f));
            frameLayout6.setBackground(c);
        }
        cn.F2(this.d.e);
        frameLayout2.addView(this.d.e, eff.e(42, 42, 53));
        t0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (cn.B(d7c.v0(null, d7c.X5, false)) <= 0.721f) {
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
        o4d o4dVar = this.R;
        if (o4dVar != null && o4dVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.S = true;
        v28.f(this.currentAccount).n(this, v28.I3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        t0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            cc2 cc2Var = this.d;
            if (cc2Var != null) {
                cc2Var.i(d7c.v0(null, d7c.xj, false), d7c.v0(null, d7c.yj, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void t0() {
        if (this.e != null) {
            int i = 0;
            cn.z3(this.d.e, 0, ((a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
            ptc ptcVar = this.e;
            x26 x26Var = this.mSystemInsets;
            zi0.i(ptcVar, x26Var.b, x26Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                s2b s2bVar = this.f;
                s2bVar.C();
                s2bVar.requestLayout();
                s2bVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = cn.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        sn1 sn1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(this.b, false);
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
            this.m0 = h.usd_rate;
            zjb n0 = mkb.n0(h.revenue_graph, uo6.M0(2131752906, null), 2, false);
            this.y = n0;
            if (n0 != null && (sn1Var = n0.d) != null && (arrayList = sn1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                zjb zjbVar = this.y;
                zjbVar.h = true;
                ((rn1) zjbVar.d.d.get(0)).g = d7c.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            E0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            ptc ptcVar = this.e;
            if (ptcVar != null) {
                s2b s2bVar = this.f;
                if (s2bVar != null && s2bVar.i0) {
                    z = true;
                } else {
                    z = false;
                }
                jtc jtcVar = ptcVar.j3;
                if (s2bVar == null) {
                    z2 = true;
                }
                jtcVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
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
        fw0 g = fw0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(yrc.h(2, this.x0, this.y));
            arrayList.add(yrc.D(-1, null));
            arrayList.add(yrc.b(uo6.M0(2131752905, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                km1 km1Var = this.H;
                km1Var.a = false;
                km1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                km1Var.i = starsAmount3;
                km1Var.h = "XTR";
                km1Var.f = "USD";
                double d = this.m0;
                km1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                km1 km1Var2 = this.I;
                km1Var2.a = false;
                km1Var2.g = true;
                km1Var2.i = tL_starsRevenueStatus2.current_balance;
                km1Var2.h = "XTR";
                km1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                km1Var2.f = "USD";
                km1 km1Var3 = this.J;
                km1Var3.a = false;
                km1Var3.g = true;
                km1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                km1Var3.h = "XTR";
                km1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                km1Var3.f = "USD";
                E0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.V;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(yrc.w(this.H));
            arrayList.add(yrc.w(this.I));
            arrayList.add(yrc.w(this.J));
            if (this.c) {
                i5 = 2131745201;
            } else {
                i5 = 2131752903;
            }
            arrayList.add(yrc.D(-2, uo6.M0(i5, null)));
            arrayList.add(yrc.b(uo6.M0(2131752915, null)));
            arrayList.add(yrc.j(1, this.U));
            arrayList.add(yrc.D(-3, this.N));
            if (!this.c) {
                if (getMessagesController().r4.R2.f) {
                    arrayList.add(bc.i(2, d7c.u0(d7c.dk, this.resourceProvider), id2.i0(uo6.M0(2131753100, null)), uo6.M0(2131753101, null)));
                    arrayList.add(yrc.D(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(yrc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cn.H2(cn.R2(uo6.a0(null, null, 2131752991, 50), -1, 3, new iv0(this, (byte) 3), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(yrc.g(spannableStringBuilder));
            }
            zjb zjbVar = this.s0;
            if (zjbVar == null && j2 != null) {
                zjbVar = mkb.n0(j2.top_hours_graph, uo6.M0(2131752993, null), 0, false);
                this.s0 = zjbVar;
                if (zjbVar != null) {
                    zjbVar.n = true;
                }
            }
            if (zjbVar != null && !zjbVar.l) {
                arrayList.add(yrc.h(5, this.x0, zjbVar));
                arrayList.add(yrc.D(-1, null));
            }
            zjb zjbVar2 = this.t0;
            if (zjbVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                zjbVar2 = mkb.n0(statsGraph, uo6.M0(2131752992, null), 2, false);
                this.t0 = zjbVar2;
            } else {
                i = 2;
            }
            if (zjbVar2 != null && !zjbVar2.l) {
                arrayList.add(yrc.h(i, this.x0, zjbVar2));
                arrayList.add(yrc.D(-2, null));
            }
            if (!this.r0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                km1 km1Var4 = this.K;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                km1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                km1Var4.e = (long) (d3 * d2 * 100.0d);
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i3 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i3 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d3 <= 1.5d) {
                    i3 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i3);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nm1.L("TON " + this.u0.format(d3), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + yk0.h().e(j, "USD"));
                this.K.f = "USD";
                km1 km1Var5 = this.L;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                km1Var5.d = j4;
                km1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                km1Var5.f = "USD";
                km1 km1Var6 = this.M;
                km1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                km1Var6.d = j5;
                km1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                km1Var6.f = "USD";
                this.r0 = true;
                d81 d81Var = this.l0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                d81Var.setVisibility(i4);
            }
            if (this.r0) {
                arrayList.add(yrc.b(uo6.M0(2131752980, null)));
                arrayList.add(yrc.w(this.K));
                arrayList.add(yrc.w(this.L));
                arrayList.add(yrc.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cn.H2(cn.R2(uo6.M0(2131752976, null), -1, 3, new iv0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(yrc.D(-4, spannableStringBuilder3));
            }
            arrayList.add(yrc.b(uo6.M0(2131752997, null)));
            arrayList.add(yrc.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                if (cq7.w1(this.currentAccount).r4.i3.f) {
                    i2 = 2131752996;
                } else {
                    i2 = 2131752994;
                }
                spannableStringBuilder4 = cn.H2(cn.R2(uo6.M0(i2, null), -1, 3, new iv0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(yrc.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(yrc.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = yuc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = cq7.w1(this.currentAccount).n1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = cq7.w1(this.currentAccount).n1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new nv0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void y0(View view) {
        if (view.isEnabled() && !this.l0.U) {
            if (this.c && qd5.c(this.currentAccount)) {
                qd5.g(this, this.K.d, new mv0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.c0 = (byte) 1;
            twoStepVerificationActivity.e0 = nVar;
            this.l0.setLoading(true);
            twoStepVerificationActivity.F0(new kv0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            d81 d81Var = this.f0;
            if (!d81Var.U) {
                d81Var.setLoading(true);
                TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
                tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = cq7.w1(this.currentAccount).n1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new ln(this, context, (byte) 5));
            }
        }
    }
}
