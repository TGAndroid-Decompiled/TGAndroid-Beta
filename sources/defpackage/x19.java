package defpackage;

import android.content.Context;
import android.graphics.Matrix;
public final class x19 implements gy6 {
    public final int a;
    public final int b;
    public float c = -1.0f;
    public float d = -1.0f;
    public float e = -1.0f;
    public Matrix f = new Matrix();

    public x19(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static x19 h(int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.c(i, "width %s must be positive", z);
        if (i2 > 0) {
            z2 = true;
        }
        nif.c(i2, "height %s must be positive", z2);
        return new x19(i, i2);
    }

    @Override
    public final Matrix a() {
        return this.f;
    }

    @Override
    public final float[] b(long j) {
        return nk4.a(this, j);
    }

    @Override
    public final int c() {
        return 9729;
    }

    @Override
    public final boolean d(int i, int i2) {
        e(i, i2);
        if (this.f.isIdentity() && i == Math.round(this.d) && i2 == Math.round(this.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final h4b e(int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.e("inputWidth must be positive", z);
        if (i2 > 0) {
            z2 = true;
        }
        nif.e("inputHeight must be positive", z2);
        Matrix matrix = new Matrix();
        this.f = matrix;
        float f = i;
        this.d = f;
        float f2 = i2;
        this.e = f2;
        int i3 = this.a;
        int i4 = this.b;
        if (i3 != -1 && i4 != -1) {
            this.c = i3 / i4;
        }
        float f3 = this.c;
        if (f3 != -1.0f) {
            float f4 = f / f2;
            if (f3 > f4) {
                matrix.setScale(f4 / f3, 1.0f);
                float f5 = this.e;
                float f6 = this.c * f5;
                this.d = f6;
                f2 = f5;
                f = f6;
            } else {
                matrix.setScale(1.0f, f3 / f4);
                f = this.d;
                f2 = f / this.c;
                this.e = f2;
            }
        }
        if (i4 != -1) {
            if (i3 != -1) {
                this.d = i3;
                this.e = i4;
            } else {
                float f7 = i4;
                float f8 = (f * f7) / f2;
                this.d = f8;
                this.d = (float) Math.round(f8 / 1.0d);
                this.e = f7;
            }
        }
        return new h4b(Math.round(this.d), Math.round(this.e));
    }

    @Override
    public final k85 f(Context context, boolean z) {
        return nk4.c(this, context, z);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
