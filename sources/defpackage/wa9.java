package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.IntSupplier;
public final class wa9 extends View implements r28 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public ua9 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final io L;
    public float M;
    public qfb N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final s99 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final ff6 e;
    public final lb9 e0;
    public final t69 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public a79 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public va9 t0;
    public n55 u0;
    public n55 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public wa9(Context context, int i, long j, ff6 ff6Var, t69 t69Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && xwa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new io(this, 0L, 350L, k93.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new s99();
        this.a0 = new float[2];
        this.e0 = lb9.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = ff6Var;
        this.f = t69Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            t69 t69Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = t69Var.getWidth() / 2.0f;
            }
            t69Var.setPivotX(width);
            if (i != 0) {
                f2 = t69Var.getHeight() / 2.0f;
            }
            t69Var.setPivotY(f2);
            t69Var.setScaleX(f);
            t69Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa9.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa9.c():void");
    }

    public final void d() {
        boolean z;
        if (this.a && isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            lb9 lb9Var = this.e0;
            if (z) {
                lb9Var.b++;
                return;
            }
            lb9Var.b = Math.max(0, lb9Var.b - 1);
            if (lb9Var.b == 0) {
                lb9Var.t = 0.0d;
                jb9 jb9Var = lb9Var.u;
                jb9Var.c = 0.0d;
                jb9Var.b = 0.0d;
                jb9Var.a = 0.0d;
                jb9Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa9.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        a79 a79Var = this.n;
        if (a79Var == null) {
            a79 a79Var2 = new a79((byte) 1, getContext(), this);
            this.n = a79Var2;
            return a79Var2;
        }
        return a79Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        a79 a79Var = this.n;
        if (a79Var != null) {
            a79Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (cn.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        v28.f(this.c).b(this, v28.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ua9 ua9Var = (ua9) obj;
            ua9Var.l.b(this);
            u99 u99Var = ua9Var.x;
            if (u99Var != null) {
                u99Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        v28.f(this.c).n(this, v28.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ua9 ua9Var = (ua9) obj;
            ua9Var.l.o(this);
            u99 u99Var = ua9Var.x;
            if (u99Var != null) {
                u99Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ua9 ua9Var;
        ua9 ua9Var2;
        ua9 ua9Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((ua9) arrayList.get(i)).n.contains(x, y)) {
                        ua9Var = (ua9) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    ua9Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = ua9Var;
                if (ua9Var != null) {
                    ua9Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                ua9 ua9Var4 = this.G0;
                if (ua9Var4 != ua9Var && ua9Var4 != null) {
                    ua9Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    k31.u(getContext(), "https://t.me/nft/" + ua9Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (ua9Var2 = this.G0) != null) {
                ua9Var2.o.c(false);
                this.G0 = null;
            }
            if (this.G0 != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.x = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.h = z;
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        a79 a79Var = this.n;
        if (a79Var != null) {
            a79Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && xwa.o() >= 2 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a = z2;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.g0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.J = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(va9 va9Var) {
        this.t0 = va9Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
