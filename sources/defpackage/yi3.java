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
public final class yi3 extends FrameLayout {
    public qua E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final efb P;
    public float Q;
    public float R;
    public na9 S;
    public ri3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final gn b0;
    public boolean c;
    public final qk3 c0;
    public boolean d;
    public xw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final zc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final zc0 w;
    public boolean x;
    public final FrameLayout y;

    public yi3(qk3 qk3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = qk3Var;
        this.n = new zc0((iwb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new zc0((iwb) null);
        this.x = true;
        efb efbVar = new efb(null, true);
        this.P = efbVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new gn(this, 0L, 350L, t63.h);
        if (qk3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        efbVar.o = z;
        efbVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, k1f.c(-2.0f, -1));
        imageReceiver.q0(bm.M(48.0f) / 2);
        imageReceiver2.q0(bm.M(48.0f) / 2);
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
        qua quaVar = new qua(getContext());
        this.E = quaVar;
        quaVar.setTypeface(bm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(zi3.a(this.c0));
        dv7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, k1f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(bm.M(48.0f) / 2);
        this.s.q0(bm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        qk3 qk3Var = this.c0;
        Paint paint = qk3Var.I;
        int i2 = qk3Var.b;
        Paint paint2 = qk3Var.H;
        reb rebVar = qk3Var.s;
        Drawable drawable = qk3Var.c;
        if (this.G && !rebVar.J(this.F) && Utilities.x(rebVar.E(this.F))) {
            float M = f + bm.M(16.0f);
            float M2 = f2 + bm.M(16.0f);
            paint2.setColor(nwb.r1(f3, qk3Var.f(nwb.Wl)));
            if (i2 == 0) {
                paint.setColor(nwb.r1(f3, qk3Var.f(nwb.s8)));
            } else {
                paint.setColor(nwb.r1(f3, qk3Var.f(nwb.M8)));
            }
            canvas.drawCircle(M, M2, bm.M(11.0f), paint);
            canvas.drawCircle(M, M2, bm.M(9.0f), paint2);
            if (i2 == 0) {
                i = nwb.s8;
            } else {
                i = nwb.M8;
            }
            int f4 = qk3Var.f(i);
            if (f4 != qk3Var.e) {
                qk3Var.e = f4;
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
        int i3 = (this.K > f ? 1 : (this.K == f ? 0 : -1));
        qk3 qk3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            qk3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(qk3Var.O / qk3Var.C0, 1.0f, 0.0f);
        }
        this.R = i;
        float f4 = i * this.Q;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = bm.M(26.33f);
        return bm.U1(bm.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (bm.U1(bm.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qk3 qk3Var = this.c0;
            ti3 ti3Var = qk3Var.r;
            if (parent == ti3Var) {
                ti3Var.invalidate();
            } else {
                qk3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        this.s.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        this.s.K();
        this.P.g();
        xw0 xw0Var = this.e;
        if (xw0Var != null) {
            xw0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = bm.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.J != j) {
            this.J = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.c0.f;
                if (i > 0) {
                    TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                    this.f = X1;
                    this.h = null;
                    user = X1;
                } else {
                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    zc0 zc0Var = this.w;
                    zc0Var.o(user);
                    imageReceiver.U(user, zc0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        efb efbVar = this.P;
        if (z && efbVar.H == null) {
            efbVar.H = new e61(this, 1.5f, 5.0f);
        }
        e61 e61Var = efbVar.H;
        if (e61Var != null) {
            e61Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            qk3 qk3Var = this.c0;
            ti3 ti3Var = qk3Var.r;
            if (parent == ti3Var) {
                ti3Var.invalidate();
            }
            qk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
