package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public class x19 extends mf0 implements fs5 {
    public static final pn h0 = new pn("crossfadeProgress", (byte) 11);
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
    public iu5 a0;
    public boolean b0;
    public float c0;
    public y39 d0;
    public boolean e0;
    public float f0;
    public o39 g0;

    public x19(Context context) {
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
    public final void a(o39 o39Var) {
        this.g0 = o39Var;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public k02 getPrevFragment() {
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
        y39 y39Var = this.d0;
        if (y39Var != null) {
            y39Var.invalidate();
        }
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.J();
        iu5 iu5Var = this.a0;
        if (iu5Var != null) {
            iu5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        p39 p39Var;
        float f;
        ImageReceiver imageReceiver;
        boolean z2;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        y39 y39Var = this.d0;
        boolean z3 = true;
        if (y39Var != null && y39Var.getVisibility() == 0 && this.N && this.I > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            p39 blurDrawer = this.d0.getBlurDrawer();
            if (blurDrawer == null) {
                z3 = false;
            }
            boolean z4 = z3;
            p39Var = blurDrawer;
            z = z4;
        } else {
            p39Var = null;
        }
        if (this.e0) {
            f = (int) bm.O(3.5f);
        } else {
            f = 0.0f;
        }
        float f7 = ho4.f(1.0f, this.W, this.f0, (1.0f - this.c0) * f);
        qm qmVar = this.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = this.a;
        }
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = bm.P;
            rectF.set(f7, f7, measuredWidth - f7, measuredHeight - f7);
            float f8 = i2;
            this.O.addRoundRect(rectF, f8, f8, Path.Direction.CW);
            canvas.clipPath(this.O);
        }
        canvas.save();
        float f9 = this.S;
        float f10 = measuredWidth;
        float f11 = measuredHeight;
        canvas.scale(f9, f9, f10 / 2.0f, f11 / 2.0f);
        if (z) {
            if (this.H) {
                measuredHeight = Math.min(measuredHeight, measuredWidth);
            } else {
                measuredHeight = (int) (f11 - bm.V1(0.0f, this.M / this.J, this.I));
            }
        }
        ImageReceiver imageReceiver2 = this.U;
        if (imageReceiver2 != null) {
            float f12 = this.T;
            float f13 = (1.0f - f12) * 1.0f;
            if (f12 > 0.0f) {
                float f14 = imageReceiver2.L0;
                float f15 = imageReceiver2.M0;
                f3 = 2.0f;
                float f16 = imageReceiver2.N0;
                f2 = 0.0f;
                float f17 = imageReceiver2.O0;
                float alpha = imageReceiver2.getAlpha();
                i = 0;
                float f18 = f7 * 2.0f;
                z2 = z;
                f6 = f13;
                this.U.g0(f7, f7, f10 - f18, measuredHeight - f18);
                this.U.setAlpha(f12);
                this.U.g(canvas);
                this.U.g0(f14, f15, f16, f17);
                this.U.setAlpha(alpha);
            } else {
                z2 = z;
                f2 = 0.0f;
                f6 = f13;
                f3 = 2.0f;
                i = 0;
            }
            f4 = f6;
        } else {
            z2 = z;
            f2 = 0.0f;
            f3 = 2.0f;
            i = 0;
            f4 = 1.0f;
        }
        if (imageReceiver != null && f4 > f2 && (this.W < 1.0f || !this.b0)) {
            float f19 = f7 * f3;
            imageReceiver.g0(f7, f7, f10 - f19, measuredHeight - f19);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f4);
            if (this.R) {
                int i3 = imageReceiver.X0[i];
                if (z2) {
                    imageReceiver.o0(i);
                }
                imageReceiver.g(canvas);
                if (z2) {
                    imageReceiver.o0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.W > f2 && this.b0 && f4 > f2) {
            ImageReceiver imageReceiver3 = this.V;
            if (imageReceiver3.s() != null) {
                float f20 = f7 * f3;
                imageReceiver3.g0(f7, f7, f10 - f20, measuredHeight - f20);
                imageReceiver3.setAlpha(this.W * f4);
                imageReceiver3.g(canvas);
            } else {
                RectF rectF2 = this.P;
                float f21 = f2;
                rectF2.set(f21, f21, f10, measuredHeight);
                Paint paint = this.Q;
                paint.setAlpha((int) (this.W * f4 * 255.0f));
                float f22 = imageReceiver3.X0[0];
                canvas.drawRoundRect(rectF2, f22, f22, paint);
            }
        }
        if (z2) {
            float f23 = measuredHeight;
            canvas.translate(f7, f7 + f23);
            if (!this.H && !p39Var.a && this.d0.getRealPosition() != 0) {
                f5 = 1.0f;
            } else {
                f5 = 1.0f - this.I;
            }
            float f24 = f7 * f3;
            p39Var.d(canvas, this, f10 - f24, f23 - f24, true, f5, f4);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(y39 y39Var) {
        this.d0 = y39Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(iu5 iu5Var) {
        if (iu5Var != null) {
            this.V.e0(iu5Var.d);
        }
        iu5 iu5Var2 = this.a0;
        if (iu5Var2 != null) {
            iu5Var2.a();
            this.a0 = null;
        }
        this.a0 = iu5Var;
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
        this.V.o0(i);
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

    public final void w(gu5 gu5Var, String str, Drawable drawable) {
        this.V.a0(gu5Var, str, drawable, 0L, null, null, 0);
        iu5 iu5Var = this.a0;
        if (iu5Var != null) {
            iu5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        o39 o39Var = this.g0;
        if (o39Var != null) {
            o39Var.run();
        }
    }
}
