package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class xs2 extends us2 {
    public final vja d;
    public final vja e;

    public xs2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new vja(tileMode);
        this.e = new vja(tileMode);
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(q3dVar.k, q3dVar);
        Bitmap bitmap = q3dVar.h;
        vja vjaVar = this.d;
        boolean c = f | vjaVar.c(bitmap);
        Bitmap d = q3dVar.d();
        vja vjaVar2 = this.e;
        boolean c2 = c | vjaVar2.c(d);
        BitmapShader bitmapShader = vjaVar.d;
        Matrix matrix = q3dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        vjaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(vjaVar.d, new ComposeShader(vjaVar2.d, ((vja) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, q3dVar);
    }
}
