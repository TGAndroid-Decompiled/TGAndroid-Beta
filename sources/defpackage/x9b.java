package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class x9b {
    public final String a;
    public final ct5 b;
    public final ct5 c;
    public final ct5 d;

    public x9b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ct5.b(hashMap);
        this.c = ct5.b(hashMap2);
        this.d = ct5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x9b) {
                x9b x9bVar = (x9b) obj;
                if (Objects.equals(this.a, x9bVar.a) && this.b.equals(x9bVar.b) && this.c.equals(x9bVar.c) && this.d.equals(x9bVar.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
