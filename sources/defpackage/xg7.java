package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class xg7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xg7(v06 v06Var, int i, long j, long j2, v06 v06Var2, gw1 gw1Var, cyb cybVar) {
        this.e = v06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = v06Var2;
        this.h = gw1Var;
        this.n = cybVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg7.run():void");
    }

    public xg7(oj7 oj7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, wo6 wo6Var, int i, long j2) {
        this.e = oj7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = wo6Var;
        this.b = i;
        this.d = j2;
    }

    public xg7(tga tgaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, db7 db7Var) {
        this.e = tgaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = db7Var;
    }

    public xg7(xhb xhbVar, phb phbVar, qhb qhbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = xhbVar;
        this.f = phbVar;
        this.h = qhbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public xg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public xg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
