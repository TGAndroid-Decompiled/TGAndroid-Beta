package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class zf5 {
    public final long a;
    public final int b;

    public zf5(TLRPC.Message message) {
        long B0 = y57.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zf5.class == obj.getClass()) {
            zf5 zf5Var = (zf5) obj;
            if (this.a == zf5Var.a && this.b == zf5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
