package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class zjb {
    public final String a;
    public final yz5 b;
    public final yz5 c;
    public final yz5 d;

    public zjb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = yz5.b(hashMap);
        this.c = yz5.b(hashMap2);
        this.d = yz5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zjb) {
                zjb zjbVar = (zjb) obj;
                if (Objects.equals(this.a, zjbVar.a) && this.b.equals(zjbVar.b) && this.c.equals(zjbVar.c) && this.d.equals(zjbVar.d)) {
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
