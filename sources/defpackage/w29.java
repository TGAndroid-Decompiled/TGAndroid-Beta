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
public final class w29 extends View implements uv7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public u29 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final sn L;
    public float M;
    public f5b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final u19 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final sx5 e;
    public final l39 e0;
    public final yy8 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public cu8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public v29 t0;
    public j15 u0;
    public j15 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public w29(Context context, int i, long j, sx5 sx5Var, yy8 yy8Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && fna.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new sn(this, 0L, 350L, h63.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new u19();
        this.a0 = new float[2];
        this.e0 = l39.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = sx5Var;
        this.f = yy8Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            yy8 yy8Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = yy8Var.getWidth() / 2.0f;
            }
            yy8Var.setPivotX(width);
            if (i != 0) {
                f2 = yy8Var.getHeight() / 2.0f;
            }
            yy8Var.setPivotY(f2);
            yy8Var.setScaleX(f);
            yy8Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w29.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w29.c():void");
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
            l39 l39Var = this.e0;
            if (z) {
                l39Var.b++;
                return;
            }
            l39Var.b = Math.max(0, l39Var.b - 1);
            if (l39Var.b == 0) {
                l39Var.t = 0.0d;
                j39 j39Var = l39Var.u;
                j39Var.c = 0.0d;
                j39Var.b = 0.0d;
                j39Var.a = 0.0d;
                j39Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r79) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w29.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        cu8 cu8Var = this.n;
        if (cu8Var == null) {
            cu8 cu8Var2 = new cu8((byte) 2, getContext(), this);
            this.n = cu8Var2;
            return cu8Var2;
        }
        return cu8Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        cu8 cu8Var = this.n;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (nm.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        yv7.f(this.c).b(this, yv7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u29 u29Var = (u29) obj;
            u29Var.l.b(this);
            w19 w19Var = u29Var.x;
            if (w19Var != null) {
                w19Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        yv7.f(this.c).n(this, yv7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u29 u29Var = (u29) obj;
            u29Var.l.o(this);
            w19 w19Var = u29Var.x;
            if (w19Var != null) {
                w19Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u29 u29Var;
        u29 u29Var2;
        u29 u29Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((u29) arrayList.get(i)).n.contains(x, y)) {
                        u29Var = (u29) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    u29Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = u29Var;
                if (u29Var != null) {
                    u29Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                u29 u29Var4 = this.G0;
                if (u29Var4 != u29Var && u29Var4 != null) {
                    u29Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    e21.u(getContext(), "https://t.me/nft/" + u29Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (u29Var2 = this.G0) != null) {
                u29Var2.o.c(false);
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
        cu8 cu8Var = this.n;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && fna.o() >= 2 && z) {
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

    public void setLensBackground(v29 v29Var) {
        this.t0 = v29Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
