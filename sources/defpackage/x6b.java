package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class x6b {
    public final long a;
    public final long b;
    public final int c;

    public x6b(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x6b.class == obj.getClass()) {
            x6b x6bVar = (x6b) obj;
            if (this.a == x6bVar.a && this.b == x6bVar.b && this.c == x6bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ayc.a;
        Locale locale = Locale.US;
        StringBuilder o = j19.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
