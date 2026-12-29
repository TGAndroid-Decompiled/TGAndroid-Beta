package defpackage;

import java.util.Arrays;
public final class xjh extends nlh {
    public final boolean a;

    public xjh(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c((byte) -32);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        xjh xjhVar = (xjh) nlhVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != xjhVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xjh.class == obj.getClass() && this.a == ((xjh) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return nlh.c((byte) -32);
    }
}
