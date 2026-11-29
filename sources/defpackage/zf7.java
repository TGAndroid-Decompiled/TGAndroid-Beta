package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zf7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public zf7(nh7 nh7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = nh7Var;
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
                ((nh7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                e0b e0bVar = (e0b) obj;
                int i = e0bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        e0bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Z1 = ye7.t1(i).Z1(j2);
                    if (Z1 != null && (peerSettings = Z1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    ye7.t1(i).X3.edit().putLong(ow6.n(j2, "dialog_bar_paying_"), 0L).apply();
                    ye7.t1(i).j3(ye7.t1(i).Y1(Long.valueOf(j2)), ye7.t1(i).N0(Long.valueOf(-j2)), true);
                    rw2.r(i).D(true);
                    op7.f(i).k(241, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public zf7(e0b e0bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = e0bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
