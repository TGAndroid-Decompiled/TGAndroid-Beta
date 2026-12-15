package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class wf4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public wf4(View view) {
        this.h = new Paint(1);
        this.d = new gn(350L, view, f73.h);
        this.f = new na9(view);
        this.g = new e61(view);
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.r(true, true);
        ioVar.setCallback(view);
        ioVar.N = (int) (bm.q.x * 0.3f);
        this.b = false;
        ioVar.t(fi6.M0(2131746081, null), false, true);
        String M0 = fi6.M0(2131746080, null);
        TextPaint textPaint = ioVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(fi6.M0(2131746081, null))));
    }

    public final void a(ef4 ef4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == ef4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i < arrayList.size()) {
                if (ef4Var.W0 > ((ef4) arrayList.get(i)).W0) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            arrayList.add(i, ef4Var);
        } else {
            arrayList.add(ef4Var);
        }
    }

    public final void b(boolean z) {
        qr3 qr3Var = (qr3) this.f;
        vf4 vf4Var = (vf4) this.h;
        if (z) {
            qr3Var.a(vf4Var);
            vf4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            qr3Var.a(vf4Var);
            qr3Var.c(vf4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        na9 na9Var = (na9) this.f;
        io ioVar = (io) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746080;
            } else {
                i2 = 2131746081;
            }
            ioVar.t(fi6.M0(i2, null), true, true);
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
            na9Var.setBounds((int) ((rectF.right - bm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + bm.M(0.33f)), (int) (rectF.right - bm.M(3.33f)), (int) (rectF.centerY() + f4 + bm.M(0.33f)));
            Paint paint2 = na9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(na9Var.d);
            boolean z3 = !z;
            if (na9Var.e != z3) {
                na9Var.e = z3;
                na9Var.a.invalidate();
            }
            na9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((e61) this.g).c(z);
    }

    public wf4(int i, int i2, qr3 qr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new vf4(this, (byte) 0);
        this.h = new vf4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = qr3Var;
    }
}
