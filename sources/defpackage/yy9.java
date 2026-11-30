package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class yy9 extends View {
    public xy9 a;
    public final lm b;
    public final jl0 c;
    public e79 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final zy9 s;

    public yy9(zy9 zy9Var, Context context) {
        super(context);
        this.s = zy9Var;
        this.b = new lm(this, 0L, 260L, t43.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        g1f.a(this);
        ll0 ll0Var = zy9Var.w;
        if (ll0Var != null) {
            jl0 c = ll0Var.c(this, null, false);
            c.q(zy9Var.x);
            c.v(gl.M(5.0f));
            c.s = false;
            hl0 hl0Var = c.h0;
            if (hl0Var != null) {
                hl0Var.g(false);
            }
            km8.r(c, gl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        xy9 xy9Var = this.a;
        if (xy9Var != null) {
            xy9Var.o = z;
            lm lmVar = this.b;
            if (z2) {
                xy9Var.h = xy9Var.M;
                xy9Var.f = xy9Var.N;
                xy9Var.g = xy9Var.O;
                lmVar.e(true, 0.0f);
            } else {
                lmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            xy9 xy9Var = this.a;
            if (xy9Var != null) {
                xy9Var.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            xy9 xy9Var = this.a;
            if (xy9Var != null) {
                xy9Var.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        zy9 zy9Var = this.s;
        Paint paint = zy9Var.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        xy9 xy9Var = this.a;
        int i2 = xy9Var.A;
        int i3 = (height - i2) / 2;
        jl0 jl0Var = this.c;
        if (jl0Var != null) {
            Rect rect = gl.Q;
            rect.set(width, i3, xy9Var.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                f79.h(rectF2, rectF, this.f);
            }
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            rect.right = gl.M(1.0f) + rect.right;
            jl0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            jl0Var.draw(canvas);
            kqb kqbVar = zy9Var.c;
            if (kqbVar == null ? pqb.I.o() : kqbVar.a()) {
                i = 687865855;
            } else {
                i = -1;
            }
            paint.setColor(i);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i3, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2 = gl.M(8.67f);
        xy9 xy9Var = this.a;
        if (xy9Var != null) {
            M = xy9Var.z;
        } else {
            M = gl.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
