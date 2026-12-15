package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class zd2 {
    public final yd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public zd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a() {
        int i;
        yd2 yd2Var = this.a;
        yd2Var.A0(0);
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
            yd2Var.v0 = bm.M(60.0f) + yd2Var.v0;
            if (z != this.f) {
                this.f = 0;
                int E = ft8.E(75.0f, yd2Var.g7, i);
                float O = (yd2Var.g7 - bm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(yd2.w0(5, ki6.M0(2131743111, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(yd2.w0(30, ki6.M0(2131745051, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(yd2.w0(31, ki6.M0(2131745052, "SharedContactAdd"), E, O));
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
        e61 e61Var;
        int i2;
        float f3;
        yd2 yd2Var = this.a;
        Drawable[] drawableArr = yd2Var.J2;
        hm hmVar = yd2Var.U0;
        ck9 ck9Var = yd2Var.v8;
        if (ck9Var == null) {
            ck9Var = new ck9(yd2Var);
            yd2Var.v8 = ck9Var;
        }
        int a = ck9Var.a(yd2Var.T5, yd2Var.Ba, yd2Var.Ca, yd2Var.ic, 4);
        if (yd2Var.Ya == null) {
            yd2Var.Ya = new e61(yd2Var, 2.0f, 2.0f);
        }
        int M = (int) (hmVar.L0 - bm.M(13.0f));
        int M2 = yd2Var.j7 - bm.M(62.0f);
        be9 be9Var = yd2Var.O;
        if (!be9Var.p) {
            M2 -= be9Var.n;
        }
        if (yd2Var.C7) {
            if (yd2Var.N3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= bm.M(f3);
        }
        int i3 = M2;
        if (yd2Var.v2 == null) {
            yd2Var.v2 = new RectF();
        }
        int backgroundDrawableRight = yd2Var.getBackgroundDrawableRight();
        int M3 = bm.M(10.0f);
        if (yd2Var.T5.Q3() && !yd2Var.F6 && !yd2Var.J) {
            i = bm.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - yd2Var.getExtraTextX();
        fe2 fe2Var = yd2Var.Ab;
        if (fe2Var.x0) {
            extraTextX += fe2Var.i0;
        }
        yd2Var.v2.set(M, hmVar.M0 - bm.M(9.0f), extraTextX, bm.M(38.0f) + i3);
        float a2 = yd2Var.Ya.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, yd2Var.v2.centerX(), yd2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            yd2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (hmVar.M0 - bm.M(9.0f)), (int) extraTextX, bm.M(38.0f) + i3);
            if (yd2Var.I2 != gyb.p1(0.1f, yd2Var.v8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = gyb.p1(0.1f, yd2Var.v8.h());
                yd2Var.I2 = p1;
                gyb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(joa.U0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        yd2Var.v8.c(floor, floor, floor, 1.0f, canvas, yd2Var.v2);
        yd2Var.v8.f(canvas, yd2Var.v2, 1.0f);
        gyb.L2.setColor(a);
        gyb.M2.setColor(gyb.u0(gyb.Rd, yd2Var.ic));
        if (yd2Var.T5.Q3()) {
            gyb.M2.setColor(gyb.u0(gyb.Qc, yd2Var.ic));
        } else {
            gyb.M2.setColor(gyb.u0(gyb.Pc, yd2Var.ic));
        }
        if (yd2Var.o2 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(27.0f) + yd2Var.mb);
            yd2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (yd2Var.h3 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(50.0f) + yd2Var.mb);
            yd2Var.h3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            gyb.G2.setColor(a);
            gyb.W1.setColor(gyb.p1(0.1f, a));
            int alpha = gyb.G2.getAlpha();
            gyb.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(yd2Var.v2.left + bm.M(10.0f), bm.M(f) + i3, yd2Var.v2.right - bm.M(7.0f), Math.max(1, bm.M(0.66f)) + bm.M(f) + i3, gyb.G2);
            gyb.G2.setAlpha(alpha);
            int M4 = bm.M(f) + i3;
            float M5 = bm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = yd2Var.v8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                ud2 ud2Var = (ud2) this.g.get(i6);
                float f5 = ud2Var.b;
                RectF rectF = ud2Var.e;
                float min = Math.min(f5 + M5, yd2Var.v2.right);
                rectF.set(M5, M4, min, bm.M(36.0f) + M4);
                if (z2 && ud2Var.g == null) {
                    yd2Var.jb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    zv9 X = gyb.X(i5, 0, 0, i2, 0);
                    ud2Var.g = X;
                    X.setCallback(yd2Var);
                } else {
                    z3 = false;
                }
                zv9 zv9Var = ud2Var.g;
                float f6 = f4;
                if (zv9Var != null) {
                    zv9Var.setBounds((int) M5, M4, (int) min, bm.M(36.0f) + M4);
                    ud2Var.g.draw(canvas);
                }
                if (!z && (e61Var = ud2Var.f) != null) {
                    f2 = e61Var.a(0.02f);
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
                if (ud2Var.d != null) {
                    canvas.save();
                    canvas.translate(ud2Var.c + M5, bm.M(10.5f) + M4);
                    ud2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += ud2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
