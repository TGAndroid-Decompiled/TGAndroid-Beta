package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class ws2 extends vs2 {
    public final wka d;

    public ws2() {
        super((byte) 0);
        this.d = new wka(Shader.TileMode.CLAMP);
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(xsfVar.c(), xsfVar);
        Bitmap a = xsfVar.a();
        wka wkaVar = this.d;
        boolean c = r | wkaVar.c(a);
        wkaVar.d.setLocalMatrix(xsfVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(wkaVar.d, ((wka) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, xsfVar);
    }
}
