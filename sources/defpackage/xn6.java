package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xn6 implements RequestDelegate {
    public final byte a;
    public final fo6 b;
    public final Bundle c;

    public xn6(fo6 fo6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = fo6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                fo6 fo6Var = this.b;
                if (tLObject != null) {
                    bm.g3(new vn6(fo6Var, this.c, tLObject, (byte) 2));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    bm.g3(new n86(fo6Var, tL_error, (byte) 25));
                    return;
                } else {
                    return;
                }
            default:
                bm.g3(new hd5(this.b, tL_error, this.c, tLObject, (byte) 17));
                return;
        }
    }
}
