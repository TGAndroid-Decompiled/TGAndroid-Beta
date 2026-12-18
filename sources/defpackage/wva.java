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
public final class wva extends Drawable {
    public final Paint a;
    public final bi9 b;
    public final Drawable c;
    public final f6c d;
    public int e;
    public int f;
    public int g;

    public wva(Context context, View view, boolean z, int i, f6c f6cVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = f6cVar;
        this.e = j6c.u0(j6c.Qk, f6cVar);
        this.f = j6c.u0(j6c.Rk, f6cVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, cm.M(56.0f), cm.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            bi9 bi9Var = new bi9(2131624248, cm.M(42.0f), cm.M(42.0f), true, null);
            this.b = bi9Var;
            bi9Var.N(view);
            cm.g3(new j45(bi9Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = y40.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        f6c f6cVar = this.d;
        try {
            int u0 = j6c.u0(j6c.Qk, f6cVar);
            int u02 = j6c.u0(j6c.Rk, f6cVar);
            if (u0 != this.e || u02 != this.f) {
                this.e = u0;
                this.f = u02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, cm.M(56.0f), cm.M(56.0f), new int[]{u0, u02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = cm.P;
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
        int M = cm.M(f);
        Rect rect = cm.Q;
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
        return cm.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cm.M(56.0f);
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
