package defpackage;

import java.util.Arrays;
public final class wte extends mve {
    public final boolean a;

    public wte(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) -32);
        if (c != zza) {
            return c - mveVar.zza();
        }
        wte wteVar = (wte) mveVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != wteVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wte.class == obj.getClass() && this.a == ((wte) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return mve.c((byte) -32);
    }
}
