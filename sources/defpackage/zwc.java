package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class zwc extends ecc implements ap7 {
    public LinearLayout E;
    public ywc F;
    public ShapeDrawable G;
    public y47 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public hn O;
    public TextView P;
    public TextView Q;
    public s76 R;
    public TextView S;
    public SpannableString T;
    public fx0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public hsa b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public d51 e0;
    public TLRPC.User f;
    public long f0;
    public boolean g0;
    public String h;
    public String h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public String n;
    public DecimalFormat n0;
    public DecimalFormat o0;
    public int p0;
    public boolean q0;
    public boolean r;
    public TL_wallet.walletTransaction r0;
    public long s;
    public otc s0;
    public lxc t0;
    public cv1 u0;
    public iuc v0;
    public gwc w;
    public int w0;
    public f7 x;
    public int x0;
    public FrameLayout y;

    public zwc(int i, String str) {
        this.s = 0L;
        this.K = new lwc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                zwc zwcVar = zwc.this;
                Runnable runnable = zwcVar.K;
                if (z && zwcVar.J && (editTextBoldCursor = zwcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    zwcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        q0();
        this.r = true;
        c.C(this.currentAccount).j0(new nwc(this, (byte) 0), str);
    }

    public static int b0(zwc zwcVar) {
        return zwcVar.currentAccount;
    }

    public static int c0(zwc zwcVar) {
        return zwcVar.currentAccount;
    }

    public static int g0(BigDecimal bigDecimal) {
        if (bigDecimal.signum() <= 0) {
            return 9;
        }
        BigDecimal movePointLeft = bigDecimal.movePointLeft(9);
        int i = 0;
        for (BigDecimal movePointLeft2 = BigDecimal.ONE.movePointLeft(1); movePointLeft2.compareTo(movePointLeft) >= 0; movePointLeft2 = movePointLeft2.movePointLeft(1)) {
            i++;
        }
        return i;
    }

    public static String k0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal s0(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(str.replace(',', '.'));
            if (bigDecimal.signum() < 0) {
                return BigDecimal.ZERO;
            }
            return bigDecimal;
        } catch (NumberFormatException unused) {
            return BigDecimal.ZERO;
        }
    }

    public static void y0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
        int i3 = i + 1;
        while (true) {
            int i4 = i3 + 1;
            if (i4 < i2) {
                if (spannableStringBuilder.charAt(i3) == c && Character.isDigit(spannableStringBuilder.charAt(i3 - 1)) && Character.isDigit(spannableStringBuilder.charAt(i4))) {
                    int i5 = i4;
                    while (i5 < i2 && Character.isDigit(spannableStringBuilder.charAt(i5))) {
                        i5++;
                    }
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), i4, i5, 33);
                    return;
                }
                i3 = i4;
            } else {
                return;
            }
        }
    }

    public final void A0(boolean z) {
        float f;
        float f2 = 0.0f;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131742726, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131742780, null));
            spannableStringBuilder.append((CharSequence) " >");
            fn2 fn2Var = new fn2(2131232716, 0);
            float O = gl.O(0.66f);
            fn2Var.r = 0.0f;
            fn2Var.s = O;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new b31(this, (byte) 11), length, spannableStringBuilder.length(), 33);
            this.R.setText(spannableStringBuilder);
        }
        ViewPropertyAnimator animate = this.R.animate();
        float f3 = 1.0f;
        if (z) {
            f2 = 1.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f2);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f);
        if (!z) {
            f3 = 0.6f;
        }
        scaleX.scaleY(f3).setDuration(320L).setInterpolator(t43.h).start();
    }

    public final void B0() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        CharSequence V;
        String k0;
        D0();
        if (this.I != null && this.e0 != null) {
            c C = c.C(this.currentAccount);
            long z4 = C.z();
            long j0 = j0();
            long f = ce7.s1(this.currentAccount).l4.x0.f();
            int i = (j0 > 0L ? 1 : (j0 == 0L ? 0 : -1));
            if (i > 0 && j0 < f) {
                if (this.l0) {
                    k0 = f0(f, h0());
                } else {
                    k0 = k0(f);
                }
                this.F.setAmountText(k0);
                this.I.setSelection(k0.length());
                EditTextBoldCursor editTextBoldCursor = this.I;
                int i2 = -this.p0;
                this.p0 = i2;
                gl.B3(i2, editTextBoldCursor, null);
                return;
            }
            if (WalletEngine2.isValidRecipientAddress(this.h) && !this.r && i > 0 && j0 <= z4) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.I.getText()) && j0 > z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            A0(z2);
            long j02 = j0();
            DecimalFormat decimalFormat = this.n0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
                this.n0 = decimalFormat;
            }
            if (j02 > 0) {
                str = decimalFormat.format(BigDecimal.valueOf(j02, 9));
            } else {
                str = "";
            }
            d51 d51Var = this.e0;
            if (!this.r && !this.q0) {
                z3 = false;
            } else {
                z3 = true;
            }
            d51Var.setLoading(z3);
            d51 d51Var2 = this.e0;
            if (TextUtils.isEmpty(str)) {
                V = sc6.M0(2131742643, null);
            } else {
                V = sc6.V(null, null, 2131742644, c.p("Grams", str, 2131749253));
            }
            d51Var2.i(V, true, true);
            this.e0.setEnabled(z);
            C0();
            E0();
            boolean z5 = this.l0;
            hn hnVar = this.O;
            if (z5) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                if (this.o0 == null) {
                    DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                    this.o0 = decimalFormat2;
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                }
                spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(j0).movePointLeft(9)));
                y0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
                spannableStringBuilder.append((CharSequence) " ");
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) sc6.M0(2131749279, null));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
                hnVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
                return;
            }
            hnVar.setText(i0(C, j0));
        }
    }

    public final void C0() {
        boolean z;
        boolean z2;
        float f;
        if (this.S != null) {
            c C = c.C(this.currentAccount);
            this.S.setText(sc6.V(null, null, 2131742828, c.p("Grams", c.t(C.z(), false), 2131749253)));
            boolean z3 = this.X;
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !TextUtils.isEmpty(editTextBoldCursor.getText())) {
                z = true;
            } else {
                z = false;
            }
            this.X = z3 | z;
            if ((!C.L() || c.b(C.x(), this.h)) && this.X) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j = this.f0;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                fx0 fx0Var = this.U;
                if (i >= 0) {
                    fx0Var.setText(sc6.V(null, null, 2131742714, c.w(j, false)));
                } else {
                    fx0Var.setText(sc6.V(null, null, 2131742714, this.V));
                }
            }
            if (this.W == z2) {
                return;
            }
            this.W = z2;
            ValueAnimator valueAnimator = this.Z;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Z = null;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!this.U.isAttachedToWindow()) {
                x0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, f);
            this.Z = ofFloat;
            ofFloat.setDuration(320L);
            this.Z.setInterpolator(t43.h);
            this.Z.addUpdateListener(new h2c(this, (byte) 17));
            this.Z.start();
        }
    }

    public final void D0() {
        final boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.E != null && this.P != null) {
            if (j0() <= 0 && this.Q.getVisibility() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.m0) {
                this.m0 = z;
                this.E.setVisibility(0);
                this.P.setVisibility(0);
                ViewPropertyAnimator animate = this.E.animate();
                float f5 = 0.0f;
                float f6 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.8f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.8f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f3).withEndAction(new Runnable(this) {
                    public final zwc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        zwc zwcVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = zwcVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = zwcVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate2 = this.P.animate();
                if (!z) {
                    f5 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (!z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.8f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (z) {
                    f6 = 0.8f;
                }
                scaleX2.scaleY(f6).withEndAction(new Runnable(this) {
                    public final zwc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        int i = 4;
                        boolean z2 = z;
                        zwc zwcVar = this.b;
                        switch (b) {
                            case 0:
                                LinearLayout linearLayout = zwcVar.E;
                                if (z2) {
                                    i = 0;
                                }
                                linearLayout.setVisibility(i);
                                return;
                            default:
                                TextView textView = zwcVar.P;
                                if (!z2) {
                                    i = 0;
                                }
                                textView.setVisibility(i);
                                return;
                        }
                    }
                }).setDuration(320L).setInterpolator(t43Var).start();
            }
        }
    }

    public final void E0() {
        this.F.d(c.C(this.currentAccount), this.l0);
    }

    public final void F0() {
        boolean z;
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        ywc ywcVar = this.F;
        float f4 = this.c0;
        if (this.b0 == null && f4 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ywcVar.e(f4, max, z);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(gl.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(gl.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(gl.M(24.0f) * f3);
        }
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742639, null);
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        BigDecimal stripTrailingZeros;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = pqb.d6;
        nrb.h(i, getResourceProvider(), view);
        nrb.h(i, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        r7 a = this.actionBar.u().a(1, 2131231250);
        a.setContentDescription(sc6.M0(2131754834, null));
        a.e(2, 2131232052, sc6.M0(2131742780, null));
        a.e(3, 2131231785, sc6.M0(2131742848, null));
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 28));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        gwc gwcVar = new gwc(this.resourceProvider, context, new lwc(this, (byte) 5), new lwc(this, (byte) 6));
        this.w = gwcVar;
        frameLayout.addView(gwcVar, que.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        gwc gwcVar2 = this.w;
        if (gwcVar2 != null) {
            gwcVar2.a(this.h, this.f);
        }
        f7 f7Var = new f7(this, context);
        this.x = f7Var;
        f7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, que.e(-1, -2, 17));
        ywc ywcVar = new ywc(context, getResourceProvider());
        this.F = ywcVar;
        if (ywcVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, que.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new c42(this, (byte) 3)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new swc(this, (byte) 0));
        this.I.addTextChangedListener(new si6(this, (byte) 26));
        long j = this.s;
        if (j > 0) {
            ywc ywcVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            if (valueOf.signum() == 0) {
                stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                stripTrailingZeros = valueOf.stripTrailingZeros();
            }
            ywcVar2.setAmountText(stripTrailingZeros.toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        fn2 fn2Var = new fn2(2131232842, 0);
        fn2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        fn2 fn2Var2 = new fn2(2131232846, 0);
        fn2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
        hn hnVar = new hn(context, false, true, true, true, true);
        this.O = hnVar;
        hnVar.c.m(0.35f, 320L, 3.5f, t43.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(i0(c.C(this.currentAccount), 0L));
        hn hnVar2 = this.O;
        int i2 = pqb.z6;
        jrb p = nrb.p(i, i2);
        nrb.m(hnVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(gl.M(14.0f));
        this.O.setTypeface(gl.o1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int p1 = pqb.p1(0.08f, getThemedColor(i2));
        hn hnVar3 = this.O;
        ShapeDrawable b0 = pqb.b0(gl.M(14.0f), p1);
        this.G = b0;
        hnVar3.setSizeableBackground(b0);
        this.x.addView(this.O, que.t(-2, 28, 49, 0, 8, 0, 0));
        g1f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final zwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String k0;
                byte b = r2;
                zwc zwcVar = this.b;
                switch (b) {
                    case 0:
                        zwcVar.r0();
                        return;
                    case 1:
                        zwcVar.u0();
                        return;
                    case 2:
                        BigDecimal h0 = zwcVar.h0();
                        if (zwcVar.l0 || h0.signum() > 0) {
                            long j0 = zwcVar.j0();
                            zwcVar.l0 = !zwcVar.l0;
                            zwcVar.E0();
                            if (j0 <= 0) {
                                k0 = "";
                            } else if (zwcVar.l0) {
                                k0 = zwcVar.f0(j0, h0);
                            } else {
                                k0 = zwc.k0(j0);
                            }
                            zwcVar.F.setAmountText(k0);
                            zwcVar.I.setSelection(k0.length());
                            return;
                        }
                        return;
                    default:
                        zwcVar.n0();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, que.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, que.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = pqb.Fi;
        nrb.X(textView2, i3, getResourceProvider());
        nrb.R(this.P, pqb.Z(pqb.p1(0.1f, getThemedColor(i3)), pqb.p1(0.25f, getThemedColor(i3)), 14, 14), nrb.K(0.1f, i3), nrb.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(gl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131742780, null));
        spannableStringBuilder.append((CharSequence) " >");
        fn2 fn2Var3 = new fn2(2131232716, 0);
        float O = gl.O(0.66f);
        fn2Var3.r = 0.0f;
        fn2Var3.s = O;
        spannableStringBuilder.setSpan(fn2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, que.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        g1f.a(this.P);
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final zwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String k0;
                byte b = r2;
                zwc zwcVar = this.b;
                switch (b) {
                    case 0:
                        zwcVar.r0();
                        return;
                    case 1:
                        zwcVar.u0();
                        return;
                    case 2:
                        BigDecimal h0 = zwcVar.h0();
                        if (zwcVar.l0 || h0.signum() > 0) {
                            long j0 = zwcVar.j0();
                            zwcVar.l0 = !zwcVar.l0;
                            zwcVar.E0();
                            if (j0 <= 0) {
                                k0 = "";
                            } else if (zwcVar.l0) {
                                k0 = zwcVar.f0(j0, h0);
                            } else {
                                k0 = zwc.k0(j0);
                            }
                            zwcVar.F.setAmountText(k0);
                            zwcVar.I.setSelection(k0.length());
                            return;
                        }
                        return;
                    default:
                        zwcVar.n0();
                        return;
                }
            }
        });
        this.E.setVisibility(4);
        this.E.setAlpha(0.0f);
        this.E.setScaleX(0.8f);
        this.E.setScaleY(0.8f);
        this.P.setVisibility(0);
        this.P.setAlpha(1.0f);
        this.P.setScaleX(1.0f);
        this.P.setScaleY(1.0f);
        this.m0 = false;
        this.Q = new TextView(context);
        y47 y47Var = new y47(0, true, false, null);
        y47Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = y47Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, gl.O(0.5f)));
        int i4 = pqb.bm;
        paint.setColor(getThemedColor(i4));
        y47Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(gl.M(15.0f), gl.M(7.0f), gl.M(19.0f), gl.M(8.0f));
        this.Q.setBackground(y47Var);
        this.H = y47Var;
        this.Q.setTextSize(1, 14.0f);
        nrb.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(gl.o());
        this.Q.setEllipsize(TextUtils.TruncateAt.END);
        this.Q.setMaxLines(4);
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        TextView textView3 = this.Q;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.h0);
            this.Q.setVisibility(0);
        }
        this.E.addView(this.Q, que.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) {
            public final zwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String k0;
                byte b = r2;
                zwc zwcVar = this.b;
                switch (b) {
                    case 0:
                        zwcVar.r0();
                        return;
                    case 1:
                        zwcVar.u0();
                        return;
                    case 2:
                        BigDecimal h0 = zwcVar.h0();
                        if (zwcVar.l0 || h0.signum() > 0) {
                            long j0 = zwcVar.j0();
                            zwcVar.l0 = !zwcVar.l0;
                            zwcVar.E0();
                            if (j0 <= 0) {
                                k0 = "";
                            } else if (zwcVar.l0) {
                                k0 = zwcVar.f0(j0, h0);
                            } else {
                                k0 = zwc.k0(j0);
                            }
                            zwcVar.F.setAmountText(k0);
                            zwcVar.I.setSelection(k0.length());
                            return;
                        }
                        return;
                    default:
                        zwcVar.n0();
                        return;
                }
            }
        });
        g1f.b(this.Q, 0.02f, 1.2f);
        D0();
        s76 s76Var = new s76(context, this.resourceProvider);
        this.R = s76Var;
        nrb.X(s76Var, pqb.q7, getResourceProvider());
        nrb.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(gl.o());
        this.R.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        A0(false);
        this.E.addView(this.R, que.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        nrb.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, que.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        fn2 fn2Var4 = new fn2(2131232716, 0);
        fn2Var4.r = 0.0f;
        fn2Var4.s = gl.M(1.0f);
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(fn2Var4, 0, spannableString3.length(), 33);
        fx0 fx0Var = new fx0((byte) 10, context, this);
        this.U = fx0Var;
        nrb.X(fx0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, que.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(sc6.M0(2131748525, null));
        this.V = spannableString4;
        spannableString4.setSpan(new cc6(gl.M(80.0f), this.U), 0, this.V.length(), 33);
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.e0 = d51Var;
        d51Var.setText(sc6.M0(2131742643, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final zwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                String k0;
                byte b = r2;
                zwc zwcVar = this.b;
                switch (b) {
                    case 0:
                        zwcVar.r0();
                        return;
                    case 1:
                        zwcVar.u0();
                        return;
                    case 2:
                        BigDecimal h0 = zwcVar.h0();
                        if (zwcVar.l0 || h0.signum() > 0) {
                            long j0 = zwcVar.j0();
                            zwcVar.l0 = !zwcVar.l0;
                            zwcVar.E0();
                            if (j0 <= 0) {
                                k0 = "";
                            } else if (zwcVar.l0) {
                                k0 = zwcVar.f0(j0, h0);
                            } else {
                                k0 = zwc.k0(j0);
                            }
                            zwcVar.F.setAmountText(k0);
                            zwcVar.I.setSelection(k0.length());
                            return;
                        }
                        return;
                    default:
                        zwcVar.n0();
                        return;
                }
            }
        });
        this.a0.addView(this.e0, que.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, que.e(-1, -2, 87));
        B0();
        F0();
        return this.fragmentView;
    }

    public final void d0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(pqb.p1(0.08f, getThemedColor(pqb.z6)));
                this.G.invalidateSelf();
                hn hnVar = this.O;
                if (hnVar != null) {
                    hnVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(pqb.bm);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.d4) {
            C0();
            B0();
        }
    }

    public final void e0() {
        ywc ywcVar = this.F;
        if (ywcVar != null) {
            ywcVar.getDiamondView().l(null);
        }
        hsa hsaVar = this.b0;
        if (hsaVar != null) {
            hsaVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            F0();
        }
    }

    public final String f0(long j, BigDecimal bigDecimal) {
        int i;
        BigDecimal stripTrailingZeros;
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate m0 = m0();
        if (m0 != null) {
            i = m0.exp;
        } else if (TextUtils.equals(c.C(this.currentAccount).h.g(), "USD")) {
            i = 2;
        } else {
            i = 0;
        }
        int max = Math.max(0, Math.min(i, 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int g0 = g0(bigDecimal);
        if (scale.scale() > g0) {
            scale = scale.setScale(g0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public final BigDecimal h0() {
        c C = c.C(this.currentAccount);
        C.h.f();
        double h = C.h.h();
        double d = ce7.s1(this.currentAccount).l4.k.i;
        if (h > 0.0d && d > 0.0d && !Double.isNaN(h) && !Double.isInfinite(h) && !Double.isNaN(d) && !Double.isInfinite(d)) {
            return BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
        }
        return BigDecimal.ZERO;
    }

    public final SpannableStringBuilder i0(c cVar, long j) {
        char c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate m0 = m0();
        if (m0 != null && !TextUtils.isEmpty(m0.decimalSeparator)) {
            c = m0.decimalSeparator.charAt(0);
        } else {
            c = '.';
        }
        y0(spannableStringBuilder, length, length2, c);
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final long j0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            BigDecimal s0 = s0(editTextBoldCursor.getText().toString());
            if (this.l0) {
                BigDecimal h0 = h0();
                if (h0.signum() <= 0) {
                    return 0L;
                }
                s0 = s0.divide(h0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
            }
            BigInteger bigInteger = s0.movePointRight(9).toBigInteger();
            if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
                return Long.MAX_VALUE;
            }
            return bigInteger.longValue();
        }
        return 0L;
    }

    public final byte[] l0() {
        TL_wallet.walletUserAddress walletuseraddress = this.e;
        if (walletuseraddress == null || walletuseraddress.public_key == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.e.public_key;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final TL_wallet.currencyRate m0() {
        b53 b53Var = c.C(this.currentAccount).h;
        TL_wallet.currencyRates f = b53Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<TL_wallet.currencyRate> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_wallet.currencyRate currencyrate = arrayList.get(i);
            i++;
            TL_wallet.currencyRate currencyrate2 = currencyrate;
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, b53Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void n0() {
        otc.K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void o0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = ce7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.g3.O(true);
        }
        B0();
        gwc gwcVar = this.w;
        if (gwcVar != null) {
            gwcVar.a(this.h, this.f);
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        ywc ywcVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (ywcVar = this.F) != null) {
            uuc diamondView = ywcVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                iuc iucVar = new iuc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = iucVar;
                return iucVar.m;
            }
        }
        if (!z && this.s0 != null && this.r0 != null && this.F != null && (view = this.fragmentView) != null && (view.getParent() instanceof View) && getParentLayout() != null) {
            lxc lxcVar = new lxc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
            this.t0 = lxcVar;
            return lxcVar.m;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.J = false;
        e0();
        iuc iucVar = this.v0;
        if (iucVar != null) {
            AnimatorSet animatorSet = iucVar.m;
            if (!iucVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    iucVar.a(false);
                }
            }
            this.v0 = null;
        }
        lxc lxcVar = this.t0;
        if (lxcVar != null) {
            AnimatorSet animatorSet2 = lxcVar.m;
            if (!lxcVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    lxcVar.b();
                }
            }
            this.t0 = null;
        }
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
        }
        getNotificationCenter().n(this, ep7.d4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(t43.h).start();
                this.w0 = max;
            }
        }
    }

    @Override
    public final i5d onInsetsInternal(View view, i5d i5dVar) {
        this.k0 = i5dVar.a.f(8).d;
        return super.onInsetsInternal(view, i5dVar);
    }

    @Override
    public final void onPause() {
        e0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            gl.u1(this.I);
        }
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        q0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
            int themedColor = getThemedColor(pqb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout != null && themedColor != this.x0 && (linearLayout.getBackground() instanceof GradientDrawable)) {
                this.x0 = themedColor;
                ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{pqb.p1(0.0f, themedColor), themedColor, themedColor});
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.J && (editTextBoldCursor = this.I) != null) {
            Runnable runnable = this.K;
            editTextBoldCursor.removeCallbacks(runnable);
            this.I.post(runnable);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        ywc ywcVar;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (ywcVar = this.F) != null && this.c0 < 1.0f) {
            ywcVar.getDiamondView().l(new lwc(this, (byte) 1));
        }
        if (z && !z2 && (editTextBoldCursor = this.I) != null) {
            Runnable runnable = this.K;
            editTextBoldCursor.removeCallbacks(runnable);
            if (this.s > 0) {
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
            }
            this.J = true;
            this.I.requestFocus();
            this.I.post(runnable);
        }
    }

    public final void p0(String str) {
        if (c.K(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
        } else if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            e31.b0(this).f0(str, false);
        } else if (this.g0) {
            vl5 parentLayout = getParentLayout();
            if (parentLayout == null) {
                finishFragment();
                return;
            }
            long j = this.f.id;
            ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
            if (!arrayList.isEmpty() && b00.g(1, arrayList) == this) {
                int size = arrayList.size() - 2;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) arrayList.get(size);
                    if ((eVar instanceof cv1) && eVar.getCurrentAccount() == this.currentAccount) {
                        cv1 cv1Var = (cv1) eVar;
                        if (cv1Var.a() == j && cv1Var.g4 == 0) {
                            this.u0 = cv1Var;
                            for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                                ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                            }
                        }
                    }
                    size--;
                }
                if (this.u0 == null) {
                    getNotificationCenter().k(ep7.u, Long.valueOf(j), Boolean.FALSE);
                    cv1 ga = cv1.ga(j);
                    ga.setCurrentAccount(this.currentAccount);
                    if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ga)) {
                        finishFragment();
                        return;
                    }
                    this.u0 = ga;
                }
                finishFragment();
            }
        } else {
            t0();
        }
    }

    public final void q0() {
        byte[] bArr;
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            C0();
            c C = c.C(this.currentAccount);
            if (C.L() && !c.b(C.x(), this.h) && this.f != null && TextUtils.isEmpty(this.n)) {
                return;
            }
            String str = this.h;
            String str2 = this.h0;
            if (this.i0) {
                bArr = l0();
            } else {
                bArr = null;
            }
            C.l(str, 0L, str2, bArr, new nwc(this, (byte) 1));
        }
    }

    public final void r0() {
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        int i;
        int i2;
        int M;
        boolean z3;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            if (this.k0 - this.j0 > gl.M(20.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            } else {
                alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            }
            String M0 = sc6.M0(2131742848, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            k42 k42Var = new k42(this, parentActivity);
            k42Var.setTextSize(1, 18.0f);
            nrb.X(k42Var, pqb.j5, getResourceProvider());
            nrb.D(k42Var, pqb.t5, getResourceProvider());
            k42Var.setHint(sc6.M0(2131742812, null));
            k42Var.setText(this.h0);
            k42Var.setSelection(k42Var.length());
            k42Var.setInputType(147457);
            k42Var.setMaxLines(5);
            k42Var.setImeOptions(6);
            nrb.F(k42Var, pqb.k6, pqb.l6, pqb.p7, getResourceProvider());
            k42Var.setBackground(null);
            k42Var.setPadding(0, gl.M(10.0f), gl.M(48.0f), gl.M(10.0f));
            bh2 bh2Var = new bh2(1, getResourceProvider(), parentActivity);
            int i3 = pqb.i6;
            hf0 f0 = pqb.f0(pqb.v0(i3, this.resourceProvider), 7, gl.M(12.0f));
            jrb M2 = nrb.M(i3);
            kqb kqbVar = this.resourceProvider;
            bh2Var.setBackground(f0);
            nrb.j(bh2Var, f0, null, M2, kqbVar);
            String M02 = sc6.M0(2131742719, null);
            if (this.i0 && l0() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            bh2Var.e(M02, "", z2, false, false);
            bh2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (sc6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams.gravity = i | 16;
            bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
            if (sc6.a0) {
                i2 = gl.M(4.0f);
            } else {
                i2 = 0;
            }
            int M3 = gl.M(12.0f);
            if (sc6.a0) {
                M = 0;
            } else {
                M = gl.M(4.0f);
            }
            bh2Var.setPadding(i2, M3, M, gl.M(12.0f));
            if (l0() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            bh2Var.setEnabled(z3);
            bh2Var.setOnClickListener(new pd(bh2Var, (byte) 5));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(k42Var, que.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(bh2Var, que.t(-1, -2, 83, 8, 0, 8, 0));
            hdVar.H = (byte) 6;
            alertDialog$Builder.n(linearLayout);
            hdVar.a = gl.M(292.0f);
            alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 24));
            alertDialog$Builder.j(sc6.M0(2131754479, null), new n68(this, k42Var, bh2Var, (byte) 24));
            hdVar.setOnShowListener(new hg(k42Var, (byte) 6));
            hdVar.setOnDismissListener(new gn8(this, (byte) 17));
            if (z) {
                hdVar.q(250L);
            } else {
                hdVar.show();
            }
            hdVar.k0 = false;
            View c = hdVar.c(-1);
            if ((c instanceof TextView) && !TextUtils.isEmpty(this.h0)) {
                k42Var.addTextChangedListener(new l42(k42Var, (TextView) c, (byte) 0));
            }
        }
    }

    public final void t0() {
        vl5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (!arrayList.isEmpty() && b00.g(1, arrayList) == this) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e eVar = (e) obj;
                if (eVar instanceof hxc) {
                    ((ActionBarLayout) parentLayout).c0(eVar, false);
                }
            }
            List fragmentStack = parentLayout.getFragmentStack();
            if (fragmentStack.size() >= 2 && (dp1.m(2, fragmentStack) instanceof otc) && ((e) dp1.m(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
                this.s0 = (otc) dp1.m(2, fragmentStack);
            } else {
                otc otcVar = new otc();
                otcVar.setCurrentAccount(this.currentAccount);
                if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, otcVar)) {
                    this.s0 = otcVar;
                }
            }
            finishFragment();
        }
    }

    public final void u0() {
        String k0;
        d51 d51Var = this.e0;
        if (d51Var.e0 && !d51Var.R) {
            c C = c.C(this.currentAccount);
            long j0 = j0();
            long z = C.z();
            if (!this.r && WalletEngine2.isValidRecipientAddress(this.h) && j0 > 0) {
                long f = ce7.s1(this.currentAccount).l4.x0.f();
                byte[] bArr = null;
                if (j0 < f) {
                    if (this.l0) {
                        k0 = f0(f, h0());
                    } else {
                        k0 = k0(f);
                    }
                    this.F.setAmountText(k0);
                    this.I.setSelection(k0.length());
                    EditTextBoldCursor editTextBoldCursor = this.I;
                    int i = -this.p0;
                    this.p0 = i;
                    gl.B3(i, editTextBoldCursor, null);
                } else if (j0 > z) {
                    yw0.APP_ERROR.a();
                    s76 s76Var = this.R;
                    int i2 = -this.p0;
                    this.p0 = i2;
                    gl.B3(i2, s76Var, null);
                } else {
                    long j = this.f0;
                    if (j >= 0 && j0 + j > z) {
                        j0 -= j;
                    }
                    boolean z2 = false;
                    this.J = false;
                    EditTextBoldCursor editTextBoldCursor2 = this.I;
                    if (editTextBoldCursor2 != null) {
                        editTextBoldCursor2.removeCallbacks(this.K);
                        this.fragmentView.requestFocus();
                        gl.u1(this.I);
                    }
                    this.e0.setLoading(true);
                    this.r0 = null;
                    if (this.f != null && TextUtils.isEmpty(this.n)) {
                        this.q0 = true;
                        TLRPC.User user = this.f;
                        long j2 = j0;
                        String str = this.h;
                        String str2 = this.h0;
                        if (this.i0) {
                            bArr = l0();
                        }
                        C.n0(user, str, j2, str2, bArr, null, null, new owc(this, (byte) 0), new owc(this, (byte) 1));
                        return;
                    }
                    String str3 = this.h0;
                    if (this.i0) {
                        bArr = l0();
                    }
                    if (bArr != null) {
                        z2 = true;
                    }
                    if (C.L()) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.peer = c.h(this.f, this.h, this.n);
                        wallettransaction.comment = str3;
                        wallettransaction.comment_encrypted = z2;
                        wallettransaction.date = getConnectionsManager().getCurrentTime();
                        wallettransaction.fee = Math.max(0L, this.f0);
                        wallettransaction.gasless = true;
                        wallettransaction.amount = j0;
                        gl.u1(this.I);
                        otc.H0(getParentActivity(), getCurrentAccount(), wallettransaction, new pwc(this, C, j0, (byte) 0), new nwc(this, (byte) 3), l0(), null, getResourceProvider());
                        gl.e3(new lwc(this, (byte) 2), 1000L);
                        return;
                    }
                    long j3 = j0;
                    C.l(this.h, j3, str3, bArr, new cc7(this, str3, z2, C, j3));
                }
            }
        }
    }

    public final void w0() {
        this.g0 = true;
    }

    public final void x0(float f) {
        int i;
        this.Y = f;
        this.U.setAlpha(f);
        fx0 fx0Var = this.U;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        fx0Var.setVisibility(i);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(gl.M(4.0f) * f);
        this.U.requestLayout();
    }

    public final void z0(String str) {
        this.n = str;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(sc6.M0(2131742639, null));
        }
    }

    public zwc(String str) {
        this(pdc.t0, str);
    }

    public zwc(TLRPC.User user) {
        this.s = 0L;
        this.K = new lwc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                zwc zwcVar = zwc.this;
                Runnable runnable = zwcVar.K;
                if (z && zwcVar.J && (editTextBoldCursor = zwcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    zwcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.C(this.currentAccount).k0(user, new nwc(this, (byte) 2));
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
    }

    @Override
    public final void Z(tac tacVar, View view) {
    }
}
