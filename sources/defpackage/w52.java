package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class w52 {
    public final int a;
    public final long b;

    public w52(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static w52 a(Object obj) {
        if (obj instanceof yz2) {
            return new w52(2, ((yz2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new w52(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w52.class == obj.getClass()) {
                w52 w52Var = (w52) obj;
                if (this.b == w52Var.b && this.a == w52Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(g19.b(this.a), Long.valueOf(this.b));
    }
}
