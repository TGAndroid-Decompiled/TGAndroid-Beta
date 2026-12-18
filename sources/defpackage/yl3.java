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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class yl3 extends FrameLayout {
    public t3b H;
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
    public final job S;
    public float T;
    public float U;
    public gi9 V;
    public rl3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public kx0 e;
    public final hn e0;
    public TLRPC.User f;
    public final qn3 f0;
    public TLRPC.Chat h;
    public final ld0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final ld0 w;
    public boolean x;
    public final FrameLayout y;

    public yl3(qn3 qn3Var, Context context) {
        super(context);
        boolean z;
        this.f0 = qn3Var;
        this.n = new ld0((f6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new ld0((f6c) null);
        this.x = true;
        job jobVar = new job(null, true);
        this.S = jobVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new hn(this, 0L, 350L, i83.h);
        if (qn3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        jobVar.o = z;
        jobVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, zdf.c(-2.0f, -1));
        imageReceiver.p0(cm.M(48.0f) / 2);
        imageReceiver2.p0(cm.M(48.0f) / 2);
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
        t3b t3bVar = new t3b(getContext());
        this.H = t3bVar;
        t3bVar.setTypeface(cm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        t3b t3bVar2 = this.H;
        textColor = this.f0.getTextColor();
        t3bVar2.setTextColor(textColor);
        v18.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, zdf.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(cm.M(48.0f) / 2);
        this.s.p0(cm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        qn3 qn3Var = this.f0;
        Paint paint = qn3Var.L;
        int i2 = qn3Var.b;
        Paint paint2 = qn3Var.K;
        vnb vnbVar = qn3Var.s;
        Drawable drawable = qn3Var.c;
        if (this.J && !vnbVar.J(this.I) && Utilities.x(vnbVar.E(this.I))) {
            float M = f + cm.M(16.0f);
            float M2 = f2 + cm.M(16.0f);
            paint2.setColor(j6c.p1(f3, qn3Var.f(j6c.Ql)));
            if (i2 == 0) {
                paint.setColor(j6c.p1(f3, qn3Var.f(j6c.m8)));
            } else {
                paint.setColor(j6c.p1(f3, qn3Var.f(j6c.G8)));
            }
            canvas.drawCircle(M, M2, cm.M(11.0f), paint);
            canvas.drawCircle(M, M2, cm.M(9.0f), paint2);
            if (i2 == 0) {
                i = j6c.m8;
            } else {
                i = j6c.G8;
            }
            int f4 = qn3Var.f(i);
            if (f4 != qn3Var.e) {
                qn3Var.e = f4;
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
        qn3 qn3Var = this.f0;
        if (i3 != 0 || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            qn3Var.h.invalidate();
        }
        if (this.R) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(qn3Var.R / qn3Var.F0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = cm.M(26.33f);
        return cm.U1(cm.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.f0.g0) + (cm.U1(cm.M(48.0f), M, this.N) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qn3 qn3Var = this.f0;
            tl3 tl3Var = qn3Var.r;
            if (parent == tl3Var) {
                tl3Var.invalidate();
            } else {
                qn3Var.invalidate();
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
        kx0 kx0Var = this.e;
        if (kx0Var != null) {
            kx0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.R) {
            i3 = cm.M(70.0f);
        } else {
            i3 = this.f0.Q;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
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
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    ld0 ld0Var = this.w;
                    ld0Var.o(user);
                    imageReceiver.T(user, ld0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        job jobVar = this.S;
        if (z && jobVar.H == null) {
            jobVar.H = new v61(this, 1.5f, 5.0f);
        }
        v61 v61Var = jobVar.H;
        if (v61Var != null) {
            v61Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qn3 qn3Var = this.f0;
            tl3 tl3Var = qn3Var.r;
            if (parent == tl3Var) {
                tl3Var.invalidate();
            }
            qn3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
