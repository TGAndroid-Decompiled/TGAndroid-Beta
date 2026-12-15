package defpackage;

import java.util.Arrays;
public final class xue extends ive {
    public final String a;

    public xue(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c((byte) 96);
        if (c != zza) {
            return c - iveVar.zza();
        }
        String str = ((xue) iveVar).a;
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
        if (obj == null || xue.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xue) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c((byte) 96)), this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return ive.c((byte) 96);
    }
}
