package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class wn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final xn0 d;

    public wn0(xn0 xn0Var) {
        this.d = xn0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        xn0 xn0Var = this.d;
        Paint paint = xn0Var.w;
        if (xn0Var.f == null) {
            xn0Var.f = new Bitmap[2];
            xn0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = xn0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = xn0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || xn0Var.f[i3].getWidth() != i2) && (bitmap = xn0Var.f[i3]) != null)) {
                bitmap.recycle();
                xn0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = xn0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    xn0Var.i[i3] = new Canvas(xn0Var.f[i3]);
                    xn0Var.i[i3].scale(i2 / xn0Var.e[i3].getWidth(), i4 / xn0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = xn0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(l8c.u0(l8c.X5, xn0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(xn0Var.e[i3], 15);
            Canvas canvas = xn0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(xn0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        cn.g3(new h00(this, (byte) 14));
    }
}
