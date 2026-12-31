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
public class LimitPreviewView extends LinearLayout implements tue {
    public static final int s0 = 0;
    public ViewGroup H;
    public jq8 I;
    public int J;
    public boolean K;
    public boolean L;
    public final xp0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final xo R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final wue W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final h76 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public i76 i0;
    public final wk3 j0;
    public final wk3 k0;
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
    public final xo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, wue wueVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = wueVar;
        this.a = o3i.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, pm.M(16.0f), 0, 0);
            h76 h76Var = new h76(this, context);
            this.e = h76Var;
            j(i2, false);
            h76Var.setPadding(pm.M(19.0f), pm.M(6.0f), pm.M(19.0f), pm.M(14.0f));
            addView(h76Var, g2i.p(-2, -2, 0.0f, 3));
        }
        wk3 wk3Var = new wk3(this, context, true);
        this.j0 = wk3Var;
        xo xoVar = new xo(context, false, false, false);
        this.R = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setText(rf6.M0(2131748617, null));
        xoVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(pm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        bwe.X(textView, ave.A6, wueVar);
        if (rf6.a0) {
            wk3Var.addView(xoVar, g2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var.addView(textView, g2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            wk3Var.addView(xoVar, g2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var.addView(textView, g2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        wk3 wk3Var2 = new wk3(this, context, false);
        this.k0 = wk3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        xo xoVar2 = new xo(context, false, false, false);
        this.w = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setTypeface(pm.o());
        xoVar2.setText(String.format("%d", Integer.valueOf(i3)));
        xoVar2.setGravity(21);
        setPremiumCountColor(true);
        if (rf6.a0) {
            wk3Var2.addView(textView2, g2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var2.addView(xoVar2, g2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            wk3Var2.addView(textView2, g2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var2.addView(xoVar2, g2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        xp0 xp0Var = new xp0(this, context, wueVar);
        this.M = xp0Var;
        xp0Var.addView(wk3Var, g2i.c(30.0f, -1));
        xp0Var.addView(wk3Var2, g2i.c(30.0f, -1));
        addView(xp0Var, g2i.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = pm.M(14.0f);
        h76 h76Var = this.e;
        h76Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (h76Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - h76Var.getMeasuredWidth(), M2));
        if (h76Var.s != f) {
            h76Var.s = f;
            h76Var.w = true;
            h76Var.invalidate();
        }
        h76Var.setPivotX(h76Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.r0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = ave.u0(ave.A6, this.W);
        }
        this.R.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.p0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = ave.u0(ave.A6, this.W);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(ave.u0(i, this.W));
    }

    public final void d(dyc dycVar, final dyc dycVar2) {
        boolean z;
        pm.r(this.o0);
        this.o0 = null;
        int i = ave.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = dycVar.level;
        int i3 = dycVar2.level;
        xp0 xp0Var = this.M;
        xo xoVar = this.w;
        xo xoVar2 = this.R;
        if (i2 == i3) {
            long j = dycVar2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                xoVar2.setText("");
                xoVar.setText(rf6.M0(2131744591, null));
                setRatingPaintColorKey(ave.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                long j2 = dycVar2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(i3 - 1)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level)));
                } else {
                    long j3 = dycVar2.current_level_stars;
                    this.a = o3i.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar2.stars, (int) dycVar2.next_level_stars);
        } else if (i3 > i2) {
            if (dycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t43Var).start();
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
            Runnable runnable = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    dyc dycVar3 = dycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(dycVar3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(dycVar3);
                            return;
                    }
                }
            };
            this.o0 = runnable;
            pm.i3(runnable, 600L);
        } else if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (dycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t43Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
            Runnable runnable2 = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    dyc dycVar3 = dycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(dycVar3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(dycVar3);
                            return;
                    }
                }
            };
            this.o0 = runnable2;
            pm.i3(runnable2, 600L);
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

    public final void f(dyc dycVar) {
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
        setRatingPaintColorKey(ave.xi);
        long j = dycVar.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        xo xoVar = this.w;
        xo xoVar2 = this.R;
        if (i <= 0) {
            this.a = 0.0f;
            xoVar2.setText("");
            xoVar.setText(rf6.M0(2131744591, null));
            setRatingPaintColorKey(ave.fk);
            this.P = true;
        } else {
            long j2 = dycVar.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            } else {
                long j3 = dycVar.current_level_stars;
                z = false;
                this.a = o3i.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
                setArrowX(0.0f);
                h76 h76Var = this.e;
                h76Var.setScaleX(0.6f);
                h76Var.setScaleY(0.6f);
                h76Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) dycVar.stars, (int) dycVar.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        h76 h76Var2 = this.e;
        h76Var2.setScaleX(0.6f);
        h76Var2.setScaleY(0.6f);
        h76Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        t43 t43Var2 = t43.h;
        duration2.setInterpolator(t43Var2).start();
        xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) dycVar.stars, (int) dycVar.next_level_stars);
    }

    public final void g(dyc dycVar) {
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
        setRatingPaintColorKey(ave.xi);
        long j = dycVar.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        xo xoVar = this.w;
        xo xoVar2 = this.R;
        if (i <= 0) {
            this.a = 0.5f;
            xoVar2.setText("");
            xoVar.setText(rf6.M0(2131744591, null));
            setRatingPaintColorKey(ave.fk);
            this.P = true;
        } else {
            long j2 = dycVar.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            } else {
                long j3 = dycVar.current_level_stars;
                z = false;
                this.a = o3i.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
                setArrowX(1.0f);
                h76 h76Var = this.e;
                h76Var.setScaleX(0.6f);
                h76Var.setScaleY(0.6f);
                h76Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) dycVar.stars, (int) dycVar.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        h76 h76Var2 = this.e;
        h76Var2.setScaleX(0.6f);
        h76Var2.setScaleY(0.6f);
        h76Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        t43 t43Var2 = t43.h;
        duration2.setInterpolator(t43Var2).start();
        xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) dycVar.stars, (int) dycVar.next_level_stars);
    }

    public final void h(osd osdVar, boolean z) {
        int i;
        int i2 = osdVar.current_level_boosts;
        int i3 = osdVar.boosts;
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if ((i2 == i3 && z) || (i = osdVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            xoVar.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level - 1)));
            xoVar2.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level)));
        } else {
            this.a = o3i.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            xoVar.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level)));
            xoVar2.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(osdVar.boosts, false);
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new fn2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = rf6.S(null, i);
        } else {
            E = rf6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = rf6.S(null, i2);
        } else {
            E2 = rf6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new am((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        h76 h76Var = this.e;
        h76Var.f = spannableStringBuilder;
        h76Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        fn2 fn2Var;
        char c;
        if (i < 0) {
            fn2Var = new fn2(2131232890, 0);
        } else {
            fn2Var = new fn2(this.r, 0);
            float f = this.s;
            fn2Var.L = f;
            fn2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(fn2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) rf6.E(i, ','));
        }
        h76 h76Var = this.e;
        if (!z) {
            h76Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = h76Var.f;
            h76Var.f = spannableStringBuilder;
            TextPaint textPaint = h76Var.c;
            ArrayList arrayList = h76Var.h;
            if (h76Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(h76Var.f);
                int i2 = 0;
                for (int length = h76Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != h76Var.f.charAt(length) && Character.isDigit(h76Var.f.charAt(length))) {
                        g76 g76Var = new g76();
                        arrayList.add(g76Var);
                        g76Var.e = h76Var.d.getSecondaryHorizontal(length);
                        g76Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) h76Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = g76Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(h76Var.f.charAt(length)), textPaint, (int) h76Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new ny2((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                h76Var.n = new StaticLayout(spannableStringBuilder3, textPaint, pm.M(12.0f) + ((int) h76Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    h76Var.r = true;
                    g76 g76Var2 = (g76) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g76Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new e76(h76Var, g76Var2, (byte) 0));
                    g76Var2.f.addListener(new f76(h76Var, g76Var2, (byte) 1));
                    g76Var2.f.setInterpolator(t43.g);
                    g76Var2.f.setDuration(250L);
                    g76Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    g76Var2.f.start();
                }
            }
        }
        h76Var.requestLayout();
    }

    public final void k(lxc lxcVar, long j, lxc lxcVar2) {
        this.Q = true;
        setRatingPaintColorKey(ave.xi);
        this.a = pm.B1((float) j, (float) lxcVar.upgrade_stars, (float) lxcVar2.upgrade_stars);
        this.R.setText(rf6.H(',', "Stars", (int) lxcVar.upgrade_stars));
        String H = rf6.H(',', "Stars", (int) lxcVar2.upgrade_stars);
        xo xoVar = this.w;
        xoVar.setText(H);
        ((FrameLayout.LayoutParams) xoVar.getLayoutParams()).gravity = 5;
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
        this.y = o3i.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(i76 i76Var) {
        this.i0 = i76Var;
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

    public void setStarRating(dyc dycVar) {
        this.P = false;
        setRatingPaintColorKey(ave.xi);
        long j = dycVar.current_level_stars;
        long j2 = dycVar.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            xoVar.setText("");
            xoVar2.setText(rf6.M0(2131744591, null));
            setRatingPaintColorKey(ave.fk);
            this.P = true;
        } else {
            long j3 = dycVar.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            } else {
                this.a = o3i.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) dycVar.stars, (int) dycVar.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(jq8 jq8Var) {
        this.I = jq8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = o3i.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        xo xoVar = this.w;
        ((FrameLayout.LayoutParams) xoVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        xoVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        String str;
        xo xoVar = this.w;
        int i2 = this.r;
        h76 h76Var = this.e;
        if (i == 6) {
            if (h76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new fn2(i2, 0), 0, 1, 0);
                if (zhf.h(zhf.w0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                h76Var.f = spannableStringBuilder;
            }
            xoVar.setText("4 GB");
        } else if (i == 11) {
            if (h76Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new fn2(i2, 0), 0, 1, 0);
                h76Var.f = spannableStringBuilder2;
            }
            xoVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        xo xoVar;
        xo xoVar2;
        wue wueVar = this.W;
        try {
            if (this.r0 && (xoVar2 = this.R) != null) {
                xoVar2.setTextColor(ave.u0(ave.A6, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            if (this.p0 && (xoVar = this.w) != null) {
                xoVar.setTextColor(ave.u0(ave.A6, wueVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(ave.u0(i, wueVar));
                xp0 xp0Var = this.M;
                if (xp0Var != null) {
                    xp0Var.invalidate();
                }
                h76 h76Var = this.e;
                if (h76Var != null) {
                    h76Var.invalidate();
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, wue wueVar) {
        this(context, i, i2, i3, 0.5f, wueVar);
    }
}
