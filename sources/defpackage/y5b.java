package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class y5b {
    public final long a;
    public final long b;
    public final int c;

    public y5b(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y5b.class == obj.getClass()) {
            y5b y5bVar = (y5b) obj;
            if (this.a == y5bVar.a && this.b == y5bVar.b && this.c == y5bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = swc.a;
        Locale locale = Locale.US;
        StringBuilder o = k09.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
