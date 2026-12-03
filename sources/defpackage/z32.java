package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class z32 {
    public final int a;
    public final long b;

    public z32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static z32 a(Object obj) {
        if (obj instanceof fx2) {
            return new z32(2, ((fx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new z32(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z32.class == obj.getClass()) {
                z32 z32Var = (z32) obj;
                if (this.b == z32Var.b && this.a == z32Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(np8.b(this.a), Long.valueOf(this.b));
    }
}
