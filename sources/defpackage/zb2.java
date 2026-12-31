package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class zb2 extends ec2 {
    public final boolean d;
    public final hc2 e;

    public zb2(hc2 hc2Var, int i) {
        this.e = hc2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        r77 r77Var;
        mc2 mc2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        hc2 hc2Var = this.e;
        int[] iArr = hc2Var.O2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                z77 z77Var = hc2Var.W5;
                if (z77Var != null && z77Var.c4()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!hc2Var.H2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = hc2.Se;
                            int i5 = i4 << 1;
                            float M = pm.M(oia.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((hc2Var.I6 && hc2Var.O == null) || hc2Var.I) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = hc2.Se;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (hc2Var.I) {
                                i2 = Math.min(5, oia.U0);
                            } else {
                                i2 = oia.U0;
                            }
                            float M2 = pm.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = hc2.Se;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !hc2Var.M && (r77Var = hc2Var.O) == null && (r77Var == null || ((mc2Var = hc2Var.A2) != null && mc2Var.b))) {
                    this.c.moveTo(rectF.left + pm.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + pm.M(6.0f), (rectF.bottom - pm.M(6.0f)) - pm.M(5.0f));
                    RectF rectF2 = pm.P;
                    rectF2.set(rectF.left + pm.M(-7.0f), rectF.bottom - pm.M(23.0f), rectF.left + pm.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = hc2.Se;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, hc2.Se, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = pm.M(6.0f);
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
        path.addCircle(centerX, centerY, pm.M(f), Path.Direction.CW);
    }
}
