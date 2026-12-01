package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class y1b {
    public final long a;
    public final int b;

    public y1b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static y1b a(int i, long j) {
        return new y1b(j, i);
    }

    public static y1b b(z77 z77Var) {
        if (z77Var == null) {
            return null;
        }
        TLRPC.Message message = z77Var.k;
        if (message != null && ((message.isThreadMessage || z77Var.k3()) && z77Var.k.fwd_from != null)) {
            return new y1b(z77Var.Z0(), z77Var.k.fwd_from.saved_from_msg_id);
        }
        return new y1b(z77.B0(z77Var.k), z77Var.e1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y1b) {
            y1b y1bVar = (y1b) obj;
            if (y1bVar.a == this.a && y1bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
