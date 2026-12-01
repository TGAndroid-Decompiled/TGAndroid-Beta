package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class zma extends FrameLayout {
    public kz6 E;
    public int F;
    public bw8 G;
    public vba H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public atb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public fd3 d;
    public rc9 e;
    public rc9 f;
    public jla h;
    public yma n;
    public kla r;
    public tla s;
    public vla w;
    public hla x;
    public sla y;

    public zma(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(zma zmaVar, boolean z) {
        zmaVar.setDrawPageBackground(z);
    }

    public static void b(zma zmaVar, Drawable drawable) {
        zmaVar.setWallpaper(drawable);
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
            int v0 = etb.v0(etb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        bw8 bw8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        bw8 bw8Var2 = this.G;
        if (bw8Var2 != null && bw8Var2.getVisibility() == 0) {
            bb9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = gl.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += gl.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || foa.t0(i)) {
                    M += gl.M(42.0f);
                }
                this.G.setPivotX(bw8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - gl.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                foa.m1(this, null, false);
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
