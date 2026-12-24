package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
public final class ye7 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final mv6 e;
    public final pq7 f;
    public final cf7 h;

    public ye7(cf7 cf7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, mv6 mv6Var, pq7 pq7Var) {
        this.h = cf7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = mv6Var;
        this.f = pq7Var;
    }

    @Override
    public final void run() {
        cf7 cf7Var = this.h;
        if (cf7Var.I != this) {
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pq7.j1(this.a);
        tLMethod_channels_getParticipants.limit = 20;
        tLMethod_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tLMethod_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = cf7Var.m0 + 1;
        cf7Var.m0 = i2;
        cf7Var.n0 = ConnectionsManager.getInstance(cf7Var.f).sendRequest(tLMethod_channels_getParticipants, new ax0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
