package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class w4b {
    public final String a;
    public final sp5 b;
    public final sp5 c;
    public final sp5 d;

    public w4b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = sp5.b(hashMap);
        this.c = sp5.b(hashMap2);
        this.d = sp5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w4b) {
                w4b w4bVar = (w4b) obj;
                if (Objects.equals(this.a, w4bVar.a) && this.b.equals(w4bVar.b) && this.c.equals(w4bVar.c) && this.d.equals(w4bVar.d)) {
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
