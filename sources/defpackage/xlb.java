package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class xlb {
    public final String a;
    public final f16 b;
    public final f16 c;
    public final f16 d;

    public xlb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = f16.b(hashMap);
        this.c = f16.b(hashMap2);
        this.d = f16.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xlb) {
                xlb xlbVar = (xlb) obj;
                if (Objects.equals(this.a, xlbVar.a) && this.b.equals(xlbVar.b) && this.c.equals(xlbVar.c) && this.d.equals(xlbVar.d)) {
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
