package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class ys2 extends vs2 {
    public final wka d;
    public final wka e;

    public ys2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new wka(tileMode);
        this.e = new wka(tileMode);
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(xsfVar.k, xsfVar);
        Bitmap bitmap = xsfVar.h;
        wka wkaVar = this.d;
        boolean c = r | wkaVar.c(bitmap);
        Bitmap d = xsfVar.d();
        wka wkaVar2 = this.e;
        boolean c2 = c | wkaVar2.c(d);
        BitmapShader bitmapShader = wkaVar.d;
        Matrix matrix = xsfVar.c;
        bitmapShader.setLocalMatrix(matrix);
        wkaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(wkaVar.d, new ComposeShader(wkaVar2.d, ((wka) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, xsfVar);
    }
}
