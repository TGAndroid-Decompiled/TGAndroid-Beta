package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class z54 implements qhe {
    public final byte a;
    public final long b;
    public final Object c;

    public z54(Object obj, long j, byte b) {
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
                f2f f2fVar = (f2f) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), f2fVar));
                    return;
                }
                return;
            case 1:
                bmb bmbVar = (bmb) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    e38.f(mfe.w0).d(new nya(bmbVar, tL_messages_emojiGroups, this.b, (byte) 4));
                    return;
                }
                return;
            case 2:
                ktb ktbVar = (ktb) obj2;
                pic picVar = (pic) obj;
                df dfVar = ktbVar.K;
                if (dfVar != null) {
                    dfVar.b(350L);
                    ktbVar.K = null;
                }
                if (picVar != null && !picVar.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    for (int i = 0; i < picVar.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = dm3.n(peer);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    ktbVar.e(j2, tL_chatParticipants);
                    return;
                }
                return;
            default:
                an.i3(new lse((lue) obj2, (String) obj, (byte) 2), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
