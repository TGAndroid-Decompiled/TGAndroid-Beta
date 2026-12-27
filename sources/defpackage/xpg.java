package defpackage;

import java.util.Arrays;
public final class xpg extends mrg {
    public final kmg a;

    public xpg(kmg kmgVar) {
        this.a = kmgVar;
    }

    @Override
    public final int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) 64);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        kmg kmgVar = ((xpg) mrgVar).a;
        kmg kmgVar2 = this.a;
        byte[] bArr = kmgVar2.b;
        int length = bArr.length;
        byte[] bArr2 = kmgVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return lkg.a.compare(kmgVar2.p(), kmgVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xpg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xpg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) 64)), this.a});
    }

    public final String toString() {
        jig jigVar;
        int i;
        boolean z;
        pig pigVar = gjg.d;
        gjg gjgVar = pigVar.c;
        if (gjgVar == null) {
            jig jigVar2 = pigVar.a;
            char[] cArr = jigVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 < cArr.length) {
                    char c = cArr[i2];
                    if (c >= 'a' && c <= 'z') {
                        int i3 = 0;
                        while (true) {
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (c2 >= 'A' && c2 <= 'Z') {
                                    z = true;
                                    break;
                                }
                                i3++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (!z) {
                            char[] cArr2 = new char[cArr.length];
                            for (int i4 = 0; i4 < cArr.length; i4++) {
                                char c3 = cArr[i4];
                                if (c3 >= 97 && c3 <= 122) {
                                    c3 ^= 32;
                                }
                                cArr2[i4] = (char) c3;
                            }
                            jigVar = new jig(jigVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = jigVar.g;
                            if (jigVar2.h && !jigVar.h) {
                                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                                for (i = 65; i <= 90; i++) {
                                    int i5 = i | 32;
                                    byte b = bArr[i];
                                    byte b2 = bArr[i5];
                                    if (b == -1) {
                                        copyOf[i] = b2;
                                    } else {
                                        char c4 = (char) i;
                                        char c5 = (char) i5;
                                        if (b2 == -1) {
                                            copyOf[i5] = b;
                                        } else {
                                            dld.b(hdh.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                jigVar = new jig(jigVar.a.concat(".ignoreCase()"), jigVar.b, copyOf, true);
                            }
                        } else {
                            dld.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    jigVar = jigVar2;
                    break;
                }
            }
            if (jigVar == jigVar2) {
                gjgVar = pigVar;
            } else {
                gjgVar = new pig(jigVar);
            }
            pigVar.c = gjgVar;
        }
        byte[] p = this.a.p();
        return qz6.n("h'", gjgVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return mrg.c((byte) 64);
    }
}
