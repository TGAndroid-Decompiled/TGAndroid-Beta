package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class wm6 extends xm6 {
    public final byte g;

    public wm6(g61 g61Var, xm6 xm6Var, String str, byte b) {
        super(g61Var, xm6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, xm6 xm6Var) {
        xm6 xm6Var2 = (xm6) xm6Var.c;
        if (xm6Var2 != null) {
            h(stringBuffer, xm6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) xm6Var.d);
    }

    public final long i() {
        return ((v79) ((g61) this.b)).e();
    }

    public final boolean j() {
        long j;
        wm6 wm6Var = (wm6) this.f;
        if (wm6Var != null) {
            j = wm6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final wm6 k(String str) {
        while (i() > 0) {
            wm6 c = c();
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
                long j = ((g61) ((xm6) this.c).b).b;
                g61 g61Var = (g61) this.b;
                stringBuffer.append(j - g61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(g61Var.b);
                stringBuffer.append(",len=");
                v79 v79Var = (v79) g61Var;
                stringBuffer.append(v79Var.e() + v79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return my6.p(new StringBuilder("mp4[pos="), ((g61) this.b).b, "]");
        }
    }
}
