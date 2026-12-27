package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class ya5 {
    public za5 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(za5 za5Var, Bitmap bitmap, float f, float f2) {
        long g = za5Var.g();
        za5 za5Var2 = this.b;
        Matrix matrix = this.a;
        if (za5Var2 == za5Var && this.c == g && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = za5Var;
        this.c = g;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        za5Var.I(this.d, height, f, f2, matrix);
        return matrix;
    }
}
