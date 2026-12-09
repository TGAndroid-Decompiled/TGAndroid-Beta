package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class z2d extends FrameLayout implements fwb {
    public static final t63 T = t63.h;
    public int E;
    public final iwb F;
    public final boolean G;
    public final ArrayList H;
    public ValueAnimator I;
    public float J;
    public float K;
    public String L;
    public final ArrayList M;
    public float N;
    public float O;
    public float P;
    public String Q;
    public String R;
    public boolean S;
    public int a;
    public final LinearLayout b;
    public final v2d c;
    public final v0d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public fya r;
    public fya s;
    public boolean w;
    public boolean x;
    public boolean y;

    public z2d(int i, iwb iwbVar, Context context) {
        super(context);
        int i2 = nwb.Di;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = iwbVar;
        this.G = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, k1f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, k1f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        v0d v0dVar = new v0d(60, context, true);
        this.d = v0dVar;
        v0dVar.g();
        frameLayout.addView(v0dVar, k1f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = nwb.z6;
        lxb.X(textView, i3, iwbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, k1f.e(-2, 60, 19));
        v2d v2dVar = new v2d(this, context);
        this.c = v2dVar;
        lxb.X(v2dVar, nwb.G6, iwbVar);
        lxb.D(v2dVar, i3, iwbVar);
        v2dVar.setHint("0");
        v2dVar.setTextSize(1, 44.0f);
        v2dVar.setTypeface(bm.q1("fonts/gram.ttf"));
        v2dVar.setIncludeFontPadding(false);
        v2dVar.setSingleLine(true);
        v2dVar.setGravity(21);
        v2dVar.setBackground(null);
        v2dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        v2dVar.setMinWidth(bm.M(24.0f));
        v2dVar.setHorizontallyScrolling(true);
        v2dVar.setCursorWidth(3.0f);
        v2dVar.setCursorSize(bm.M(48.0f));
        nwb.w0(i2, iwbVar);
        lxb.l(v2dVar, 30, i2, iwbVar);
        lxb.l(v2dVar, 36, i2, iwbVar);
        hxb K = lxb.K(0.3f, i2);
        lxb.n(v2dVar, 3, K.a, -1, 2, K.d, iwbVar);
        v2dVar.setAllowDrawCursor(true);
        v2dVar.setInputType(8194);
        v2dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        v2dVar.setImeOptions(33554438);
        linearLayout.addView(v2dVar, k1f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, t63.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new e2d(mjVar, (byte) 2);
        mjVar.setTextColor(nwb.w0(this.a, iwbVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.q1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(kh6.M0(2131749271, null), false, true);
        linearLayout.addView(mjVar, k1f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new s0d(this, (byte) 2));
        v2dVar.addTextChangedListener(new d22(this, (byte) 1));
    }

    public final void a(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        fya fyaVar = this.r;
        if (fyaVar != null) {
            fyaVar.d();
        }
        fya fyaVar2 = this.s;
        if (fyaVar2 != null) {
            fyaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        v0d v0dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            v0dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            v0dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            v0dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            v0dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = v0dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        if (this.x) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (this.y) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (alpha > 0.0f || f > 0.0f) {
            v0dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        v0dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (v0dVar.getAlpha() < 0.01f) {
            v0dVar.setConversionWobble(f3);
        }
        fya fyaVar3 = new fya(new fo4(v0dVar.getConversionWobble()));
        gya gyaVar = new gya(0.0f);
        gyaVar.a(0.3f);
        gyaVar.b(180.0f);
        fyaVar3.m = gyaVar;
        fyaVar3.f(0.1f);
        fyaVar3.a = (-f3) * 10.0f;
        fyaVar3.b(new q20(this, (byte) 21));
        fyaVar3.h();
        this.s = fyaVar3;
        if (this.x) {
            f4 = 18.0f;
        } else {
            f4 = -18.0f;
        }
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        fya fyaVar4 = new fya(textView, fya.s);
        gya gyaVar2 = new gya(0.0f);
        gyaVar2.a(0.3f);
        gyaVar2.b(180.0f);
        fyaVar4.m = gyaVar2;
        fyaVar4.a = (-f4) * 10.0f;
        fyaVar4.h();
        this.r = fyaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new r67(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new mvc(this, (byte) 8));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
            this.J = 1.0f;
            c();
        }
    }

    public final void c() {
        int M;
        CharSequence charSequence;
        v2d v2dVar = this.c;
        Editable text = v2dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(v2dVar.getHint(), charSequence)) {
                v2dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            w2d w2dVar = (w2d) arrayList.get(i);
            w2dVar.d = f;
            f += w2dVar.a();
            if (text.getSpanStart(w2dVar) >= 0) {
                text.setSpan(w2dVar, text.getSpanStart(w2dVar), text.getSpanEnd(w2dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = v2dVar.getPaint().measureText("0");
            int M2 = bm.M(24.0f);
            float f2 = this.N;
            v2dVar.setMinWidth(Math.max(M2, v2dVar.getPaddingRight() + v2dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = bm.M(3.0f) + v2dVar.getPaddingRight() + v2dVar.getPaddingLeft();
            } else {
                M = bm.M(24.0f);
            }
            v2dVar.setMinWidth(M);
        }
        v2dVar.requestLayout();
        v2dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_wallet.currencyRate currencyrate;
        int i;
        int i2;
        boolean z6;
        int M;
        TL_wallet.currencyRate currencyrate2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        b73 b73Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        v2d v2dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = nwb.am;
            } else {
                i3 = nwb.Di;
            }
            this.a = i3;
            iwb iwbVar = this.F;
            int w0 = nwb.w0(i3, iwbVar);
            if (z) {
                i4 = nwb.am;
            } else {
                i4 = nwb.Di;
            }
            lxb.X(textView, i4, iwbVar);
            mjVar.c.v(w0, z2);
            mjVar.invalidate();
            lxb.v(v2dVar, this.a, iwbVar);
            lxb.l(v2dVar, 36, this.a, iwbVar);
            if (z) {
                i5 = nwb.am;
            } else {
                i5 = nwb.Di;
            }
            hxb K = lxb.K(0.3f, i5);
            lxb.n(v2dVar, 3, K.a, -1, 2, K.d, iwbVar);
        }
        TL_wallet.currencyRate j = b73Var.j();
        String g = b73Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        if (j != null && !TextUtils.isEmpty(j.symbol)) {
            str = j.symbol;
        } else if (equals) {
            str = "$";
        } else {
            str = g;
        }
        if (z && (j == null ? equals : j.symbolLeft)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (j != null && j.spaceBetween) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.x == z && this.y == z3 && (!z3 || TextUtils.equals(textView.getText(), str))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z3) {
            textView.setText(str);
            currencyrate = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str));
            textView.requestLayout();
        } else {
            currencyrate = j;
        }
        this.x = z;
        this.y = z3;
        if (!z) {
            i = bm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = bm.M(8.0f);
            } else {
                i2 = 0;
            }
            i = ceil + i2;
        } else {
            i = 0;
        }
        this.E = i;
        if (z5 || !this.w) {
            if (z2 && z5) {
                z6 = true;
            } else {
                z6 = false;
            }
            a(z6);
        }
        this.w = true;
        if (!z) {
            g = kh6.M0(2131749271, null);
        } else if (!z3) {
            g = str;
        }
        mjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mjVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = bm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        mjVar.setLayoutParams(layoutParams);
        if (z && currencyrate != null) {
            currencyrate2 = currencyrate;
            str2 = currencyrate2.thousandsSeparator;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            currencyrate2 = currencyrate;
            str2 = ",";
        }
        if (z && currencyrate2 != null && !TextUtils.isEmpty(currencyrate2.decimalSeparator)) {
            str3 = currencyrate2.decimalSeparator;
        } else {
            str3 = ".";
        }
        if (TextUtils.equals(this.Q, str2) && TextUtils.equals(this.R, str3)) {
            return;
        }
        b();
        this.Q = str2;
        this.R = str3;
        f(v2dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        v0d v0dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - v0dVar.getLeft()) - (v0dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(op9.e(v0dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - v0dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        v2d v2dVar = this.c;
        if (visibility == 8) {
            right = v2dVar.getRight();
        } else {
            right = mjVar.getRight();
        }
        float A = (1.0f - f2) * lu2.A(v2dVar.getLeft(), right, 2.0f, width);
        v2dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        v2dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        v0dVar.setEnabled(z2);
        v0dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2d.f(android.text.Editable):void");
    }

    public io getCurrencyView() {
        return this.h;
    }

    public v0d getDiamondView() {
        return this.d;
    }

    public EditTextBoldCursor getEditText() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        b();
        a(false);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        v2d v2dVar = this.c;
        int baseline = v2dVar.getBaseline() + v2dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        mj mjVar = this.h;
        mjVar.setTranslationY((baseline - mjVar.getTop()) - mjVar.getBaseline());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(0, makeMeasureSpec);
        float min = Math.min(1.0f, getMeasuredWidth() / Math.max(1, linearLayout.getMeasuredWidth()));
        linearLayout.setPivotX(linearLayout.getMeasuredWidth() / 2.0f);
        linearLayout.setPivotY(linearLayout.getMeasuredHeight() / 2.0f);
        linearLayout.setScaleX(min);
        linearLayout.setScaleY(min);
    }

    public void setAmountText(String str) {
        this.S = true;
        try {
            this.c.setText(str);
        } finally {
            this.S = false;
        }
    }

    public void setScaleProperty(float f) {
        this.P = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override
    public final void updateColors() {
        mj mjVar;
        v2d v2dVar = this.c;
        if (v2dVar != null) {
            try {
                int w0 = nwb.w0(this.a, this.F);
                v2dVar.setCursorColor(w0);
                v2dVar.setHandlesColor(w0);
                if (this.G && (mjVar = this.h) != null) {
                    mjVar.c.v(w0, false);
                    mjVar.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
