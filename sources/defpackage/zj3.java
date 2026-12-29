package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class zj3 extends FrameLayout {
    public bwa H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final jgb S;
    public float T;
    public float U;
    public nc9 V;
    public rj3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public fx0 e;
    public final sn e0;
    public k2d f;
    public final rl3 f0;
    public bxb h;
    public final sd0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final sd0 w;
    public boolean x;
    public final FrameLayout y;

    public zj3(rl3 rl3Var, Context context) {
        super(context);
        boolean z;
        this.f0 = rl3Var;
        this.n = new sd0((ule) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new sd0((ule) null);
        this.x = true;
        jgb jgbVar = new jgb(null, true);
        this.S = jgbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new sn(this, 0L, 350L, i63.h);
        if (rl3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        jgbVar.o = z;
        jgbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, euh.c(-2.0f, -1));
        imageReceiver.o0(nm.M(48.0f) / 2);
        imageReceiver2.o0(nm.M(48.0f) / 2);
    }

    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() != null && getParent().getParent() != null && getParent().getParent().getParent() != null) {
            ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
        }
    }

    public final void b() {
        int textColor;
        bwa bwaVar = new bwa(getContext());
        this.H = bwaVar;
        bwaVar.setTypeface(nm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        bwa bwaVar2 = this.H;
        textColor = this.f0.getTextColor();
        bwaVar2.setTextColor(textColor);
        ex7.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, euh.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(nm.M(48.0f) / 2);
        this.s.o0(nm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        rl3 rl3Var = this.f0;
        Paint paint = rl3Var.L;
        int i2 = rl3Var.b;
        Paint paint2 = rl3Var.K;
        xfb xfbVar = rl3Var.s;
        Drawable drawable = rl3Var.c;
        if (this.J && !xfbVar.J(this.I) && Utilities.y(xfbVar.E(this.I))) {
            float M = f + nm.M(16.0f);
            float M2 = f2 + nm.M(16.0f);
            paint2.setColor(yle.q1(f3, rl3Var.f(yle.Ql)));
            if (i2 == 0) {
                paint.setColor(yle.q1(f3, rl3Var.f(yle.m8)));
            } else {
                paint.setColor(yle.q1(f3, rl3Var.f(yle.G8)));
            }
            canvas.drawCircle(M, M2, nm.M(11.0f), paint);
            canvas.drawCircle(M, M2, nm.M(9.0f), paint2);
            if (i2 == 0) {
                i = yle.m8;
            } else {
                i = yle.G8;
            }
            int f4 = rl3Var.f(i);
            if (f4 != rl3Var.e) {
                rl3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float i;
        int i2;
        int i3 = (this.N > f ? 1 : (this.N == f ? 0 : -1));
        rl3 rl3Var = this.f0;
        if (i3 != 0 || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            rl3Var.h.invalidate();
        }
        if (this.R) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(rl3Var.R / rl3Var.F0, 1.0f, 0.0f);
        }
        this.U = i;
        float f4 = i * this.T;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f4);
        if (f4 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        frameLayout.setVisibility(i2);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = nm.M(26.33f);
        return nm.V1(nm.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.f0.g0) + (nm.V1(nm.M(48.0f), M, this.N) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            rl3 rl3Var = this.f0;
            tj3 tj3Var = rl3Var.r;
            if (parent == tj3Var) {
                tj3Var.invalidate();
            } else {
                rl3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.H();
        this.s.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.J();
        this.s.J();
        this.S.g();
        fx0 fx0Var = this.e;
        if (fx0Var != null) {
            fx0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.R) {
            i3 = nm.M(70.0f);
        } else {
            i3 = this.f0.Q;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        k2d k2dVar;
        if (this.M != j) {
            this.M = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.L = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.f0.f;
                if (i > 0) {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                    this.f = b2;
                    this.h = null;
                    k2dVar = b2;
                } else {
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                    this.h = O0;
                    this.f = null;
                    k2dVar = O0;
                }
                if (k2dVar != null) {
                    sd0 sd0Var = this.w;
                    sd0Var.q(k2dVar);
                    imageReceiver.S(k2dVar, sd0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        jgb jgbVar = this.S;
        if (z && jgbVar.H == null) {
            jgbVar.H = new m61(this, 1.5f, 5.0f);
        }
        m61 m61Var = jgbVar.H;
        if (m61Var != null) {
            m61Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            rl3 rl3Var = this.f0;
            tj3 tj3Var = rl3Var.r;
            if (parent == tj3Var) {
                tj3Var.invalidate();
            }
            rl3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
