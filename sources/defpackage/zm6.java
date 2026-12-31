package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class zm6 extends an6 {
    public final byte g;

    public zm6(q61 q61Var, an6 an6Var, String str, byte b) {
        super(q61Var, an6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, an6 an6Var) {
        an6 an6Var2 = (an6) an6Var.c;
        if (an6Var2 != null) {
            h(stringBuffer, an6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) an6Var.d);
    }

    public final long i() {
        return ((m79) ((q61) this.b)).f();
    }

    public final boolean j() {
        long j;
        zm6 zm6Var = (zm6) this.f;
        if (zm6Var != null) {
            j = zm6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final zm6 k(String str) {
        while (i() > 0) {
            zm6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        qf6.o("atom type mismatch, not found: ".concat(str));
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
                long j = ((q61) ((an6) this.c).b).b;
                q61 q61Var = (q61) this.b;
                stringBuffer.append(j - q61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(q61Var.b);
                stringBuffer.append(",len=");
                m79 m79Var = (m79) q61Var;
                stringBuffer.append(m79Var.f() + m79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return zo6.r(new StringBuilder("mp4[pos="), ((q61) this.b).b, "]");
        }
    }
}
