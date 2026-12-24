package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class vv2 extends sv2 {
    public final ova d;
    public final ova e;

    public vv2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new ova(tileMode);
        this.e = new ova(tileMode);
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(fjdVar.k, fjdVar);
        Bitmap bitmap = fjdVar.h;
        ova ovaVar = this.d;
        boolean c = r | ovaVar.c(bitmap);
        Bitmap d = fjdVar.d();
        ova ovaVar2 = this.e;
        boolean c2 = c | ovaVar2.c(d);
        BitmapShader bitmapShader = ovaVar.d;
        Matrix matrix = fjdVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ovaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ovaVar.d, new ComposeShader(ovaVar2.d, ((ova) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, fjdVar);
    }
}
