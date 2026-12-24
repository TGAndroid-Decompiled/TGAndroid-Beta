package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
public final class xca implements tw7 {
    public final int a;
    public final TLRPC.Chat b;
    public TLRPC.ChannelParticipantsFilter c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public xca(int i, long j, TLRPC.ChannelParticipantsFilter channelParticipantsFilter) {
        this.a = i;
        this.b = pk7.u1(i).M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = pk7.u1(i).N0(j);
        this.c = channelParticipantsFilter;
        if (N0 == null) {
            if (!this.s) {
                this.s = true;
                xw7.f(i).b(this, xw7.V);
            }
            pk7.u1(i).g3(0, j, false);
        }
    }

    public final void a() {
        if (!this.s) {
            return;
        }
        this.s = false;
        int i = this.a;
        xw7.f(i).n(this, xw7.V);
        if (this.n >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = -1;
        }
        this.f = false;
    }

    public final void b() {
        int size;
        if (!this.f && !this.h) {
            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = this.c;
            if (!(channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) || !TextUtils.isEmpty(channelParticipantsFilter.q)) {
                this.f = true;
                TLRPC.Chat chat = this.b;
                if (bf2.T(chat)) {
                    TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
                    tLMethod_channels_getParticipants.channel = pk7.i1(chat);
                    tLMethod_channels_getParticipants.filter = this.c;
                    tLMethod_channels_getParticipants.limit = 30;
                    if (this.r) {
                        size = 0;
                    } else {
                        size = this.d.size();
                    }
                    tLMethod_channels_getParticipants.offset = size;
                    ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_channels_getParticipants, new tc((byte) 0), new ys8(this, (byte) 19));
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V) {
            long j = ((TLRPC.ChatFull) objArr[0]).id;
            TLRPC.Chat chat = this.b;
            if (j == chat.id && !bf2.T(chat) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
