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
public class LimitPreviewView extends LinearLayout implements bwb {
    public static final int p0 = 0;
    public ViewGroup E;
    public rs8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final sp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final io O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final ewb T;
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
    public final j96 e;
    public boolean e0;
    public boolean f;
    public k96 f0;
    public final ml3 g0;
    public float h;
    public final ml3 h0;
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
    public final io w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, ewb ewbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = ewbVar;
        this.a = i2f.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, am.M(16.0f), 0, 0);
            j96 j96Var = new j96(this, context);
            this.e = j96Var;
            j(i2, false);
            j96Var.setPadding(am.M(19.0f), am.M(6.0f), am.M(19.0f), am.M(14.0f));
            addView(j96Var, b1f.p(-2, -2, 0.0f, 3));
        }
        ml3 ml3Var = new ml3(this, context, true);
        this.g0 = ml3Var;
        io ioVar = new io(context, false, false, false);
        this.O = ioVar;
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setTypeface(am.o());
        ioVar.setText(jh6.M0(2131748708, null));
        ioVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(am.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        hxb.X(textView, jwb.G6, ewbVar);
        if (jh6.a0) {
            ml3Var.addView(ioVar, b1f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            ml3Var.addView(textView, b1f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            ml3Var.addView(ioVar, b1f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            ml3Var.addView(textView, b1f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        ml3 ml3Var2 = new ml3(this, context, false);
        this.h0 = ml3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(am.o());
        textView2.setText(jh6.M0(2131748706, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        io ioVar2 = new io(context, false, false, false);
        this.w = ioVar2;
        ioVar2.setTextSize(am.M(14.0f));
        ioVar2.setTypeface(am.o());
        ioVar2.setText(String.format("%d", Integer.valueOf(i3)));
        ioVar2.setGravity(21);
        setPremiumCountColor(true);
        if (jh6.a0) {
            ml3Var2.addView(textView2, b1f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            ml3Var2.addView(ioVar2, b1f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            ml3Var2.addView(textView2, b1f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            ml3Var2.addView(ioVar2, b1f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        sp0 sp0Var = new sp0(this, context, ewbVar);
        this.J = sp0Var;
        sp0Var.addView(ml3Var, b1f.c(30.0f, -1));
        sp0Var.addView(ml3Var2, b1f.c(30.0f, -1));
        addView(sp0Var, b1f.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = am.M(14.0f);
        j96 j96Var = this.e;
        j96Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (j96Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - j96Var.getMeasuredWidth(), M2));
        if (j96Var.s != f) {
            j96Var.s = f;
            j96Var.w = true;
            j96Var.invalidate();
        }
        j96Var.setPivotX(j96Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int w0;
        this.o0 = !z;
        if (z) {
            w0 = -1;
        } else {
            w0 = jwb.w0(jwb.G6, this.T);
        }
        this.O.setTextColor(w0);
    }

    public void setPremiumCountColor(boolean z) {
        int w0;
        this.m0 = !z;
        if (z) {
            w0 = -1;
        } else {
            w0 = jwb.w0(jwb.G6, this.T);
        }
        this.w.setTextColor(w0);
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(jwb.w0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        am.r(this.l0);
        this.l0 = null;
        int i = jwb.Di;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        sp0 sp0Var = this.J;
        io ioVar = this.w;
        io ioVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                ioVar2.setText("");
                ioVar.setText(jh6.M0(2131744749, null));
                setRatingPaintColorKey(jwb.lk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(i3 - 1)));
                    ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = i2f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating2.level)));
                    ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            sp0Var.requestLayout();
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
            sp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = ioVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            ioVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(r63Var).start();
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
            am.g3(runnable, 600L);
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
            sp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ioVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            r63 r63Var2 = r63.h;
            duration2.setInterpolator(r63Var2).start();
            ioVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(r63Var2).start();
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
            am.g3(runnable2, 600L);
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
        setRatingPaintColorKey(jwb.Di);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        io ioVar = this.w;
        io ioVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            ioVar2.setText("");
            ioVar.setText(jh6.M0(2131744749, null));
            setRatingPaintColorKey(jwb.lk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = i2f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                j96 j96Var = this.e;
                j96Var.setScaleX(0.6f);
                j96Var.setScaleY(0.6f);
                j96Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                r63 r63Var = r63.h;
                duration.setInterpolator(r63Var).start();
                ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        j96 j96Var2 = this.e;
        j96Var2.setScaleX(0.6f);
        j96Var2.setScaleY(0.6f);
        j96Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        r63 r63Var2 = r63.h;
        duration2.setInterpolator(r63Var2).start();
        ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r63Var2).start();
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
        setRatingPaintColorKey(jwb.Di);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        io ioVar = this.w;
        io ioVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            ioVar2.setText("");
            ioVar.setText(jh6.M0(2131744749, null));
            setRatingPaintColorKey(jwb.lk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = i2f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                j96 j96Var = this.e;
                j96Var.setScaleX(0.6f);
                j96Var.setScaleY(0.6f);
                j96Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                r63 r63Var = r63.h;
                duration.setInterpolator(r63Var).start();
                ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        j96 j96Var2 = this.e;
        j96Var2.setScaleX(0.6f);
        j96Var2.setScaleY(0.6f);
        j96Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        r63 r63Var2 = r63.h;
        duration2.setInterpolator(r63Var2).start();
        ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r63Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        io ioVar = this.O;
        io ioVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            ioVar.setText(jh6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            ioVar2.setText(jh6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = i2f.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            ioVar.setText(jh6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
            ioVar2.setText(jh6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) ioVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new wo2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = jh6.S(null, i);
        } else {
            E = jh6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = jh6.S(null, i2);
        } else {
            E2 = jh6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new ll((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        j96 j96Var = this.e;
        j96Var.f = spannableStringBuilder;
        j96Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        wo2 wo2Var;
        char c;
        if (i < 0) {
            wo2Var = new wo2(2131232885, 0);
        } else {
            wo2Var = new wo2(this.r, 0);
            float f = this.s;
            wo2Var.I = f;
            wo2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(wo2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) jh6.E(i, ','));
        }
        j96 j96Var = this.e;
        if (!z) {
            j96Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = j96Var.f;
            j96Var.f = spannableStringBuilder;
            TextPaint textPaint = j96Var.c;
            ArrayList arrayList = j96Var.h;
            if (j96Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(j96Var.f);
                int i2 = 0;
                for (int length = j96Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != j96Var.f.charAt(length) && Character.isDigit(j96Var.f.charAt(length))) {
                        i96 i96Var = new i96();
                        arrayList.add(i96Var);
                        i96Var.e = j96Var.d.getSecondaryHorizontal(length);
                        i96Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) j96Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = i96Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(j96Var.f.charAt(length)), textPaint, (int) j96Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new j03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                j96Var.n = new StaticLayout(spannableStringBuilder3, textPaint, am.M(12.0f) + ((int) j96Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    j96Var.r = true;
                    i96 i96Var2 = (i96) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    i96Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new g96(j96Var, i96Var2, (byte) 0));
                    i96Var2.f.addListener(new h96(j96Var, i96Var2, (byte) 1));
                    i96Var2.f.setInterpolator(r63.g);
                    i96Var2.f.setDuration(250L);
                    i96Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    i96Var2.f.start();
                }
            }
        }
        j96Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(jwb.Di);
        this.a = am.A1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(jh6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = jh6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        io ioVar = this.w;
        ioVar.setText(H);
        ((FrameLayout.LayoutParams) ioVar.getLayoutParams()).gravity = 5;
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
        this.y = i2f.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(k96 k96Var) {
        this.f0 = k96Var;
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
        setRatingPaintColorKey(jwb.Di);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        io ioVar = this.O;
        io ioVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            ioVar.setText("");
            ioVar2.setText(jh6.M0(2131744749, null));
            setRatingPaintColorKey(jwb.lk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = i2f.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                ioVar.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level)));
                ioVar2.setText(jh6.a0(null, null, 2131744750, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) ioVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(rs8 rs8Var) {
        this.F = rs8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = i2f.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        io ioVar = this.w;
        ((FrameLayout.LayoutParams) ioVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        ioVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        String str;
        io ioVar = this.w;
        int i2 = this.r;
        j96 j96Var = this.e;
        if (i == 6) {
            if (j96Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new wo2(i2, 0), 0, 1, 0);
                if (djc.h(djc.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                j96Var.f = spannableStringBuilder;
            }
            ioVar.setText("4 GB");
        } else if (i == 11) {
            if (j96Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new wo2(i2, 0), 0, 1, 0);
                j96Var.f = spannableStringBuilder2;
            }
            ioVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        io ioVar;
        io ioVar2;
        ewb ewbVar = this.T;
        try {
            if (this.o0 && (ioVar2 = this.O) != null) {
                ioVar2.setTextColor(jwb.w0(jwb.G6, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            if (this.m0 && (ioVar = this.w) != null) {
                ioVar.setTextColor(jwb.w0(jwb.G6, ewbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(jwb.w0(i, ewbVar));
                sp0 sp0Var = this.J;
                if (sp0Var != null) {
                    sp0Var.invalidate();
                }
                j96 j96Var = this.e;
                if (j96Var != null) {
                    j96Var.invalidate();
                }
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, ewb ewbVar) {
        this(context, i, i2, i3, 0.5f, ewbVar);
    }
}
