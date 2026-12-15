package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class yf4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public yf4(View view) {
        this.h = new Paint(1);
        this.d = new gn(350L, view, f73.h);
        this.f = new qa9(view);
        this.g = new e61(view);
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.r(true, true);
        ioVar.setCallback(view);
        ioVar.N = (int) (bm.q.x * 0.3f);
        this.b = false;
        ioVar.t(hi6.M0(2131746081, null), false, true);
        String M0 = hi6.M0(2131746080, null);
        TextPaint textPaint = ioVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(hi6.M0(2131746081, null))));
    }

    public final void a(gf4 gf4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == gf4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (gf4Var.W0 > ((gf4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, gf4Var);
        } else {
            arrayList.add(gf4Var);
        }
    }

    public final void b(boolean z) {
        sr3 sr3Var = (sr3) this.f;
        xf4 xf4Var = (xf4) this.h;
        if (z) {
            sr3Var.a(xf4Var);
            xf4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            sr3Var.a(xf4Var);
            sr3Var.c(xf4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        qa9 qa9Var = (qa9) this.f;
        io ioVar = (io) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746080;
            } else {
                i2 = 2131746081;
            }
            ioVar.t(hi6.M0(i2, null), true, true);
        }
        float c = ioVar.c();
        float M = bm.M(17.66f);
        rectF.set(f - ((int) (c + bm.M(23.66f))), f2 - M, f, f2);
        float a = ((e61) this.g).a(0.02f) * ((gn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(hp2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            ioVar.setBounds((int) (rectF.left + bm.M(6.0f)), (int) rectF.top, (int) (rectF.right - bm.M(17.66f)), (int) rectF.bottom);
            ioVar.u(i);
            ioVar.draw(canvas);
            float M2 = bm.M(14.0f);
            float f4 = M2 / 2.0f;
            qa9Var.setBounds((int) ((rectF.right - bm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + bm.M(0.33f)), (int) (rectF.right - bm.M(3.33f)), (int) (rectF.centerY() + f4 + bm.M(0.33f)));
            Paint paint2 = qa9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(qa9Var.d);
            boolean z3 = !z;
            if (qa9Var.e != z3) {
                qa9Var.e = z3;
                qa9Var.a.invalidate();
            }
            qa9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((e61) this.g).c(z);
    }

    public yf4(int i, int i2, sr3 sr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new xf4(this, (byte) 0);
        this.h = new xf4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = sr3Var;
    }
}
