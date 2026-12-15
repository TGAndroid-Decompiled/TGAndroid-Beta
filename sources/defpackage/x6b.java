package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class x6b {
    public final long a;
    public final int b;

    public x6b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static x6b a(int i, long j) {
        return new x6b(j, i);
    }

    public static x6b b(bb7 bb7Var) {
        if (bb7Var == null) {
            return null;
        }
        TLRPC.Message message = bb7Var.k;
        if (message != null && ((message.isThreadMessage || bb7Var.m3()) && bb7Var.k.fwd_from != null)) {
            return new x6b(bb7Var.a1(), bb7Var.k.fwd_from.saved_from_msg_id);
        }
        return new x6b(bb7.B0(bb7Var.k), bb7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x6b) {
            x6b x6bVar = (x6b) obj;
            if (x6bVar.a == this.a && x6bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
