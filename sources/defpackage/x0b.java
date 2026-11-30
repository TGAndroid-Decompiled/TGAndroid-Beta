package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class x0b {
    public final long a;
    public final int b;

    public x0b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static x0b a(int i, long j) {
        return new x0b(j, i);
    }

    public static x0b b(a77 a77Var) {
        if (a77Var == null) {
            return null;
        }
        TLRPC.Message message = a77Var.k;
        if (message != null && ((message.isThreadMessage || a77Var.k3()) && a77Var.k.fwd_from != null)) {
            return new x0b(a77Var.Z0(), a77Var.k.fwd_from.saved_from_msg_id);
        }
        return new x0b(a77.B0(a77Var.k), a77Var.e1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0b) {
            x0b x0bVar = (x0b) obj;
            if (x0bVar.a == this.a && x0bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
