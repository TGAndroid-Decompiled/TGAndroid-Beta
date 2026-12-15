package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class ym1 implements vmc {
    public final byte a;
    public final gw1 b;

    public ym1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        m41 Y;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                k55 k55Var = gw1Var.R8;
                k55Var.c((Bitmap) obj2);
                em0.d(k55Var, gw1Var.fragmentView);
                gw1Var.S8.d();
                return;
            case 1:
                gw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                gw1Var.V8 = paint;
                Bitmap bitmap2 = gw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                gw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                gw1Var.W8 = new Matrix();
                k55 k55Var2 = gw1Var.R8;
                k55Var2.c((Bitmap) obj2);
                em0.d(k55Var2, gw1Var.fragmentView);
                gw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                gw1Var.cd = false;
                if (!gw1Var.isFinished && m41.a(gw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = m41.b0(gw1Var);
                } else {
                    Y = m41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, ki6.M0(2131747765, null), ki6.M0(2131747766, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    gw1Var.Ad(true);
                    return;
                }
                return;
            case 3:
                gw1Var.w8((Integer) obj, (Boolean) obj2);
                return;
            default:
                gw1Var.x8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
