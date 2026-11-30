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
public final class zga extends Drawable {
    public final Paint a;
    public final j49 b;
    public final Drawable c;
    public final kqb d;
    public int e;
    public int f;
    public int g;

    public zga(Context context, View view, boolean z, int i, kqb kqbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = 255;
        this.d = kqbVar;
        this.e = pqb.v0(pqb.Yk, kqbVar);
        this.f = pqb.v0(pqb.Zk, kqbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, gl.M(56.0f), gl.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (z) {
            j49 j49Var = new j49(2131624234, gl.M(42.0f), gl.M(42.0f), true, null);
            this.b = j49Var;
            j49Var.M(view);
            gl.e3(new bl1(j49Var, (byte) 8), 450L);
            this.c = null;
            return;
        }
        this.b = null;
        Drawable e = b00.e(context, i);
        this.c = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = this.a;
        kqb kqbVar = this.d;
        try {
            int v0 = pqb.v0(pqb.Yk, kqbVar);
            int v02 = pqb.v0(pqb.Zk, kqbVar);
            if (v0 != this.e || v02 != this.f) {
                this.e = v0;
                this.f = v02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, gl.M(56.0f), gl.M(56.0f), new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = gl.P;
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
        int M = gl.M(f);
        Rect rect = gl.Q;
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
        return gl.M(56.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(56.0f);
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
