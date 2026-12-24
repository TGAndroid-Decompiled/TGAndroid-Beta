package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xl7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public xl7(en7 en7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = en7Var;
        this.b = j;
        this.d = z;
        this.f = inputPeer;
        this.c = j2;
    }

    @Override
    public final void run() {
        TLRPC.PeerSettings peerSettings;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((en7) obj).getMessagesController().N3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                a9b a9bVar = (a9b) obj;
                int i = a9bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        a9bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull a2 = pk7.u1(i).a2(j2);
                    if (a2 != null && (peerSettings = a2.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    pk7.u1(i).Z3.edit().putLong(j47.n(j2, "dialog_bar_paying_"), 0L).apply();
                    pk7.u1(i).k3(pk7.u1(i).Z1(Long.valueOf(j2)), pk7.u1(i).M0(Long.valueOf(-j2)), true);
                    yx2.r(i).D(true);
                    xw7.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public xl7(a9b a9bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = a9bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
