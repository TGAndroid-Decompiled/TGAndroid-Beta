package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ypa extends FrameLayout {
    public n17 E;
    public int F;
    public dz8 G;
    public nx9 H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public ewb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public he3 d;
    public rf9 e;
    public rf9 f;
    public hoa h;
    public xpa n;
    public ioa r;
    public roa s;
    public toa w;
    public foa x;
    public qoa y;

    public ypa(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(ypa ypaVar, boolean z) {
        ypaVar.setDrawPageBackground(z);
    }

    public static void b(ypa ypaVar, Drawable drawable) {
        ypaVar.setWallpaper(drawable);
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
        int M = am.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int w0 = jwb.w0(jwb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(w0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dz8 dz8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        dz8 dz8Var2 = this.G;
        if (dz8Var2 != null && dz8Var2.getVisibility() == 0) {
            fe9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = am.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += am.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || era.x0(i)) {
                    M += am.M(42.0f);
                }
                this.G.setPivotX(dz8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - am.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                era.q1(this, null, false);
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
