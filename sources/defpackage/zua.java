package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class zua {
    public final long a;
    public final long b;
    public final int c;

    public zua(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zua.class == obj.getClass()) {
            zua zuaVar = (zua) obj;
            if (this.a == zuaVar.a && this.b == zuaVar.b && this.c == zuaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = dkc.a;
        Locale locale = Locale.US;
        StringBuilder o = er8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
