package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class ykb {
    public final String a;
    public final b16 b;
    public final b16 c;
    public final b16 d;

    public ykb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = b16.b(hashMap);
        this.c = b16.b(hashMap2);
        this.d = b16.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ykb) {
                ykb ykbVar = (ykb) obj;
                if (Objects.equals(this.a, ykbVar.a) && this.b.equals(ykbVar.b) && this.c.equals(ykbVar.c) && this.d.equals(ykbVar.d)) {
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
