package defpackage;

import java.util.Arrays;
public final class yre extends nte {
    public final loe a;

    public yre(loe loeVar) {
        this.a = loeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) 64);
        if (c != zza) {
            return c - nteVar.zza();
        }
        loe loeVar = ((yre) nteVar).a;
        loe loeVar2 = this.a;
        byte[] bArr = loeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = loeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return mme.a.compare(loeVar2.p(), loeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) 64)), this.a});
    }

    public final String toString() {
        kke kkeVar;
        int i;
        boolean z;
        qke qkeVar = hle.d;
        hle hleVar = qkeVar.c;
        if (hleVar == null) {
            kke kkeVar2 = qkeVar.a;
            char[] cArr = kkeVar2.b;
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
                            kkeVar = new kke(kkeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = kkeVar.g;
                            if (kkeVar2.h && !kkeVar.h) {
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
                                            bqb.d(qef.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                kkeVar = new kke(kkeVar.a.concat(".ignoreCase()"), kkeVar.b, copyOf, true);
                            }
                        } else {
                            bqb.d("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    kkeVar = kkeVar2;
                    break;
                }
            }
            if (kkeVar == kkeVar2) {
                hleVar = qkeVar;
            } else {
                hleVar = new qke(kkeVar);
            }
            qkeVar.c = hleVar;
        }
        byte[] p = this.a.p();
        return bh4.y("h'", hleVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return nte.c((byte) 64);
    }
}
