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
    public final ax7 d;

    public wu(mk7 mk7Var, long j, int i) {
        this.d = mk7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new ef7((l) ax7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                mk7 mk7Var = (mk7) ax7Var;
                HashMap hashMap = mk7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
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
