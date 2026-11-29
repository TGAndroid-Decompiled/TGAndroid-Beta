package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class xk6 extends yk6 {
    public final byte g;

    public xk6(i61 i61Var, yk6 yk6Var, String str, byte b) {
        super(i61Var, yk6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, yk6 yk6Var) {
        yk6 yk6Var2 = (yk6) yk6Var.c;
        if (yk6Var2 != null) {
            h(stringBuffer, yk6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) yk6Var.d);
    }

    public final long i() {
        return ((b59) ((i61) this.b)).e();
    }

    public final boolean j() {
        long j;
        xk6 xk6Var = (xk6) this.f;
        if (xk6Var != null) {
            j = xk6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final xk6 k(String str) {
        while (i() > 0) {
            xk6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        et3.d("atom type mismatch, not found: ".concat(str));
        return null;
    }

    public final short l() {
        return ((DataInputStream) this.e).readShort();
    }

    public final String m() {
        byte[] bArr = new byte[(int) i()];
        ((DataInputStream) this.e).readFully(bArr);
        String str = new String(bArr, "UTF-8");
        int indexOf = str.indexOf(0);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final void n(int i) {
        int i2 = 0;
        while (i2 < i) {
            int skipBytes = ((DataInputStream) this.e).skipBytes(i - i2);
            if (skipBytes > 0) {
                i2 += skipBytes;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((i61) ((yk6) this.c).b).b;
                i61 i61Var = (i61) this.b;
                stringBuffer.append(j - i61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(i61Var.b);
                stringBuffer.append(",len=");
                b59 b59Var = (b59) i61Var;
                stringBuffer.append(b59Var.e() + b59Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ow6.p(new StringBuilder("mp4[pos="), ((i61) this.b).b, "]");
        }
    }
}
