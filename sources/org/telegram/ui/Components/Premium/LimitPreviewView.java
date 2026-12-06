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
public class LimitPreviewView extends LinearLayout implements kvb {
    public static final int p0 = 0;
    public ViewGroup E;
    public wr8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final mp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final ao O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final nvb T;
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
    public final e86 e;
    public boolean e0;
    public boolean f;
    public f86 f0;
    public final jl3 g0;
    public float h;
    public final jl3 h0;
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
    public final ao w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, nvb nvbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = nvbVar;
        this.a = t1f.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, ul.M(16.0f), 0, 0);
            e86 e86Var = new e86(this, context);
            this.e = e86Var;
            j(i2, false);
            e86Var.setPadding(ul.M(19.0f), ul.M(6.0f), ul.M(19.0f), ul.M(14.0f));
            addView(e86Var, n0f.p(-2, -2, 0.0f, 3));
        }
        jl3 jl3Var = new jl3(this, context, true);
        this.g0 = jl3Var;
        ao aoVar = new ao(context, false, false, false);
        this.O = aoVar;
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setTypeface(ul.o());
        aoVar.setText(fg6.M0(2131748725, null));
        aoVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(ul.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        qwb.X(textView, svb.G6, nvbVar);
        if (fg6.a0) {
            jl3Var.addView(aoVar, n0f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            jl3Var.addView(textView, n0f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            jl3Var.addView(aoVar, n0f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            jl3Var.addView(textView, n0f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        jl3 jl3Var2 = new jl3(this, context, false);
        this.h0 = jl3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(ul.o());
        textView2.setText(fg6.M0(2131748723, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        ao aoVar2 = new ao(context, false, false, false);
        this.w = aoVar2;
        aoVar2.setTextSize(ul.M(14.0f));
        aoVar2.setTypeface(ul.o());
        aoVar2.setText(String.format("%d", Integer.valueOf(i3)));
        aoVar2.setGravity(21);
        setPremiumCountColor(true);
        if (fg6.a0) {
            jl3Var2.addView(textView2, n0f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            jl3Var2.addView(aoVar2, n0f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            jl3Var2.addView(textView2, n0f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            jl3Var2.addView(aoVar2, n0f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        mp0 mp0Var = new mp0(this, context, nvbVar);
        this.J = mp0Var;
        mp0Var.addView(jl3Var, n0f.c(30.0f, -1));
        mp0Var.addView(jl3Var2, n0f.c(30.0f, -1));
        addView(mp0Var, n0f.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = ul.M(14.0f);
        e86 e86Var = this.e;
        e86Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (e86Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - e86Var.getMeasuredWidth(), M2));
        if (e86Var.s != f) {
            e86Var.s = f;
            e86Var.w = true;
            e86Var.invalidate();
        }
        e86Var.setPivotX(e86Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int w0;
        this.o0 = !z;
        if (z) {
            w0 = -1;
        } else {
            w0 = svb.w0(svb.G6, this.T);
        }
        this.O.setTextColor(w0);
    }

    public void setPremiumCountColor(boolean z) {
        int w0;
        this.m0 = !z;
        if (z) {
            w0 = -1;
        } else {
            w0 = svb.w0(svb.G6, this.T);
        }
        this.w.setTextColor(w0);
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(svb.w0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        ul.r(this.l0);
        this.l0 = null;
        int i = svb.Di;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        mp0 mp0Var = this.J;
        ao aoVar = this.w;
        ao aoVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                aoVar2.setText("");
                aoVar.setText(fg6.M0(2131744772, null));
                setRatingPaintColorKey(svb.lk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(i3 - 1)));
                    aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = t1f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating2.level)));
                    aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            mp0Var.requestLayout();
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
            mp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = aoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            aoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(n63Var).start();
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
            ul.f3(runnable, 600L);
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
            mp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = aoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            n63 n63Var2 = n63.h;
            duration2.setInterpolator(n63Var2).start();
            aoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(n63Var2).start();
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
            ul.f3(runnable2, 600L);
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
        setRatingPaintColorKey(svb.Di);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ao aoVar = this.w;
        ao aoVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            aoVar2.setText("");
            aoVar.setText(fg6.M0(2131744772, null));
            setRatingPaintColorKey(svb.lk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level - 1)));
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = t1f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                e86 e86Var = this.e;
                e86Var.setScaleX(0.6f);
                e86Var.setScaleY(0.6f);
                e86Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = aoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
                aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(n63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        e86 e86Var2 = this.e;
        e86Var2.setScaleX(0.6f);
        e86Var2.setScaleY(0.6f);
        e86Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = aoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        n63 n63Var2 = n63.h;
        duration2.setInterpolator(n63Var2).start();
        aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(n63Var2).start();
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
        setRatingPaintColorKey(svb.Di);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ao aoVar = this.w;
        ao aoVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            aoVar2.setText("");
            aoVar.setText(fg6.M0(2131744772, null));
            setRatingPaintColorKey(svb.lk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level - 1)));
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = t1f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                e86 e86Var = this.e;
                e86Var.setScaleX(0.6f);
                e86Var.setScaleY(0.6f);
                e86Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = aoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
                aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(n63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        e86 e86Var2 = this.e;
        e86Var2.setScaleX(0.6f);
        e86Var2.setScaleY(0.6f);
        e86Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = aoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        n63 n63Var2 = n63.h;
        duration2.setInterpolator(n63Var2).start();
        aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(n63Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        ao aoVar = this.O;
        ao aoVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            aoVar.setText(fg6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            aoVar2.setText(fg6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = t1f.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            aoVar.setText(fg6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level)));
            aoVar2.setText(fg6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) aoVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new ro2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = fg6.S(null, i);
        } else {
            E = fg6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = fg6.S(null, i2);
        } else {
            E2 = fg6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new fl((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        e86 e86Var = this.e;
        e86Var.f = spannableStringBuilder;
        e86Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        ro2 ro2Var;
        char c;
        if (i < 0) {
            ro2Var = new ro2(2131232882, 0);
        } else {
            ro2Var = new ro2(this.r, 0);
            float f = this.s;
            ro2Var.I = f;
            ro2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(ro2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) fg6.E(i, ','));
        }
        e86 e86Var = this.e;
        if (!z) {
            e86Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = e86Var.f;
            e86Var.f = spannableStringBuilder;
            TextPaint textPaint = e86Var.c;
            ArrayList arrayList = e86Var.h;
            if (e86Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(e86Var.f);
                int i2 = 0;
                for (int length = e86Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != e86Var.f.charAt(length) && Character.isDigit(e86Var.f.charAt(length))) {
                        d86 d86Var = new d86();
                        arrayList.add(d86Var);
                        d86Var.e = e86Var.d.getSecondaryHorizontal(length);
                        d86Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) e86Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = d86Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(e86Var.f.charAt(length)), textPaint, (int) e86Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new h03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                e86Var.n = new StaticLayout(spannableStringBuilder3, textPaint, ul.M(12.0f) + ((int) e86Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    e86Var.r = true;
                    d86 d86Var2 = (d86) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    d86Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new b86(e86Var, d86Var2, (byte) 0));
                    d86Var2.f.addListener(new c86(e86Var, d86Var2, (byte) 1));
                    d86Var2.f.setInterpolator(n63.g);
                    d86Var2.f.setDuration(250L);
                    d86Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    d86Var2.f.start();
                }
            }
        }
        e86Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(svb.Di);
        this.a = ul.z1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(fg6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = fg6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        ao aoVar = this.w;
        aoVar.setText(H);
        ((FrameLayout.LayoutParams) aoVar.getLayoutParams()).gravity = 5;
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
        this.y = t1f.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(f86 f86Var) {
        this.f0 = f86Var;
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
        setRatingPaintColorKey(svb.Di);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ao aoVar = this.O;
        ao aoVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            aoVar.setText("");
            aoVar2.setText(fg6.M0(2131744772, null));
            setRatingPaintColorKey(svb.lk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level - 1)));
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = t1f.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                aoVar.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level)));
                aoVar2.setText(fg6.a0(null, null, 2131744773, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) aoVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(wr8 wr8Var) {
        this.F = wr8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = t1f.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        ao aoVar = this.w;
        ((FrameLayout.LayoutParams) aoVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        aoVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        String str;
        ao aoVar = this.w;
        int i2 = this.r;
        e86 e86Var = this.e;
        if (i == 6) {
            if (e86Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new ro2(i2, 0), 0, 1, 0);
                if (uic.h(uic.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                e86Var.f = spannableStringBuilder;
            }
            aoVar.setText("4 GB");
        } else if (i == 11) {
            if (e86Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new ro2(i2, 0), 0, 1, 0);
                e86Var.f = spannableStringBuilder2;
            }
            aoVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        ao aoVar;
        ao aoVar2;
        nvb nvbVar = this.T;
        try {
            if (this.o0 && (aoVar2 = this.O) != null) {
                aoVar2.setTextColor(svb.w0(svb.G6, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            if (this.m0 && (aoVar = this.w) != null) {
                aoVar.setTextColor(svb.w0(svb.G6, nvbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(svb.w0(i, nvbVar));
                mp0 mp0Var = this.J;
                if (mp0Var != null) {
                    mp0Var.invalidate();
                }
                e86 e86Var = this.e;
                if (e86Var != null) {
                    e86Var.invalidate();
                }
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, nvb nvbVar) {
        this(context, i, i2, i3, 0.5f, nvbVar);
    }
}
