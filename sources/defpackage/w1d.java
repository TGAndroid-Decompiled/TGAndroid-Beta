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
public final class w1d extends FrameLayout implements evb {
    public static final j63 T = j63.h;
    public int E;
    public final hvb F;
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
    public final s1d c;
    public final vzc d;
    public final FrameLayout e;
    public final TextView f;
    public final aj h;
    public ValueAnimator n;
    public axa r;
    public axa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public w1d(int i, hvb hvbVar, Context context) {
        super(context);
        int i2 = lvb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = hvbVar;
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
        addView(linearLayout, j0f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(pl.M(1.0f));
        linearLayout.addView(frameLayout, j0f.r(59, 60, 16));
        this.E = pl.M(59.0f);
        vzc vzcVar = new vzc(60, context, true);
        this.d = vzcVar;
        vzcVar.g();
        frameLayout.addView(vzcVar, j0f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = lvb.z6;
        jwb.X(textView, i3, hvbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(pl.p1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, j0f.e(-2, 60, 19));
        s1d s1dVar = new s1d(this, context);
        this.c = s1dVar;
        jwb.X(s1dVar, lvb.G6, hvbVar);
        jwb.D(s1dVar, i3, hvbVar);
        s1dVar.setHint("0");
        s1dVar.setTextSize(1, 44.0f);
        s1dVar.setTypeface(pl.p1("fonts/gram.ttf"));
        s1dVar.setIncludeFontPadding(false);
        s1dVar.setSingleLine(true);
        s1dVar.setGravity(21);
        s1dVar.setBackground(null);
        s1dVar.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        s1dVar.setMinWidth(pl.M(24.0f));
        s1dVar.setHorizontallyScrolling(true);
        s1dVar.setCursorWidth(3.0f);
        s1dVar.setCursorSize(pl.M(48.0f));
        lvb.v0(i2, hvbVar);
        jwb.l(s1dVar, 30, i2, hvbVar);
        jwb.l(s1dVar, 36, i2, hvbVar);
        fwb K = jwb.K(0.3f, i2);
        jwb.n(s1dVar, 3, K.a, -1, 2, K.d, hvbVar);
        s1dVar.setAllowDrawCursor(true);
        s1dVar.setInputType(8194);
        s1dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        s1dVar.setImeOptions(33554438);
        linearLayout.addView(s1dVar, j0f.r(-2, 60, 16));
        aj ajVar = new aj(context, false, true, false, true, true);
        this.h = ajVar;
        ajVar.c.m(0.35f, 420L, 3.5f, j63.h);
        ajVar.setScaleProperty(0.2f);
        ajVar.setAllowCancel(true);
        ajVar.getDrawable().c0 = new nnc(ajVar, (byte) 26);
        ajVar.setTextColor(lvb.v0(this.a, hvbVar));
        ajVar.setTextSize(pl.M(28.0f));
        ajVar.setTypeface(pl.p1("fonts/gram.ttf"));
        ajVar.setGravity(3);
        ajVar.getDrawable().T = false;
        ajVar.c(ag6.M0(2131749279, null), false, true);
        linearLayout.addView(ajVar, j0f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new dya(this, (byte) 29));
        s1dVar.addTextChangedListener(new u12(this, (byte) 1));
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
        axa axaVar = this.r;
        if (axaVar != null) {
            axaVar.d();
        }
        axa axaVar2 = this.s;
        if (axaVar2 != null) {
            axaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        vzc vzcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            vzcVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            vzcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            vzcVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            vzcVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = vzcVar.getAlpha();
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
            vzcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        vzcVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (vzcVar.getAlpha() < 0.01f) {
            vzcVar.setConversionWobble(f3);
        }
        axa axaVar3 = new axa(new zn4(vzcVar.getConversionWobble()));
        bxa bxaVar = new bxa(0.0f);
        bxaVar.a(0.3f);
        bxaVar.b(180.0f);
        axaVar3.m = bxaVar;
        axaVar3.f(0.1f);
        axaVar3.a = (-f3) * 10.0f;
        axaVar3.b(new g20(this, (byte) 21));
        axaVar3.h();
        this.s = axaVar3;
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
        axa axaVar4 = new axa(textView, axa.s);
        bxa bxaVar2 = new bxa(0.0f);
        bxaVar2.a(0.3f);
        bxaVar2.b(180.0f);
        axaVar4.m = bxaVar2;
        axaVar4.a = (-f4) * 10.0f;
        axaVar4.h();
        this.r = axaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new h57(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new qwc(this, (byte) 6));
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
        s1d s1dVar = this.c;
        Editable text = s1dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(s1dVar.getHint(), charSequence)) {
                s1dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            t1d t1dVar = (t1d) arrayList.get(i);
            t1dVar.d = f;
            f += t1dVar.a();
            if (text.getSpanStart(t1dVar) >= 0) {
                text.setSpan(t1dVar, text.getSpanStart(t1dVar), text.getSpanEnd(t1dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = s1dVar.getPaint().measureText("0");
            int M2 = pl.M(24.0f);
            float f2 = this.N;
            s1dVar.setMinWidth(Math.max(M2, s1dVar.getPaddingRight() + s1dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = pl.M(3.0f) + s1dVar.getPaddingRight() + s1dVar.getPaddingLeft();
            } else {
                M = pl.M(24.0f);
            }
            s1dVar.setMinWidth(M);
        }
        s1dVar.requestLayout();
        s1dVar.invalidate();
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
        r63 r63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        s1d s1dVar = this.c;
        aj ajVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = lvb.cm;
            } else {
                i3 = lvb.Fi;
            }
            this.a = i3;
            hvb hvbVar = this.F;
            int v0 = lvb.v0(i3, hvbVar);
            if (z) {
                i4 = lvb.cm;
            } else {
                i4 = lvb.Fi;
            }
            jwb.X(textView, i4, hvbVar);
            ajVar.c.v(v0, z2);
            ajVar.invalidate();
            jwb.v(s1dVar, this.a, hvbVar);
            jwb.l(s1dVar, 36, this.a, hvbVar);
            if (z) {
                i5 = lvb.cm;
            } else {
                i5 = lvb.Fi;
            }
            fwb K = jwb.K(0.3f, i5);
            jwb.n(s1dVar, 3, K.a, -1, 2, K.d, hvbVar);
        }
        TL_wallet.currencyRate j = r63Var.j();
        String g = r63Var.g();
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
            i = pl.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = pl.M(8.0f);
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
            g = ag6.M0(2131749279, null);
        } else if (!z3) {
            g = str;
        }
        ajVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ajVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = pl.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ajVar.setLayoutParams(layoutParams);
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
        f(s1dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        vzc vzcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - vzcVar.getLeft()) - (vzcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(io9.e(vzcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - vzcVar.getTop(), f3) - (pl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        aj ajVar = this.h;
        int visibility = ajVar.getVisibility();
        s1d s1dVar = this.c;
        if (visibility == 8) {
            right = s1dVar.getRight();
        } else {
            right = ajVar.getRight();
        }
        float A = (1.0f - f2) * zt2.A(s1dVar.getLeft(), right, 2.0f, width);
        s1dVar.setTranslationX(A);
        ajVar.setTranslationX(A);
        s1dVar.setAlpha(f2);
        ajVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        vzcVar.setEnabled(z2);
        vzcVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1d.f(android.text.Editable):void");
    }

    public vn getCurrencyView() {
        return this.h;
    }

    public vzc getDiamondView() {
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
        s1d s1dVar = this.c;
        int baseline = s1dVar.getBaseline() + s1dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        aj ajVar = this.h;
        ajVar.setTranslationY((baseline - ajVar.getTop()) - ajVar.getBaseline());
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
        aj ajVar;
        s1d s1dVar = this.c;
        if (s1dVar != null) {
            try {
                int v0 = lvb.v0(this.a, this.F);
                s1dVar.setCursorColor(v0);
                s1dVar.setHandlesColor(v0);
                if (this.G && (ajVar = this.h) != null) {
                    ajVar.c.v(v0, false);
                    ajVar.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
