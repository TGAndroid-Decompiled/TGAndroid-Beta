package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class yx8 extends Dialog {
    public final RectF E;
    public final k05 F;
    public final ll0 G;
    public Bitmap H;
    public lr5 I;
    public float J;
    public float K;
    public boolean L;
    public final zm3 M;
    public final RectF N;
    public final RectF O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Runnable V;
    public final int[] W;
    public final e a;
    public final pu8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final wx8 h;
    public final xx8 n;
    public final auc r;
    public final tvc s;
    public final ot8 w;
    public final TextView x;
    public final Paint y;

    public yx8(final e eVar, pu8 pu8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        k05 k05Var = new k05();
        this.F = k05Var;
        this.I = lr5.e;
        this.M = new zm3((byte) 7);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = pu8Var;
        boolean z = user != null && user.id == pdc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !ce7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        int[] iArr = new int[2];
        pu8Var.getLocationOnScreen(iArr);
        rectF.set(pu8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        gl.T(getWindow());
        wx8 wx8Var = new wx8(this, getContext());
        this.h = wx8Var;
        xx8 xx8Var = new xx8(this, getContext());
        this.n = xx8Var;
        xx8Var.setAlpha(0.0f);
        wx8Var.addView(xx8Var, que.c(-1.0f, -1));
        wx8Var.setClipChildren(false);
        wx8Var.setClipToPadding(false);
        wx8Var.setOnClickListener(new up8(this, (byte) 3));
        t08 t08Var = new t08(this, (byte) 21);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(wx8Var, t08Var);
        auc aucVar = new auc(getContext());
        this.r = aucVar;
        aucVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = cec.r(user);
        Locale locale = Locale.ROOT;
        aucVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            aucVar.setCardNumber(auc.d(cardVar.address.toUpperCase(locale)));
        }
        aucVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.C(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            aucVar.P.c(q, false, true);
        }
        aucVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final yx8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a88 a88Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                yx8 yx8Var = this.b;
                switch (b) {
                    case 0:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                otc.K0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), yx8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = yx8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!yx8Var.c) {
                                    a88Var = null;
                                } else {
                                    a88Var = new a88(yx8Var, eVar2, cardVar2, (byte) 18);
                                }
                                otc.L0(context, currentAccount2, str, false, a88Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                yx8Var.V = new ju8(eVar2, (byte) 22);
                            } else if (yx8Var.d) {
                                yx8Var.V = new ju8(eVar2, (byte) 23);
                            } else if (yx8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                yx8Var.V = new sx8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            yx8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        aucVar.setOnClickListener(new x00((byte) 1));
        aucVar.setAlpha(0.0f);
        wx8Var.addView(aucVar, que.c(-2.0f, -2));
        tvc tvcVar = new tvc(eVar, aucVar, null, cardVar);
        this.s = tvcVar;
        wx8Var.addView(tvcVar, que.c(-1.0f, -1));
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.G = ll0Var;
        ll0Var.h = new plc(wx8Var);
        ll0Var.i = wx8Var;
        ot8 ot8Var = new ot8(getContext());
        this.w = ot8Var;
        jl0 c = ll0Var.c(ot8Var, new cl0(pqb.d6, eVar.getResourceProvider()), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        ot8Var.setBackground(c);
        g1f.b(ot8Var, 0.02f, 1.2f);
        d51 d51Var = new d51(eVar.getResourceProvider(), getContext(), true);
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        d51Var.setRoundRadius(19);
        CharSequence M0 = sc6.M0(z ? 2131742684 : z2 ? 2131742640 : 2131749022, null);
        if (!z2) {
            d51Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            fn2 fn2Var = new fn2(2131231963, 0);
            fn2Var.c(gl.M(20.0f));
            fn2Var.y = -1;
            append.setSpan(fn2Var, 0, 1, 33);
            d51Var.i(append, false, true);
        }
        d51Var.setStateListAnimator(null);
        ot8Var.addView(d51Var, que.e(-2, -1, 17));
        ot8Var.setContentDescription(M0);
        ot8Var.setOnClickListener(new View.OnClickListener(this) {
            public final yx8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                a88 a88Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                yx8 yx8Var = this.b;
                switch (b) {
                    case 0:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                otc.K0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), yx8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = yx8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!yx8Var.c) {
                                    a88Var = null;
                                } else {
                                    a88Var = new a88(yx8Var, eVar2, cardVar2, (byte) 18);
                                }
                                otc.L0(context, currentAccount2, str, false, a88Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                yx8Var.V = new ju8(eVar2, (byte) 22);
                            } else if (yx8Var.d) {
                                yx8Var.V = new ju8(eVar2, (byte) 23);
                            } else if (yx8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                yx8Var.V = new sx8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            yx8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        ot8Var.setAlpha(0.0f);
        ot8Var.setVisibility(c() ? 0 : 8);
        wx8Var.addView(ot8Var, que.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(sc6.M0(2131742666, null));
        } else if (user != null) {
            String k = cec.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = sc6.a0(null, null, 2131742668, k);
            } else {
                a0 = sc6.a0(null, null, 2131742669, k, c.p("Grams", auc.e(cardVar.balance).toString(), 2131749253).toString().replace(' ', (char) 160));
            }
            textView.setText(jh5.b(a0, textView.getPaint()));
        }
        textView.setVisibility(user == null ? 8 : 0);
        wx8Var.addView(textView, que.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.U) {
                return;
            }
            this.U = true;
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        auc aucVar = this.r;
        aucVar.getClass();
        aucVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new tx8(this, (byte) 1));
        this.P.addListener(new t7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (!this.T) {
            this.T = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.F.a(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                gl.d3(runnable);
            }
        }
    }

    public final boolean c() {
        if (!this.c && !this.d && !this.e) {
            return false;
        }
        return true;
    }

    public final void d() {
        int i;
        boolean o = pqb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            wx8 wx8Var = this.h;
            if (wx8Var.getWidth() > 0 && wx8Var.getHeight() > 0) {
                o = gl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) wx8Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) wx8Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(pqb.p1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.T && !this.S) {
            this.S = true;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.J != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = t43.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = t43.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        auc aucVar = this.r;
        float width = aucVar.getWidth();
        float height = aucVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = gl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float S12 = gl.S1(centerX, aucVar.getLeft() + f5, f);
        float S13 = gl.S1((f4 * interpolation) + (f3 - (f4 / 2.0f)), aucVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - S12;
        float f10 = f3 - S13;
        float S14 = gl.S1((((sin * f10) + (cos * f9)) / S1) + f5, f5, interpolation2);
        float S15 = gl.S1((((cos * f10) + ((-sin) * f9)) / S1) + f6, f6, interpolation2);
        float f11 = S14 - f5;
        float f12 = S15 - f6;
        aucVar.setPivotX(S14);
        aucVar.setPivotY(S15);
        aucVar.setScaleX(S1);
        aucVar.setScaleY(S1);
        aucVar.setRotation(f8);
        aucVar.setRotationX(35.0f * f7);
        aucVar.setTranslationX((((cos * f11) - (sin * f12)) * S1) + ((S12 - aucVar.getLeft()) - S14));
        aucVar.setTranslationY(dp1.g(cos, f12, sin * f11, S1, (S13 - aucVar.getTop()) - S15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        aucVar.setAlpha(f2);
        aucVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        ot8 ot8Var = this.w;
        ot8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-gl.M(8.0f)) * f13);
        ot8Var.setTranslationY(gl.M(16.0f) * f13);
        ot8Var.setScaleX(gl.S1(0.8f, 1.0f, interpolation2));
        ot8Var.setScaleY(gl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        wx8 wx8Var = this.h;
        setContentView(wx8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        wx8Var.setSystemUiVisibility(1792);
        gl.k3(wx8Var, !pqb.I.o());
        gl.o3(window, !pqb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        ww9.d(new jl8(this, (byte) 5));
        super.show();
        WeakHashMap weakHashMap = zjc.a;
        pjc.c(this.h);
    }
}
