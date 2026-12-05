package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xk6 implements RequestDelegate {
    public final byte a;
    public final gl6 b;
    public final Bundle c;

    public xk6(gl6 gl6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = gl6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl6 gl6Var = this.b;
                if (tLObject != null) {
                    pl.e3(new yw5(gl6Var, this.c, tLObject, (byte) 28));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    pl.e3(new e86(gl6Var, tL_error, (byte) 21));
                    return;
                } else {
                    return;
                }
            default:
                pl.e3(new ia5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
