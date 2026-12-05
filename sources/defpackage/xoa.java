package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class xoa extends FrameLayout {
    public p07 E;
    public int F;
    public yx8 G;
    public r3a H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public hvb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public yd3 d;
    public me9 e;
    public me9 f;
    public hna h;
    public woa n;
    public ina r;
    public rna s;
    public tna w;
    public fna x;
    public qna y;

    public xoa(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(xoa xoaVar, boolean z) {
        xoaVar.setDrawPageBackground(z);
    }

    public static void b(xoa xoaVar, Drawable drawable) {
        xoaVar.setWallpaper(drawable);
    }

    public void setDrawPageBackground(boolean z) {
        if (this.M != z) {
            this.M = z;
            invalidate();
        }
    }

    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.P;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.P = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = pl.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int v0 = lvb.v0(lvb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yx8 yx8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        yx8 yx8Var2 = this.G;
        if (yx8Var2 != null && yx8Var2.getVisibility() == 0) {
            ad9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = pl.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += pl.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || bqa.x0(i)) {
                    M += pl.M(42.0f);
                }
                this.G.setPivotX(yx8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - pl.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                bqa.q1(this, null, false);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.P && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
