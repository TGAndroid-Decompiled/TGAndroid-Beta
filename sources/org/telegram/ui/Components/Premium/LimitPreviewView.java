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
public class LimitPreviewView extends LinearLayout implements xxb {
    public static final int p0 = 0;
    public ViewGroup E;
    public vt8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final sp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final jo O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final ayb T;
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
    public final ia6 e;
    public boolean e0;
    public boolean f;
    public ja6 f0;
    public final am3 g0;
    public float h;
    public final am3 h0;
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

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, ayb aybVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = aybVar;
        this.a = o4f.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, bm.M(16.0f), 0, 0);
            ia6 ia6Var = new ia6(this, context);
            this.e = ia6Var;
            j(i2, false);
            ia6Var.setPadding(bm.M(19.0f), bm.M(6.0f), bm.M(19.0f), bm.M(14.0f));
            addView(ia6Var, j3f.p(-2, -2, 0.0f, 3));
        }
        am3 am3Var = new am3(this, context, true);
        this.g0 = am3Var;
        jo joVar = new jo(context, false, false, false);
        this.O = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setText(ii6.M0(2131748699, null));
        joVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(bm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        gzb.X(textView, eyb.A6, aybVar);
        if (ii6.a0) {
            am3Var.addView(joVar, j3f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            am3Var.addView(textView, j3f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            am3Var.addView(joVar, j3f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            am3Var.addView(textView, j3f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        am3 am3Var2 = new am3(this, context, false);
        this.h0 = am3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(bm.o());
        textView2.setText(ii6.M0(2131748697, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        jo joVar2 = new jo(context, false, false, false);
        this.w = joVar2;
        joVar2.setTextSize(bm.M(14.0f));
        joVar2.setTypeface(bm.o());
        joVar2.setText(String.format("%d", Integer.valueOf(i3)));
        joVar2.setGravity(21);
        setPremiumCountColor(true);
        if (ii6.a0) {
            am3Var2.addView(textView2, j3f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            am3Var2.addView(joVar2, j3f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            am3Var2.addView(textView2, j3f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            am3Var2.addView(joVar2, j3f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        sp0 sp0Var = new sp0(this, context, aybVar);
        this.J = sp0Var;
        sp0Var.addView(am3Var, j3f.c(30.0f, -1));
        sp0Var.addView(am3Var2, j3f.c(30.0f, -1));
        addView(sp0Var, j3f.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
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
        float M2 = bm.M(14.0f);
        ia6 ia6Var = this.e;
        ia6Var.setTranslationX(Utilities.i((Math.max(this.n, (getMeasuredWidth() - (M << 1)) * f) + M2) - (ia6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - M) - ia6Var.getMeasuredWidth(), M2));
        if (ia6Var.s != f) {
            ia6Var.s = f;
            ia6Var.w = true;
            ia6Var.invalidate();
        }
        ia6Var.setPivotX(ia6Var.getMeasuredWidth() * f);
    }

    public void setDefaultTextColor(boolean z) {
        int u0;
        this.o0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = eyb.u0(eyb.A6, this.T);
        }
        this.O.setTextColor(u0);
    }

    public void setPremiumCountColor(boolean z) {
        int u0;
        this.m0 = !z;
        if (z) {
            u0 = -1;
        } else {
            u0 = eyb.u0(eyb.A6, this.T);
        }
        this.w.setTextColor(u0);
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(eyb.u0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        bm.r(this.l0);
        this.l0 = null;
        int i = eyb.xi;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        sp0 sp0Var = this.J;
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i2 == i3) {
            long j = tl_starsRating2.stars;
            if (j <= 0) {
                this.a = 0.0f;
                joVar2.setText("");
                joVar.setText(ii6.M0(2131744733, null));
                setRatingPaintColorKey(eyb.fk);
                this.M = true;
                z = false;
            } else {
                z = false;
                long j2 = tl_starsRating2.next_level_stars;
                if (j2 == 0) {
                    this.a = 1.0f;
                    joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(i3 - 1)));
                    joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j3 = tl_starsRating2.current_level_stars;
                    this.a = o4f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                    joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating2.level)));
                    joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating2.level + 1)));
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
            ViewPropertyAnimator duration = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(f73Var).start();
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
            bm.g3(runnable, 600L);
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
            ViewPropertyAnimator duration2 = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            f73 f73Var2 = f73.h;
            duration2.setInterpolator(f73Var2).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(f73Var2).start();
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
            bm.g3(runnable2, 600L);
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
        setRatingPaintColorKey(eyb.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i <= 0) {
            this.a = 0.0f;
            joVar2.setText("");
            joVar.setText(ii6.M0(2131744733, null));
            setRatingPaintColorKey(eyb.fk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = o4f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(0.0f);
                ia6 ia6Var = this.e;
                ia6Var.setScaleX(0.6f);
                ia6Var.setScaleY(0.6f);
                ia6Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(f73Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(0.0f);
        ia6 ia6Var2 = this.e;
        ia6Var2.setScaleX(0.6f);
        ia6Var2.setScaleY(0.6f);
        ia6Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        f73 f73Var2 = f73.h;
        duration2.setInterpolator(f73Var2).start();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(f73Var2).start();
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
        setRatingPaintColorKey(eyb.xi);
        long j = tl_starsRating.stars;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jo joVar = this.w;
        jo joVar2 = this.O;
        if (i <= 0) {
            this.a = 0.5f;
            joVar2.setText("");
            joVar.setText(ii6.M0(2131744733, null));
            setRatingPaintColorKey(eyb.fk);
            this.M = true;
        } else {
            long j2 = tl_starsRating.next_level_stars;
            if (j2 == 0) {
                this.a = 1.0f;
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
            } else {
                long j3 = tl_starsRating.current_level_stars;
                z = false;
                this.a = o4f.a(((float) (j - j3)) / ((float) (j2 - j3)), 0.0f, 1.0f);
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level + 1)));
                setArrowX(1.0f);
                ia6 ia6Var = this.e;
                ia6Var.setScaleX(0.6f);
                ia6Var.setScaleY(0.6f);
                ia6Var.setAlpha(0.0f);
                this.U = true;
                this.V = true;
                this.W = z;
                this.b0 = this.n;
                this.J.requestLayout();
                requestLayout();
                ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(f73Var).start();
                setPremiumCountColor(this.M);
                setDefaultTextColor(true);
                i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            }
        }
        z = false;
        setArrowX(1.0f);
        ia6 ia6Var2 = this.e;
        ia6Var2.setScaleX(0.6f);
        ia6Var2.setScaleY(0.6f);
        ia6Var2.setAlpha(0.0f);
        this.U = true;
        this.V = true;
        this.W = z;
        this.b0 = this.n;
        this.J.requestLayout();
        requestLayout();
        ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
        f73 f73Var2 = f73.h;
        duration2.setInterpolator(f73Var2).start();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(f73Var2).start();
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
            joVar.setText(ii6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            joVar2.setText(ii6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = o4f.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            joVar.setText(ii6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
            joVar2.setText(ii6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new ip2(this.r, 0), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        if (i > 1200) {
            E = ii6.S(null, i);
        } else {
            E = ii6.E(i, ',');
        }
        spannableStringBuilder.append((CharSequence) E);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        if (i2 > 1200) {
            E2 = ii6.S(null, i2);
        } else {
            E2 = ii6.E(i2, ',');
        }
        spannableStringBuilder.append((CharSequence) E2);
        spannableStringBuilder.setSpan(new ml((byte) 2, 170, false), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        ia6 ia6Var = this.e;
        ia6Var.f = spannableStringBuilder;
        ia6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        ip2 ip2Var;
        char c;
        if (i < 0) {
            ip2Var = new ip2(2131232885, 0);
        } else {
            ip2Var = new ip2(this.r, 0);
            float f = this.s;
            ip2Var.I = f;
            ip2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(ip2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) ii6.E(i, ','));
        }
        ia6 ia6Var = this.e;
        if (!z) {
            ia6Var.f = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = ia6Var.f;
            ia6Var.f = spannableStringBuilder;
            TextPaint textPaint = ia6Var.c;
            ArrayList arrayList = ia6Var.h;
            if (ia6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ia6Var.f);
                int i2 = 0;
                for (int length = ia6Var.f.length() - 1; length >= 0; length--) {
                    if (length < spannableStringBuilder2.length()) {
                        c = spannableStringBuilder2.charAt(length);
                    } else {
                        c = ' ';
                    }
                    if (c != ia6Var.f.charAt(length) && Character.isDigit(ia6Var.f.charAt(length))) {
                        ha6 ha6Var = new ha6();
                        arrayList.add(ha6Var);
                        ha6Var.e = ia6Var.d.getSecondaryHorizontal(length);
                        ha6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(c);
                        int i4 = (int) ia6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = ha6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(ia6Var.f.charAt(length)), textPaint, (int) ia6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new w03((byte) 1), length, length + 1, 0);
                        i2 = i3;
                    }
                }
                ia6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, bm.M(12.0f) + ((int) ia6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ia6Var.r = true;
                    ha6 ha6Var2 = (ha6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ha6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new fa6(ia6Var, ha6Var2, (byte) 0));
                    ha6Var2.f.addListener(new ga6(ia6Var, ha6Var2, (byte) 1));
                    ha6Var2.f.setInterpolator(f73.g);
                    ha6Var2.f.setDuration(250L);
                    ha6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    ha6Var2.f.start();
                }
            }
        }
        ia6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(eyb.xi);
        this.a = bm.A1((float) j, (float) starGiftUpgradePrice.upgrade_stars, (float) starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(ii6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = ii6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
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
        this.y = o4f.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(ja6 ja6Var) {
        this.f0 = ja6Var;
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
        setRatingPaintColorKey(eyb.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        jo joVar = this.O;
        jo joVar2 = this.w;
        if (i <= 0) {
            this.a = 0.5f;
            joVar.setText("");
            joVar2.setText(ii6.M0(2131744733, null));
            setRatingPaintColorKey(eyb.fk);
            this.M = true;
        } else {
            long j3 = tl_starsRating.next_level_stars;
            if (j3 == 0) {
                this.a = 1.0f;
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level - 1)));
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = o4f.a(((float) (j2 - j)) / ((float) (j3 - j)), 0.0f, 1.0f);
                joVar.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level)));
                joVar2.setText(ii6.a0(null, null, 2131744734, Integer.valueOf(tl_starsRating.level + 1)));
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

    public void setStaticGradinet(vt8 vt8Var) {
        this.F = vt8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = o4f.a(i / i2, 0.0f, 1.0f);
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
        ia6 ia6Var = this.e;
        if (i == 6) {
            if (ia6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(i2, 0), 0, 1, 0);
                if (glc.h(glc.t0).p()) {
                    str = "4 GB";
                } else {
                    str = "2 GB";
                }
                spannableStringBuilder.append((CharSequence) str);
                ia6Var.f = spannableStringBuilder;
            }
            joVar.setText("4 GB");
        } else if (i == 11) {
            if (ia6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new ip2(i2, 0), 0, 1, 0);
                ia6Var.f = spannableStringBuilder2;
            }
            joVar.setText("");
        }
    }

    @Override
    public final void updateColors() {
        jo joVar;
        jo joVar2;
        ayb aybVar = this.T;
        try {
            if (this.o0 && (joVar2 = this.O) != null) {
                joVar2.setTextColor(eyb.u0(eyb.A6, aybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            if (this.m0 && (joVar = this.w) != null) {
                joVar.setTextColor(eyb.u0(eyb.A6, aybVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(eyb.u0(i, aybVar));
                sp0 sp0Var = this.J;
                if (sp0Var != null) {
                    sp0Var.invalidate();
                }
                ia6 ia6Var = this.e;
                if (ia6Var != null) {
                    ia6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, ayb aybVar) {
        this(context, i, i2, i3, 0.5f, aybVar);
    }
}
