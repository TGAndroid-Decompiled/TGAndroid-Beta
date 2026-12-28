package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;
public final class wu implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final uv7 d;

    public wu(gj7 gj7Var, long j, int i) {
        this.d = gj7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new xd7((l) uv7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                gj7 gj7Var = (gj7) uv7Var;
                HashMap hashMap = gj7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
        }
    }

    public wu(l lVar, int i, long j) {
        this.d = lVar;
        this.c = i;
        this.b = j;
    }
}
