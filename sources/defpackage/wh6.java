package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class wh6 extends ji0 {
    @Override
    public final uh6 h(tn1 tn1Var) {
        return new uh6(tn1Var, false, null);
    }

    @Override
    public final void k(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh6.k(android.graphics.Canvas):void");
    }

    @Override
    public final void n(Canvas canvas) {
        boolean z;
        ArrayList arrayList;
        int i;
        float f;
        ArrayList arrayList2;
        int i2;
        float f2;
        float f3;
        getMeasuredHeight();
        getMeasuredHeight();
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i3 = 0;
            while (i3 < size) {
                uh6 uh6Var = (uh6) arrayList3.get(i3);
                boolean z2 = uh6Var.n;
                float[] fArr = uh6Var.l;
                Paint paint = uh6Var.b;
                float f4 = 0.0f;
                if (!z2 && uh6Var.o == 0.0f) {
                    arrayList = arrayList3;
                    i = size;
                } else {
                    uh6Var.e.reset();
                    int length = this.l0.b.length;
                    long[] jArr = uh6Var.a.a;
                    uh6Var.f.reset();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        z = ji0.E1;
                        if (i4 >= length) {
                            break;
                        }
                        float f5 = f4;
                        long[] jArr2 = jArr;
                        long j = jArr2[i4];
                        if (j < 0) {
                            arrayList2 = arrayList3;
                            i2 = size;
                            f = f5;
                        } else {
                            f = f5;
                            un1 un1Var = this.l0;
                            arrayList2 = arrayList3;
                            float f6 = un1Var.b[i4] * this.G0;
                            if (ji0.F1) {
                                f3 = this.n0;
                                f2 = this.o0;
                                i2 = size;
                            } else {
                                i2 = size;
                                float f7 = (float) un1Var.e;
                                f2 = (float) un1Var.f;
                                f3 = f7;
                            }
                            float f8 = (1.0f - ((((float) j) - f2) / (f3 - f2))) * this.F0;
                            if (z) {
                                int i6 = i5 + 1;
                                if (i5 == 0) {
                                    fArr[i5] = f6;
                                    i5 += 2;
                                    fArr[i6] = f8;
                                } else {
                                    fArr[i5] = f6;
                                    fArr[i6] = f8;
                                    int i7 = i5 + 3;
                                    fArr[i5 + 2] = f6;
                                    i5 += 4;
                                    fArr[i7] = f8;
                                }
                            } else {
                                Path path = uh6Var.e;
                                if (i4 == 0) {
                                    path.moveTo(f6, f8);
                                } else {
                                    path.lineTo(f6, f8);
                                }
                            }
                        }
                        i4++;
                        jArr = jArr2;
                        f4 = f;
                        arrayList3 = arrayList2;
                        size = i2;
                    }
                    arrayList = arrayList3;
                    i = size;
                    float f9 = f4;
                    uh6Var.j = i5;
                    if (uh6Var.n || uh6Var.o != f9) {
                        paint.setAlpha((int) (uh6Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, uh6Var.j, paint);
                        } else {
                            canvas.drawPath(uh6Var.e, paint);
                        }
                    }
                }
                i3++;
                arrayList3 = arrayList;
                size = i;
            }
        }
    }

    @Override
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
