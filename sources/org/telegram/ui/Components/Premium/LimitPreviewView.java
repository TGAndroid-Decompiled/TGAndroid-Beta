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
public class LimitPreviewView extends LinearLayout implements e8c {
    public static final int s0 = 0;
    public ViewGroup H;
    public c29 I;
    public int J;
    public boolean K;
    public boolean L;
    public final ir0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final kp R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final h8c W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final xg6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public yg6 i0;
    public final sp3 j0;
    public final sp3 k0;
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

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, h8c h8cVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = h8cVar;
        this.a = qhf.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, cn.M(16.0f), 0, 0);
            xg6 xg6Var = new xg6(this, context);
            this.e = xg6Var;
            j(i2, false);
            xg6Var.setPadding(cn.M(19.0f), cn.M(6.0f), cn.M(19.0f), cn.M(14.0f));
            addView(xg6Var, mgf.p(-2, -2, 0.0f, 3));
        }
        sp3 sp3Var = new sp3(this, context, true);
        this.j0 = sp3Var;
        kp kpVar = new kp(context, false, false, false);
        this.R = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setText(xo6.M0(2131748617, null));
        kpVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(cn.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        n9c.X(textView, l8c.A6, h8cVar);
        if (xo6.a0) {
            sp3Var.addView(kpVar, mgf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var.addView(textView, mgf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            sp3Var.addView(kpVar, mgf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var.addView(textView, mgf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        sp3 sp3Var2 = new sp3(this, context, false);
        this.k0 = sp3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        kp kpVar2 = new kp(context, false, false, false);
        this.w = kpVar2;
        kpVar2.setTextSize(cn.M(14.0f));
        kpVar2.setTypeface(cn.o());
        kpVar2.setText(String.format("%d", Integer.valueOf(i3)));
        kpVar2.setGravity(21);
        setPremiumCountColor(true);
        if (xo6.a0) {
            sp3Var2.addView(textView2, mgf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var2.addView(kpVar2, mgf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            sp3Var2.addView(textView2, mgf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var2.addView(kpVar2, mgf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        ir0 ir0Var = new ir0(this, context, h8cVar);
        this.M = ir0Var;
        ir0Var.addView(sp3Var, mgf.c(30.0f, -1));
        ir0Var.addView(sp3Var2, mgf.c(30.0f, -1));
        addView(ir0Var, mgf.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        xg6 xg6Var = this.e;
        xg6Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (xg6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - xg6Var.getMeasuredWidth(), M2));
        if (xg6Var.s != f) {
            xg6Var.s = f;
            xg6Var.w = true;
            xg6Var.invalidate();
        }
        xg6Var.setPivotX(xg6Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.r0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = l8c.u0(l8c.A6, this.W);
        }
        this.R.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.p0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = l8c.u0(l8c.A6, this.W);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(l8c.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        cn.r(this.o0);
        this.o0 = null;
        int i = l8c.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        ir0 ir0Var = this.M;
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                kpVar2.setText("");
                kpVar.setText(xo6.M0(2131744623, null));
                setRatingPaintColorKey(l8c.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(i3 - 1)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = qhf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            ir0Var.requestLayout();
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
            ir0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(m93Var).start();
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
            ir0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            m93 m93Var2 = m93.h;
            duration2.setInterpolator(m93Var2).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(m93Var2).start();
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
        setRatingPaintColorKey(l8c.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i <= 0) {
            this.a = 0.0f;
            kpVar2.setText("");
            kpVar.setText(xo6.M0(2131744623, null));
            setRatingPaintColorKey(l8c.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = qhf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                xg6 xg6Var = this.e;
                xg6Var.setScaleX(0.6f);
                xg6Var.setScaleY(0.6f);
                xg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        xg6 xg6Var2 = this.e;
        xg6Var2.setScaleX(0.6f);
        xg6Var2.setScaleY(0.6f);
        xg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        m93 m93Var2 = m93.h;
        duration2.setInterpolator(m93Var2).start();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var2).start();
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
        setRatingPaintColorKey(l8c.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        if (i <= 0) {
            this.a = 0.5f;
            kpVar2.setText("");
            kpVar.setText(xo6.M0(2131744623, null));
            setRatingPaintColorKey(l8c.fk);
            this.P = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = qhf.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                xg6 xg6Var = this.e;
                xg6Var.setScaleX(0.6f);
                xg6Var.setScaleY(0.6f);
                xg6Var.setAlpha(0.0f);
                this.a0 = true;
                this.b0 = true;
                this.c0 = z;
                this.e0 = this.n;
                this.M.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var).start();
                setPremiumCountColor(this.P);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        xg6 xg6Var2 = this.e;
        xg6Var2.setScaleX(0.6f);
        xg6Var2.setScaleY(0.6f);
        xg6Var2.setAlpha(0.0f);
        this.a0 = true;
        this.b0 = true;
        this.c0 = z;
        this.e0 = this.n;
        this.M.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        m93 m93Var2 = m93.h;
        duration2.setInterpolator(m93Var2).start();
        kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var2).start();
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
            kpVar.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            kpVar2.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = qhf.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            kpVar.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
            kpVar2.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new pr2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = xo6.S(null, i);
        } else {
            E = xo6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = xo6.S(null, i2);
        } else {
            E2 = xo6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new nm((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        xg6 xg6Var = this.e;
        xg6Var.f = spannableStringBuilder;
        xg6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        pr2 pr2Var;
        char c;
        if (i < 0) {
            pr2Var = new pr2(2131232890, 0);
        } else {
            pr2Var = new pr2(this.r, 0);
            float f = this.s;
            pr2Var.L = f;
            pr2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(pr2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) xo6.E(i, ','));
        }
        xg6 xg6Var = this.e;
        if (!z) {
            xg6Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = xg6Var.f;
            xg6Var.f = spannableStringBuilder;
            TextPaint textPaint = xg6Var.c;
            ArrayList arrayList = xg6Var.h;
            if (xg6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xg6Var.f);
                int i2 = 0;
                for (int length = xg6Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != xg6Var.f.charAt(length) && Character.isDigit(xg6Var.f.charAt(length))) {
                        wg6 wg6Var = new wg6();
                        arrayList.add(wg6Var);
                        wg6Var.e = xg6Var.d.getSecondaryHorizontal(length);
                        wg6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) xg6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = wg6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(xg6Var.f.charAt(length)), textPaint, (int) xg6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new d33((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                xg6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, cn.M(12.0f) + ((int) xg6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    xg6Var.r = true;
                    wg6 wg6Var2 = (wg6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wg6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ug6(xg6Var, wg6Var2, (byte) 0));
                    wg6Var2.f.addListener(new vg6(xg6Var, wg6Var2, (byte) 1));
                    wg6Var2.f.setInterpolator(m93.g);
                    wg6Var2.f.setDuration(250L);
                    wg6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    wg6Var2.f.start();
                }
            }
        }
        xg6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.Q = true;
        setRatingPaintColorKey(l8c.xi);
        this.a = cn.B1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.R.setText(xo6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = xo6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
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
        this.y = qhf.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(yg6 yg6Var) {
        this.i0 = yg6Var;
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
        setRatingPaintColorKey(l8c.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        kp kpVar = this.R;
        kp kpVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            kpVar.setText("");
            kpVar2.setText(xo6.M0(2131744623, null));
            setRatingPaintColorKey(l8c.fk);
            this.P = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = qhf.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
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

    public void setStaticGradinet(c29 c29Var) {
        this.I = c29Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = qhf.a(i / i2, 0.0f, 1.0f);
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
        xg6 xg6Var = this.e;
        if (i == 6) {
            if (xg6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new pr2(i2, 0), 0, 1, 0);
                if (hwc.h(hwc.w0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                xg6Var.f = spannableStringBuilder;
            }
            kpVar.setText("4 GB");
        } else if (i == 11) {
            if (xg6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new pr2(i2, 0), 0, 1, 0);
                xg6Var.f = spannableStringBuilder2;
            }
            kpVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        kp kpVar;
        kp kpVar2;
        h8c h8cVar = this.W;
        try {
            if (this.r0 && (kpVar2 = this.R) != null) {
                kpVar2.setTextColor(l8c.u0(l8c.A6, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            if (this.p0 && (kpVar = this.w) != null) {
                kpVar.setTextColor(l8c.u0(l8c.A6, h8cVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(l8c.u0(i, h8cVar));
                ir0 ir0Var = this.M;
                if (ir0Var != null) {
                    ir0Var.invalidate();
                }
                xg6 xg6Var = this.e;
                if (xg6Var != null) {
                    xg6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, h8c h8cVar) {
        this(context, i, i2, i3, 0.5f, h8cVar);
    }
}
