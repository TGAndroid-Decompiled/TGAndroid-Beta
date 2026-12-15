package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class z6b {
    public final long a;
    public final int b;

    public z6b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static z6b a(int i, long j) {
        return new z6b(j, i);
    }

    public static z6b b(db7 db7Var) {
        if (db7Var == null) {
            return null;
        }
        TLRPC.Message message = db7Var.k;
        if (message != null && ((message.isThreadMessage || db7Var.m3()) && db7Var.k.fwd_from != null)) {
            return new z6b(db7Var.a1(), db7Var.k.fwd_from.saved_from_msg_id);
        }
        return new z6b(db7.B0(db7Var.k), db7Var.f1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z6b) {
            z6b z6bVar = (z6b) obj;
            if (z6bVar.a == this.a && z6bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
