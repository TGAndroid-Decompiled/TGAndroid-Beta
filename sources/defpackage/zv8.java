package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public class zv8 extends ne0 implements sra {
    public static final pm h0 = new pm("crossfadeProgress", (byte) 11);
    public boolean H;
    public float I;
    public float J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final Path O;
    public final RectF P;
    public final Paint Q;
    public boolean R;
    public float S;
    public float T;
    public ImageReceiver U;
    public final ImageReceiver V;
    public float W;
    public mq5 a0;
    public boolean b0;
    public float c0;
    public wx8 d0;
    public boolean e0;
    public float f0;
    public Runnable g0;

    public zv8(Context context) {
        super(context);
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.O = new Path();
        this.P = new RectF();
        this.R = true;
        this.S = 1.0f;
        this.b0 = true;
        this.f0 = 1.0f;
        this.g0 = null;
        setLayerType(2, null);
        this.V = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void d(Runnable runnable) {
        this.g0 = runnable;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public yz1 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        if (!this.N) {
            return getRoundRadius()[0];
        }
        return this.L;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        wx8 wx8Var = this.d0;
        if (wx8Var != null) {
            wx8Var.invalidate();
        }
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.K();
        mq5 mq5Var = this.a0;
        if (mq5Var != null) {
            mq5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        ox8 ox8Var;
        float f;
        ImageReceiver imageReceiver;
        boolean z2;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        wx8 wx8Var = this.d0;
        boolean z3 = true;
        if (wx8Var != null && wx8Var.getVisibility() == 0 && this.N && this.I > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ox8 blurDrawer = this.d0.getBlurDrawer();
            if (blurDrawer == null) {
                z3 = false;
            }
            boolean z4 = z3;
            ox8Var = blurDrawer;
            z = z4;
        } else {
            ox8Var = null;
        }
        if (this.e0) {
            f = (int) gl.O(3.5f);
        } else {
            f = 0.0f;
        }
        float z5 = of4.z(1.0f, this.W, this.f0, (1.0f - this.c0) * f);
        vl vlVar = this.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = this.a;
        }
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = gl.P;
            rectF.set(z5, z5, measuredWidth - z5, measuredHeight - z5);
            float f6 = i2;
            this.O.addRoundRect(rectF, f6, f6, Path.Direction.CW);
            canvas.clipPath(this.O);
        }
        canvas.save();
        float f7 = this.S;
        float f8 = measuredWidth;
        float f9 = measuredHeight;
        canvas.scale(f7, f7, f8 / 2.0f, f9 / 2.0f);
        if (z) {
            if (this.H) {
                measuredHeight = Math.min(measuredHeight, measuredWidth);
            } else {
                measuredHeight = (int) (f9 - gl.S1(0.0f, this.M / this.J, this.I));
            }
        }
        ImageReceiver imageReceiver2 = this.U;
        if (imageReceiver2 != null) {
            float f10 = this.T;
            float f11 = (1.0f - f10) * 1.0f;
            if (f10 > 0.0f) {
                float f12 = imageReceiver2.L0;
                float f13 = imageReceiver2.M0;
                f2 = 0.0f;
                float f14 = imageReceiver2.N0;
                i = 0;
                float f15 = imageReceiver2.O0;
                float alpha = imageReceiver2.getAlpha();
                float f16 = z5 * 2.0f;
                z2 = z;
                f5 = f11;
                this.U.i0(z5, z5, f8 - f16, measuredHeight - f16);
                this.U.setAlpha(f10);
                this.U.h(canvas, null);
                this.U.i0(f12, f13, f14, f15);
                this.U.setAlpha(alpha);
            } else {
                z2 = z;
                f2 = 0.0f;
                f5 = f11;
                i = 0;
            }
            f3 = f5;
        } else {
            z2 = z;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
        }
        if (imageReceiver != null && f3 > f2 && (this.W < 1.0f || !this.b0)) {
            float f17 = z5 * 2.0f;
            imageReceiver.i0(z5, z5, f8 - f17, measuredHeight - f17);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f3);
            if (this.R) {
                int i3 = imageReceiver.X0[i];
                if (z2) {
                    imageReceiver.q0(i);
                }
                imageReceiver.h(canvas, null);
                if (z2) {
                    imageReceiver.q0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.W > f2 && this.b0 && f3 > f2) {
            ImageReceiver imageReceiver3 = this.V;
            if (imageReceiver3.t() != null) {
                float f18 = z5 * 2.0f;
                imageReceiver3.i0(z5, z5, f8 - f18, measuredHeight - f18);
                imageReceiver3.setAlpha(this.W * f3);
                imageReceiver3.h(canvas, null);
            } else {
                RectF rectF2 = this.P;
                float f19 = f2;
                rectF2.set(f19, f19, f8, measuredHeight);
                Paint paint = this.Q;
                paint.setAlpha((int) (this.W * f3 * 255.0f));
                float f20 = imageReceiver3.X0[0];
                canvas.drawRoundRect(rectF2, f20, f20, paint);
            }
        }
        if (z2) {
            float f21 = measuredHeight;
            canvas.translate(z5, z5 + f21);
            if (!this.H && !ox8Var.a && this.d0.getRealPosition() != 0) {
                f4 = 1.0f;
            } else {
                f4 = 1.0f - this.I;
            }
            float f22 = z5 * 2.0f;
            ox8Var.d(canvas, this, f8 - f22, f21 - f22, true, f4, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(wx8 wx8Var) {
        this.d0 = wx8Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(mq5 mq5Var) {
        if (mq5Var != null) {
            this.V.g0(mq5Var.d);
        }
        mq5 mq5Var2 = this.a0;
        if (mq5Var2 != null) {
            mq5Var2.a();
            this.a0 = null;
        }
        this.a0 = mq5Var;
    }

    public void setHasStories(boolean z) {
        if (this.e0 == z) {
            return;
        }
        this.e0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.c0 == f) {
            return;
        }
        this.c0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.f0) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    @Override
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.V.q0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.K;
        this.K = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.N) {
            setRoundRadius(i);
            return;
        }
        this.L = i;
        setRoundRadius(i);
    }

    public final void v(int i) {
        this.M = i;
        this.N = true;
    }

    public final void w(jq5 jq5Var, String str, Drawable drawable) {
        this.V.c0(jq5Var, str, drawable, 0L, null, null, 0);
        mq5 mq5Var = this.a0;
        if (mq5Var != null) {
            mq5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }
}
