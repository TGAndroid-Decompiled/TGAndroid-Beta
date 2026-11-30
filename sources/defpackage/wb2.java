package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class wb2 extends cc2 {
    public final boolean d;
    public final ec2 e;

    public wb2(ec2 ec2Var, int i) {
        this.e = ec2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        q57 q57Var;
        kc2 kc2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        ec2 ec2Var = this.e;
        int[] iArr = ec2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                y57 y57Var = ec2Var.Q5;
                if (y57Var != null && y57Var.O3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!ec2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = ec2.Jd;
                            int i5 = i4 << 1;
                            float M = gl.M(kha.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((ec2Var.C6 && ec2Var.M == null) || ec2Var.G) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = ec2.Jd;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (ec2Var.G) {
                                i2 = Math.min(5, kha.U0);
                            } else {
                                i2 = kha.U0;
                            }
                            float M2 = gl.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = ec2.Jd;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !ec2Var.K && (q57Var = ec2Var.M) == null && (q57Var == null || ((kc2Var = ec2Var.x2) != null && kc2Var.b))) {
                    this.c.moveTo(rectF.left + gl.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + gl.M(6.0f), (rectF.bottom - gl.M(6.0f)) - gl.M(5.0f));
                    RectF rectF2 = gl.P;
                    rectF2.set(rectF.left + gl.M(-7.0f), rectF.bottom - gl.M(23.0f), rectF.left + gl.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = ec2.Jd;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, ec2.Jd, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = gl.M(6.0f);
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
        path.addCircle(centerX, centerY, gl.M(f), Path.Direction.CW);
    }
}
