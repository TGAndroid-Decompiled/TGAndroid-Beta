package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class zs2 extends ws2 {
    public final rma d;
    public final rma e;

    public zs2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new rma(tileMode);
        this.e = new rma(tileMode);
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(rwfVar.k, rwfVar);
        Bitmap bitmap = rwfVar.h;
        rma rmaVar = this.d;
        boolean c = r | rmaVar.c(bitmap);
        Bitmap d = rwfVar.d();
        rma rmaVar2 = this.e;
        boolean c2 = c | rmaVar2.c(d);
        BitmapShader bitmapShader = rmaVar.d;
        Matrix matrix = rwfVar.c;
        bitmapShader.setLocalMatrix(matrix);
        rmaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(rmaVar.d, new ComposeShader(rmaVar2.d, ((rma) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, rwfVar);
    }
}
