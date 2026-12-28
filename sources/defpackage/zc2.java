package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class zc2 implements bp4, bu5 {
    public final od2 a;

    public zc2(od2 od2Var) {
        this.a = od2Var;
    }

    @Override
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.e3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        vj5 vj5Var;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if (xa7Var.D != 29 || ((vj5Var = od2Var.d6) != null && vj5Var.i)) {
                if ((message.noforwards && !xa7.p3(message)) || od2Var.W5.f5() || od2Var.W5.I2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
