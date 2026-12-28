package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
public class Switch extends View implements tie {
    public int H;
    public int I;
    public Drawable J;
    public int K;
    public boolean L;
    public wu9 M;
    public final int[] N;
    public byte O;
    public boolean P;
    public Bitmap[] Q;
    public Canvas[] R;
    public Bitmap S;
    public Canvas T;
    public float U;
    public float V;
    public float W;
    public final fo0 a;
    public Paint a0;
    public final RectF b;
    public Paint b0;
    public float c;
    public final wie c0;
    public ObjectAnimator d;
    public int d0;
    public ObjectAnimator e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public int s;
    public float w;
    public int x;
    public int y;

    public Switch(Context context, wie wieVar) {
        super(context);
        this.a = new fo0(0, new ag0(this, (byte) 5), h63.h, 380L, true);
        this.w = 1.0f;
        this.x = aje.l7;
        this.y = aje.P6;
        int i = aje.X5;
        this.H = i;
        this.I = i;
        this.N = new int[]{16842910, 16842919};
        this.c0 = wieVar;
        this.b = new RectF();
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(nm.M(2.0f));
        setHapticFeedbackEnabled(true);
    }

    public final void b(int i, boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        float f3 = 0.0f;
        if (z != this.h) {
            this.h = z;
            if (this.f && z2) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", f2);
                this.d = ofFloat;
                ofFloat.setDuration(200L);
                this.d.addListener(new rob(this, (byte) 0));
                this.d.start();
            } else {
                ObjectAnimator objectAnimator = this.d;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                    this.d = null;
                }
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                setProgress(f);
            }
        }
        if (this.s != i) {
            this.s = i;
            if (this.f && z2) {
                if (i == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "iconProgress", f3);
                this.e = ofFloat2;
                ofFloat2.setDuration(200L);
                this.e.addListener(new rob(this, (byte) 1));
                this.e.start();
                return;
            }
            ObjectAnimator objectAnimator2 = this.e;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                this.e = null;
            }
            if (i == 0) {
                f3 = 1.0f;
            }
            setIconProgress(f3);
        }
    }

    public final void c(boolean z, boolean z2) {
        b(this.s, z, z2);
    }

    public final void d(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.H = i3;
        this.I = i4;
    }

    public float getIconProgress() {
        return this.w;
    }

    public float getProgress() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.Switch.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.h);
    }

    public void setDrawIconType(int i) {
        this.s = i;
    }

    public void setDrawRipple(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.Switch.setDrawRipple(boolean):void");
    }

    public void setIcon(int i) {
        int i2;
        if (i != 0) {
            Drawable mutate = getResources().getDrawable(i).mutate();
            this.J = mutate;
            if (mutate != null) {
                if (this.h) {
                    i2 = this.y;
                } else {
                    i2 = this.x;
                }
                int u0 = aje.u0(i2, this.c0);
                this.K = u0;
                mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            this.J = null;
        }
        invalidate();
    }

    public void setIconProgress(float f) {
        if (this.w == f) {
            return;
        }
        this.w = f;
        invalidate();
    }

    public void setOverrideColor(int i) {
        if (this.d0 != i) {
            if (this.Q == null) {
                try {
                    this.Q = new Bitmap[2];
                    this.R = new Canvas[2];
                    for (int i2 = 0; i2 < 2; i2++) {
                        this.Q[i2] = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        this.R[i2] = new Canvas(this.Q[i2]);
                    }
                    this.S = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    this.T = new Canvas(this.S);
                    Paint paint = new Paint(1);
                    this.a0 = paint;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    this.b0 = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    this.P = true;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (!this.P) {
                return;
            }
            this.d0 = i;
            this.U = 0.0f;
            this.V = 0.0f;
            this.W = 0.0f;
            invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.c == f) {
            return;
        }
        this.c = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        this.O = (byte) 0;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            wu9 wu9Var = this.M;
            if (wu9Var == null || drawable != wu9Var) {
                return false;
            }
            return true;
        }
        return true;
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnCheckedChangeListener(sob sobVar) {
    }
}
