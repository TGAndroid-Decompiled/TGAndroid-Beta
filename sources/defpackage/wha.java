package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import java.util.Arrays;
public final class wha {
    public final vha[] a = new vha[dt8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final i55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public wha() {
        int i = 0;
        while (true) {
            vha[] vhaVarArr = this.a;
            if (i < vhaVarArr.length) {
                vhaVarArr[i] = new vha();
                i++;
            } else {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new i55();
                this.f = 120;
                this.i = 1.0f;
                yn7.o0.put(new uha(this), Boolean.TRUE);
                return;
            }
        }
    }

    public static boolean d(vha vhaVar) {
        Bitmap bitmap;
        if (vhaVar.j && (bitmap = vhaVar.i) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        i55 i55Var;
        float f6;
        int i2;
        vha i3 = i(i);
        boolean d = d(i3);
        i55 i55Var2 = i3.b;
        j55 j55Var = i3.c;
        j55 j55Var2 = i3.d;
        if (!d) {
            if (i3 != this.a[2] && (i2 = this.g) != 0) {
                j55Var2.a(hp2.k(i2, j55Var.b));
                i55Var = j55Var2;
            } else {
                i55Var = j55Var;
            }
        } else {
            b(i3);
            i55Var = i55Var2;
        }
        if (i55Var == i55Var2) {
            f6 = i3.k * f5;
        } else {
            f6 = f5;
        }
        i55Var.t(paint, f, f2, f3, f4, f6);
    }

    public final void b(vha vhaVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = vhaVar.i;
        Paint paint = vhaVar.e;
        int generationId = bitmap3.getGenerationId();
        int i = vhaVar.l;
        int i2 = this.j;
        if (i != i2 || vhaVar.m != generationId || vhaVar.n == null) {
            vhaVar.l = i2;
            vhaVar.m = generationId;
            float min = Math.min(1.0f, this.f / Math.max(bitmap3.getWidth(), bitmap3.getHeight()));
            int max = Math.max(1, Math.round(bitmap3.getWidth() * min));
            int max2 = Math.max(1, Math.round(bitmap3.getHeight() * min));
            Bitmap bitmap4 = vhaVar.n;
            if (bitmap4 == null || bitmap4.getWidth() != max || vhaVar.n.getHeight() != max2) {
                vhaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                vhaVar.o = new Canvas(vhaVar.n);
                vhaVar.b.c(vhaVar.n);
            }
            Rect rect = this.c;
            rect.set(0, 0, max, max2);
            paint.setAlpha(255);
            paint.setXfermode(this.d);
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && !bitmap5.isRecycled() && ((bitmap2 = this.h) == null || Build.VERSION.SDK_INT < 26 || bitmap2.getConfig() != Bitmap.Config.HARDWARE)) {
                bitmap = this.h;
            } else {
                bitmap = null;
            }
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                vhaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            vhaVar.o.drawBitmap(bitmap3, rect2, rect, paint);
            paint.setXfermode(null);
            int i3 = this.g;
            if (i3 != 0 && vhaVar != this.a[2]) {
                vhaVar.o.drawColor(i3);
            }
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = bm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        float[] fArr;
        float[] fArr2;
        boolean z;
        vha i3 = i(i);
        ColorMatrixColorFilter colorMatrixColorFilter = null;
        if (colorMatrix != null) {
            fArr = colorMatrix.getArray();
        } else {
            fArr = null;
        }
        i3.k = i2 / 255.0f;
        if (Arrays.equals(fArr, i3.a)) {
            return;
        }
        if (fArr != null) {
            fArr2 = (float[]) fArr.clone();
        } else {
            fArr2 = null;
        }
        i3.a = fArr2;
        if (colorMatrix != null) {
            z = true;
        } else {
            z = false;
        }
        i3.j = z;
        Paint paint = i3.e;
        if (colorMatrix != null) {
            colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        }
        paint.setColorFilter(colorMatrixColorFilter);
        i3.l = -1;
    }

    public final void g(int i, Bitmap bitmap, h55 h55Var) {
        vha i2 = i(i);
        i2.h = h55Var;
        i55 i55Var = i2.b;
        if (h55Var == null) {
            h55Var = i55.x;
        }
        i55Var.d = h55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, h55 h55Var) {
        for (int i : dt8.G(3)) {
            g(i, bitmap, h55Var);
        }
    }

    public final vha i(int i) {
        return this.a[dt8.F(i)];
    }
}
