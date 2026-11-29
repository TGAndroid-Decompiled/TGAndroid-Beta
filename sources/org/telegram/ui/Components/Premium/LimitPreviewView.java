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
public class LimitPreviewView extends LinearLayout implements tqb {
    public static final int p0 = 0;
    public ViewGroup E;
    public mn8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final jp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final jo O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final wqb T;
    public boolean U;
    public boolean V;
    public boolean W;
    public float a;
    public boolean a0;
    public int b;
    public int b0;
    public int c;
    public float c0;
    public boolean d;
    public boolean d0;
    public final p56 e;
    public boolean e0;
    public boolean f;
    public q56 f0;
    public final mk3 g0;
    public float h;
    public final mk3 h0;
    public boolean i0;
    public ValueAnimator j0;
    public boolean k0;
    public Runnable l0;
    public boolean m0;
    public int n;
    public int n0;
    public boolean o0;
    public final int r;
    public float s;
    public final jo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, wqb wqbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = wqbVar;
        this.a = owe.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, hm.L(16.0f), 0, 0);
            p56 p56Var = new p56(this, context);
            this.e = p56Var;
            j(i2, false);
            p56Var.setPadding(hm.L(19.0f), hm.L(6.0f), hm.L(19.0f), hm.L(14.0f));
            addView(p56Var, dve.p(-2, -2, 0.0f, 3));
        }
        mk3 mk3Var = new mk3(this, context, true);
        this.g0 = mk3Var;
        jo joVar = new jo(context, false, false, false);
        this.O = joVar;
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.o());
        joVar.setText(nd6.M0(2131748703, null));
        joVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(hm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        asb.X(textView, brb.G6, wqbVar);
        if (nd6.a0) {
            mk3Var.addView(joVar, dve.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            mk3Var.addView(textView, dve.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            mk3Var.addView(joVar, dve.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            mk3Var.addView(textView, dve.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        mk3 mk3Var2 = new mk3(this, context, false);
        this.h0 = mk3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131748701, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        jo joVar2 = new jo(context, false, false, false);
        this.w = joVar2;
        joVar2.setTextSize(hm.L(14.0f));
        joVar2.setTypeface(hm.o());
        joVar2.setText(String.format("%d", Integer.valueOf(i3)));
        joVar2.setGravity(21);
        setPremiumCountColor(true);
        if (nd6.a0) {
            mk3Var2.addView(textView2, dve.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            mk3Var2.addView(joVar2, dve.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            mk3Var2.addView(textView2, dve.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            mk3Var2.addView(joVar2, dve.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        jp0 jp0Var = new jp0(this, context, wqbVar);
        this.J = jp0Var;
        jp0Var.addView(mk3Var, dve.c(30.0f, -1));
        jp0Var.addView(mk3Var2, dve.c(30.0f, -1));
        addView(jp0Var, dve.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        int i;
        int L;
        if (f >= 1.0f) {
            i = this.J.getMeasuredWidth();
        } else {
            i = 0;
        }
        this.n = i;
        float L2 = hm.L(14.0f);
        p56 p56Var = this.e;
        p56Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (L << 1)) * f) + L2) - (p56Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - L) - p56Var.getMeasuredWidth(), L2));
        if (p56Var.s != f) {
            p56Var.s = f;
            p56Var.w = true;
            p56Var.invalidate();
        }
        p56Var.setPivotX(p56Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int v0;
        this.o0 = !z;
        if (z) {
            v0 = -1;
        } else {
            v0 = brb.v0(brb.G6, this.T);
        }
        this.O.setTextColor(v0);
    }

    public void setPremiumCountColor(boolean z) {
        int v0;
        this.m0 = !z;
        if (z) {
            v0 = -1;
        } else {
            v0 = brb.v0(brb.G6, this.T);
        }
        this.w.setTextColor(v0);
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(brb.v0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        hm.r(this.l0);
        this.l0 = null;
        int i = brb.Fi;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        jp0 jp0Var = this.J;
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                joVar2.setText("");
                joVar.setText(nd6.M0(2131744798, null));
                setRatingPaintColorKey(brb.nk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(i3 - 1)));
                    joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = owe.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating2.level)));
                    joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            jp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating2.stars, (int) tl_starsRating2.next_level_stars);
        } else if (i3 > i2) {
            if (tl_starsRating.stars <= 0) {
                this.M = true;
            }
            this.a = 1.0f;
            this.U = true;
            this.V = false;
            this.W = true;
            this.b0 = this.n;
            jp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(r53Var).start();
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
                            int i4 = LimitPreviewView.p0;
                            limitPreviewView.f(tl_starsRating3);
                            return;
                        default:
                            int i5 = LimitPreviewView.p0;
                            limitPreviewView.g(tl_starsRating3);
                            return;
                    }
                }
            };
            this.l0 = runnable;
            hm.d3(runnable, 600L);
        } else if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.M = false;
            if (tl_starsRating.stars <= 0) {
                this.M = true;
            }
            this.a = 0.0f;
            this.U = true;
            this.V = false;
            this.W = true;
            this.b0 = this.n;
            jp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            r53 r53Var2 = r53.h;
            duration2.setInterpolator(r53Var2).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(r53Var2).start();
            setPremiumCountColor(this.M);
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
                            int i4 = LimitPreviewView.p0;
                            limitPreviewView.f(tl_starsRating3);
                            return;
                        default:
                            int i5 = LimitPreviewView.p0;
                            limitPreviewView.g(tl_starsRating3);
                            return;
                    }
                }
            };
            this.l0 = runnable2;
            hm.d3(runnable2, 600L);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.F == null) {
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
        if (this.f0 != null) {
            return true;
        }
        return false;
    }

    public final void f(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.l0 = null;
        if (!isAttachedToWindow()) {
            return;
        }
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        setRatingPaintColorKey(brb.Fi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            joVar2.setText("");
            joVar.setText(nd6.M0(2131744798, null));
            setRatingPaintColorKey(brb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = owe.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                p56 p56Var = this.e;
                p56Var.setScaleX(0.6f);
                p56Var.setScaleY(0.6f);
                p56Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
                joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r53Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        p56 p56Var2 = this.e;
        p56Var2.setScaleX(0.6f);
        p56Var2.setScaleY(0.6f);
        p56Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        r53 r53Var2 = r53.h;
        duration2.setInterpolator(r53Var2).start();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r53Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void g(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.l0 = null;
        if (!isAttachedToWindow()) {
            return;
        }
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        setRatingPaintColorKey(brb.Fi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            joVar2.setText("");
            joVar.setText(nd6.M0(2131744798, null));
            setRatingPaintColorKey(brb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = owe.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                p56 p56Var = this.e;
                p56Var.setScaleX(0.6f);
                p56Var.setScaleY(0.6f);
                p56Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
                joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r53Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        p56 p56Var2 = this.e;
        p56Var2.setScaleX(0.6f);
        p56Var2.setScaleY(0.6f);
        p56Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        r53 r53Var2 = r53.h;
        duration2.setInterpolator(r53Var2).start();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r53Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        jo joVar = this.O;
        jo joVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            joVar.setText(nd6.a0("BoostsLevel", null, 2131753121, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            joVar2.setText(nd6.a0("BoostsLevel", null, 2131753121, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = owe.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            joVar.setText(nd6.a0("BoostsLevel", null, 2131753121, Integer.valueOf(tL_premium_boostsStatus.level)));
            joVar2.setText(nd6.a0("BoostsLevel", null, 2131753121, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) joVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(tL_premium_boostsStatus.boosts, false);
        this.Q = true;
    }

    public final void i(int i, int i2) {
        String E;
        String E2;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new do2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = nd6.S(null, i);
        } else {
            E = nd6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = nd6.S(null, i2);
        } else {
            E2 = nd6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new sl((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        p56 p56Var = this.e;
        p56Var.f = spannableStringBuilder;
        p56Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        do2 do2Var;
        char c;
        if (i < 0) {
            do2Var = new do2(2131232875, 0);
        } else {
            do2Var = new do2(this.r, 0);
            float f = this.s;
            do2Var.I = f;
            do2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(do2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) nd6.E(i, ','));
        }
        p56 p56Var = this.e;
        if (!z) {
            p56Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = p56Var.f;
            p56Var.f = spannableStringBuilder;
            TextPaint textPaint = p56Var.c;
            ArrayList arrayList = p56Var.h;
            if (p56Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(p56Var.f);
                int i2 = 0;
                for (int length = p56Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != p56Var.f.charAt(length) && Character.isDigit(p56Var.f.charAt(length))) {
                        o56 o56Var = new o56();
                        arrayList.add(o56Var);
                        o56Var.e = p56Var.d.getSecondaryHorizontal(length);
                        o56Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) p56Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = o56Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(p56Var.f.charAt(length)), textPaint, (int) p56Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new lz2((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                p56Var.n = new StaticLayout(spannableStringBuilder3, textPaint, hm.L(12.0f) + ((int) p56Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    p56Var.r = true;
                    o56 o56Var2 = (o56) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    o56Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new m56(p56Var, o56Var2, (byte) 0));
                    o56Var2.f.addListener(new n56(p56Var, o56Var2, (byte) 1));
                    o56Var2.f.setInterpolator(r53.g);
                    o56Var2.f.setDuration(250L);
                    o56Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    o56Var2.f.start();
                }
            }
        }
        p56Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(brb.Fi);
        this.a = hm.x1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(nd6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = nd6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        jo joVar = this.w;
        joVar.setText(H);
        ((FrameLayout.LayoutParams) joVar.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        j((int) j, false);
        this.Q = true;
        this.R = true;
        this.S = true;
    }

    @Override
    public final void onLayout(boolean r30, int r31, int r32, int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.Premium.LimitPreviewView.onLayout(boolean, int, int, int, int):void");
    }

    public void setBagePosition(float f) {
        this.y = owe.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(q56 q56Var) {
        this.f0 = q56Var;
    }

    public void setHideNegativeValues(boolean z) {
        this.i0 = z;
    }

    public void setIconScale(float f) {
        this.s = f;
    }

    public void setParentViewForGradien(ViewGroup viewGroup) {
        this.E = viewGroup;
    }

    public void setStarRating(TL_stars.Tl_starsRating tl_starsRating) {
        this.M = false;
        setRatingPaintColorKey(brb.Fi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        jo joVar = this.O;
        jo joVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            joVar.setText("");
            joVar2.setText(nd6.M0(2131744798, null));
            setRatingPaintColorKey(brb.nk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level - 1)));
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = owe.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                joVar.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level)));
                joVar2.setText(nd6.a0(null, null, 2131744799, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) joVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        this.Q = true;
        this.R = true;
        this.S = true;
    }

    public void setStaticGradinet(mn8 mn8Var) {
        this.F = mn8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = owe.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        jo joVar = this.w;
        ((FrameLayout.LayoutParams) joVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        joVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        String str;
        jo joVar = this.w;
        int i2 = this.r;
        p56 p56Var = this.e;
        if (i == 6) {
            if (p56Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new do2(i2, 0), 0, 1, 0);
                if (aec.h(aec.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                p56Var.f = spannableStringBuilder;
            }
            joVar.setText("4 GB");
        } else if (i == 11) {
            if (p56Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new do2(i2, 0), 0, 1, 0);
                p56Var.f = spannableStringBuilder2;
            }
            joVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        jo joVar;
        jo joVar2;
        wqb wqbVar = this.T;
        try {
            if (this.o0 && (joVar2 = this.O) != null) {
                joVar2.setTextColor(brb.v0(brb.G6, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            if (this.m0 && (joVar = this.w) != null) {
                joVar.setTextColor(brb.v0(brb.G6, wqbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(brb.v0(i, wqbVar));
                jp0 jp0Var = this.J;
                if (jp0Var != null) {
                    jp0Var.invalidate();
                }
                p56 p56Var = this.e;
                if (p56Var != null) {
                    p56Var.invalidate();
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, wqb wqbVar) {
        this(context, i, i2, i3, 0.5f, wqbVar);
    }
}
