package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import org.telegram.messenger.Utilities;
public final class wj7 {
    public static final float[] k = new float[4];
    public static final Matrix l = new Matrix();
    public final wz6 a = new wz6(new j17((byte) 26));
    public final kp b = new kp((byte) 10);
    public final fq4 c;
    public final uj7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final Matrix i;
    public final RectF j;

    public wj7() {
        ?? obj = new Object();
        Paint paint = new Paint();
        obj.c = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        obj.d = new vj7(tileMode);
        obj.e = new vj7(tileMode);
        obj.f = new vj7(Shader.TileMode.REPEAT);
        obj.g = new ed((byte) 11, false);
        obj.h = new ed((byte) 11, false);
        obj.a = new float[4];
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.c = obj;
        this.i = new Matrix();
        this.j = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            this.d = new uj7();
        } else {
            this.d = null;
        }
    }

    public static boolean d(float f) {
        if (Math.abs(f - 1.0f) <= 1.0E-4f) {
            return true;
        }
        return false;
    }

    public static void e(Matrix matrix, float[] fArr) {
        Matrix matrix2 = l;
        matrix.invert(matrix2);
        float[] fArr2 = k;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 1.0f;
        fArr2[3] = 1.0f;
        matrix2.mapPoints(fArr2);
        fArr[0] = fArr2[2] - fArr2[0];
        fArr[1] = fArr2[3] - fArr2[1];
        fArr[2] = fArr2[0];
        fArr[3] = fArr2[1];
    }

    public final void a(RectF rectF) {
        RectF rectF2 = this.j;
        rectF2.set(0.0f, 0.0f, this.e, this.f);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix = this.i;
        matrix.setRectToRect(rectF2, rectF, scaleToFit);
        fq4 fq4Var = this.c;
        vj7 vj7Var = (vj7) fq4Var.d;
        vj7Var.b.set(matrix);
        BitmapShader bitmapShader = vj7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        vj7 vj7Var2 = (vj7) fq4Var.e;
        vj7Var2.b.set(matrix);
        BitmapShader bitmapShader2 = vj7Var2.d;
        if (bitmapShader2 != null) {
            bitmapShader2.setLocalMatrix(matrix);
        }
        uj7 uj7Var = this.d;
        if (uj7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr = uj7Var.g;
            e(matrix, fArr);
            uj7Var.e.a(fArr);
            uj7Var.f.a(fArr);
        }
    }

    public final void b(Matrix matrix) {
        boolean z;
        fq4 fq4Var = this.c;
        float[] fArr = fq4Var.a;
        e(matrix, fArr);
        vj7 vj7Var = (vj7) fq4Var.f;
        vj7Var.b.set(matrix);
        BitmapShader bitmapShader = vj7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        boolean z2 = false;
        if (d(fArr[0]) && d(fArr[1])) {
            z = true;
        } else {
            z = false;
        }
        vj7Var.a(z);
        uj7 uj7Var = this.d;
        if (uj7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr2 = uj7Var.g;
            e(matrix, fArr2);
            vj7 vj7Var2 = uj7Var.d;
            if (d(fArr2[0]) && d(fArr2[1])) {
                z2 = true;
            }
            vj7Var2.a(z2);
            uj7Var.e.b(fArr2);
            uj7Var.f.b(fArr2);
        }
    }

    public final Paint c(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        Bitmap bitmap3;
        Bitmap bitmap4 = (Bitmap) this.a.G(bitmap2);
        if (i3 >= 0) {
            int o = fn2.o(i, ((Color.alpha(i) * i2) * i3) / 25500);
            kp kpVar = this.b;
            tj0 tj0Var = (tj0) kpVar.c;
            if (tj0Var.a(bitmap) || o != kpVar.b || ((Bitmap) kpVar.d) == null) {
                Bitmap bitmap5 = (Bitmap) kpVar.d;
                if (bitmap5 == null || bitmap5.getWidth() != bitmap.getWidth() || ((Bitmap) kpVar.d).getHeight() != bitmap.getHeight()) {
                    kpVar.d = Bitmap.createBitmap(bitmap);
                }
                Utilities.applySoftLight(bitmap, (Bitmap) kpVar.d, o);
                tj0Var.b(bitmap);
                kpVar.b = o;
            }
            bitmap3 = (Bitmap) kpVar.d;
        } else {
            bitmap3 = null;
        }
        Bitmap bitmap6 = bitmap3;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.g = bitmap4.getWidth();
        this.h = bitmap4.getHeight();
        uj7 uj7Var = this.d;
        if (uj7Var != null && z && Build.VERSION.SDK_INT >= 33) {
            return uj7Var.a(bitmap, bitmap4, bitmap6, i2, i3);
        }
        fq4 fq4Var = this.c;
        ed edVar = (ed) fq4Var.g;
        ed edVar2 = (ed) fq4Var.h;
        vj7 vj7Var = (vj7) fq4Var.e;
        Paint paint = (Paint) fq4Var.c;
        vj7 vj7Var2 = (vj7) fq4Var.d;
        boolean b = vj7Var2.b(bitmap);
        vj7 vj7Var3 = (vj7) fq4Var.f;
        boolean b2 = b | vj7Var3.b(bitmap4);
        if (i3 >= 0) {
            if ((b2 | vj7Var.b(bitmap6)) || fq4Var.b != 1) {
                fq4Var.b = (byte) 1;
                paint.setShader(new ComposeShader(vj7Var2.d, new ComposeShader(vj7Var.d, vj7Var3.d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
                return paint;
            }
        } else if ((b2 | edVar2.r0(fn2.o(-1, ((-i3) * i2) / 100)) | edVar.r0(-16777216)) || fq4Var.b != 2) {
            fq4Var.b = (byte) 2;
            paint.setShader(new ComposeShader((dn2) edVar.c, new ComposeShader(new ComposeShader(vj7Var2.d, vj7Var3.d, PorterDuff.Mode.DST_IN), (dn2) edVar2.c, PorterDuff.Mode.MULTIPLY), PorterDuff.Mode.SRC_OVER));
            return paint;
        }
        return paint;
    }
}
