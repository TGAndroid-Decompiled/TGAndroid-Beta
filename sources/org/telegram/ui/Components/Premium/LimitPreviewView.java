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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public class LimitPreviewView extends LinearLayout implements w6c {
    public static final int s0 = 0;
    public ViewGroup H;
    public d19 I;
    public int J;
    public boolean K;
    public boolean L;
    public final hr0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final kp R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final z6c W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final vg6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public wg6 i0;
    public final qp3 j0;
    public final qp3 k0;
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
    public final kp w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, z6c z6cVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = z6cVar;
        this.a = igf.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, cn.M(16.0f), 0, 0);
            vg6 vg6Var = new vg6(this, context);
            this.e = vg6Var;
            j(i2, false);
            vg6Var.setPadding(cn.M(19.0f), cn.M(6.0f), cn.M(19.0f), cn.M(14.0f));
            addView(vg6Var, eff.p(-2, -2, 0.0f, 3));
        }
        qp3 qp3Var = new qp3(this, context, true);
        this.j0 = qp3Var;
        kp kpVar = new kp(context, false, false, false);
        this.R = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setText(uo6.M0(2131748620, null));
        kpVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(cn.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        f8c.X(textView, d7c.A6, z6cVar);
        if (uo6.a0) {
            qp3Var.addView(kpVar, eff.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            qp3Var.addView(textView, eff.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            qp3Var.addView(kpVar, eff.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            qp3Var.addView(textView, eff.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        qp3 qp3Var2 = new qp3(this, context, false);
        this.k0 = qp3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(cn.o());
        textView2.setText(uo6.M0(2131748618, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        kp kpVar2 = new kp(context, false, false, false);
        this.w = kpVar2;
        kpVar2.setTextSize(cn.M(14.0f));
        kpVar2.setTypeface(cn.o());
        kpVar2.setText(String.format("%d", Integer.valueOf(i3)));
        kpVar2.setGravity(21);
        setPremiumCountColor(true);
        if (uo6.a0) {
            qp3Var2.addView(textView2, eff.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            qp3Var2.addView(kpVar2, eff.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            qp3Var2.addView(textView2, eff.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            qp3Var2.addView(kpVar2, eff.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        hr0 hr0Var = new hr0(this, context, z6cVar);
        this.M = hr0Var;
        hr0Var.addView(qp3Var, eff.c(30.0f, -1));
        hr0Var.addView(qp3Var2, eff.c(30.0f, -1));
        addView(hr0Var, eff.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = cn.M(14.0f);
        vg6 vg6Var = this.e;
        vg6Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (vg6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - vg6Var.getMeasuredWidth(), M2));
        if (vg6Var.s != f) {
            vg6Var.s = f;
            vg6Var.w = true;
            vg6Var.invalidate();
        }
        vg6Var.setPivotX(vg6Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.r0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = d7c.u0(d7c.A6, this.W);
        }
        this.R.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.p0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = d7c.u0(d7c.A6, this.W);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(d7c.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        cn.r(this.o0);
        this.o0 = null;
        int i = d7c.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        hr0 hr0Var = this.M;
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                kpVar2.setText("");
                kpVar.setText(uo6.M0(2131744626, null));
                setRatingPaintColorKey(d7c.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(i3 - 1)));
                    kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = igf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                    kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            hr0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating2.stars, (int) tl_starsRating2.next_level_stars);
        } else if (i3 > i2) {
            if (tl_starsRating.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            hr0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(k93Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    TL_stars.Tl_starsRating tl_starsRating3 = tl_starsRating2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(tl_starsRating3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(tl_starsRating3);
                            return;
                    }
                }
            };
            this.o0 = runnable;
            cn.h3(runnable, 600L);
        } else if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (tl_starsRating.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            hr0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            k93 k93Var2 = k93.h;
            duration2.setInterpolator(k93Var2).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(k93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) {
                public final LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    TL_stars.Tl_starsRating tl_starsRating3 = tl_starsRating2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(tl_starsRating3);
                            return;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(tl_starsRating3);
                            return;
                    }
                }
            };
            this.o0 = runnable2;
            cn.h3(runnable2, 600L);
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

    public final void f(TL_stars.Tl_starsRating tl_starsRating) {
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
        setRatingPaintColorKey(d7c.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i <= 0) {
            this.a = 0.0f;
            kpVar2.setText("");
            kpVar.setText(uo6.M0(2131744626, null));
            setRatingPaintColorKey(d7c.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = igf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                vg6 vg6Var = this.e;
                vg6Var.setScaleX(0.6f);
                vg6Var.setScaleY(0.6f);
                vg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
                kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        vg6 vg6Var2 = this.e;
        vg6Var2.setScaleX(0.6f);
        vg6Var2.setScaleY(0.6f);
        vg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        k93 k93Var2 = k93.h;
        duration2.setInterpolator(k93Var2).start();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k93Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void g(TL_stars.Tl_starsRating tl_starsRating) {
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
        setRatingPaintColorKey(d7c.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i <= 0) {
            this.a = 0.5f;
            kpVar2.setText("");
            kpVar.setText(uo6.M0(2131744626, null));
            setRatingPaintColorKey(d7c.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = igf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                vg6 vg6Var = this.e;
                vg6Var.setScaleX(0.6f);
                vg6Var.setScaleY(0.6f);
                vg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
                kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        vg6 vg6Var2 = this.e;
        vg6Var2.setScaleX(0.6f);
        vg6Var2.setScaleY(0.6f);
        vg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        k93 k93Var2 = k93.h;
        duration2.setInterpolator(k93Var2).start();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k93Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        kp kpVar = this.R;
        kp kpVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            kpVar.setText(uo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            kpVar2.setText(uo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = igf.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            kpVar.setText(uo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
            kpVar2.setText(uo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) kpVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(tL_premium_boostsStatus.boosts, false);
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new nr2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = uo6.S(null, i);
        } else {
            E = uo6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = uo6.S(null, i2);
        } else {
            E2 = uo6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new nm((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        vg6 vg6Var = this.e;
        vg6Var.f = spannableStringBuilder;
        vg6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        nr2 nr2Var;
        char c;
        if (i < 0) {
            nr2Var = new nr2(2131232890, 0);
        } else {
            nr2Var = new nr2(this.r, 0);
            float f = this.s;
            nr2Var.L = f;
            nr2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(nr2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) uo6.E(i, ','));
        }
        vg6 vg6Var = this.e;
        if (!z) {
            vg6Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = vg6Var.f;
            vg6Var.f = spannableStringBuilder;
            TextPaint textPaint = vg6Var.c;
            ArrayList arrayList = vg6Var.h;
            if (vg6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(vg6Var.f);
                int i2 = 0;
                for (int length = vg6Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != vg6Var.f.charAt(length) && Character.isDigit(vg6Var.f.charAt(length))) {
                        ug6 ug6Var = new ug6();
                        arrayList.add(ug6Var);
                        ug6Var.e = vg6Var.d.getSecondaryHorizontal(length);
                        ug6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) vg6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = ug6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(vg6Var.f.charAt(length)), textPaint, (int) vg6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new b33((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                vg6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, cn.M(12.0f) + ((int) vg6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    vg6Var.r = true;
                    ug6 ug6Var2 = (ug6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ug6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new sg6(vg6Var, ug6Var2, (byte) 0));
                    ug6Var2.f.addListener(new tg6(vg6Var, ug6Var2, (byte) 1));
                    ug6Var2.f.setInterpolator(k93.g);
                    ug6Var2.f.setDuration(250L);
                    ug6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    ug6Var2.f.start();
                }
            }
        }
        vg6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.Q = true;
        setRatingPaintColorKey(d7c.xi);
        this.a = cn.B1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.R.setText(uo6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = uo6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        kp kpVar = this.w;
        kpVar.setText(H);
        ((FrameLayout.LayoutParams) kpVar.getLayoutParams()).gravity = 5;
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
        this.y = igf.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(wg6 wg6Var) {
        this.i0 = wg6Var;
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

    public void setStarRating(TL_stars.Tl_starsRating tl_starsRating) {
        this.P = false;
        setRatingPaintColorKey(d7c.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        kp kpVar = this.R;
        kp kpVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            kpVar.setText("");
            kpVar2.setText(uo6.M0(2131744626, null));
            setRatingPaintColorKey(d7c.fk);
            this.P = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = igf.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                kpVar.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                kpVar2.setText(uo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) kpVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(d19 d19Var) {
        this.I = d19Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = igf.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        kp kpVar = this.w;
        ((FrameLayout.LayoutParams) kpVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        kpVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        String str;
        kp kpVar = this.w;
        int i2 = this.r;
        vg6 vg6Var = this.e;
        if (i == 6) {
            if (vg6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new nr2(i2, 0), 0, 1, 0);
                if (yuc.h(yuc.w0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                vg6Var.f = spannableStringBuilder;
            }
            kpVar.setText("4 GB");
        } else if (i == 11) {
            if (vg6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new nr2(i2, 0), 0, 1, 0);
                vg6Var.f = spannableStringBuilder2;
            }
            kpVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        kp kpVar;
        kp kpVar2;
        z6c z6cVar = this.W;
        try {
            if (this.r0 && (kpVar2 = this.R) != null) {
                kpVar2.setTextColor(d7c.u0(d7c.A6, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            if (this.p0 && (kpVar = this.w) != null) {
                kpVar.setTextColor(d7c.u0(d7c.A6, z6cVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(d7c.u0(i, z6cVar));
                hr0 hr0Var = this.M;
                if (hr0Var != null) {
                    hr0Var.invalidate();
                }
                vg6 vg6Var = this.e;
                if (vg6Var != null) {
                    vg6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, z6c z6cVar) {
        this(context, i, i2, i3, 0.5f, z6cVar);
    }
}
