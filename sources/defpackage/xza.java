package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class xza {
    public final long a;
    public final int b;

    public xza(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static xza a(int i, long j) {
        return new xza(j, i);
    }

    public static xza b(s67 s67Var) {
        if (s67Var == null) {
            return null;
        }
        TLRPC.Message message = s67Var.k;
        if (message != null && ((message.isThreadMessage || s67Var.k3()) && s67Var.k.fwd_from != null)) {
            return new xza(s67Var.Z0(), s67Var.k.fwd_from.saved_from_msg_id);
        }
        return new xza(s67.B0(s67Var.k), s67Var.e1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xza) {
            xza xzaVar = (xza) obj;
            if (xzaVar.a == this.a && xzaVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
