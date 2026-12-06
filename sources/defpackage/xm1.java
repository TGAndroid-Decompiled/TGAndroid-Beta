package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class xm1 implements fkc {
    public final byte a;
    public final gw1 b;

    public xm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        h41 Y;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                m35 m35Var = gw1Var.R8;
                m35Var.b((Bitmap) obj2);
                yl0.d(m35Var, gw1Var.fragmentView);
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
                m35 m35Var2 = gw1Var.R8;
                m35Var2.b((Bitmap) obj2);
                yl0.d(m35Var2, gw1Var.fragmentView);
                gw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                gw1Var.Zc = false;
                if (!gw1Var.isFinished && h41.a(gw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = h41.b0(gw1Var);
                } else {
                    Y = h41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, fg6.M0(2131747798, null), fg6.M0(2131747799, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    gw1Var.Bd(true);
                    return;
                }
                return;
            case 3:
                gw1Var.z8((Integer) obj, (Boolean) obj2);
                return;
            default:
                gw1Var.A8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
