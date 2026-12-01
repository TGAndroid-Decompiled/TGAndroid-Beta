package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class xd4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public xd4(View view) {
        this.h = new Paint(1);
        this.d = new lm(350L, view, q53.h);
        this.f = new e69(view);
        this.g = new h51(view);
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        gnVar.w(gl.M(11.0f));
        gnVar.r(true, true);
        gnVar.setCallback(view);
        gnVar.N = (int) (gl.q.x * 0.3f);
        this.b = false;
        gnVar.t(ve6.M0(2131746158, null), false, true);
        String M0 = ve6.M0(2131746157, null);
        TextPaint textPaint = gnVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(ve6.M0(2131746158, null))));
    }

    public final void a(fd4 fd4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == fd4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (fd4Var.W0 > ((fd4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, fd4Var);
        } else {
            arrayList.add(fd4Var);
        }
    }

    public final void b(boolean z) {
        aq3 aq3Var = (aq3) this.f;
        wd4 wd4Var = (wd4) this.h;
        if (z) {
            aq3Var.a(wd4Var);
            wd4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            aq3Var.a(wd4Var);
            aq3Var.d(wd4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        e69 e69Var = (e69) this.f;
        gn gnVar = (gn) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746157;
            } else {
                i2 = 2131746158;
            }
            gnVar.t(ve6.M0(i2, null), true, true);
        }
        float c = gnVar.c();
        float M = gl.M(17.66f);
        rectF.set(f - ((int) (c + gl.M(23.66f))), f2 - M, f, f2);
        float a = ((h51) this.g).a(0.02f) * ((lm) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(yn2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            gnVar.setBounds((int) (rectF.left + gl.M(6.0f)), (int) rectF.top, (int) (rectF.right - gl.M(17.66f)), (int) rectF.bottom);
            gnVar.u(i);
            gnVar.draw(canvas);
            float M2 = gl.M(14.0f);
            float f4 = M2 / 2.0f;
            e69Var.setBounds((int) ((rectF.right - gl.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + gl.M(0.33f)), (int) (rectF.right - gl.M(3.33f)), (int) (rectF.centerY() + f4 + gl.M(0.33f)));
            Paint paint2 = e69Var.b;
            paint2.setColor(i);
            paint2.setAlpha(e69Var.d);
            boolean z3 = !z;
            if (e69Var.e != z3) {
                e69Var.e = z3;
                e69Var.a.invalidate();
            }
            e69Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((h51) this.g).c(z);
    }

    public xd4(int i, int i2, aq3 aq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new wd4(this, (byte) 0);
        this.h = new wd4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = aq3Var;
    }
}
