package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zm7 {
    public final long a;
    public final iic b;
    public final iic c;

    public zm7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = dc7.Y1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
