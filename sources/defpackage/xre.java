package defpackage;

import java.util.Arrays;
public final class xre extends nte {
    public final boolean a;

    public xre(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) -32);
        if (c != zza) {
            return c - nteVar.zza();
        }
        xre xreVar = (xre) nteVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != xreVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xre.class == obj.getClass() && this.a == ((xre) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return nte.c((byte) -32);
    }
}
