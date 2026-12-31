package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public class xp8 extends FrameLayout implements vd6 {
    public ValueAnimator H;
    Path I;
    public final gf1 J;
    public boolean K;
    public final d79 L;
    public boolean M;
    public boolean N;
    public my2 O;
    public boolean P;
    public boolean Q;
    public final un R;
    public final un S;
    public mi2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final wue c;
    public float d;
    public boolean e;
    public long f;
    public final up8 h;
    public final vp8 n;
    public final vp8 r;
    public final int s;
    public boolean w;
    public float x;
    public final wp8 y;

    public xp8(int i, wue wueVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new up8(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new un(this);
        this.S = new un(this);
        this.U = 0.0f;
        this.s = i;
        gf1 gf1Var = new gf1();
        this.J = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
        LinearLayout j = dd8.j(context, 0);
        vp8 vp8Var = new vp8(this, context, (byte) 0);
        this.n = vp8Var;
        vp8Var.b(0.35f, 350L, t43.h);
        vp8Var.setGravity(17);
        vp8Var.setTextColor(-1);
        vp8Var.setTextSize(pm.M(14.0f));
        vp8Var.setTypeface(pm.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        wp8 wp8Var = new wp8(this, context);
        this.y = wp8Var;
        wp8Var.addView(j, g2i.e(-2, -2, 17));
        int p = en2.p(-1, 120);
        wp8Var.setBackground(ave.h0(i, i, i, i, 0, p, p));
        j.addView(vp8Var, g2i.r(-2, -2, 16));
        j.addView((View) imageView, g2i.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(wp8Var);
        setOutlineProvider(yqf.b);
        setClipToOutline(true);
        u8i.b(this, 0.02f, 1.2f);
        if (z) {
            vp8 vp8Var2 = new vp8(this, context, (byte) 1);
            this.r = vp8Var2;
            vp8Var2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
            vp8Var2.setGravity(17);
            bwe.U(vp8Var2, ave.Bi, wueVar);
            vp8Var2.setTextSize(pm.M(14.0f));
            vp8Var2.setTypeface(pm.o());
            vp8Var2.getDrawable().K = true;
            int M = pm.M(8.0f);
            int p2 = en2.p(-1, 120);
            vp8Var2.setBackground(ave.h0(M, M, M, M, 0, p2, p2));
            addView(vp8Var2);
            paint.setColor(ave.u0(ave.xi, wueVar));
            this.b = true;
            this.c = wueVar;
            e();
        }
    }

    @Override
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        vp8 vp8Var = this.n;
        if (z && vp8Var.c.h()) {
            vp8Var.a();
        }
        vp8Var.c(str, z, true);
        wp8 wp8Var = this.y;
        wp8Var.setContentDescription(str);
        if (!this.Q) {
            wp8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        vp8 vp8Var = this.r;
        vp8Var.c(charSequence, z2, true);
        vp8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
        }
        float f = 0.0f;
        if (!z) {
            if (this.w) {
                f = 1.0f;
            }
            this.x = f;
            e();
            return;
        }
        float f2 = this.x;
        if (this.w) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new vf0(this, (byte) 9));
        this.H.addListener(new eu7(this, (byte) 28));
        this.H.setDuration(250L);
        this.H.setInterpolator(t43.f);
        this.H.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        long j;
        long min;
        int i;
        int M;
        my2 my2Var = this.O;
        vp8 vp8Var = this.r;
        if (my2Var != null) {
            ly2 ly2Var = my2Var.a;
            if (ly2Var.g == 0) {
                M = 0;
            } else {
                M = pm.M(11.0f) + ly2Var.r;
            }
            un unVar = this.R;
            unVar.f(false, ((M * 0.85f) + pm.M(3.0f)) / 2.0f);
            float e = (vp8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + pm.M(3.0f);
            un unVar2 = this.S;
            unVar2.f(false, e);
            vp8Var.setTranslationX(-unVar.c);
            this.O.setTranslationX(unVar2.c - unVar.c);
        } else if (vp8Var != null) {
            vp8Var.setTranslationX(0.0f);
        }
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = n21.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        wue wueVar = this.c;
        boolean z4 = this.b;
        int i3 = this.s;
        Paint paint = this.a;
        if (i2 == 0 && this.K) {
            f = 1.0f;
            j = 0;
        } else if (this.P) {
            j = 0;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.f;
            if (j2 == 0) {
                f = 1.0f;
                min = 0;
            } else {
                f = 1.0f;
                min = Math.min(uptimeMillis - j2, 100L);
            }
            this.f = uptimeMillis;
            float f2 = (((float) min) * 0.96f) / 1000.0f;
            boolean z5 = this.e;
            float f3 = this.d;
            if (z5) {
                float f4 = f3 + f2;
                this.d = f4;
                if (f4 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f5 = f3 - f2;
                this.d = f5;
                if (f5 < f) {
                    this.e = true;
                }
            }
            kq8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, kq8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(ave.u0(ave.xi, wueVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        gf1 gf1Var = this.J;
        if (!z3) {
            gf1Var.f = getMeasuredWidth();
            gf1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            sh2 e2 = sh2.e();
            if (!z3 && gf1Var.g < f) {
                i = 30;
            } else {
                i = 15;
            }
            e2.c(i, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(ave.u0(ave.xi, wueVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.I.rewind();
                this.I.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.I);
                float f8 = i3;
                canvas.drawRoundRect(rectF, f8, f8, paint);
                canvas.restore();
            } else {
                float f9 = i3;
                canvas.drawRoundRect(rectF, f9, f9, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i;
        float f = this.x;
        vp8 vp8Var = this.r;
        vp8Var.setAlpha(f);
        vp8Var.setTranslationY((1.0f - this.x) * pm.M(12.0f));
        wp8 wp8Var = this.y;
        wp8Var.setAlpha(1.0f - this.x);
        wp8Var.setTranslationY((-pm.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        wp8Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        vp8Var.setVisibility(i2);
        invalidate();
    }

    public d79 getIconView() {
        return this.L;
    }

    public xo getTextView() {
        return this.n;
    }

    @Override
    public final boolean isEnabled() {
        return this.y.isEnabled();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.y.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setIcon(int i) {
        boolean z;
        d79 d79Var = this.L;
        d79Var.f(i, 24, 24, null);
        a79 animatedDrawable = d79Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        gf1 gf1Var = this.J;
        gf1Var.g = 2.0f;
        gf1Var.p = new up8(this, (byte) 1);
        invalidate();
        d79Var.setVisibility(0);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        if (this.V != z) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.W = null;
            }
            float f2 = this.U;
            this.V = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new c76(this, (byte) 25));
            this.W.addListener(new ij4(this, z, (byte) 23));
            this.W.setDuration(320L);
            this.W.setInterpolator(t43.h);
            this.W.start();
        }
    }

    public xp8(wue wueVar, Context context, boolean z) {
        this(pm.M(8.0f), wueVar, context, z);
    }
}
