package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class zf6 implements Runnable {
    public final byte a;
    public final if8 b;

    public zf6(if8 if8Var, byte b) {
        this.a = b;
        this.b = if8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        if8 if8Var = this.b;
        switch (b) {
            case 0:
                if8Var.a();
                return;
            case 1:
                if (if8Var.S != null && !if8Var.b0) {
                    nm.r(if8Var.c0);
                    if8Var.b0 = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = if8Var.S;
                    ConnectionsManager.getInstance(if8Var.R).sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(if8Var, (Object) tLMethod, (byte) 28));
                    return;
                }
                return;
            case 2:
                nm.r(if8Var.h0);
                o41 o41Var = if8Var.d0;
                if (o41Var != null) {
                    o41Var.b();
                    if8Var.d0 = null;
                }
                long j = if8Var.V;
                if (j > 0) {
                    if8Var.V = 0L;
                    if8Var.W = true;
                    if8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                if8Var.i();
                return;
            default:
                if8Var.e.O(true);
                if8Var.n.O(true);
                return;
        }
    }
}
