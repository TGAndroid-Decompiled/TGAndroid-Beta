package defpackage;

import java.util.Arrays;
public final class wre extends use {
    public final long a;

    public wre(long j) {
        this.a = j;
    }

    @Override
    public final int compareTo(Object obj) {
        use useVar = (use) obj;
        if (zza() != useVar.zza()) {
            return zza() - useVar.zza();
        }
        int i = (Math.abs(this.a) > Math.abs(((wre) useVar).a) ? 1 : (Math.abs(this.a) == Math.abs(((wre) useVar).a) ? 0 : -1));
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
        if (obj != null && wre.class == obj.getClass() && this.a == ((wre) obj).a) {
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
        return use.c(b);
    }
}
