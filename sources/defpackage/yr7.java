package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yr7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public yr7(et7 et7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = et7Var;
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
                ((et7) obj).getMessagesController().P3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                ygb ygbVar = (ygb) obj;
                int i = ygbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        ygbVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull b2 = pq7.v1(i).b2(j2);
                    if (b2 != null && (peerSettings = b2.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    pq7.v1(i).c4.edit().putLong(yz6.l(j2, "dialog_bar_paying_"), 0L).apply();
                    pq7.v1(i).m3(pq7.v1(i).a2(Long.valueOf(j2)), pq7.v1(i).N0(Long.valueOf(-j2)), true);
                    j03.r(i).D(true);
                    j38.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public yr7(ygb ygbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = ygbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
