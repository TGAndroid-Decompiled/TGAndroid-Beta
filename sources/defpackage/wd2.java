package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class wd2 {
    public final vd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public wd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final void a() {
        int i;
        vd2 vd2Var = this.a;
        vd2Var.A0(0);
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
            vd2Var.u0 = bm.M(60.0f) + vd2Var.u0;
            if (z != this.f) {
                this.f = 0;
                int E = js8.E(75.0f, vd2Var.d7, i);
                float O = (vd2Var.d7 - bm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(vd2.v0(5, kh6.M0(2131743141, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(vd2.v0(30, kh6.M0(2131745081, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(vd2.v0(31, kh6.M0(2131745082, "SharedContactAdd"), E, O));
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
        vd2 vd2Var = this.a;
        Drawable[] drawableArr = vd2Var.I2;
        hm hmVar = vd2Var.T0;
        dj9 dj9Var = vd2Var.s8;
        if (dj9Var == null) {
            dj9Var = new dj9(vd2Var);
            vd2Var.s8 = dj9Var;
        }
        int a = dj9Var.a(vd2Var.S5, vd2Var.ya, vd2Var.za, vd2Var.fc, 4);
        if (vd2Var.Va == null) {
            vd2Var.Va = new e61(vd2Var, 2.0f, 2.0f);
        }
        int M = (int) (hmVar.L0 - bm.M(13.0f));
        int M2 = vd2Var.g7 - bm.M(62.0f);
        cd9 cd9Var = vd2Var.N;
        if (!cd9Var.p) {
            M2 -= cd9Var.n;
        }
        if (vd2Var.z7) {
            if (vd2Var.G3()) {
                f3 = 39.3f;
            } else {
                f3 = 41.0f;
            }
            M2 -= bm.M(f3);
        }
        int i3 = M2;
        if (vd2Var.u2 == null) {
            vd2Var.u2 = new RectF();
        }
        int backgroundDrawableRight = vd2Var.getBackgroundDrawableRight();
        int M3 = bm.M(10.0f);
        if (vd2Var.S5.P3() && !vd2Var.E6 && !vd2Var.J) {
            i = bm.M(6.0f);
        } else {
            i = 0;
        }
        float extraTextX = (backgroundDrawableRight - (M3 + i)) - vd2Var.getExtraTextX();
        ce2 ce2Var = vd2Var.xb;
        if (ce2Var.x0) {
            extraTextX += ce2Var.i0;
        }
        vd2Var.u2.set(M, hmVar.M0 - bm.M(9.0f), extraTextX, bm.M(38.0f) + i3);
        float a2 = vd2Var.Va.a(0.0125f);
        if (a2 != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.scale(a2, a2, vd2Var.u2.centerX(), vd2Var.u2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            vd2Var.K2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (hmVar.M0 - bm.M(9.0f)), (int) extraTextX, bm.M(38.0f) + i3);
            if (vd2Var.H2 != nwb.r1(0.1f, vd2Var.s8.h())) {
                Drawable drawable2 = drawableArr[0];
                int r1 = nwb.r1(0.1f, vd2Var.s8.h());
                vd2Var.H2 = r1;
                nwb.H1(drawable2, r1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(bna.T0 / 3.0f);
        int i4 = (int) floor;
        float f4 = 1.0f;
        vd2Var.s8.c(floor, floor, floor, 1.0f, canvas, vd2Var.u2);
        vd2Var.s8.f(canvas, vd2Var.u2, 1.0f);
        nwb.R2.setColor(a);
        nwb.S2.setColor(nwb.w0(nwb.Xd, vd2Var.fc));
        if (vd2Var.S5.P3()) {
            nwb.S2.setColor(nwb.w0(nwb.Wc, vd2Var.fc));
        } else {
            nwb.S2.setColor(nwb.w0(nwb.Vc, vd2Var.fc));
        }
        if (vd2Var.n2 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(27.0f) + vd2Var.jb);
            vd2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (vd2Var.g3 != null) {
            canvas.save();
            canvas.translate(hmVar.L0 + hmVar.N0 + bm.M(9.0f), bm.M(50.0f) + vd2Var.jb);
            vd2Var.g3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            nwb.M2.setColor(a);
            nwb.Y1.setColor(nwb.r1(0.1f, a));
            int alpha = nwb.M2.getAlpha();
            nwb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(vd2Var.u2.left + bm.M(10.0f), bm.M(f) + i3, vd2Var.u2.right - bm.M(7.0f), Math.max(1, bm.M(0.66f)) + bm.M(f) + i3, nwb.M2);
            nwb.M2.setAlpha(alpha);
            int M4 = bm.M(f) + i3;
            float M5 = bm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            if (arrayList2 != null && arrayList2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = vd2Var.s8.x;
            int i6 = 0;
            while (i6 < this.g.size()) {
                rd2 rd2Var = (rd2) this.g.get(i6);
                float f5 = rd2Var.b;
                RectF rectF = rd2Var.e;
                float min = Math.min(f5 + M5, vd2Var.u2.right);
                rectF.set(M5, M4, min, bm.M(36.0f) + M4);
                if (z2 && rd2Var.g == null) {
                    vd2Var.gb = i5;
                    if (i6 == this.g.size() - 1) {
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    z3 = false;
                    pg0 a0 = nwb.a0(i5, 0, 0, i2, 0);
                    rd2Var.g = a0;
                    a0.setCallback(vd2Var);
                } else {
                    z3 = false;
                }
                pg0 pg0Var = rd2Var.g;
                float f6 = f4;
                if (pg0Var != null) {
                    pg0Var.setBounds((int) M5, M4, (int) min, bm.M(36.0f) + M4);
                    rd2Var.g.draw(canvas);
                }
                if (!z && (e61Var = rd2Var.f) != null) {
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
                if (rd2Var.d != null) {
                    canvas.save();
                    canvas.translate(rd2Var.c + M5, bm.M(10.5f) + M4);
                    rd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z4) {
                    canvas.restore();
                }
                M5 += rd2Var.b;
                i6++;
                f4 = f6;
            }
        }
        if (z) {
            canvas.restore();
        }
    }
}
