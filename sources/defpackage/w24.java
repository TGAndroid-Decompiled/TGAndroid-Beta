package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class w24 implements ubf {
    public final byte a;
    public final long b;
    public final Object c;

    public w24(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                kwf kwfVar = (kwf) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), kwfVar));
                    return;
                }
                return;
            case 1:
                mcb mcbVar = (mcb) obj2;
                ied iedVar = (ied) obj;
                if (iedVar != null) {
                    ex7.f(t9f.w0).d(new l3a(mcbVar, iedVar, this.b, (byte) 5));
                    return;
                }
                return;
            case 2:
                sjb sjbVar = (sjb) obj2;
                g9d g9dVar = (g9d) obj;
                ze zeVar = sjbVar.K;
                if (zeVar != null) {
                    zeVar.b(350L);
                    sjbVar.K = null;
                }
                if (g9dVar != null && !g9dVar.participants.isEmpty()) {
                    tyb tybVar = new tyb();
                    for (int i = 0; i < g9dVar.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        ukc ukcVar = channelParticipant.peer;
                        if (ukcVar != null) {
                            j = gj3.n(ukcVar);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tybVar.participants.add(tL_chatParticipant);
                    }
                    sjbVar.e(j2, tybVar);
                    return;
                }
                return;
            default:
                nm.i3(new lkf((sof) obj2, (String) obj, (byte) 6), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
