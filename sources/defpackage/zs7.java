package defpackage;

import j$.util.Objects;
public final class zs7 {
    public long a;
    public long b;

    public static zs7 a(long j, long j2) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = j2;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zs7.class == obj.getClass()) {
            zs7 zs7Var = (zs7) obj;
            if (this.a == zs7Var.a && this.b == zs7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        return "TopicKey{dialogId=" + this.a + ", topicId=" + this.b + '}';
    }
}
