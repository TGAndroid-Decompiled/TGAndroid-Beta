package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
public final class xs2 extends ws2 {
    public final rma d;

    public xs2() {
        super((byte) 0);
        this.d = new rma(Shader.TileMode.CLAMP);
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(rwfVar.c(), rwfVar);
        Bitmap a = rwfVar.a();
        rma rmaVar = this.d;
        boolean c = r | rmaVar.c(a);
        rmaVar.d.setLocalMatrix(rwfVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(rmaVar.d, ((rma) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, rwfVar);
    }
}
