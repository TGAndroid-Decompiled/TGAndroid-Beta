package defpackage;

import java.io.EOFException;
public final class wp5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public wp5(cl2 cl2Var) {
        int m2;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        uc9 uc9Var = (uc9) cl2Var.b;
        long j = uc9Var.b;
        nk4 nk4Var = (nk4) cl2Var.d;
        c71 c71Var = (c71) nk4Var.a;
        int i = ((yp5) cl2Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = c71Var.read(bArr, i2, 3 - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            this.a = new String(bArr, "ISO-8859-1");
        } else {
            byte[] bArr2 = new byte[4];
            int i3 = 0;
            while (i3 < 4) {
                int read2 = c71Var.read(bArr2, i3, 4 - i3);
                if (read2 > 0) {
                    i3 += read2;
                } else {
                    throw new EOFException();
                }
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            m2 = ((nk4Var.c2() & 255) << 16) | ((nk4Var.c2() & 255) << 8) | (nk4Var.c2() & 255);
            this.c = m2;
        } else if (i == 3) {
            m2 = nk4Var.j2();
            this.c = m2;
        } else {
            m2 = nk4Var.m2();
            this.c = m2;
        }
        if (i > 2) {
            nk4Var.c2();
            byte c2 = nk4Var.c2();
            byte b5 = 64;
            if (i == 3) {
                b4 = 128;
                b2 = 0;
                b = 32;
                b3 = 0;
            } else {
                b = 64;
                b2 = 1;
                b5 = 4;
            }
            if ((b4 & c2) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & c2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & c2) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = nk4Var.j2();
                    m2 -= 4;
                    this.c = m2;
                }
                if (z3) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b) != 0) {
                    nk4Var.c2();
                    this.c = m2 - 1;
                }
            } else {
                if ((b & c2) != 0) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if (z3) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b2) != 0) {
                    this.g = nk4Var.m2();
                    this.c = m2 - 4;
                }
            }
        }
        this.b = (int) (uc9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", wp5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
