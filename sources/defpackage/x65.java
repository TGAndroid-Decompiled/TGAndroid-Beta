package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
public final class x65 {
    public y65 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(y65 y65Var, Bitmap bitmap, float f, float f2) {
        long B = y65Var.B();
        y65 y65Var2 = this.b;
        Matrix matrix = this.a;
        if (y65Var2 == y65Var && this.c == B && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = y65Var;
        this.c = B;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        y65Var.V(this.d, height, f, f2, matrix);
        return matrix;
    }
}
