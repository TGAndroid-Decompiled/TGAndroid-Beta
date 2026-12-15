package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class y4b {
    public long a;
    public final int b;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public int m;
    public float n;
    public long o;
    public float p;
    public float q;
    public float r;
    public final z4b t;
    public float c = 1.0f;
    public boolean s = true;

    public y4b(z4b z4bVar) {
        this.t = z4bVar;
        int i = z4bVar.S;
        z4bVar.S = i + 1;
        this.b = i;
    }

    public final void a(Canvas canvas, long j, float f) {
        float f2;
        float f3;
        float f4;
        Paint paint;
        float f5;
        float f6;
        float f7;
        float f8;
        z4b z4bVar = this.t;
        boolean z = z4bVar.G;
        RectF rectF = z4bVar.c;
        float f9 = z4bVar.A;
        if (z) {
            int[] iArr = z4bVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = z4bVar.D[i];
            int i3 = i2 << 1;
            this.h = fArr[i3];
            this.i = fArr[i3 + 1];
            iArr[i] = i2 + 1;
        } else {
            this.h = this.d;
            this.i = this.e;
        }
        if (!rectF.isEmpty() && rectF.contains(this.h, this.i)) {
            f5 = f9;
            f3 = 1000.0f;
        } else {
            canvas.save();
            canvas.translate(this.h, this.i);
            float f10 = this.n;
            if (f10 != 0.0f) {
                f3 = 1000.0f;
                f2 = 2.0f;
                canvas.rotate(f10, z4bVar.d[this.l].getWidth() / 2.0f, z4bVar.d[this.l].getHeight() / 2.0f);
            } else {
                f2 = 2.0f;
                f3 = 1000.0f;
            }
            long j2 = this.a - j;
            if (j2 < 200) {
                f4 = Utilities.i(1.0f - (((float) j2) / 150.0f), 1.0f, 0.0f);
            } else {
                f4 = 0.0f;
            }
            float f11 = this.q;
            if (f11 < 1.0f || yw4.a != 1.0f) {
                float interpolation = bm.H.getInterpolation(f11) * yw4.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (z4bVar.f[this.l]) {
                float min = (Math.min(z4bVar.o, 3.5f) * (f9 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            anc ancVar = z4bVar.l;
            if (ancVar != null) {
                paint = (Paint) ancVar.a(Integer.valueOf(this.b));
            } else {
                paint = z4bVar.i;
            }
            if (z4bVar.M) {
                f5 = f9;
                long j3 = this.o;
                float i4 = 1.0f - Utilities.i(((float) (j - j3)) / ((float) Math.max(1L, this.a - j3)), 1.0f, 0.0f);
                f6 = l4c.f((float) Math.sin((((float) j) * 0.011f) + this.p), 0.28f, 0.72f, l4c.z(i4, f2, 3.0f, i4 * i4));
                f4 = 0.0f;
            } else {
                f5 = f9;
                f6 = 1.0f;
            }
            float f12 = 1.0f - f4;
            paint.setAlpha((int) l4c.B(this.m, f12, f, f6));
            Bitmap bitmap = z4bVar.d[this.l];
            if (z4bVar.m) {
                float f13 = this.c * f12 * f * this.q;
                if (z4bVar.M) {
                    f7 = 0.75f + (f6 * 0.25f);
                } else {
                    f7 = 1.0f;
                }
                float f14 = f13 * f7;
                canvas.scale(f14, f14);
            }
            canvas.drawBitmap(bitmap, -(bitmap.getWidth() >> 1), -(bitmap.getHeight() >> 1), paint);
            canvas.restore();
        }
        if (!z4bVar.g) {
            float M = (f5 / 660.0f) * bm.M(4.0f);
            boolean z2 = z4bVar.f[this.l];
            float f15 = z4bVar.o;
            if (z2) {
                f8 = Math.min(f15, 3.5f) * 4.0f * M;
            } else {
                f8 = M * f15;
            }
            if (z4bVar.M) {
                long j4 = this.o;
                float i5 = 1.0f - Utilities.i(((float) (j - j4)) / ((float) Math.max(1L, this.a - j4)), 1.0f, 0.0f);
                f8 *= (2.2f * i5 * i5) + 0.15f;
                this.e = qs9.w(f5, f3, bm.M(5.0f), this.e);
            }
            this.d = (this.j * f8) + this.d;
            this.e = (this.k * f8) + this.e;
            float f16 = this.q;
            if (f16 != 1.0f) {
                float f17 = (f5 / 200.0f) + f16;
                this.q = f17;
                if (f17 > 1.0f) {
                    this.q = 1.0f;
                }
            }
        }
    }

    public final void b(long j) {
        qed qedVar;
        int abs;
        short s;
        float f;
        float f2;
        float f3;
        double atan2;
        qed qedVar2;
        int i;
        float f4;
        float f5;
        float f6;
        float nextFloat;
        z4b z4bVar = this.t;
        int i2 = z4bVar.N;
        ArrayList arrayList = z4bVar.n;
        RectF rectF = z4bVar.a;
        if (i2 == 28) {
            qedVar = Utilities.c;
            if (qedVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((nextFloat * (z4bVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            qedVar = Utilities.c;
            abs = Math.abs(((int) qedVar.nextLong()) % z4bVar.d.length);
            this.l = abs;
        }
        long j2 = z4bVar.x + j;
        short s2 = z4bVar.y;
        if (z4bVar.f[abs]) {
            s = 3;
        } else {
            s = 1;
        }
        this.a = qedVar.nextInt(s2 * s) + j2;
        this.o = j;
        this.p = qedVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (z4bVar.m) {
            this.c = (qedVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (z4bVar.B) {
            float abs2 = Math.abs(((int) qedVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) qedVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                qed qedVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) qedVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) qedVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (z4bVar.h) {
                        f5 = ((y4b) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((y4b) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((y4b) arrayList.get(i5)).d - abs4;
                        f6 = ((y4b) arrayList.get(i5)).e;
                    }
                    float f13 = f6 - abs5;
                    float f14 = (f13 * f13) + (f5 * f5);
                    if (f14 < f12) {
                        f12 = f14;
                    }
                    i5++;
                    f8 = f4;
                }
                float f15 = f8;
                if (f12 > f9) {
                    abs2 = abs4;
                    f9 = f12;
                    abs3 = abs5;
                }
                i3 = i4 + 1;
                f7 = f11;
                f8 = f15;
            }
            f = f7;
            f2 = f8;
            this.d = abs2;
            this.e = abs3;
        } else {
            f = 0.0f;
            f2 = 0.6f;
            if (z4bVar.I) {
                float width = rectF.width();
                float f16 = z4bVar.j;
                float z = jo4.z(width, f16, Math.abs(((int) qedVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) qedVar.nextLong()) % 360);
                if (z4bVar.f[this.l] && !this.s) {
                    z = Math.min(z, bm.M(10.0f));
                    f3 = bm.M(30.0f) + 0.0f;
                } else {
                    f3 = 0.0f;
                }
                double d = z;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + z4bVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) qedVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) qedVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (z4bVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        if (z4bVar.f[this.l]) {
            atan2 = Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f));
        } else if (z4bVar.h) {
            atan2 = Utilities.c.nextDouble() * 3.141592653589793d * 2.0d;
        } else {
            atan2 = Math.atan2(this.e - (rectF.centerY() + z4bVar.k), this.d - (rectF.centerX() + f));
        }
        this.j = (float) Math.cos(atan2);
        this.k = (float) Math.sin(atan2);
        if (z4bVar.e[this.l]) {
            qedVar2 = Utilities.c;
            this.m = (int) (((qedVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            qedVar2 = Utilities.c;
            this.m = (int) (((qedVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = z4bVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) qedVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (z4bVar.N != 101) {
            this.q = f;
        }
        if (z4bVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((qedVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(atan2)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(atan2)) * min) + rectF.centerY() + z4bVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
