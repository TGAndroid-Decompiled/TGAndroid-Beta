package defpackage;

import android.util.Base64;
import java.util.Arrays;
public final class wb0 {
    public final String a;
    public final byte[] b;
    public final mt8 c;

    public wb0(String str, byte[] bArr, mt8 mt8Var) {
        this.a = str;
        this.b = bArr;
        this.c = mt8Var;
    }

    public static f27 a() {
        f27 f27Var = new f27((byte) 8);
        f27Var.d = mt8.a;
        return f27Var;
    }

    public final wb0 b(mt8 mt8Var) {
        f27 a = a();
        a.n0(this.a);
        if (mt8Var != null) {
            a.d = mt8Var;
            a.c = this.b;
            return a.m();
        }
        i8d.i("Null priority");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wb0) {
            wb0 wb0Var = (wb0) obj;
            if (this.a.equals(wb0Var.a) && Arrays.equals(this.b, wb0Var.b) && this.c.equals(wb0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        String encodeToString;
        byte[] bArr = this.b;
        if (bArr == null) {
            encodeToString = "";
        } else {
            encodeToString = Base64.encodeToString(bArr, 2);
        }
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return f10.k(sb, encodeToString, ")");
    }
}
