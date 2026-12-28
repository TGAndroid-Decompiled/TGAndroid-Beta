package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class wm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final xm0 d;

    public wm0(xm0 xm0Var) {
        this.d = xm0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        xm0 xm0Var = this.d;
        Paint paint = xm0Var.w;
        if (xm0Var.f == null) {
            xm0Var.f = new Bitmap[2];
            xm0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = xm0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = xm0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || xm0Var.f[i3].getWidth() != i2) && (bitmap = xm0Var.f[i3]) != null)) {
                bitmap.recycle();
                xm0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = xm0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    xm0Var.i[i3] = new Canvas(xm0Var.f[i3]);
                    xm0Var.i[i3].scale(i2 / xm0Var.e[i3].getWidth(), i4 / xm0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = xm0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(aje.u0(aje.X5, xm0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(xm0Var.e[i3], 15);
            Canvas canvas = xm0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(xm0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        nm.h3(new qz(this, (byte) 14));
    }
}
