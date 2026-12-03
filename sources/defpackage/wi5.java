package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class wi5 {
    public final long a;
    public final int b;

    public wi5(TLRPC.Message message) {
        long B0 = u87.B0(message);
        int i = message.id;
        this.a = B0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wi5.class == obj.getClass()) {
            wi5 wi5Var = (wi5) obj;
            if (this.a == wi5Var.a && this.b == wi5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
