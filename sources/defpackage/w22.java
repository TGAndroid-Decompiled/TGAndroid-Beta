package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class w22 {
    public final int a;
    public final long b;

    public w22(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static w22 a(Object obj) {
        if (obj instanceof tv2) {
            return new w22(2, ((tv2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new w22(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w22.class == obj.getClass()) {
                w22 w22Var = (w22) obj;
                if (this.b == w22Var.b && this.a == w22Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(tn8.b(this.a), Long.valueOf(this.b));
    }
}
