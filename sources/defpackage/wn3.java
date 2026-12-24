package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class wn3 implements Runnable {
    public final byte a;
    public final gq3 b;
    public final long c;
    public final boolean d;

    public wn3(gq3 gq3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = gq3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder W2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var2 = this.b;
                upb R1 = gq3Var2.getMessagesController().R1();
                long j2 = this.c;
                boolean z2 = this.d;
                R1.l0(j2, z2, false);
                ab7 ab7Var = new ab7((byte) 10);
                ab7Var.b = new wn3(gq3Var2, j2, z2, (byte) 1);
                ab7Var.c = new wn3(gq3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User a2 = gq3Var2.getMessagesController().a2(Long.valueOf(j2));
                    str = j03.m(15, a2.first_name, null);
                    chat = a2;
                } else {
                    TLRPC.Chat N0 = gq3Var2.getMessagesController().N0(Long.valueOf(-j2));
                    str = N0.title;
                    chat = N0;
                }
                if (gq3Var2.N3()) {
                    W2 = cn.W2(xo6.a0("StoriesMovedToDialogs", null, 2131744208, str));
                } else {
                    W2 = cn.W2(xo6.a0("StoriesMovedToContacts", null, 2131744209, j03.m(15, str, null)));
                }
                gq3Var2.W = d61.Y().V(Collections.singletonList(chat), W2, null, ab7Var).j();
                return;
            case 1:
                gq3Var.getMessagesController().R1().l0(j, !z, false);
                return;
            default:
                gq3Var.getMessagesController().R1().l0(j, z, true);
                return;
        }
    }
}
