package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class w6b {
    public final long a;
    public final int b;

    public w6b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static w6b a(int i, long j) {
        return new w6b(j, i);
    }

    public static w6b b(ab7 ab7Var) {
        if (ab7Var == null) {
            return null;
        }
        TLRPC.Message message = ab7Var.k;
        if (message != null && ((message.isThreadMessage || ab7Var.m3()) && ab7Var.k.fwd_from != null)) {
            return new w6b(ab7Var.a1(), ab7Var.k.fwd_from.saved_from_msg_id);
        }
        return new w6b(ab7.B0(ab7Var.k), ab7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w6b) {
            w6b w6bVar = (w6b) obj;
            if (w6bVar.a == this.a && w6bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
