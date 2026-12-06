package defpackage;

import java.util.Arrays;
public final class w9c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final l9c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = dkc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public w9c(l9c l9cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = l9cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        u4f.f(z2);
        this.b = l9cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w9c.class == obj.getClass()) {
                w9c w9cVar = (w9c) obj;
                if (this.c == w9cVar.c && this.b.equals(w9cVar.b) && Arrays.equals(this.d, w9cVar.d) && Arrays.equals(this.e, w9cVar.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.d);
        return Arrays.hashCode(this.e) + ((hashCode + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
