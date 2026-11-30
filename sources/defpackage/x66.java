package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class x66 extends pf0 {
    @Override
    public final v66 h(pk1 pk1Var) {
        return new v66(pk1Var, false, null);
    }

    @Override
    public final void k(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x66.k(android.graphics.Canvas):void");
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
        if (this.i0 != null) {
            int i3 = 0;
            while (i3 < size) {
                v66 v66Var = (v66) arrayList3.get(i3);
                boolean z2 = v66Var.n;
                float[] fArr = v66Var.l;
                Paint paint = v66Var.b;
                float f4 = 0.0f;
                if (!z2 && v66Var.o == 0.0f) {
                    arrayList = arrayList3;
                    i = size;
                } else {
                    v66Var.e.reset();
                    int length = this.i0.b.length;
                    long[] jArr = v66Var.a.a;
                    v66Var.f.reset();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        z = pf0.B1;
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
                            qk1 qk1Var = this.i0;
                            arrayList2 = arrayList3;
                            float f6 = qk1Var.b[i4] * this.D0;
                            if (pf0.C1) {
                                f3 = this.k0;
                                f2 = this.l0;
                                i2 = size;
                            } else {
                                i2 = size;
                                float f7 = (float) qk1Var.e;
                                f2 = (float) qk1Var.f;
                                f3 = f7;
                            }
                            float f8 = (1.0f - ((((float) j) - f2) / (f3 - f2))) * this.C0;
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
                                Path path = v66Var.e;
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
                    v66Var.j = i5;
                    if (v66Var.n || v66Var.o != f9) {
                        paint.setAlpha((int) (v66Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, v66Var.j, paint);
                        } else {
                            canvas.drawPath(v66Var.e, paint);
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
        this.Q0 = true;
        super.t();
    }
}
