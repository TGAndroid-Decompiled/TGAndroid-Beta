package defpackage;

import java.util.Arrays;
public final class xte extends mve {
    public final kqe a;

    public xte(kqe kqeVar) {
        this.a = kqeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) 64);
        if (c != zza) {
            return c - mveVar.zza();
        }
        kqe kqeVar = ((xte) mveVar).a;
        kqe kqeVar2 = this.a;
        byte[] bArr = kqeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = kqeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return loe.a.compare(kqeVar2.p(), kqeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) 64)), this.a});
    }

    public final String toString() {
        jme jmeVar;
        int i;
        boolean z;
        pme pmeVar = gne.d;
        gne gneVar = pmeVar.c;
        if (gneVar == null) {
            jme jmeVar2 = pmeVar.a;
            char[] cArr = jmeVar2.b;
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
                            jmeVar = new jme(jmeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = jmeVar.g;
                            if (jmeVar2.h && !jmeVar.h) {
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
                                            vrb.b(pgf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                jmeVar = new jme(jmeVar.a.concat(".ignoreCase()"), jmeVar.b, copyOf, true);
                            }
                        } else {
                            vrb.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    jmeVar = jmeVar2;
                    break;
                }
            }
            if (jmeVar == jmeVar2) {
                gneVar = pmeVar;
            } else {
                gneVar = new pme(jmeVar);
            }
            pmeVar.c = gneVar;
        }
        byte[] p = this.a.p();
        return jo4.x("h'", gneVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return mve.c((byte) 64);
    }
}
