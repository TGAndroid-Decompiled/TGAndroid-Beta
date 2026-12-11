package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.tgnet.TLRPC;
public final class zm1 implements qkc {
    public final byte a;
    public final hw1 b;

    public zm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        m41 Y;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                r45 r45Var = hw1Var.R8;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, hw1Var.fragmentView);
                hw1Var.S8.d();
                return;
            case 1:
                hw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                hw1Var.V8 = paint;
                Bitmap bitmap2 = hw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                hw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                hw1Var.W8 = new Matrix();
                r45 r45Var2 = hw1Var.R8;
                r45Var2.b((Bitmap) obj2);
                em0.d(r45Var2, hw1Var.fragmentView);
                hw1Var.S8.d();
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                hw1Var.dd = false;
                if (!hw1Var.isFinished && m41.a(hw1Var)) {
                    z = true;
                }
                if (z) {
                    Y = m41.b0(hw1Var);
                } else {
                    Y = m41.Y();
                }
                if (bool.booleanValue()) {
                    Y.I(2131623990, jh6.M0(2131747781, null), jh6.M0(2131747782, null)).j();
                } else {
                    Y.Z(tL_error).j();
                }
                if (z) {
                    hw1Var.Cd(true);
                    return;
                }
                return;
            case 3:
                hw1Var.A8((Integer) obj, (Boolean) obj2);
                return;
            default:
                hw1Var.B8((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
