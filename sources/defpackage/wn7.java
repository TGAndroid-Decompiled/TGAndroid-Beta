package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class wn7 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public wn7(g76 g76Var, int i, long j, long j2, g76 g76Var2, yx1 yx1Var, h8c h8cVar) {
        this.e = g76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g76Var2;
        this.h = yx1Var;
        this.n = h8cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn7.run():void");
    }

    public wn7(pq7 pq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, mv6 mv6Var, int i, long j2) {
        this.e = pq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = mv6Var;
        this.b = i;
        this.d = j2;
    }

    public wn7(eqa eqaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, fi7 fi7Var) {
        this.e = eqaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = fi7Var;
    }

    public wn7(qrb qrbVar, jrb jrbVar, dy2 dy2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = qrbVar;
        this.f = jrbVar;
        this.h = dy2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public wn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public wn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
