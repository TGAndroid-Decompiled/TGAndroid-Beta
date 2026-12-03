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
public class LimitPreviewView extends LinearLayout implements otb {
    public static final int p0 = 0;
    public ViewGroup E;
    public fq8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final gp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final un O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final rtb T;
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
    public final o76 e;
    public boolean e0;
    public boolean f;
    public p76 f0;
    public final dl3 g0;
    public float h;
    public final dl3 h0;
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
    public final un w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, rtb rtbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = rtbVar;
        this.a = yze.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, ol.M(16.0f), 0, 0);
            o76 o76Var = new o76(this, context);
            this.e = o76Var;
            j(i2, false);
            o76Var.setPadding(ol.M(19.0f), ol.M(6.0f), ol.M(19.0f), ol.M(14.0f));
            addView(o76Var, sye.p(-2, -2, 0.0f, 3));
        }
        dl3 dl3Var = new dl3(this, context, true);
        this.g0 = dl3Var;
        un unVar = new un(context, false, false, false);
        this.O = unVar;
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        unVar.setText(of6.M0(2131748724, null));
        unVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(ol.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        uub.X(textView, wtb.G6, rtbVar);
        if (of6.a0) {
            dl3Var.addView(unVar, sye.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            dl3Var.addView(textView, sye.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            dl3Var.addView(unVar, sye.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            dl3Var.addView(textView, sye.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        dl3 dl3Var2 = new dl3(this, context, false);
        this.h0 = dl3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(ol.o());
        textView2.setText(of6.M0(2131748722, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        un unVar2 = new un(context, false, false, false);
        this.w = unVar2;
        unVar2.setTextSize(ol.M(14.0f));
        unVar2.setTypeface(ol.o());
        unVar2.setText(String.format("%d", Integer.valueOf(i3)));
        unVar2.setGravity(21);
        setPremiumCountColor(true);
        if (of6.a0) {
            dl3Var2.addView(textView2, sye.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            dl3Var2.addView(unVar2, sye.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            dl3Var2.addView(textView2, sye.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            dl3Var2.addView(unVar2, sye.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        gp0 gp0Var = new gp0(this, context, rtbVar);
        this.J = gp0Var;
        gp0Var.addView(dl3Var, sye.c(30.0f, -1));
        gp0Var.addView(dl3Var2, sye.c(30.0f, -1));
        addView(gp0Var, sye.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = ol.M(14.0f);
        o76 o76Var = this.e;
        o76Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (o76Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - o76Var.getMeasuredWidth(), M2));
        if (o76Var.s != f) {
            o76Var.s = f;
            o76Var.w = true;
            o76Var.invalidate();
        }
        o76Var.setPivotX(o76Var.getMeasuredWidth() * f);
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
        ol.r(this.l0);
        this.l0 = null;
        int i = wtb.Fi;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        gp0 gp0Var = this.J;
        un unVar = this.w;
        un unVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                unVar2.setText("");
                unVar.setText(of6.M0(2131744816, null));
                setRatingPaintColorKey(wtb.nk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(i3 - 1)));
                    unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating2.level)));
                    unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            gp0Var.requestLayout();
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
            gp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = unVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            unVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(j63Var).start();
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
            ol.e3(runnable, 600L);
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
            gp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = unVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            j63 j63Var2 = j63.h;
            duration2.setInterpolator(j63Var2).start();
            unVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(j63Var2).start();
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
            ol.e3(runnable2, 600L);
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
        un unVar = this.w;
        un unVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            unVar2.setText("");
            unVar.setText(of6.M0(2131744816, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level - 1)));
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                o76 o76Var = this.e;
                o76Var.setScaleX(0.6f);
                o76Var.setScaleY(0.6f);
                o76Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                unVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(j63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        o76 o76Var2 = this.e;
        o76Var2.setScaleX(0.6f);
        o76Var2.setScaleY(0.6f);
        o76Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        j63 j63Var2 = j63.h;
        duration2.setInterpolator(j63Var2).start();
        unVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(j63Var2).start();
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
        un unVar = this.w;
        un unVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            unVar2.setText("");
            unVar.setText(of6.M0(2131744816, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level - 1)));
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = yze.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                o76 o76Var = this.e;
                o76Var.setScaleX(0.6f);
                o76Var.setScaleY(0.6f);
                o76Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                unVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(j63Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        o76 o76Var2 = this.e;
        o76Var2.setScaleX(0.6f);
        o76Var2.setScaleY(0.6f);
        o76Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        j63 j63Var2 = j63.h;
        duration2.setInterpolator(j63Var2).start();
        unVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(j63Var2).start();
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        un unVar = this.O;
        un unVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            unVar.setText(of6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            unVar2.setText(of6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = yze.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            unVar.setText(of6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level)));
            unVar2.setText(of6.a0("BoostsLevel", null, 2131753145, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) unVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new mo2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = of6.S(null, i);
        } else {
            E = of6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = of6.S(null, i2);
        } else {
            E2 = of6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new zk((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        o76 o76Var = this.e;
        o76Var.f = spannableStringBuilder;
        o76Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        mo2 mo2Var;
        char c;
        if (i < 0) {
            mo2Var = new mo2(2131232878, 0);
        } else {
            mo2Var = new mo2(this.r, 0);
            float f = this.s;
            mo2Var.I = f;
            mo2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(mo2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) of6.E(i, ','));
        }
        o76 o76Var = this.e;
        if (!z) {
            o76Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = o76Var.f;
            o76Var.f = spannableStringBuilder;
            TextPaint textPaint = o76Var.c;
            ArrayList arrayList = o76Var.h;
            if (o76Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(o76Var.f);
                int i2 = 0;
                for (int length = o76Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != o76Var.f.charAt(length) && Character.isDigit(o76Var.f.charAt(length))) {
                        n76 n76Var = new n76();
                        arrayList.add(n76Var);
                        n76Var.e = o76Var.d.getSecondaryHorizontal(length);
                        n76Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) o76Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = n76Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(o76Var.f.charAt(length)), textPaint, (int) o76Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new c03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                o76Var.n = new StaticLayout(spannableStringBuilder3, textPaint, ol.M(12.0f) + ((int) o76Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    o76Var.r = true;
                    n76 n76Var2 = (n76) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    n76Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new l76(o76Var, n76Var2, (byte) 0));
                    n76Var2.f.addListener(new m76(o76Var, n76Var2, (byte) 1));
                    n76Var2.f.setInterpolator(j63.g);
                    n76Var2.f.setDuration(250L);
                    n76Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    n76Var2.f.start();
                }
            }
        }
        o76Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(wtb.Fi);
        this.a = ol.y1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(of6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = of6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        un unVar = this.w;
        unVar.setText(H);
        ((FrameLayout.LayoutParams) unVar.getLayoutParams()).gravity = 5;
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

    public void setDarkGradientProvider(p76 p76Var) {
        this.f0 = p76Var;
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
        un unVar = this.O;
        un unVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            unVar.setText("");
            unVar2.setText(of6.M0(2131744816, null));
            setRatingPaintColorKey(wtb.nk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level - 1)));
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = yze.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                unVar.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level)));
                unVar2.setText(of6.a0(null, null, 2131744817, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) unVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(fq8 fq8Var) {
        this.F = fq8Var;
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
        un unVar = this.w;
        ((FrameLayout.LayoutParams) unVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        unVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        String str;
        un unVar = this.w;
        int i2 = this.r;
        o76 o76Var = this.e;
        if (i == 6) {
            if (o76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new mo2(i2, 0), 0, 1, 0);
                if (xgc.h(xgc.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                o76Var.f = spannableStringBuilder;
            }
            unVar.setText("4 GB");
        } else if (i == 11) {
            if (o76Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new mo2(i2, 0), 0, 1, 0);
                o76Var.f = spannableStringBuilder2;
            }
            unVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        un unVar;
        un unVar2;
        rtb rtbVar = this.T;
        try {
            if (this.o0 && (unVar2 = this.O) != null) {
                unVar2.setTextColor(wtb.v0(wtb.G6, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            if (this.m0 && (unVar = this.w) != null) {
                unVar.setTextColor(wtb.v0(wtb.G6, rtbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(wtb.v0(i, rtbVar));
                gp0 gp0Var = this.J;
                if (gp0Var != null) {
                    gp0Var.invalidate();
                }
                o76 o76Var = this.e;
                if (o76Var != null) {
                    o76Var.invalidate();
                }
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, rtb rtbVar) {
        this(context, i, i2, i3, 0.5f, rtbVar);
    }
}
