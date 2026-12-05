package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class w57 implements Runnable {
    public final TLRPC.Chat a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final lm6 e;
    public final kh7 f;
    public final a67 h;

    public w57(a67 a67Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, lm6 lm6Var, kh7 kh7Var) {
        this.h = a67Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = lm6Var;
        this.f = kh7Var;
    }

    @Override
    public final void run() {
        a67 a67Var = this.h;
        if (a67Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = kh7.i1(this.a);
        tL_channels_getParticipants.limit = 20;
        tL_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = a67Var.j0 + 1;
        a67Var.j0 = i2;
        a67Var.k0 = ConnectionsManager.getInstance(a67Var.f).sendRequest(tL_channels_getParticipants, new dv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
