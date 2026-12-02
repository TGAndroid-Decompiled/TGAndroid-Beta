package defpackage;

import android.os.Handler;
import java.nio.ByteBuffer;
public final class xpb extends bg0 {
    public final vr9 i;

    public xpb(vr9 vr9Var) {
        this.i = vr9Var;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        float f;
        float f2;
        float[] fArr;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return;
        }
        String str = hic.a;
        ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
        vr9 vr9Var = this.i;
        float[] fArr2 = (float[]) vr9Var.d;
        vr4 vr4Var = (vr4) vr9Var.c;
        ByteBuffer byteBuffer2 = (ByteBuffer) vr9Var.e;
        mlc mlcVar = (mlc) vr9Var.f;
        glc glcVar = mlcVar.L;
        Handler handler = mlcVar.c0;
        if (glcVar != null) {
            if (order != m30.a && mlcVar.J) {
                if (glcVar.i()) {
                    int limit = order.limit();
                    int i = 0;
                    if (limit > 8192) {
                        handler.removeCallbacksAndMessages(null);
                        mlcVar.L.t(false, null);
                    } else {
                        byteBuffer2.put(order);
                        int i2 = vr9Var.a + limit;
                        vr9Var.a = i2;
                        if (i2 >= 1024) {
                            byteBuffer2.position(0);
                            for (int i3 = 0; i3 < 1024; i3++) {
                                fArr2[i3] = byteBuffer2.getShort() / 32768.0f;
                            }
                            byteBuffer2.rewind();
                            vr9Var.a = 0;
                            float f3 = 0.0f;
                            if (fArr2.length != 1024) {
                                f = 0.0f;
                                f2 = 1.0f;
                            } else {
                                for (int i4 = 0; i4 < 1024; i4++) {
                                    vr4Var.a[i4] = fArr2[vr4Var.f[i4]];
                                    vr4Var.b[i4] = 0.0f;
                                }
                                int i5 = 1;
                                while (i5 < vr4Var.a.length) {
                                    float f4 = vr4Var.h[i5];
                                    float f5 = vr4Var.g[i5];
                                    float f6 = f3;
                                    int i6 = i;
                                    float f7 = 1.0f;
                                    while (i6 < i5) {
                                        float f8 = f3;
                                        int i7 = i6;
                                        while (true) {
                                            float[] fArr3 = vr4Var.a;
                                            if (i7 < fArr3.length) {
                                                int i8 = i7 + i5;
                                                float f9 = fArr3[i8];
                                                float[] fArr4 = vr4Var.b;
                                                float f10 = fArr4[i8];
                                                float f11 = (f7 * f9) - (f6 * f10);
                                                float f12 = (f9 * f6) + (f10 * f7);
                                                fArr3[i8] = fArr3[i7] - f11;
                                                fArr4[i8] = fArr4[i7] - f12;
                                                fArr3[i7] = fArr3[i7] + f11;
                                                fArr4[i7] = fArr4[i7] + f12;
                                                i7 += i5 << 1;
                                            }
                                        }
                                        f6 = (f6 * f4) + (f7 * f5);
                                        i6++;
                                        f7 = (f7 * f4) - (f6 * f5);
                                        f3 = f8;
                                    }
                                    i5 <<= 1;
                                    i = 0;
                                }
                                f = f3;
                                f2 = 1.0f;
                                int i9 = 0;
                                while (true) {
                                    fArr = vr4Var.c;
                                    if (i9 >= fArr.length) {
                                        break;
                                    }
                                    float f13 = vr4Var.a[i9];
                                    float f14 = vr4Var.b[i9];
                                    fArr[i9] = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                                    i9++;
                                }
                                if (vr4Var.e == 1) {
                                    int length = fArr.length / vr4Var.d.length;
                                    for (int i10 = 0; i10 < vr4Var.d.length; i10++) {
                                        float f15 = f;
                                        int i11 = 0;
                                        while (i11 < length) {
                                            int i12 = (i10 * length) + i11;
                                            float[] fArr5 = vr4Var.c;
                                            if (i12 < fArr5.length) {
                                                f15 += fArr5[i12];
                                                i11++;
                                            }
                                        }
                                        vr4Var.d[i10] = f15 / (i11 + 1);
                                    }
                                }
                            }
                            float f16 = f;
                            for (int i13 = 0; i13 < 1024; i13++) {
                                float f17 = vr4Var.a[i13];
                                float f18 = vr4Var.b[i13];
                                float sqrt = ((float) Math.sqrt((f18 * f18) + (f17 * f17))) / 30.0f;
                                if (sqrt > f2) {
                                    sqrt = f2;
                                } else if (sqrt < f) {
                                    sqrt = f;
                                }
                                f16 += sqrt * sqrt;
                            }
                            float sqrt2 = (float) Math.sqrt(f16 / 1024.0f);
                            float[] fArr6 = new float[7];
                            fArr6[6] = sqrt2;
                            int i14 = 0;
                            if (sqrt2 < 0.4f) {
                                while (i14 < 7) {
                                    fArr6[i14] = f;
                                    i14++;
                                }
                            } else {
                                while (i14 < 6) {
                                    int i15 = 170 * i14;
                                    float f19 = vr4Var.a[i15];
                                    float f20 = vr4Var.b[i15];
                                    float sqrt3 = (float) (Math.sqrt((f20 * f20) + (f19 * f19)) / 30.0d);
                                    fArr6[i14] = sqrt3;
                                    if (sqrt3 > f2) {
                                        fArr6[i14] = f2;
                                    } else if (sqrt3 < f) {
                                        fArr6[i14] = f;
                                    }
                                    i14++;
                                }
                            }
                            if (System.currentTimeMillis() - vr9Var.b >= 64) {
                                vr9Var.b = System.currentTimeMillis();
                                handler.postDelayed(new cac(vr9Var, fArr6, (byte) 20), 130L);
                            }
                        }
                    }
                }
            } else {
                handler.postDelayed(new dyb(vr9Var, (byte) 22), 80L);
            }
        }
        l(remaining).put(byteBuffer).flip();
    }

    @Override
    public final void i() {
        m();
    }

    @Override
    public final void j() {
        m();
    }

    @Override
    public final void k() {
        m();
    }

    public final void m() {
        if (isActive()) {
            int i = this.b.a;
        }
    }

    @Override
    public final i30 h(i30 i30Var) {
        return i30Var;
    }
}
