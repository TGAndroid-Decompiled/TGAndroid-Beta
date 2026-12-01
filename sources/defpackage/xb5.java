package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class xb5 {
    public final spb d;
    public final spb e;
    public final spb f;
    public sb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final yb5[] c = new yb5[4];
    public boolean h = true;
    public final lm i = new lm(new ql4(this, (byte) 29), 320, q53.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public xb5() {
        int i = 0;
        while (true) {
            yb5[] yb5VarArr = this.c;
            if (i < yb5VarArr.length) {
                yb5VarArr[i] = new yb5(i);
                i++;
            } else {
                this.a.setColor(ctb.w0(null, ctb.kh, false));
                this.d = new spb(ve6.M0(2131751778, null), 12.0f, gl.o());
                spb spbVar = new spb(ve6.M0(2131751776, null), 11.0f, null);
                spbVar.l(99);
                spbVar.o(gl.M(200.0f));
                spbVar.k(gl.M(2.66f));
                this.e = spbVar;
                this.f = new spb(ve6.M0(2131751777, null), 14.0f, gl.o());
                b(null);
                return;
            }
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        int M;
        canvas.save();
        spb spbVar = this.d;
        spbVar.p = f - gl.M(132.0f);
        int f3 = yn2.f(f2, this.j, ctb.w0(null, ctb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = spbVar.j() + gl.M(86.0f) + gl.M(14.0f);
        float M2 = gl.M(28.0f);
        float M3 = gl.M(232.0f);
        float h = this.e.h() + gl.M(54.0f) + gl.M(50.0f);
        float S1 = gl.S1(j, M3, f2);
        float S12 = gl.S1(M2, h, f2);
        float V1 = gl.V1(f2, gl.M(14.0f), gl.M(16.0f));
        RectF rectF = gl.P;
        rectF.set((f - S1) / 2.0f, 0.0f, (f + S1) / 2.0f, S12);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M4 = gl.M(18.0f);
        int M5 = gl.M(30.0f);
        int i = M4 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        int M6 = gl.M(7.0f);
        int M7 = gl.M(10.0f);
        float f4 = M4 / 2.0f;
        float f5 = centerY;
        int M8 = gl.M(7.0f) + ((int) rectF.left);
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set((M7 + (M6 + ((int) rectF.left))) - f4, f5, gl.M(10.0f) + M8 + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (M << 1);
        float M9 = (int) ((M3 - gl.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M9) + f8);
        float f10 = M5 / 2.0f;
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f9 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        yb5[] yb5VarArr = this.c;
        boolean b = yb5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((gl.M(10.0f) + (gl.M(27.0f) + ((int) rectF.left))) - f4, f5, gl.M(10.0f) + gl.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M9) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        boolean z2 = true;
        if (yb5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        spbVar.c(f7 - (spbVar.j() / 2.0f), M2 / 2.0f, gl.S1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((gl.M(10.0f) + (((int) rectF.right) - gl.M(47.0f))) - f4, f5, gl.M(10.0f) + (((int) rectF.right) - gl.M(47.0f)) + f4, f6);
        float f12 = (int) ((M9 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        if (yb5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((gl.M(10.0f) + (((int) rectF.right) - gl.M(27.0f))) - f4, f5, gl.M(10.0f) + (((int) rectF.right) - gl.M(27.0f)) + f4, f6);
        float f13 = (int) ((M9 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + gl.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + gl.M(27.33f) + f10));
        gl.b2(f2, rectF2, rectF3, rectF3);
        if (!yb5VarArr[3].b(canvas, rectF3, f2)) {
            z2 = z;
        }
        if (f2 > 0.0f) {
            this.e.c(gl.M(16.0f) + (rectF.centerX() - (M3 / 2.0f)), gl.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - gl.M(40.0f), rectF.right, gl.M(0.66f) + (h - gl.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - gl.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        boolean z;
        String str;
        boolean z2;
        if (strArr == null) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        for (int i = 0; i < 4; i++) {
            yb5 yb5Var = this.c[i];
            if (strArr == null) {
                str = null;
            } else {
                str = strArr[i];
            }
            kc2 kc2Var = yb5Var.k;
            boolean z3 = yb5Var.f;
            if (str != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yb5Var.f = z2;
            if (str != null && (yb5Var.d == null || !TextUtils.equals(yb5Var.l, str))) {
                vl vlVar = yb5Var.d;
                if (vlVar != null) {
                    vlVar.n(kc2Var);
                }
                yb5Var.c = zw3.g(str);
                int k = bgc.k();
                ?? drawable = new Drawable();
                drawable.l = 1.0f;
                drawable.n = null;
                drawable.o = null;
                drawable.g = 21;
                drawable.h = k;
                drawable.x();
                vl.w();
                yb5Var.d = drawable;
                yb5Var.l = str;
                drawable.q(str);
                yb5Var.c();
                if (yb5Var.j) {
                    yb5Var.d.a(kc2Var);
                }
            }
            if (yb5Var.f && !z3) {
                yb5Var.e = false;
            }
        }
        sb sbVar = this.g;
        if (sbVar != null) {
            sbVar.invalidate();
        }
    }
}
