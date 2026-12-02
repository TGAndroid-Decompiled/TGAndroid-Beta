package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class zc2 {
    public final yc2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public zc2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final void a() {
        int i;
        yc2 yc2Var = this.a;
        yc2Var.A0(0);
        if (this.b) {
            boolean z = this.d;
            if (this.c) {
                boolean z2 = (z ? 1 : 0) | true;
                i = (z ? 1 : 0) + 1;
                z = z2;
            } else {
                i = z ? 1 : 0;
            }
            if (this.e) {
                z = (z ? 1 : 0) | true;
                i++;
            }
            if (i == 0) {
                this.g = null;
                this.f = 0;
                return;
            }
            yc2Var.v0 = gl.M(60.0f) + yc2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int D = zo8.D(75.0f, yc2Var.b7, i);
                float O = (yc2Var.b7 - gl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(yc2.w0(5, ue6.M0(2131743195, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(yc2.w0(30, ue6.M0(2131745132, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(yc2.w0(31, ue6.M0(2131745133, "SharedContactAdd"), D, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        int i;
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        h51 h51Var;
        int i2;
        float f3;
        yc2 yc2Var = this.a;
        Drawable[] drawableArr = yc2Var.J2;
        ml mlVar = yc2Var.U0;
        uf9 uf9Var = yc2Var.q8;
        if (uf9Var == null) {
            uf9Var = new uf9(yc2Var);
            yc2Var.q8 = uf9Var;
        }
        int a = uf9Var.a(yc2Var.Q5, yc2Var.wa, yc2Var.xa, yc2Var.dc, 4);
        if (yc2Var.Ta == null) {
            yc2Var.Ta = new h51(yc2Var, 2.0f, 2.0f);
        }
        int M = (int) (mlVar.L0 - gl.M(13.0f));
        int M2 = yc2Var.e7 - gl.M(62.0f);
        p99 p99Var = yc2Var.O;
        if (!p99Var.p) {
            M2 -= p99Var.n;
        }
        if (yc2Var.x7) {
            if (yc2Var.I3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= gl.M(f3);
        }
        int i3 = M2;
        if (yc2Var.v2 == null) {
            yc2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = yc2Var.getBackgroundDrawableRight();
        int M3 = gl.M(10.0f);
        if (yc2Var.Q5.O3() && !yc2Var.C6 && !yc2Var.K) {
            i = gl.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - yc2Var.getExtraTextX();
        fd2 fd2Var = yc2Var.vb;
        if (fd2Var.x0) {
            extraTextX += fd2Var.i0;
        }
        yc2Var.v2.set(M, mlVar.M0 - gl.M(9.0f), extraTextX, gl.M(38.0f) + i3);
        float a2 = yc2Var.Ta.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, yc2Var.v2.centerX(), yc2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            yc2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (mlVar.M0 - gl.M(9.0f)), (int) extraTextX, gl.M(38.0f) + i3);
            if (yc2Var.I2 != etb.p1(0.1f, yc2Var.q8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = etb.p1(0.1f, yc2Var.q8.h());
                yc2Var.I2 = p1;
                etb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(wja.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        yc2Var.q8.c(floor, floor, floor, 1.0f, canvas, yc2Var.v2);
        yc2Var.q8.f(canvas, yc2Var.v2, 1.0f);
        etb.R2.setColor(a);
        etb.S2.setColor(etb.v0(etb.Xd, yc2Var.dc));
        if (yc2Var.Q5.O3()) {
            etb.S2.setColor(etb.v0(etb.Wc, yc2Var.dc));
        } else {
            etb.S2.setColor(etb.v0(etb.Vc, yc2Var.dc));
        }
        if (yc2Var.o2 != null) {
            canvas.save();
            canvas.translate(mlVar.L0 + mlVar.N0 + gl.M(9.0f), gl.M(27.0f) + yc2Var.hb);
            mua.g(canvas, yc2Var.o2);
            canvas.restore();
        }
        if (yc2Var.e3 != null) {
            canvas.save();
            canvas.translate(mlVar.L0 + mlVar.N0 + gl.M(9.0f), gl.M(50.0f) + yc2Var.hb);
            mua.g(canvas, yc2Var.e3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            etb.M2.setColor(a);
            etb.Y1.setColor(etb.p1(0.1f, a));
            int alpha = etb.M2.getAlpha();
            etb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(yc2Var.v2.left + gl.M(10.0f), gl.M(f) + i3, yc2Var.v2.right - gl.M(7.0f), Math.max(1, gl.M(0.66f)) + gl.M(f) + i3, etb.M2);
            etb.M2.setAlpha(alpha);
            int M4 = gl.M(f) + i3;
            float M5 = gl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = yc2Var.q8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                uc2 uc2Var = (uc2) this.g.get(i6);
                float f5 = uc2Var.b;
                RectF rectF = uc2Var.e;
                float min = Math.min(f5 + M5, yc2Var.v2.right);
                rectF.set(M5, M4, min, gl.M(36.0f) + M4);
                if (z2 && uc2Var.g == null) {
                    yc2Var.eb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    rf0 a0 = etb.a0(i5, 0, 0, i2, 0);
                    uc2Var.g = a0;
                    a0.setCallback(yc2Var);
                } else {
                    z3 = false;
                }
                rf0 rf0Var = uc2Var.g;
                float f6 = f4;
                if (rf0Var != null) {
                    rf0Var.setBounds((int) M5, M4, (int) min, gl.M(36.0f) + M4);
                    uc2Var.g.draw(canvas);
                }
                if (!z && (h51Var = uc2Var.f) != null) {
                    f2 = h51Var.a(0.02f);
                    if (f2 != f6) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                } else {
                    z4 = z3;
                    f2 = f6;
                }
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (uc2Var.d != null) {
                    canvas.save();
                    canvas.translate(uc2Var.c + M5, gl.M(10.5f) + M4);
                    uc2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += uc2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
