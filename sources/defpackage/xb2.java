package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class xb2 extends dc2 {
    public final boolean d;
    public final fc2 e;

    public xb2(fc2 fc2Var, int i) {
        this.e = fc2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        s67 s67Var;
        lc2 lc2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        fc2 fc2Var = this.e;
        int[] iArr = fc2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                a77 a77Var = fc2Var.Q5;
                if (a77Var != null && a77Var.O3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!fc2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = fc2.Jd;
                            int i5 = i4 << 1;
                            float M = hl.M(qia.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((fc2Var.C6 && fc2Var.M == null) || fc2Var.G) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = fc2.Jd;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (fc2Var.G) {
                                i2 = Math.min(5, qia.U0);
                            } else {
                                i2 = qia.U0;
                            }
                            float M2 = hl.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = fc2.Jd;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !fc2Var.K && (s67Var = fc2Var.M) == null && (s67Var == null || ((lc2Var = fc2Var.x2) != null && lc2Var.b))) {
                    this.c.moveTo(rectF.left + hl.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + hl.M(6.0f), (rectF.bottom - hl.M(6.0f)) - hl.M(5.0f));
                    RectF rectF2 = hl.P;
                    rectF2.set(rectF.left + hl.M(-7.0f), rectF.bottom - hl.M(23.0f), rectF.left + hl.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = fc2.Jd;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, fc2.Jd, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = hl.M(6.0f);
            }
            this.c.addRoundRect(rectF, f2, f2, Path.Direction.CW);
            return;
        }
        Path path = this.c;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        if (iArr[z2 ? 1 : 0] == 3) {
            f = 16.0f;
        } else {
            f = 20.0f;
        }
        path.addCircle(centerX, centerY, hl.M(f), Path.Direction.CW);
    }
}
