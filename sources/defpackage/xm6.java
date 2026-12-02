package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class xm6 extends ym6 {
    public final byte g;

    public xm6(g61 g61Var, ym6 ym6Var, String str, byte b) {
        super(g61Var, ym6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, ym6 ym6Var) {
        ym6 ym6Var2 = (ym6) ym6Var.c;
        if (ym6Var2 != null) {
            h(stringBuffer, ym6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) ym6Var.d);
    }

    public final long i() {
        return ((w79) ((g61) this.b)).e();
    }

    public final boolean j() {
        long j;
        xm6 xm6Var = (xm6) this.f;
        if (xm6Var != null) {
            j = xm6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final xm6 k(String str) {
        while (i() > 0) {
            xm6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        xt3.e("atom type mismatch, not found: ".concat(str));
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
                long j = ((g61) ((ym6) this.c).b).b;
                g61 g61Var = (g61) this.b;
                stringBuffer.append(j - g61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(g61Var.b);
                stringBuffer.append(",len=");
                w79 w79Var = (w79) g61Var;
                stringBuffer.append(w79Var.e() + w79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ny6.p(new StringBuilder("mp4[pos="), ((g61) this.b).b, "]");
        }
    }
}
