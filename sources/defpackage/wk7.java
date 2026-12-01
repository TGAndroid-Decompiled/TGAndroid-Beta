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
public final class wk7 {
    public static final float[] k = new float[4];
    public static final Matrix l = new Matrix();
    public final u07 a = new u07(new h27((byte) 26));
    public final jp b = new jp((byte) 10);
    public final br4 c;
    public final uk7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final Matrix i;
    public final RectF j;

    public wk7() {
        ?? obj = new Object();
        Paint paint = new Paint();
        obj.c = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        obj.d = new vk7(tileMode);
        obj.e = new vk7(tileMode);
        obj.f = new vk7(Shader.TileMode.REPEAT);
        obj.g = new dd((byte) 11, false);
        obj.h = new dd((byte) 11, false);
        obj.a = new float[4];
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.c = obj;
        this.i = new Matrix();
        this.j = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            this.d = new uk7();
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
        br4 br4Var = this.c;
        vk7 vk7Var = (vk7) br4Var.d;
        vk7Var.b.set(matrix);
        BitmapShader bitmapShader = vk7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        vk7 vk7Var2 = (vk7) br4Var.e;
        vk7Var2.b.set(matrix);
        BitmapShader bitmapShader2 = vk7Var2.d;
        if (bitmapShader2 != null) {
            bitmapShader2.setLocalMatrix(matrix);
        }
        uk7 uk7Var = this.d;
        if (uk7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr = uk7Var.g;
            e(matrix, fArr);
            uk7Var.e.a(fArr);
            uk7Var.f.a(fArr);
        }
    }

    public final void b(Matrix matrix) {
        boolean z;
        br4 br4Var = this.c;
        float[] fArr = br4Var.a;
        e(matrix, fArr);
        vk7 vk7Var = (vk7) br4Var.f;
        vk7Var.b.set(matrix);
        BitmapShader bitmapShader = vk7Var.d;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(matrix);
        }
        boolean z2 = false;
        if (d(fArr[0]) && d(fArr[1])) {
            z = true;
        } else {
            z = false;
        }
        vk7Var.a(z);
        uk7 uk7Var = this.d;
        if (uk7Var != null && Build.VERSION.SDK_INT >= 33) {
            float[] fArr2 = uk7Var.g;
            e(matrix, fArr2);
            vk7 vk7Var2 = uk7Var.d;
            if (d(fArr2[0]) && d(fArr2[1])) {
                z2 = true;
            }
            vk7Var2.a(z2);
            uk7Var.e.b(fArr2);
            uk7Var.f.b(fArr2);
        }
    }

    public final Paint c(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        Bitmap bitmap3;
        Bitmap bitmap4 = (Bitmap) this.a.I(bitmap2);
        if (i3 >= 0) {
            int o = yn2.o(i, ((Color.alpha(i) * i2) * i3) / 25500);
            jp jpVar = this.b;
            ek0 ek0Var = (ek0) jpVar.c;
            if (ek0Var.a(bitmap) || o != jpVar.b || ((Bitmap) jpVar.d) == null) {
                Bitmap bitmap5 = (Bitmap) jpVar.d;
                if (bitmap5 == null || bitmap5.getWidth() != bitmap.getWidth() || ((Bitmap) jpVar.d).getHeight() != bitmap.getHeight()) {
                    jpVar.d = Bitmap.createBitmap(bitmap);
                }
                Utilities.applySoftLight(bitmap, (Bitmap) jpVar.d, o);
                ek0Var.b(bitmap);
                jpVar.b = o;
            }
            bitmap3 = (Bitmap) jpVar.d;
        } else {
            bitmap3 = null;
        }
        Bitmap bitmap6 = bitmap3;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.g = bitmap4.getWidth();
        this.h = bitmap4.getHeight();
        uk7 uk7Var = this.d;
        if (uk7Var != null && z && Build.VERSION.SDK_INT >= 33) {
            return uk7Var.a(bitmap, bitmap4, bitmap6, i2, i3);
        }
        br4 br4Var = this.c;
        dd ddVar = (dd) br4Var.g;
        dd ddVar2 = (dd) br4Var.h;
        vk7 vk7Var = (vk7) br4Var.e;
        Paint paint = (Paint) br4Var.c;
        vk7 vk7Var2 = (vk7) br4Var.d;
        boolean b = vk7Var2.b(bitmap);
        vk7 vk7Var3 = (vk7) br4Var.f;
        boolean b2 = b | vk7Var3.b(bitmap4);
        if (i3 >= 0) {
            if ((b2 | vk7Var.b(bitmap6)) || br4Var.b != 1) {
                br4Var.b = (byte) 1;
                paint.setShader(new ComposeShader(vk7Var2.d, new ComposeShader(vk7Var.d, vk7Var3.d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
                return paint;
            }
        } else if ((b2 | ddVar2.r0(yn2.o(-1, ((-i3) * i2) / 100)) | ddVar.r0(-16777216)) || br4Var.b != 2) {
            br4Var.b = (byte) 2;
            paint.setShader(new ComposeShader((wn2) ddVar.c, new ComposeShader(new ComposeShader(vk7Var2.d, vk7Var3.d, PorterDuff.Mode.DST_IN), (wn2) ddVar2.c, PorterDuff.Mode.MULTIPLY), PorterDuff.Mode.SRC_OVER));
            return paint;
        }
        return paint;
    }
}
