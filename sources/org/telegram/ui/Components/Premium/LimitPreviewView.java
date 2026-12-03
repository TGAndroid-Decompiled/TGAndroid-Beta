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
public class LimitPreviewView extends LinearLayout implements ptb {
    public static final int p0 = 0;
    public ViewGroup E;
    public gq8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final hp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final vn O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final stb T;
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
    public final q76 e;
    public boolean e0;
    public boolean f;
    public r76 f0;
    public final el3 g0;
    public float h;
    public final el3 h0;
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
    public final vn w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, stb stbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = stbVar;
        this.a = yze.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, pl.M(16.0f), 0, 0);
            q76 q76Var = new q76(this, context);
            this.e = q76Var;
            j(i2, false);
            q76Var.setPadding(pl.M(19.0f), pl.M(6.0f), pl.M(19.0f), pl.M(14.0f));
            addView(q76Var, sye.p(-2, -2, 0.0f, 3));
        }
        el3 el3Var = new el3(this, context, true);
        this.g0 = el3Var;
        vn vnVar = new vn(context, false, false, false);
        this.O = vnVar;
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        vnVar.setText(qf6.M0(2131748724, null));
        vnVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(pl.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        uub.X(textView, wtb.G6, stbVar);
        if (qf6.a0) {
            el3Var.addView(vnVar, sye.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            el3Var.addView(textView, sye.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            el3Var.addView(vnVar, sye.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            el3Var.addView(textView, sye.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        el3 el3Var2 = new el3(this, context, false);
        this.h0 = el3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(pl.o());
        textView2.setText(qf6.M0(2131748722, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        vn vnVar2 = new vn(context, false, false, false);
        this.w = vnVar2;
        vnVar2.setTextSize(pl.M(14.0f));
        vnVar2.setTypeface(pl.o());
        vnVar2.setText(String.format("%d", Integer.valueOf(i3)));
        vnVar2.setGravity(21);
        setPremiumCountColor(true);
        if (qf6.a0) {
            el3Var2.addView(textView2, sye.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            el3Var2.addView(vnVar2, sye.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            el3Var2.addView(textView2, sye.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            el3Var2.addView(vnVar2, sye.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        hp0 hp0Var = new hp0(this, context, stbVar);
        this.J = hp0Var;
        hp0Var.addView(el3Var, sye.c(30.0f, -1));
        hp0Var.addView(el3Var2, sye.c(30.0f, -1));
        addView(hp0Var, sye.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        int i;
        int M;
        if (f >= 1.0f) {
            i = this.J.getMeasuredWidth();
        } else {
            i = 0;
        }
        this.n = i;
        float M2 = pl.M(14.0f);
        q76 q76Var = this.e;
        q76Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (q76Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - q76Var.getMeasuredWidth(), M2));
        if (q76Var.s != f) {
            q76Var.s = f;
            q76Var.w = true;
            q76Var.invalidate();
        }
        q76Var.setPivotX(q76Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int v0;
        this.o0 = !z;
        if (z) {
            v0 = -1;
        } else {
            v0 = wtb.v0(wtb.G6, this.T);
        }
        this.O.setTextColor(v0);
    }

    public void setPremiumCountColor(boolean z) {
        int v0;
        this.m0 = !z;
        if (z) {
            v0 = -1;
        } else {
            v0 = wtb.v0(wtb.G6, this.T);
        }
        this.w.setTextColor(v0);
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(wtb.v0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        pl.r(this.l0);
        this.l0 = null;
        int i = wtb.Fi;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        hp0 hp0Var = this.J;
        vn vnVar = this.w;
        vn vnVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                vnVar2.setText("");
                vnVar.setText(qf6.M0(2131744813, null));
                setRatingPaintColorKey(wtb.nk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(i3 - 1)));
                    vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating2.level)));
                    vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            hp0Var.requestLayout();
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
            hp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = vnVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).start();
            vnVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(k63Var).start();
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
            pl.f3(runnable, 600L);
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
            hp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = vnVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            k63 k63Var2 = k63.h;
            duration2.setInterpolator(k63Var2).start();
            vnVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(k63Var2).start();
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
            pl.f3(runnable2, 600L);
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
        setRatingPaintColorKey(wtb.Fi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vn vnVar = this.w;
        vn vnVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            vnVar2.setText("");
            vnVar.setText(qf6.M0(2131744813, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level - 1)));
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                q76 q76Var = this.e;
                q76Var.setScaleX(0.6f);
                q76Var.setScaleY(0.6f);
                q76Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
                vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        q76 q76Var2 = this.e;
        q76Var2.setScaleX(0.6f);
        q76Var2.setScaleY(0.6f);
        q76Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        k63 k63Var2 = k63.h;
        duration2.setInterpolator(k63Var2).start();
        vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k63Var2).start();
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
        setRatingPaintColorKey(wtb.Fi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vn vnVar = this.w;
        vn vnVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            vnVar2.setText("");
            vnVar.setText(qf6.M0(2131744813, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level - 1)));
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                q76 q76Var = this.e;
                q76Var.setScaleX(0.6f);
                q76Var.setScaleY(0.6f);
                q76Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
                vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        q76 q76Var2 = this.e;
        q76Var2.setScaleX(0.6f);
        q76Var2.setScaleY(0.6f);
        q76Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        k63 k63Var2 = k63.h;
        duration2.setInterpolator(k63Var2).start();
        vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k63Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        vn vnVar = this.O;
        vn vnVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            vnVar.setText(qf6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            vnVar2.setText(qf6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = yze.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            vnVar.setText(qf6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level)));
            vnVar2.setText(qf6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) vnVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new no2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = qf6.S(null, i);
        } else {
            E = qf6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = qf6.S(null, i2);
        } else {
            E2 = qf6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new al((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        q76 q76Var = this.e;
        q76Var.f = spannableStringBuilder;
        q76Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        no2 no2Var;
        char c;
        if (i < 0) {
            no2Var = new no2(2131232878, 0);
        } else {
            no2Var = new no2(this.r, 0);
            float f = this.s;
            no2Var.I = f;
            no2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(no2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) qf6.E(i, ','));
        }
        q76 q76Var = this.e;
        if (!z) {
            q76Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = q76Var.f;
            q76Var.f = spannableStringBuilder;
            TextPaint textPaint = q76Var.c;
            ArrayList arrayList = q76Var.h;
            if (q76Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(q76Var.f);
                int i2 = 0;
                for (int length = q76Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != q76Var.f.charAt(length) && Character.isDigit(q76Var.f.charAt(length))) {
                        p76 p76Var = new p76();
                        arrayList.add(p76Var);
                        p76Var.e = q76Var.d.getSecondaryHorizontal(length);
                        p76Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) q76Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = p76Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(q76Var.f.charAt(length)), textPaint, (int) q76Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new d03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                q76Var.n = new StaticLayout(spannableStringBuilder3, textPaint, pl.M(12.0f) + ((int) q76Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    q76Var.r = true;
                    p76 p76Var2 = (p76) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    p76Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new n76(q76Var, p76Var2, (byte) 0));
                    p76Var2.f.addListener(new o76(q76Var, p76Var2, (byte) 1));
                    p76Var2.f.setInterpolator(k63.g);
                    p76Var2.f.setDuration(250L);
                    p76Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    p76Var2.f.start();
                }
            }
        }
        q76Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(wtb.Fi);
        this.a = pl.z1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(qf6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = qf6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        vn vnVar = this.w;
        vnVar.setText(H);
        ((FrameLayout.LayoutParams) vnVar.getLayoutParams()).gravity = 5;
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
        this.y = yze.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(r76 r76Var) {
        this.f0 = r76Var;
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
        setRatingPaintColorKey(wtb.Fi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        vn vnVar = this.O;
        vn vnVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            vnVar.setText("");
            vnVar2.setText(qf6.M0(2131744813, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level - 1)));
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = yze.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                vnVar.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level)));
                vnVar2.setText(qf6.a0(null, null, 2131744814, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) vnVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(gq8 gq8Var) {
        this.F = gq8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = yze.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        vn vnVar = this.w;
        ((FrameLayout.LayoutParams) vnVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        vnVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        String str;
        vn vnVar = this.w;
        int i2 = this.r;
        q76 q76Var = this.e;
        if (i == 6) {
            if (q76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new no2(i2, 0), 0, 1, 0);
                if (ygc.h(ygc.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                q76Var.f = spannableStringBuilder;
            }
            vnVar.setText("4 GB");
        } else if (i == 11) {
            if (q76Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new no2(i2, 0), 0, 1, 0);
                q76Var.f = spannableStringBuilder2;
            }
            vnVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        vn vnVar;
        vn vnVar2;
        stb stbVar = this.T;
        try {
            if (this.o0 && (vnVar2 = this.O) != null) {
                vnVar2.setTextColor(wtb.v0(wtb.G6, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            if (this.m0 && (vnVar = this.w) != null) {
                vnVar.setTextColor(wtb.v0(wtb.G6, stbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(wtb.v0(i, stbVar));
                hp0 hp0Var = this.J;
                if (hp0Var != null) {
                    hp0Var.invalidate();
                }
                q76 q76Var = this.e;
                if (q76Var != null) {
                    q76Var.invalidate();
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, stb stbVar) {
        this(context, i, i2, i3, 0.5f, stbVar);
    }
}
