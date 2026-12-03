package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public yt6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt6.a():void");
    }

    private final void b() {
        on8 on8Var = (on8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        on8Var.b(false);
    }

    private final void c() {
        boolean z;
        wy9 wy9Var = (wy9) this.b;
        TLObject tLObject = (TLObject) this.d;
        zl6 zl6Var = wy9Var.p;
        int i = wy9Var.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            yg7.s1(i).i4(messages_messages.users, false);
            yg7.s1(i).b4(messages_messages.chats, false);
            oj7.a0(i).n1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!wy9Var.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        vy9 a = vy9.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        wy9Var.c.add(a);
                        wy9Var.k();
                    }
                } else {
                    wy9Var.k();
                }
            }
            ArrayList arrayList = (ArrayList) zl6Var.f(j);
            zl6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((pic) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        p0b p0bVar = (p0b) this.b;
        ((j11) this.d).c(false);
        p0bVar.q2((int) this.c, p0bVar.getContext(), true);
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        ky0 ky0Var = ((ky0[]) this.b)[0];
        if (ky0Var != null) {
            ky0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(bw1.fa(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt6.run():void");
    }

    public yt6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
