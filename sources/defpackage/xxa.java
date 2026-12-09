package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;
public final class xxa implements Runnable {
    public final byte a;
    public final zxa b;
    public final int c;

    public xxa(zxa zxaVar, int i, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                int i2 = zxaVar.k;
                yxa[] yxaVarArr = zxaVar.c;
                if (yxaVarArr[i] == null) {
                    yxaVarArr[i] = new yxa(i2);
                }
                Bitmap bitmap = zxaVar.e;
                if (bitmap == null) {
                    zxaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    zxaVar.f = new Canvas(zxaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                zxaVar.a(zxaVar.f);
                Utilities.copyBitmaps(zxaVar.e, (Bitmap) yxaVarArr[i].b);
                bm.f3(new xxa(zxaVar, i, (byte) 1));
                return;
            default:
                zxaVar.d = i;
                zxaVar.g.setShader((BitmapShader) zxaVar.c[i].c);
                zxaVar.j = false;
                return;
        }
    }
}
