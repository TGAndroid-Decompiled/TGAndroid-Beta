package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class yl5 {
    public final long a;
    public final int b;

    public yl5(TLRPC.Message message) {
        long E0 = fc7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yl5.class == obj.getClass()) {
            yl5 yl5Var = (yl5) obj;
            if (this.a == yl5Var.a && this.b == yl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
