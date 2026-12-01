package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yza {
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
    public final zza t;
    public float c = 1.0f;
    public boolean s = true;

    public yza(zza zzaVar) {
        this.t = zzaVar;
        int i = zzaVar.S;
        zzaVar.S = i + 1;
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
        zza zzaVar = this.t;
        boolean z = zzaVar.G;
        RectF rectF = zzaVar.c;
        float f9 = zzaVar.A;
        if (z) {
            int[] iArr = zzaVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = zzaVar.D[i];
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
                canvas.rotate(f10, zzaVar.d[this.l].getWidth() / 2.0f, zzaVar.d[this.l].getHeight() / 2.0f);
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
            if (f11 < 1.0f || xu4.a != 1.0f) {
                float interpolation = gl.H.getInterpolation(f11) * xu4.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (zzaVar.f[this.l]) {
                float min = (Math.min(zzaVar.o, 3.5f) * (f9 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            qhc qhcVar = zzaVar.l;
            if (qhcVar != null) {
                paint = (Paint) qhcVar.a(Integer.valueOf(this.b));
            } else {
                paint = zzaVar.i;
            }
            if (zzaVar.M) {
                f5 = f9;
                long j3 = this.o;
                float i4 = 1.0f - Utilities.i(((float) (j - j3)) / ((float) Math.max(1L, this.a - j3)), 1.0f, 0.0f);
                f6 = ksb.A((float) Math.sin((((float) j) * 0.011f) + this.p), 0.28f, 0.72f, ksb.B(i4, f2, 3.0f, i4 * i4));
                f4 = 0.0f;
            } else {
                f5 = f9;
                f6 = 1.0f;
            }
            float f12 = 1.0f - f4;
            paint.setAlpha((int) ksb.C(this.m, f12, f, f6));
            Bitmap bitmap = zzaVar.d[this.l];
            if (zzaVar.m) {
                float f13 = this.c * f12 * f * this.q;
                if (zzaVar.M) {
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
        if (!zzaVar.g) {
            float M = (f5 / 660.0f) * gl.M(4.0f);
            boolean z2 = zzaVar.f[this.l];
            float f15 = zzaVar.o;
            if (z2) {
                f8 = Math.min(f15, 3.5f) * 4.0f * M;
            } else {
                f8 = M * f15;
            }
            if (zzaVar.M) {
                long j4 = this.o;
                float i5 = 1.0f - Utilities.i(((float) (j - j4)) / ((float) Math.max(1L, this.a - j4)), 1.0f, 0.0f);
                f8 *= (2.2f * i5 * i5) + 0.15f;
                this.e = jm9.x(f5, f3, gl.M(5.0f), this.e);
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
        e9d e9dVar;
        int abs;
        short s;
        float f;
        float f2;
        float f3;
        double atan2;
        e9d e9dVar2;
        int i;
        float f4;
        float f5;
        float f6;
        float nextFloat;
        zza zzaVar = this.t;
        int i2 = zzaVar.N;
        ArrayList arrayList = zzaVar.n;
        RectF rectF = zzaVar.a;
        if (i2 == 28) {
            e9dVar = Utilities.c;
            if (e9dVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((nextFloat * (zzaVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            e9dVar = Utilities.c;
            abs = Math.abs(((int) e9dVar.nextLong()) % zzaVar.d.length);
            this.l = abs;
        }
        long j2 = zzaVar.x + j;
        short s2 = zzaVar.y;
        if (zzaVar.f[abs]) {
            s = 3;
        } else {
            s = 1;
        }
        this.a = e9dVar.nextInt(s2 * s) + j2;
        this.o = j;
        this.p = e9dVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (zzaVar.m) {
            this.c = (e9dVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (zzaVar.B) {
            float abs2 = Math.abs(((int) e9dVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) e9dVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                e9d e9dVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) e9dVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) e9dVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (zzaVar.h) {
                        f5 = ((yza) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((yza) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((yza) arrayList.get(i5)).d - abs4;
                        f6 = ((yza) arrayList.get(i5)).e;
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
            if (zzaVar.I) {
                float width = rectF.width();
                float f16 = zzaVar.j;
                float A = nf4.A(width, f16, Math.abs(((int) e9dVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) e9dVar.nextLong()) % 360);
                if (zzaVar.f[this.l] && !this.s) {
                    A = Math.min(A, gl.M(10.0f));
                    f3 = gl.M(30.0f) + 0.0f;
                } else {
                    f3 = 0.0f;
                }
                double d = A;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + zzaVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) e9dVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) e9dVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (zzaVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        if (zzaVar.f[this.l]) {
            atan2 = Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f));
        } else if (zzaVar.h) {
            atan2 = Utilities.c.nextDouble() * 3.141592653589793d * 2.0d;
        } else {
            atan2 = Math.atan2(this.e - (rectF.centerY() + zzaVar.k), this.d - (rectF.centerX() + f));
        }
        this.j = (float) Math.cos(atan2);
        this.k = (float) Math.sin(atan2);
        if (zzaVar.e[this.l]) {
            e9dVar2 = Utilities.c;
            this.m = (int) (((e9dVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            e9dVar2 = Utilities.c;
            this.m = (int) (((e9dVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = zzaVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) e9dVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (zzaVar.N != 101) {
            this.q = f;
        }
        if (zzaVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((e9dVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(atan2)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(atan2)) * min) + rectF.centerY() + zzaVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
