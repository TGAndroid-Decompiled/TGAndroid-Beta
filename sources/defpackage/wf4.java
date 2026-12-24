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
        this.d = new gn(350L, view, a73.h);
        this.f = new oc9(view);
        this.g = new b61(view);
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.r(true, true);
        ioVar.setCallback(view);
        ioVar.N = (int) (bm.q.x * 0.3f);
        this.b = false;
        ioVar.t(wi6.M0(2131746031, null), false, true);
        String M0 = wi6.M0(2131746030, null);
        TextPaint textPaint = ioVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(wi6.M0(2131746031, null))));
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
                if (ef4Var.X0 > ((ef4) arrayList.get(i)).X0) {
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
        wr3 wr3Var = (wr3) this.f;
        vf4 vf4Var = (vf4) this.h;
        if (z) {
            wr3Var.a(vf4Var);
            vf4Var.run();
        } else if (this.c) {
        } else {
            this.c = true;
            wr3Var.a(vf4Var);
            wr3Var.c(vf4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        int i2;
        Paint paint = (Paint) this.h;
        oc9 oc9Var = (oc9) this.f;
        io ioVar = (io) this.e;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i2 = 2131746030;
            } else {
                i2 = 2131746031;
            }
            ioVar.t(wi6.M0(i2, null), true, true);
        }
        float c = ioVar.c();
        float M = bm.M(17.66f);
        rectF.set(f - ((int) (c + bm.M(23.66f))), f2 - M, f, f2);
        float a = ((b61) this.g).a(0.02f) * ((gn) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(fp2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            ioVar.setBounds((int) (rectF.left + bm.M(6.0f)), (int) rectF.top, (int) (rectF.right - bm.M(17.66f)), (int) rectF.bottom);
            ioVar.u(i);
            ioVar.draw(canvas);
            float M2 = bm.M(14.0f);
            float f4 = M2 / 2.0f;
            oc9Var.setBounds((int) ((rectF.right - bm.M(3.33f)) - M2), (int) ((rectF.centerY() - f4) + bm.M(0.33f)), (int) (rectF.right - bm.M(3.33f)), (int) (rectF.centerY() + f4 + bm.M(0.33f)));
            Paint paint2 = oc9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(oc9Var.d);
            boolean z3 = !z;
            if (oc9Var.e != z3) {
                oc9Var.e = z3;
                oc9Var.a.invalidate();
            }
            oc9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((b61) this.g).c(z);
    }

    public wf4(int i, int i2, wr3 wr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new vf4(this, (byte) 0);
        this.h = new vf4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = wr3Var;
    }
}
