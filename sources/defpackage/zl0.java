package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;
public final class zl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final am0 d;

    public zl0(am0 am0Var) {
        this.d = am0Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap bitmap;
        am0 am0Var = this.d;
        Paint paint = am0Var.w;
        if (am0Var.f == null) {
            am0Var.f = new Bitmap[2];
            am0Var.i = new Canvas[2];
        }
        int i2 = (int) (this.b / 15.0f);
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                i = am0Var.s;
            } else {
                i = this.c;
            }
            int i4 = (int) (i / 15.0f);
            Bitmap bitmap2 = am0Var.f[i3];
            if (bitmap2 != null && ((bitmap2.getHeight() != i4 || am0Var.f[i3].getWidth() != i2) && (bitmap = am0Var.f[i3]) != null)) {
                bitmap.recycle();
                am0Var.f[i3] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = am0Var.f;
            if (bitmapArr[i3] == null) {
                try {
                    bitmapArr[i3] = Bitmap.createBitmap(i2, i4, Bitmap.Config.ARGB_8888);
                    am0Var.i[i3] = new Canvas(am0Var.f[i3]);
                    am0Var.i[i3].scale(i2 / am0Var.e[i3].getWidth(), i4 / am0Var.e[i3].getHeight());
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = am0Var.f;
            if (i3 == 1) {
                bitmapArr2[i3].eraseColor(svb.w0(svb.d6, am0Var.y));
            } else {
                bitmapArr2[i3].eraseColor(0);
            }
            paint.setAlpha(255);
            Utilities.stackBlurBitmap(am0Var.e[i3], 15);
            Canvas canvas = am0Var.i[i3];
            if (canvas != null) {
                canvas.drawBitmap(am0Var.e[i3], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            }
        }
        ul.e3(new k00(this, (byte) 12));
    }
}
