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
public final class ywc extends FrameLayout implements hqb {
    public static final t43 T = t43.h;
    public int E;
    public final kqb F;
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
    public final twc c;
    public final uuc d;
    public final FrameLayout e;
    public final TextView f;
    public final ri h;
    public ValueAnimator n;
    public hsa r;
    public hsa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ywc(Context context, kqb kqbVar) {
        super(context);
        int i = pqb.Fi;
        this.a = i;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = kqbVar;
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
        addView(linearLayout, que.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(gl.M(1.0f));
        linearLayout.addView(frameLayout, que.r(59, 60, 16));
        this.E = gl.M(59.0f);
        uuc uucVar = new uuc(60, context, true);
        this.d = uucVar;
        uucVar.g();
        frameLayout.addView(uucVar, que.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i2 = pqb.z6;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(gl.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, que.e(-2, 60, 19));
        twc twcVar = new twc(this, context);
        this.c = twcVar;
        nrb.X(twcVar, pqb.G6, kqbVar);
        nrb.D(twcVar, i2, kqbVar);
        twcVar.setHint("0");
        twcVar.setTextSize(1, 44.0f);
        twcVar.setTypeface(gl.o1("fonts/gram.ttf"));
        twcVar.setIncludeFontPadding(false);
        twcVar.setSingleLine(true);
        twcVar.setGravity(21);
        twcVar.setBackground(null);
        twcVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        twcVar.setMinWidth(gl.M(24.0f));
        twcVar.setHorizontallyScrolling(true);
        twcVar.setCursorWidth(3.0f);
        twcVar.setCursorSize(gl.M(48.0f));
        pqb.v0(i, kqbVar);
        nrb.l(twcVar, 30, i, kqbVar);
        nrb.l(twcVar, 36, i, kqbVar);
        jrb K = nrb.K(0.3f, i);
        nrb.n(twcVar, 3, K.a, -1, 2, K.d, kqbVar);
        twcVar.setAllowDrawCursor(true);
        twcVar.setInputType(8194);
        twcVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        twcVar.setImeOptions(33554438);
        linearLayout.addView(twcVar, que.r(-2, 60, 16));
        ri riVar = new ri(context, false, true, false, true, true);
        this.h = riVar;
        riVar.c.m(0.35f, 420L, 3.5f, t43.h);
        riVar.setScaleProperty(0.2f);
        riVar.setAllowCancel(true);
        riVar.getDrawable().c0 = new snc(riVar, (byte) 15);
        riVar.setTextColor(pqb.v0(this.a, kqbVar));
        riVar.setTextSize(gl.M(28.0f));
        riVar.setTypeface(gl.o1("fonts/gram.ttf"));
        riVar.setGravity(3);
        riVar.getDrawable().T = false;
        riVar.c(sc6.M0(2131749279, null), false, true);
        linearLayout.addView(riVar, que.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new ava(this, (byte) 28));
        twcVar.addTextChangedListener(new v02(this, (byte) 1));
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
        hsa hsaVar = this.r;
        if (hsaVar != null) {
            hsaVar.d();
        }
        hsa hsaVar2 = this.s;
        if (hsaVar2 != null) {
            hsaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        uuc uucVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            uucVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            uucVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            uucVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            uucVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = uucVar.getAlpha();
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
            uucVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        uucVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (uucVar.getAlpha() < 0.01f) {
            uucVar.setConversionWobble(f3);
        }
        hsa hsaVar3 = new hsa(new tl4(uucVar.getConversionWobble()));
        isa isaVar = new isa(0.0f);
        isaVar.a(0.3f);
        isaVar.b(180.0f);
        hsaVar3.m = isaVar;
        hsaVar3.f(0.1f);
        hsaVar3.a = (-f3) * 10.0f;
        hsaVar3.b(new h10(this, (byte) 22));
        hsaVar3.h();
        this.s = hsaVar3;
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
        hsa hsaVar4 = new hsa(textView, hsa.s);
        isa isaVar2 = new isa(0.0f);
        isaVar2.a(0.3f);
        isaVar2.b(180.0f);
        hsaVar4.m = isaVar2;
        hsaVar4.a = (-f4) * 10.0f;
        hsaVar4.h();
        this.r = hsaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new c27(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new uwc(this, (byte) 0));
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
        twc twcVar = this.c;
        Editable text = twcVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(twcVar.getHint(), charSequence)) {
                twcVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            vwc vwcVar = (vwc) arrayList.get(i);
            vwcVar.d = f;
            f += vwcVar.a();
            if (text.getSpanStart(vwcVar) >= 0) {
                text.setSpan(vwcVar, text.getSpanStart(vwcVar), text.getSpanEnd(vwcVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = twcVar.getPaint().measureText("0");
            int M2 = gl.M(24.0f);
            float f2 = this.N;
            twcVar.setMinWidth(Math.max(M2, twcVar.getPaddingRight() + twcVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = gl.M(3.0f) + twcVar.getPaddingRight() + twcVar.getPaddingLeft();
            } else {
                M = gl.M(24.0f);
            }
            twcVar.setMinWidth(M);
        }
        twcVar.requestLayout();
        twcVar.invalidate();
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
        b53 b53Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        twc twcVar = this.c;
        ri riVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = pqb.cm;
            } else {
                i3 = pqb.Fi;
            }
            this.a = i3;
            kqb kqbVar = this.F;
            int v0 = pqb.v0(i3, kqbVar);
            if (z) {
                i4 = pqb.cm;
            } else {
                i4 = pqb.Fi;
            }
            nrb.X(textView, i4, kqbVar);
            riVar.c.v(v0, z2);
            riVar.invalidate();
            nrb.v(twcVar, this.a, kqbVar);
            nrb.l(twcVar, 36, this.a, kqbVar);
            if (z) {
                i5 = pqb.cm;
            } else {
                i5 = pqb.Fi;
            }
            jrb K = nrb.K(0.3f, i5);
            nrb.n(twcVar, 3, K.a, -1, 2, K.d, kqbVar);
        }
        TL_wallet.currencyRate j = b53Var.j();
        String g = b53Var.g();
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
            i = gl.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = gl.M(8.0f);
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
            g = sc6.M0(2131749279, null);
        } else if (!z3) {
            g = str;
        }
        riVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) riVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = gl.M(4.0f);
        }
        layoutParams.leftMargin = M;
        riVar.setLayoutParams(layoutParams);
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
        f(twcVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        uuc uucVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - uucVar.getLeft()) - (uucVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(ck9.e(uucVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - uucVar.getTop(), f3) - (gl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ri riVar = this.h;
        int visibility = riVar.getVisibility();
        twc twcVar = this.c;
        if (visibility == 8) {
            right = twcVar.getRight();
        } else {
            right = riVar.getRight();
        }
        float left = (1.0f - f2) * (width - ((twcVar.getLeft() + right) / 2.0f));
        twcVar.setTranslationX(left);
        riVar.setTranslationX(left);
        twcVar.setAlpha(f2);
        riVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        uucVar.setEnabled(z2);
        uucVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywc.f(android.text.Editable):void");
    }

    public hn getCurrencyView() {
        return this.h;
    }

    public uuc getDiamondView() {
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
        twc twcVar = this.c;
        int baseline = twcVar.getBaseline() + twcVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        ri riVar = this.h;
        riVar.setTranslationY((baseline - riVar.getTop()) - riVar.getBaseline());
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
        ri riVar;
        twc twcVar = this.c;
        if (twcVar != null) {
            try {
                int v0 = pqb.v0(this.a, this.F);
                twcVar.setCursorColor(v0);
                twcVar.setHandlesColor(v0);
                if (this.G && (riVar = this.h) != null) {
                    riVar.c.v(v0, false);
                    riVar.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
