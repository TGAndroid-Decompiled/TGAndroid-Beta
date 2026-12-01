package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class wma extends FrameLayout {
    public kz6 E;
    public int F;
    public xv8 G;
    public yba H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public vsb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public fd3 d;
    public nc9 e;
    public nc9 f;
    public gla h;
    public vma n;
    public hla r;
    public qla s;
    public sla w;
    public ela x;
    public pla y;

    public wma(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(wma wmaVar, boolean z) {
        wmaVar.setDrawPageBackground(z);
    }

    public static void b(wma wmaVar, Drawable drawable) {
        wmaVar.setWallpaper(drawable);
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
        int M = gl.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int v0 = zsb.v0(zsb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xv8 xv8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        xv8 xv8Var2 = this.G;
        if (xv8Var2 != null && xv8Var2.getVisibility() == 0) {
            xa9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = gl.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += gl.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || coa.t0(i)) {
                    M += gl.M(42.0f);
                }
                this.G.setPivotX(xv8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - gl.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                coa.m1(this, null, false);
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
