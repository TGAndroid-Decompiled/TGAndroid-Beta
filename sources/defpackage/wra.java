package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class wra {
    public static final wra b = new wra(new HashSet());
    public static final String c;
    public final f16 a;

    static {
        String str = ghe.a;
        c = "0";
    }

    public wra(HashSet hashSet) {
        this.a = f16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wra)) {
            return false;
        }
        return this.a.equals(((wra) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
