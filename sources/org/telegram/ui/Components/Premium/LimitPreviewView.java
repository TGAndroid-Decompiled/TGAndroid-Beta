package org.telegram.ui.Components.Premium;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.RelativeSizeSpan;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public class LimitPreviewView extends LinearLayout implements tie {
    public static final int s0 = 0;
    public ViewGroup H;
    public ot8 I;
    public int J;
    public boolean K;
    public boolean L;
    public final fq0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final vo R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final wie W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final oa6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public pa6 i0;
    public final lm3 j0;
    public final lm3 k0;
    public boolean l0;
    public ValueAnimator m0;
    public int n;
    public boolean n0;
    public Runnable o0;
    public boolean p0;
    public int q0;
    public final int r;
    public boolean r0;
    public float s;
    public final vo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, wie wieVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = wieVar;
        this.a = trh.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, nm.M(16.0f), 0, 0);
            oa6 oa6Var = new oa6(this, context);
            this.e = oa6Var;
            j(i2, false);
            oa6Var.setPadding(nm.M(19.0f), nm.M(6.0f), nm.M(19.0f), nm.M(14.0f));
            addView(oa6Var, nqh.p(-2, -2, 0.0f, 3));
        }
        lm3 lm3Var = new lm3(this, context, true);
        this.j0 = lm3Var;
        vo voVar = new vo(context, false, false, false);
        this.R = voVar;
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        voVar.setText(ki6.M0(2131748620, null));
        voVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(nm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        cke.X(textView, aje.A6, wieVar);
        if (ki6.a0) {
            lm3Var.addView(voVar, nqh.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            lm3Var.addView(textView, nqh.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            lm3Var.addView(voVar, nqh.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            lm3Var.addView(textView, nqh.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        lm3 lm3Var2 = new lm3(this, context, false);
        this.k0 = lm3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(nm.o());
        textView2.setText(ki6.M0(2131748618, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        vo voVar2 = new vo(context, false, false, false);
        this.w = voVar2;
        voVar2.setTextSize(nm.M(14.0f));
        voVar2.setTypeface(nm.o());
        voVar2.setText(String.format("%d", Integer.valueOf(i3)));
        voVar2.setGravity(21);
        setPremiumCountColor(true);
        if (ki6.a0) {
            lm3Var2.addView(textView2, nqh.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            lm3Var2.addView(voVar2, nqh.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            lm3Var2.addView(textView2, nqh.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            lm3Var2.addView(voVar2, nqh.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        fq0 fq0Var = new fq0(this, context, wieVar);
        this.M = fq0Var;
        fq0Var.addView(lm3Var, nqh.c(30.0f, -1));
        fq0Var.addView(lm3Var2, nqh.c(30.0f, -1));
        addView(fq0Var, nqh.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        int i;
        int M;
        if (f >= 1.0f) {
            i = this.M.getMeasuredWidth();
        } else {
            i = 0;
        }
        this.n = i;
        float M2 = nm.M(14.0f);
        oa6 oa6Var = this.e;
        oa6Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (oa6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - oa6Var.getMeasuredWidth(), M2));
        if (oa6Var.s != f) {
            oa6Var.s = f;
            oa6Var.w = true;
            oa6Var.invalidate();
        }
        oa6Var.setPivotX(oa6Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.r0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = aje.u0(aje.A6, this.W);
        }
        this.R.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.p0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = aje.u0(aje.A6, this.W);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(aje.u0(i, this.W));
    }

    public final void d(oqc oqcVar, final oqc oqcVar2) {
        boolean z;
        nm.r(this.o0);
        this.o0 = null;
        int i = aje.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = oqcVar.level;
        int i3 = oqcVar2.level;
        fq0 fq0Var = this.M;
        vo voVar = this.w;
        vo voVar2 = this.R;
        if (i2 == i3) {
            long j = oqcVar2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                voVar2.setText("");
                voVar.setText(ki6.M0(2131744626, null));
                setRatingPaintColorKey(aje.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                long j2 = oqcVar2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(i3 - 1)));
                    voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar2.level)));
                } else {
                    long j3 = oqcVar2.current_level_stars;
                    this.a = trh.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar2.level)));
                    voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) oqcVar2.stars, (int) oqcVar2.next_level_stars);
        } else if (i3 > i2) {
            if (oqcVar.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = voVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            voVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(h63Var).start();
            i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
            Runnable runnable = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    oqc oqcVar3 = oqcVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(oqcVar3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(oqcVar3);
                            return;
                    }
                }
            };
            this.o0 = runnable;
            nm.i3(runnable, 600L);
        } else if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (oqcVar.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = voVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            h63 h63Var2 = h63.h;
            duration2.setInterpolator(h63Var2).start();
            voVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(h63Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
            Runnable runnable2 = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    oqc oqcVar3 = oqcVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(oqcVar3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(oqcVar3);
                            return;
                    }
                }
            };
            this.o0 = runnable2;
            nm.i3(runnable2, 600L);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.I == null) {
            boolean z = this.f;
            float f = this.h;
            if (z) {
                float f2 = f + 0.016f;
                this.h = f2;
                if (f2 > 3.0f) {
                    this.f = false;
                }
            } else {
                float f3 = f - 0.016f;
                this.h = f3;
                if (f3 < 1.0f) {
                    this.f = true;
                }
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final boolean e() {
        if (this.i0 != null) {
            return true;
        }
        return false;
    }

    public final void f(oqc oqcVar) {
        boolean z;
        this.o0 = null;
        if (!isAttachedToWindow()) {
            return;
        }
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.P = false;
        setRatingPaintColorKey(aje.xi);
        long j = oqcVar.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vo voVar = this.w;
        vo voVar2 = this.R;
        if (i <= 0) {
            this.a = 0.0f;
            voVar2.setText("");
            voVar.setText(ki6.M0(2131744626, null));
            setRatingPaintColorKey(aje.fk);
            this.P = true;
        } else {
            long j2 = oqcVar.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level - 1)));
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
            } else {
                long j3 = oqcVar.current_level_stars;
                z = false;
                this.a = trh.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level + 1)));
                setArrowX(0.0f);
                oa6 oa6Var = this.e;
                oa6Var.setScaleX(0.6f);
                oa6Var.setScaleY(0.6f);
                oa6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(h63Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        oa6 oa6Var2 = this.e;
        oa6Var2.setScaleX(0.6f);
        oa6Var2.setScaleY(0.6f);
        oa6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        h63 h63Var2 = h63.h;
        duration2.setInterpolator(h63Var2).start();
        voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(h63Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
    }

    public final void g(oqc oqcVar) {
        boolean z;
        this.o0 = null;
        if (!isAttachedToWindow()) {
            return;
        }
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.P = false;
        setRatingPaintColorKey(aje.xi);
        long j = oqcVar.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vo voVar = this.w;
        vo voVar2 = this.R;
        if (i <= 0) {
            this.a = 0.5f;
            voVar2.setText("");
            voVar.setText(ki6.M0(2131744626, null));
            setRatingPaintColorKey(aje.fk);
            this.P = true;
        } else {
            long j2 = oqcVar.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level - 1)));
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
            } else {
                long j3 = oqcVar.current_level_stars;
                z = false;
                this.a = trh.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level + 1)));
                setArrowX(1.0f);
                oa6 oa6Var = this.e;
                oa6Var.setScaleX(0.6f);
                oa6Var.setScaleY(0.6f);
                oa6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(h63Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        oa6 oa6Var2 = this.e;
        oa6Var2.setScaleX(0.6f);
        oa6Var2.setScaleY(0.6f);
        oa6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        h63 h63Var2 = h63.h;
        duration2.setInterpolator(h63Var2).start();
        voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(h63Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
    }

    public final void h(ahd ahdVar, boolean z) {
        int i;
        int i2 = ahdVar.current_level_boosts;
        int i3 = ahdVar.boosts;
        vo voVar = this.R;
        vo voVar2 = this.w;
        if ((i2 == i3 && z) || (i = ahdVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            voVar.setText(ki6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ahdVar.level - 1)));
            voVar2.setText(ki6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ahdVar.level)));
        } else {
            this.a = trh.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            voVar.setText(ki6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ahdVar.level)));
            voVar2.setText(ki6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ahdVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) voVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(ahdVar.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        String E;
        String E2;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new so2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = ki6.S(null, i);
        } else {
            E = ki6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = ki6.S(null, i2);
        } else {
            E2 = ki6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new yl((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        oa6 oa6Var = this.e;
        oa6Var.f = spannableStringBuilder;
        oa6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        so2 so2Var;
        char c;
        if (i < 0) {
            so2Var = new so2(2131232890, 0);
        } else {
            so2Var = new so2(this.r, 0);
            float f = this.s;
            so2Var.L = f;
            so2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(so2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) ki6.E(i, ','));
        }
        oa6 oa6Var = this.e;
        if (!z) {
            oa6Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = oa6Var.f;
            oa6Var.f = spannableStringBuilder;
            TextPaint textPaint = oa6Var.c;
            ArrayList arrayList = oa6Var.h;
            if (oa6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(oa6Var.f);
                int i2 = 0;
                for (int length = oa6Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != oa6Var.f.charAt(length) && Character.isDigit(oa6Var.f.charAt(length))) {
                        na6 na6Var = new na6();
                        arrayList.add(na6Var);
                        na6Var.e = oa6Var.d.getSecondaryHorizontal(length);
                        na6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) oa6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = na6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(oa6Var.f.charAt(length)), textPaint, (int) oa6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new a03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                oa6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, nm.M(12.0f) + ((int) oa6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    oa6Var.r = true;
                    na6 na6Var2 = (na6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    na6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new la6(oa6Var, na6Var2, (byte) 0));
                    na6Var2.f.addListener(new ma6(oa6Var, na6Var2, (byte) 1));
                    na6Var2.f.setInterpolator(h63.g);
                    na6Var2.f.setDuration(250L);
                    na6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    na6Var2.f.start();
                }
            }
        }
        oa6Var.requestLayout();
    }

    public final void k(jqc jqcVar, long j, jqc jqcVar2) {
        this.Q = true;
        setRatingPaintColorKey(aje.xi);
        this.a = nm.B1((float) j, (float) jqcVar.upgrade_stars, (float) jqcVar2.upgrade_stars);
        this.R.setText(ki6.H(',', "Stars", (int) jqcVar.upgrade_stars));
        String H = ki6.H(',', "Stars", (int) jqcVar2.upgrade_stars);
        vo voVar = this.w;
        voVar.setText(H);
        ((FrameLayout.LayoutParams) voVar.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        j((int) j, false);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    @Override
    public final void onLayout(boolean r29, int r30, int r31, int r32, int r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.Premium.LimitPreviewView.onLayout(boolean, int, int, int, int):void");
    }

    public void setBagePosition(float f) {
        this.y = trh.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(pa6 pa6Var) {
        this.i0 = pa6Var;
    }

    public void setHideNegativeValues(boolean z) {
        this.l0 = z;
    }

    public void setIconScale(float f) {
        this.s = f;
    }

    public void setParentViewForGradien(ViewGroup viewGroup) {
        this.H = viewGroup;
    }

    public void setStarRating(oqc oqcVar) {
        this.P = false;
        setRatingPaintColorKey(aje.xi);
        long j = oqcVar.current_level_stars;
        long j2 = oqcVar.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        vo voVar = this.R;
        vo voVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            voVar.setText("");
            voVar2.setText(ki6.M0(2131744626, null));
            setRatingPaintColorKey(aje.fk);
            this.P = true;
        } else {
            long j3 = oqcVar.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level - 1)));
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
            } else {
                this.a = trh.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                voVar.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level)));
                voVar2.setText(ki6.a0(null, null, 2131744627, Integer.valueOf(oqcVar.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) voVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) oqcVar.stars, (int) oqcVar.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(ot8 ot8Var) {
        this.I = ot8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = trh.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        vo voVar = this.w;
        ((FrameLayout.LayoutParams) voVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        voVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        String str;
        vo voVar = this.w;
        int i2 = this.r;
        oa6 oa6Var = this.e;
        if (i == 6) {
            if (oa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new so2(i2, 0), 0, 1, 0);
                if (b6f.h(b6f.w0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                oa6Var.f = spannableStringBuilder;
            }
            voVar.setText("4 GB");
        } else if (i == 11) {
            if (oa6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new so2(i2, 0), 0, 1, 0);
                oa6Var.f = spannableStringBuilder2;
            }
            voVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        vo voVar;
        vo voVar2;
        wie wieVar = this.W;
        try {
            if (this.r0 && (voVar2 = this.R) != null) {
                voVar2.setTextColor(aje.u0(aje.A6, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            if (this.p0 && (voVar = this.w) != null) {
                voVar.setTextColor(aje.u0(aje.A6, wieVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(aje.u0(i, wieVar));
                fq0 fq0Var = this.M;
                if (fq0Var != null) {
                    fq0Var.invalidate();
                }
                oa6 oa6Var = this.e;
                if (oa6Var != null) {
                    oa6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, wie wieVar) {
        this(context, i, i2, i3, 0.5f, wieVar);
    }
}
