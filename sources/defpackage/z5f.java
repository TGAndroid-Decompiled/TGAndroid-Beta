package defpackage;

import java.util.Arrays;
public final class z5f extends x6f {
    public final long a;

    public z5f(long j) {
        this.a = j;
    }

    @Override
    public final int compareTo(Object obj) {
        x6f x6fVar = (x6f) obj;
        if (zza() != x6fVar.zza()) {
            return zza() - x6fVar.zza();
        }
        int i = (Math.abs(this.a) > Math.abs(((z5f) x6fVar).a) ? 1 : (Math.abs(this.a) == Math.abs(((z5f) x6fVar).a) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i > 0) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z5f.class == obj.getClass() && this.a == ((z5f) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override
    public final int zza() {
        byte b;
        if (this.a >= 0) {
            b = 0;
        } else {
            b = 32;
        }
        return x6f.c(b);
    }
}
