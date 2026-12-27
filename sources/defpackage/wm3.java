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
public final class wm3 extends FrameLayout {
    public i5b H;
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
    public final aqb S;
    public float T;
    public float U;
    public vj9 V;
    public om3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public ey0 e;
    public final go e0;
    public TLRPC.User f;
    public final oo3 f0;
    public TLRPC.Chat h;
    public final je0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final je0 w;
    public boolean x;
    public final FrameLayout y;

    public wm3(oo3 oo3Var, Context context) {
        super(context);
        boolean z;
        this.f0 = oo3Var;
        this.n = new je0((krd) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new je0((krd) null);
        this.x = true;
        aqb aqbVar = new aqb(null, true);
        this.S = aqbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new go(this, 0L, 350L, d93.h);
        if (oo3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        aqbVar.o = z;
        aqbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, tzg.c(-2.0f, -1));
        imageReceiver.p0(an.M(48.0f) / 2);
        imageReceiver2.p0(an.M(48.0f) / 2);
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
        i5b i5bVar = new i5b(getContext());
        this.H = i5bVar;
        i5bVar.setTypeface(an.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        i5b i5bVar2 = this.H;
        textColor = this.f0.getTextColor();
        i5bVar2.setTextColor(textColor);
        e38.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, tzg.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(an.M(48.0f) / 2);
        this.s.p0(an.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        oo3 oo3Var = this.f0;
        Paint paint = oo3Var.L;
        int i2 = oo3Var.b;
        Paint paint2 = oo3Var.K;
        npb npbVar = oo3Var.s;
        Drawable drawable = oo3Var.c;
        if (this.J && !npbVar.J(this.I) && Utilities.x(npbVar.E(this.I))) {
            float M = f + an.M(16.0f);
            float M2 = f2 + an.M(16.0f);
            paint2.setColor(ord.q1(f3, oo3Var.f(ord.Ql)));
            if (i2 == 0) {
                paint.setColor(ord.q1(f3, oo3Var.f(ord.m8)));
            } else {
                paint.setColor(ord.q1(f3, oo3Var.f(ord.G8)));
            }
            canvas.drawCircle(M, M2, an.M(11.0f), paint);
            canvas.drawCircle(M, M2, an.M(9.0f), paint2);
            if (i2 == 0) {
                i = ord.m8;
            } else {
                i = ord.G8;
            }
            int f4 = oo3Var.f(i);
            if (f4 != oo3Var.e) {
                oo3Var.e = f4;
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
        oo3 oo3Var = this.f0;
        if (i3 != 0 || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            oo3Var.h.invalidate();
        }
        if (this.R) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(oo3Var.R / oo3Var.F0, 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = an.M(26.33f);
        return an.V1(an.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.f0.g0) + (an.V1(an.M(48.0f), M, this.N) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            oo3 oo3Var = this.f0;
            qm3 qm3Var = oo3Var.r;
            if (parent == qm3Var) {
                qm3Var.invalidate();
            } else {
                oo3Var.invalidate();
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
        ey0 ey0Var = this.e;
        if (ey0Var != null) {
            ey0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.R) {
            i3 = an.M(70.0f);
        } else {
            i3 = this.f0.Q;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(81.0f), 1073741824));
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
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
                    this.f = b2;
                    this.h = null;
                    user = b2;
                } else {
                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
                    this.h = O0;
                    this.f = null;
                    user = O0;
                }
                if (user != null) {
                    je0 je0Var = this.w;
                    je0Var.o(user);
                    imageReceiver.T(user, je0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        aqb aqbVar = this.S;
        if (z && aqbVar.H == null) {
            aqbVar.H = new p71(this, 1.5f, 5.0f);
        }
        p71 p71Var = aqbVar.H;
        if (p71Var != null) {
            p71Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            oo3 oo3Var = this.f0;
            qm3 qm3Var = oo3Var.r;
            if (parent == qm3Var) {
                qm3Var.invalidate();
            }
            oo3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
