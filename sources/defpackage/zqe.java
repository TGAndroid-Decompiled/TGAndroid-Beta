package defpackage;

import java.util.Arrays;
public final class zqe extends pse {
    public final boolean a;

    public zqe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c((byte) -32);
        if (c != zza) {
            return c - pseVar.zza();
        }
        zqe zqeVar = (zqe) pseVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != zqeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zqe.class == obj.getClass() && this.a == ((zqe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return pse.c((byte) -32);
    }
}
