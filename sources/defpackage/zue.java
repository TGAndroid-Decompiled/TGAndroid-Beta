package defpackage;

import java.util.Arrays;
public final class zue extends kve {
    public final String a;

    public zue(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        kve kveVar = (kve) obj;
        int zza = kveVar.zza();
        int c = kve.c((byte) 96);
        if (c != zza) {
            return c - kveVar.zza();
        }
        String str = ((zue) kveVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() != length) {
            return str2.length() - str.length();
        }
        return str2.compareTo(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zue.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zue) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(kve.c((byte) 96)), this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return kve.c((byte) 96);
    }
}
