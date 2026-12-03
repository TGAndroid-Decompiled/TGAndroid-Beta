package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class y0d extends mfc implements zr7 {
    public ma6 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public a61 J;
    public boolean K;
    public String L;
    public boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public DecimalFormat U;
    public boolean V;
    public final boolean e;
    public i0d f;
    public EditTextBoldCursor h;
    public kub n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final et1 T = new et1(this, (byte) 12);

    public y0d(boolean z) {
        this.e = z;
    }

    public static int d0(y0d y0dVar) {
        return y0dVar.currentAccount;
    }

    public static void f0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new tpc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String h0(long j) {
        BigDecimal stripTrailingZeros;
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static BigDecimal l0(String str) {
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

    @Override
    public final CharSequence a0() {
        int i;
        if (this.e) {
            i = 2131742518;
        } else {
            i = 2131742617;
        }
        return of6.M0(i, null);
    }

    @Override
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        View createView = super.createView(context);
        this.fragmentView = createView;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), view);
        uub.h(i2, getResourceProvider(), this.actionBar);
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = ol.M(22.0f);
        int i3 = wtb.a7;
        ShapeDrawable b0 = wtb.b0(M, getThemedColor(i3));
        qub M2 = uub.M(i3);
        rtb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(b0);
        uub.j(frameLayout2, b0, M2, null, resourceProvider);
        frameLayout.addView(this.r, sye.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView f = b1d.f(context, 40);
        this.s = f;
        this.r.addView(f, sye.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, sye.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(ol.o());
        uub.X(this.w, wtb.G6, getResourceProvider());
        linearLayout.addView(this.w, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i4 = wtb.z6;
        uub.X(textView3, i4, getResourceProvider());
        linearLayout.addView(this.x, sye.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232190);
        uub.s(imageView, i4, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i5 = wtb.i6;
        eg0 f0 = wtb.f0(getThemedColor(i5), 1, -1);
        qub M3 = uub.M(i5);
        rtb resourceProvider2 = getResourceProvider();
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new znb(this, context, (byte) 21));
        this.r.addView(imageView, sye.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        kub kubVar = new kub((byte) 25, context, this);
        this.n = kubVar;
        kubVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, sye.e(-1, -2, 17));
        i0d i0dVar = new i0d(0, getResourceProvider(), context);
        this.f = i0dVar;
        this.n.addView(i0dVar, sye.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new bx1((byte) 1)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new d0d(this, (byte) 1));
        this.h.addTextChangedListener(new ol6(this, (byte) 28));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(ol.o1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        uub.Y(this.y, uub.p(i2, i4), getResourceProvider());
        this.y.setBackground(wtb.b0(ol.M(14.0f), wtb.p1(0.08f, getThemedColor(i4))));
        this.n.addView(this.y, sye.t(-2, 28, 49, 0, 8, 0, 0));
        ma6 ma6Var = new ma6(context, getResourceProvider());
        this.E = ma6Var;
        uub.X(ma6Var, wtb.q7, getResourceProvider());
        ma6 ma6Var2 = this.E;
        int i6 = wtb.Fi;
        uub.G(ma6Var2, i6, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(ol.o());
        this.E.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, sye.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2), getThemedColor(i2)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(ol.M(10.0f), ol.M(4.0f), ol.M(10.0f), ol.M(4.0f));
        uub.X(this.G, i6, getResourceProvider());
        TextView textView6 = this.G;
        if (this.e) {
            i = 2131742527;
        } else {
            i = 2131742625;
        }
        textView6.setText(of6.M0(i, null));
        d5f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final y0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y0d y0dVar = this.b;
                switch (b) {
                    case 0:
                        y0dVar.g0();
                        return;
                    default:
                        y0dVar.n0();
                        return;
                }
            }
        });
        TextView m = np8.m(this.F, this.G, sye.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        uub.X(this.H, i4, getResourceProvider());
        TextView m2 = np8.m(this.F, this.H, sye.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        uub.X(this.I, i4, getResourceProvider());
        this.I.setText(of6.M0(2131742571, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, sye.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        a61 a61Var = new a61(getResourceProvider(), context, true);
        a61Var.setRoundRadius(24);
        this.J = a61Var;
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final y0d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y0d y0dVar = this.b;
                switch (b) {
                    case 0:
                        y0dVar.g0();
                        return;
                    default:
                        y0dVar.n0();
                        return;
                }
            }
        });
        this.F.addView(this.J, sye.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, sye.e(-1, -2, 87));
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.c4 && i != ds7.e4) {
            return;
        }
        if (this.K && !this.M && this.h != null && k0() > 0 && !TextUtils.equals(this.L, h0(k0()))) {
            g0();
        } else {
            q0();
        }
    }

    public final long e0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = l0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void g0() {
        long k0 = k0();
        if (k0 <= 0) {
            vx0.APP_ERROR.a();
            return;
        }
        String h0 = h0(k0);
        this.L = h0;
        this.f.setAmountText(h0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        q0();
    }

    public final void i0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            ol.u1(this.h);
        }
        b1d.h(context, this.currentAccount, getResourceProvider(), null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            q0();
        } else if (str != null) {
            this.M = false;
            q0();
            char c = 65535;
            switch (str.hashCode()) {
                case -2129816984:
                    if (str.equals("WALLET_STAKING_DEPOSITS_CLOSED")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1687547353:
                    if (str.equals("WALLET_STAKING_BUSY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1565780446:
                    if (str.equals("WALLET_STAKING_PREPARED_MISMATCH")) {
                        c = 2;
                        break;
                    }
                    break;
                case -493888359:
                    if (str.equals("WALLET_UNSTAKE_AMOUNT_TOO_SMALL")) {
                        c = 3;
                        break;
                    }
                    break;
                case -456249281:
                    if (str.equals("WALLET_CREATING")) {
                        c = 4;
                        break;
                    }
                    break;
                case -175711421:
                    if (str.equals("WALLET_STAKING_BALANCE_LOW")) {
                        c = 5;
                        break;
                    }
                    break;
                case 189003327:
                    if (str.equals("WALLET_STAKING_POOL_UNREACHABLE")) {
                        c = 6;
                        break;
                    }
                    break;
                case 266232896:
                    if (str.equals("WALLET_STAKE_AMOUNT_TOO_SMALL")) {
                        c = 7;
                        break;
                    }
                    break;
                case 533675089:
                    if (str.equals("WALLET_STAKING_TRANSFER_PENDING")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 704326570:
                    if (str.equals("WALLET_STAKING_DISABLED")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 757830847:
                    if (str.equals("WALLET_STAKING_NOTHING")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 890786357:
                    if (str.equals("WALLET_STAKING_POOL_HALTED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1149363434:
                    if (str.equals("WALLET_UNAVAILABLE")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    M0 = of6.M0(2131742609, null);
                    break;
                case 1:
                    M0 = of6.M0(2131742571, null);
                    break;
                case 2:
                    M0 = of6.M0(2131742606, null);
                    break;
                case 3:
                    M0 = of6.M0(2131742515, null);
                    break;
                case 4:
                    M0 = of6.M0(2131749576, null);
                    break;
                case 5:
                    M0 = of6.M0(2131742610, null);
                    break;
                case 6:
                    M0 = of6.M0(2131742603, null);
                    break;
                case 7:
                    M0 = of6.M0(2131742604, null);
                    break;
                case '\b':
                    M0 = of6.M0(2131742570, null);
                    break;
                case '\t':
                    M0 = of6.M0(2131742608, null);
                    break;
                case '\n':
                    M0 = of6.M0(2131742605, null);
                    break;
                case 11:
                    M0 = of6.M0(2131742607, null);
                    break;
                case '\f':
                    M0 = of6.M0(2131742602, null);
                    break;
                default:
                    M0 = null;
                    break;
            }
            if (M0 != null) {
                b41.b0(this).t(M0, null).j();
            } else {
                b41.b0(this).f0(str, false);
            }
            y65.c(this.currentAccount).g(true);
        } else {
            if (this.e) {
                if (z) {
                    V = of6.M0(2131742516, null);
                } else {
                    V = of6.V(null, null, 2131742514, c.w(j, false));
                }
            } else {
                if (z) {
                    j = k0();
                }
                V = of6.V(null, null, 2131742581, c.w(j, false));
            }
            finishFragment();
            b41.Y().Q(2131623990, 36, V).j();
        }
    }

    public final long k0() {
        int i = this.currentAccount;
        if (this.e) {
            TL_wallet.walletStakingInfo b = y65.c(i).b();
            if (b == null) {
                return 0L;
            }
            return b.staked;
        }
        return Math.max(0L, c.D(i).A() - 1060000000);
    }

    public final CharSequence m0(long j) {
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        if (b != null) {
            y65 c = y65.c(this.currentAccount);
            long j2 = this.S;
            if (c.b != null) {
                long j3 = c.c;
                if (j3 > 0 && j3 >= j2) {
                    c D = c.D(this.currentAccount);
                    if (D.I() && !D.J()) {
                        return of6.M0(2131742570, null);
                    }
                    if (b.halted) {
                        return of6.M0(2131742607, null);
                    }
                    boolean z = this.e;
                    if (!z) {
                        if (b.deposits_closed) {
                            return of6.M0(2131742609, null);
                        }
                    } else if (b.staked <= 0) {
                        return of6.M0(2131742605, null);
                    } else {
                        if (c.D(this.currentAccount).A() < 1055000000) {
                            return r0(of6.V(null, null, 2131742523, c.w(1050000000L, false)));
                        }
                    }
                    if (j > 0) {
                        if (z) {
                            if (j < 100000000 && !o0(j)) {
                                return of6.V(null, null, 2131742619, c.w(100000000L, false));
                            }
                            long j4 = b.staked;
                            if (j > j4 && !this.K) {
                                return of6.V(null, null, 2131742616, c.x(c.t(j4, false)));
                            }
                        } else if (j < 1000000000) {
                            return of6.V(null, null, 2131742619, c.w(1000000000L, false));
                        } else {
                            if (!this.K && j > k0()) {
                                long A = ((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000;
                                if (j <= c.D(this.currentAccount).A()) {
                                    return r0(of6.V(null, null, 2131742618, c.w(A, false)));
                                }
                                return r0(of6.M0(2131742720, null));
                            }
                        }
                        return null;
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public final void n0() {
        View view;
        long min;
        if (!this.M && this.J != null) {
            long e0 = e0();
            CharSequence m0 = m0(e0);
            if (m0 == null) {
                long j = 0;
                if (e0 > 0 && !y65.c(this.currentAccount).f()) {
                    final boolean o0 = o0(e0);
                    if (this.h != null) {
                        this.fragmentView.requestFocus();
                        ol.u1(this.h);
                    }
                    this.M = true;
                    q0();
                    x0d x0dVar = new x0d(this, o0, e0);
                    y65 c = y65.c(this.currentAccount);
                    if (this.e) {
                        TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                        unstakeVar.withdraw_all = o0;
                        if (o0) {
                            e0 = 0;
                        }
                        unstakeVar.amount = e0;
                        c.j(unstakeVar, true, new dl4((byte) 25), new dl4((byte) 26), new dl4((byte) 27), x0dVar);
                        return;
                    }
                    if (o0) {
                        min = 0;
                    } else {
                        min = Math.min(e0, k0());
                    }
                    final TL_wallet.stake stakeVar = new TL_wallet.stake();
                    stakeVar.stake_all = o0;
                    if (!o0) {
                        j = 1000000000 + min;
                    }
                    stakeVar.amount = j;
                    final long A = c.D(c.a).A();
                    c.j(stakeVar, true, new w65() {
                        @Override
                        public final String mo8a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                            long j2 = walletstakingprepared.value;
                            if (o0) {
                                if (j2 > A || j2 <= 1000000000) {
                                    return "WALLET_STAKING_PREPARED_MISMATCH";
                                }
                                return null;
                            } else if (j2 != stakeVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            } else {
                                return null;
                            }
                        }
                    }, new dl4((byte) 28), new dl4((byte) 29), x0dVar);
                    return;
                }
            }
            vx0.APP_ERROR.a();
            if (TextUtils.isEmpty(m0)) {
                view = this.h;
            } else {
                view = this.E;
            }
            int i = -this.O;
            this.O = i;
            ol.B3(i, view, null);
        }
    }

    public final boolean o0(long j) {
        if (!this.K) {
            if (this.e) {
                long k0 = k0();
                if (j >= k0 || k0 - j < 100000000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ds7.c4);
        getNotificationCenter().a(this, ds7.e4);
        this.S = SystemClock.elapsedRealtime();
        y65.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.c4);
        getNotificationCenter().n(this, ds7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(j63.h).start();
                this.R = max;
            }
        }
    }

    @Override
    public final d9d onInsetsInternal(View view, d9d d9dVar) {
        this.Q = d9dVar.a.f(8).d;
        return super.onInsetsInternal(view, d9dVar);
    }

    @Override
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            ol.u1(this.h);
        }
        super.onPause();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && (editTextBoldCursor = this.h) != null) {
            editTextBoldCursor.requestFocus();
            ol.F3(this.h);
        }
    }

    public final void p0(boolean z) {
        int i;
        if (this.V == z) {
            return;
        }
        this.V = z;
        ImageView imageView = this.s;
        if (z) {
            i = 2131232335;
        } else {
            i = 2131231130;
        }
        imageView.setImageResource(i);
    }

    public final void q0() {
        double d;
        long j;
        boolean z;
        String str;
        int i;
        boolean z2;
        CharSequence V;
        boolean z3;
        ?? r8;
        int i2;
        float f;
        float f2;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str2;
        String a0;
        String a02;
        ?? r16;
        if (this.J == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        y65 c = y65.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        long e0 = e0();
        if (b != null) {
            d = b.apr;
        } else {
            d = 0.0d;
        }
        String b2 = b1d.b(d);
        boolean z4 = this.e;
        boolean z5 = true;
        if (z4) {
            if (b != null) {
                j4 = b.staked;
                j2 = 0;
                j3 = Math.min(b.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (e0 > j2) {
                j5 = j4;
                j6 = Math.min(e0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                p0(false);
                this.w.setText(of6.M0(2131742524, null));
                this.x.setText(of6.M0(2131742525, null));
                j = j2;
                str2 = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z6 = false;
                if (min <= j2) {
                    p0(true);
                    str2 = null;
                    this.w.setText(of6.M0(2131742519, null));
                    TextView textView = this.x;
                    SpannableStringBuilder x = c.x(b1d.d(j7));
                    if (k <= 0) {
                        a02 = of6.M0(2131742580, null);
                    } else {
                        a02 = of6.a0(null, null, 2131742599, of6.c0(Math.max(60, k)));
                    }
                    textView.setText(of6.V(null, null, 2131742520, x, a02));
                    r16 = z6;
                } else {
                    str2 = null;
                    p0(true);
                    this.w.setText(of6.M0(2131742517, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    f0(spannableStringBuilder, 1, of6.V(null, null, 2131742521, c.x(b1d.d(min))));
                    spannableStringBuilder.append('\n');
                    SpannableStringBuilder x2 = c.x(b1d.d(j7));
                    if (k <= 0) {
                        a0 = of6.M0(2131742580, null);
                    } else {
                        a0 = of6.a0(null, null, 2131742599, of6.c0(Math.max(60, k)));
                    }
                    f0(spannableStringBuilder, 2, of6.V(null, null, 2131742522, x2, a0));
                    this.x.setText(spannableStringBuilder);
                    r16 = z6;
                }
            }
            TextView textView2 = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(b1d.d(j5));
            textView2.setText(of6.V(str2, str2, 2131742616, objArr));
            z = r16;
        } else {
            j = 0;
            p0(false);
            if (e0 > 0 && b != null) {
                this.w.setText(of6.V(null, null, 2131742620, b1d.c(b1d.j(b.apr, e0))));
                this.x.setText(of6.a0(null, null, 2131742621, b2));
            } else {
                this.w.setText(of6.a0(null, null, 2131742622, b2));
                this.x.setText(of6.M0(2131742623, null));
            }
            z = false;
            this.H.setText(of6.V(null, null, 2131742822, c.x(b1d.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(e0, z)));
        CharSequence m0 = m0(e0);
        boolean isEmpty = TextUtils.isEmpty(m0);
        boolean z7 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(m0);
        }
        float f3 = 1.0f;
        if (z7 != this.N) {
            this.N = z7;
            ViewPropertyAnimator animate = this.E.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f4 = 0.6f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(j63.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        int i3 = (e0 > j ? 1 : (e0 == j ? 0 : -1));
        if (i3 > 0) {
            str = decimalFormat.format(BigDecimal.valueOf(e0, 9));
        } else {
            str = "";
        }
        if (z4) {
            i = 2131742526;
        } else {
            i = 2131742624;
        }
        a61 a61Var = this.J;
        if (TextUtils.isEmpty(str)) {
            if (z4) {
                i2 = 2131742518;
            } else {
                i2 = 2131742617;
            }
            V = of6.M0(i2, null);
            z2 = false;
        } else {
            z2 = false;
            V = of6.V(null, null, i, b1d.e(str, true));
        }
        a61Var.i(V, true, true);
        boolean f5 = c.f();
        a61 a61Var2 = this.J;
        if (m0 == null && i3 > 0 && !f5) {
            z3 = true;
        } else {
            z3 = z2;
        }
        a61Var2.setEnabled(z3);
        this.J.setLoading(this.M);
        TextView textView3 = this.G;
        if (k0() <= j) {
            z5 = z2;
        }
        textView3.setEnabled(z5);
        TextView textView4 = this.G;
        if (k0() <= j) {
            f3 = 0.5f;
        }
        textView4.setAlpha(f3);
        ?? r1 = this.I;
        if (f5 && !this.M && b != null) {
            r8 = z2;
        } else {
            r8 = 8;
        }
        r1.setVisibility(r8);
    }

    public final SpannableStringBuilder r0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) of6.M0(2131742774, null));
        spannableStringBuilder.append((CharSequence) " >");
        mo2 mo2Var = new mo2(2131232717, 0);
        float O = ol.O(0.66f);
        mo2Var.r = 0.0f;
        mo2Var.s = O;
        spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new y31(this, (byte) 12), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
    }

    @Override
    public final void b0(bec becVar, View view) {
    }
}
