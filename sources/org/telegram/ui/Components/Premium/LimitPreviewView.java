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
import org.telegram.ui.Components.Premium.LimitPreviewView;
public class LimitPreviewView extends LinearLayout implements hrd {
    public static final int s0 = 0;
    public ViewGroup H;
    public z19 I;
    public int J;
    public boolean K;
    public boolean L;
    public final dr0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final ip R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final krd W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final qg6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public rg6 i0;
    public final lp3 j0;
    public final lp3 k0;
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
    public final ip w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, krd krdVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = krdVar;
        this.a = x0h.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, an.M(16.0f), 0, 0);
            qg6 qg6Var = new qg6(this, context);
            this.e = qg6Var;
            j(i2, false);
            qg6Var.setPadding(an.M(19.0f), an.M(6.0f), an.M(19.0f), an.M(14.0f));
            addView(qg6Var, tzg.p(-2, -2, 0.0f, 3));
        }
        lp3 lp3Var = new lp3(this, context, true);
        this.j0 = lp3Var;
        ip ipVar = new ip(context, false, false, false);
        this.R = ipVar;
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        ipVar.setText(qo6.M0(2131748620, null));
        ipVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(an.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        qsd.X(textView, ord.A6, krdVar);
        if (qo6.a0) {
            lp3Var.addView(ipVar, tzg.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            lp3Var.addView(textView, tzg.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            lp3Var.addView(ipVar, tzg.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            lp3Var.addView(textView, tzg.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        lp3 lp3Var2 = new lp3(this, context, false);
        this.k0 = lp3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131748618, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        ip ipVar2 = new ip(context, false, false, false);
        this.w = ipVar2;
        ipVar2.setTextSize(an.M(14.0f));
        ipVar2.setTypeface(an.o());
        ipVar2.setText(String.format("%d", Integer.valueOf(i3)));
        ipVar2.setGravity(21);
        setPremiumCountColor(true);
        if (qo6.a0) {
            lp3Var2.addView(textView2, tzg.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            lp3Var2.addView(ipVar2, tzg.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            lp3Var2.addView(textView2, tzg.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            lp3Var2.addView(ipVar2, tzg.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        dr0 dr0Var = new dr0(this, context, krdVar);
        this.M = dr0Var;
        dr0Var.addView(lp3Var, tzg.c(30.0f, -1));
        dr0Var.addView(lp3Var2, tzg.c(30.0f, -1));
        addView(dr0Var, tzg.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = an.M(14.0f);
        qg6 qg6Var = this.e;
        qg6Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (qg6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - qg6Var.getMeasuredWidth(), M2));
        if (qg6Var.s != f) {
            qg6Var.s = f;
            qg6Var.w = true;
            qg6Var.invalidate();
        }
        qg6Var.setPivotX(qg6Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.r0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = ord.u0(ord.A6, this.W);
        }
        this.R.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.p0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = ord.u0(ord.A6, this.W);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(ord.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        an.r(this.o0);
        this.o0 = null;
        int i = ord.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        dr0 dr0Var = this.M;
        ip ipVar = this.w;
        ip ipVar2 = this.R;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                ipVar2.setText("");
                ipVar.setText(qo6.M0(2131744626, null));
                setRatingPaintColorKey(ord.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(i3 - 1)));
                    ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = x0h.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                    ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            dr0Var.requestLayout();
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
            dr0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = ipVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            ipVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(d93Var).start();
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
            an.i3(runnable, 600L);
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
            dr0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ipVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            d93 d93Var2 = d93.h;
            duration2.setInterpolator(d93Var2).start();
            ipVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(d93Var2).start();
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
            an.i3(runnable2, 600L);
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
        setRatingPaintColorKey(ord.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ip ipVar = this.w;
        ip ipVar2 = this.R;
        if (i <= 0) {
            this.a = 0.0f;
            ipVar2.setText("");
            ipVar.setText(qo6.M0(2131744626, null));
            setRatingPaintColorKey(ord.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = x0h.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                qg6 qg6Var = this.e;
                qg6Var.setScaleX(0.6f);
                qg6Var.setScaleY(0.6f);
                qg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
                ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(d93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        qg6 qg6Var2 = this.e;
        qg6Var2.setScaleX(0.6f);
        qg6Var2.setScaleY(0.6f);
        qg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        d93 d93Var2 = d93.h;
        duration2.setInterpolator(d93Var2).start();
        ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(d93Var2).start();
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
        setRatingPaintColorKey(ord.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ip ipVar = this.w;
        ip ipVar2 = this.R;
        if (i <= 0) {
            this.a = 0.5f;
            ipVar2.setText("");
            ipVar.setText(qo6.M0(2131744626, null));
            setRatingPaintColorKey(ord.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = x0h.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                qg6 qg6Var = this.e;
                qg6Var.setScaleX(0.6f);
                qg6Var.setScaleY(0.6f);
                qg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
                ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(d93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        qg6 qg6Var2 = this.e;
        qg6Var2.setScaleX(0.6f);
        qg6Var2.setScaleY(0.6f);
        qg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        d93 d93Var2 = d93.h;
        duration2.setInterpolator(d93Var2).start();
        ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(d93Var2).start();
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(opc opcVar, boolean z) {
        int i;
        int i2 = opcVar.current_level_boosts;
        int i3 = opcVar.boosts;
        ip ipVar = this.R;
        ip ipVar2 = this.w;
        if ((i2 == i3 && z) || (i = opcVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            ipVar.setText(qo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(opcVar.level - 1)));
            ipVar2.setText(qo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(opcVar.level)));
        } else {
            this.a = x0h.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            ipVar.setText(qo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(opcVar.level)));
            ipVar2.setText(qo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(opcVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) ipVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(opcVar.boosts, false);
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new hr2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = qo6.S(null, i);
        } else {
            E = qo6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = qo6.S(null, i2);
        } else {
            E2 = qo6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new lm((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        qg6 qg6Var = this.e;
        qg6Var.f = spannableStringBuilder;
        qg6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        hr2 hr2Var;
        char c;
        if (i < 0) {
            hr2Var = new hr2(2131232890, 0);
        } else {
            hr2Var = new hr2(this.r, 0);
            float f = this.s;
            hr2Var.L = f;
            hr2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(hr2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) qo6.E(i, ','));
        }
        qg6 qg6Var = this.e;
        if (!z) {
            qg6Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = qg6Var.f;
            qg6Var.f = spannableStringBuilder;
            TextPaint textPaint = qg6Var.c;
            ArrayList arrayList = qg6Var.h;
            if (qg6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qg6Var.f);
                int i2 = 0;
                for (int length = qg6Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != qg6Var.f.charAt(length) && Character.isDigit(qg6Var.f.charAt(length))) {
                        pg6 pg6Var = new pg6();
                        arrayList.add(pg6Var);
                        pg6Var.e = qg6Var.d.getSecondaryHorizontal(length);
                        pg6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) qg6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = pg6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(qg6Var.f.charAt(length)), textPaint, (int) qg6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new v23((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                qg6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, an.M(12.0f) + ((int) qg6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    qg6Var.r = true;
                    pg6 pg6Var2 = (pg6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    pg6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ng6(qg6Var, pg6Var2, (byte) 0));
                    pg6Var2.f.addListener(new og6(qg6Var, pg6Var2, (byte) 1));
                    pg6Var2.f.setInterpolator(d93.g);
                    pg6Var2.f.setDuration(250L);
                    pg6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    pg6Var2.f.start();
                }
            }
        }
        qg6Var.requestLayout();
    }

    public final void k(g9c g9cVar, long j, g9c g9cVar2) {
        this.Q = true;
        setRatingPaintColorKey(ord.xi);
        this.a = an.B1((float) j, (float) g9cVar.upgrade_stars, (float) g9cVar2.upgrade_stars);
        this.R.setText(qo6.H(',', "Stars", (int) g9cVar.upgrade_stars));
        String H = qo6.H(',', "Stars", (int) g9cVar2.upgrade_stars);
        ip ipVar = this.w;
        ipVar.setText(H);
        ((FrameLayout.LayoutParams) ipVar.getLayoutParams()).gravity = 5;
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
        this.y = x0h.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(rg6 rg6Var) {
        this.i0 = rg6Var;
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
        setRatingPaintColorKey(ord.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ip ipVar = this.R;
        ip ipVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            ipVar.setText("");
            ipVar2.setText(qo6.M0(2131744626, null));
            setRatingPaintColorKey(ord.fk);
            this.P = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = x0h.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                ipVar.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                ipVar2.setText(qo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) ipVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(z19 z19Var) {
        this.I = z19Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = x0h.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        ip ipVar = this.w;
        ((FrameLayout.LayoutParams) ipVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        ipVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        String str;
        ip ipVar = this.w;
        int i2 = this.r;
        qg6 qg6Var = this.e;
        if (i == 6) {
            if (qg6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new hr2(i2, 0), 0, 1, 0);
                if (mfe.h(mfe.w0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                qg6Var.f = spannableStringBuilder;
            }
            ipVar.setText("4 GB");
        } else if (i == 11) {
            if (qg6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new hr2(i2, 0), 0, 1, 0);
                qg6Var.f = spannableStringBuilder2;
            }
            ipVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        ip ipVar;
        ip ipVar2;
        krd krdVar = this.W;
        try {
            if (this.r0 && (ipVar2 = this.R) != null) {
                ipVar2.setTextColor(ord.u0(ord.A6, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            if (this.p0 && (ipVar = this.w) != null) {
                ipVar.setTextColor(ord.u0(ord.A6, krdVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(ord.u0(i, krdVar));
                dr0 dr0Var = this.M;
                if (dr0Var != null) {
                    dr0Var.invalidate();
                }
                qg6 qg6Var = this.e;
                if (qg6Var != null) {
                    qg6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, krd krdVar) {
        this(context, i, i2, i3, 0.5f, krdVar);
    }
}
