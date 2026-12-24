package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class wf2 extends bg2 {
    public final boolean d;
    public final eg2 e;

    public wf2(eg2 eg2Var, int i) {
        this.e = eg2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        xh7 xh7Var;
        kg2 kg2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        eg2 eg2Var = this.e;
        int[] iArr = eg2Var.O2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                fi7 fi7Var = eg2Var.W5;
                if (fi7Var != null && fi7Var.a4()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!eg2Var.H2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = eg2.Ee;
                            int i5 = i4 << 1;
                            float M = cn.M(yxa.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((eg2Var.I6 && eg2Var.O == null) || eg2Var.I) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = eg2.Ee;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (eg2Var.I) {
                                i2 = Math.min(5, yxa.U0);
                            } else {
                                i2 = yxa.U0;
                            }
                            float M2 = cn.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = eg2.Ee;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !eg2Var.M && (xh7Var = eg2Var.O) == null && (xh7Var == null || ((kg2Var = eg2Var.A2) != null && kg2Var.b))) {
                    this.c.moveTo(rectF.left + cn.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + cn.M(6.0f), (rectF.bottom - cn.M(6.0f)) - cn.M(5.0f));
                    RectF rectF2 = cn.P;
                    rectF2.set(rectF.left + cn.M(-7.0f), rectF.bottom - cn.M(23.0f), rectF.left + cn.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = eg2.Ee;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, eg2.Ee, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = cn.M(6.0f);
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
        path.addCircle(centerX, centerY, cn.M(f), Path.Direction.CW);
    }
}
