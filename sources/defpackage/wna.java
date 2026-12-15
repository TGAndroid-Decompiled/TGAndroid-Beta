package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class wna extends Drawable {
    public final Paint a;
    public final eb9 b;
    public final Drawable c;
    public final ayb d;
    public int e;
    public int f;
    public int g;

    public wna(Context context, View view, boolean z, int i, ayb aybVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = aybVar;
        this.e = eyb.u0(eyb.Qk, aybVar);
        this.f = eyb.u0(eyb.Rk, aybVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, bm.M(56.0f), bm.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            eb9 eb9Var = new eb9(2131624235, bm.M(42.0f), bm.M(42.0f), true, null);
            this.b = eb9Var;
            eb9Var.N(view);
            bm.g3(new g05(eb9Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = o40.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        ayb aybVar = this.d;
        try {
            int u0 = eyb.u0(eyb.Qk, aybVar);
            int u02 = eyb.u0(eyb.Rk, aybVar);
            if (u0 != this.e || u02 != this.f) {
                this.e = u0;
                this.f = u02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, bm.M(56.0f), bm.M(56.0f), new int[]{u0, u02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
        paint.setAlpha(this.g);
        float min = (this.g / 255.0f) * (Math.min(getBounds().width(), getBounds().height()) / 2.0f);
        canvas.drawRoundRect(rectF, min, min, paint);
        canvas.restore();
        Drawable drawable = this.b;
        if (drawable != null) {
            f = 20.0f;
        } else {
            f = 15.0f;
        }
        int M = bm.M(f);
        Rect rect = bm.Q;
        rect.set(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
        if (drawable == null) {
            drawable = this.c;
        }
        if (drawable != null) {
            drawable.setBounds(rect);
            drawable.setAlpha(this.g);
            drawable.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return bm.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return bm.M(56.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.g = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
