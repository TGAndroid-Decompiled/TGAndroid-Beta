package defpackage;

import java.util.Arrays;
public final class yjh extends nlh {
    public final lgh a;

    public yjh(lgh lghVar) {
        this.a = lghVar;
    }

    @Override
    public final int compareTo(Object obj) {
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c((byte) 64);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        lgh lghVar = ((yjh) nlhVar).a;
        lgh lghVar2 = this.a;
        byte[] bArr = lghVar2.b;
        int length = bArr.length;
        byte[] bArr2 = lghVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return neh.a.compare(lghVar2.p(), lghVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yjh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yjh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c((byte) 64)), this.a});
    }

    public final String toString() {
        lch lchVar;
        int i;
        boolean z;
        rch rchVar = idh.d;
        idh idhVar = rchVar.c;
        if (idhVar == null) {
            lch lchVar2 = rchVar.a;
            char[] cArr = lchVar2.b;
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
                            lchVar = new lch(lchVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = lchVar.g;
                            if (lchVar2.h && !lchVar.h) {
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
                                            rfe.b(r7i.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                lchVar = new lch(lchVar.a.concat(".ignoreCase()"), lchVar.b, copyOf, true);
                            }
                        } else {
                            rfe.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    lchVar = lchVar2;
                    break;
                }
            }
            if (lchVar == lchVar2) {
                idhVar = rchVar;
            } else {
                idhVar = new rch(lchVar);
            }
            rchVar.c = idhVar;
        }
        byte[] p = this.a.p();
        return zt6.o("h'", idhVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return nlh.c((byte) 64);
    }
}
