package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ym6 implements Runnable {
    public final byte a;
    public final jn6 b;
    public final TLRPC.TL_chatInviteExported c;
    public final TLRPC.TL_error d;
    public final TLObject e;
    public final boolean f;

    public ym6(jn6 jn6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = jn6Var;
        this.c = tL_chatInviteExported;
        this.d = tL_error;
        this.e = tLObject;
        this.f = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jn6 jn6Var = this.b;
                jn6Var.getNotificationCenter().d(new ym6(jn6Var, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                this.b.g0(this.c, this.d, this.e, this.f);
                return;
        }
    }
}
