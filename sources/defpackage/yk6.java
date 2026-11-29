package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class yk6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yk6(i61 i61Var, yk6 yk6Var, String str) {
        this.a = (byte) 0;
        this.b = i61Var;
        this.c = yk6Var;
        this.d = str;
        this.e = new DataInputStream(i61Var);
    }

    public void a(ntd ntdVar) {
        ntdVar.v(this);
    }

    public final void b(yk6 yk6Var) {
        yk6Var.g();
        yk6Var.e(this);
        yk6 yk6Var2 = (yk6) this.d;
        if (yk6Var2 != null) {
            yk6Var2.f = yk6Var;
            yk6Var.e = yk6Var2;
            this.d = yk6Var;
            return;
        }
        this.c = yk6Var;
        this.d = yk6Var;
    }

    public final xk6 c() {
        b59 b59Var;
        i61 i61Var = (i61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        xk6 xk6Var = (xk6) this.f;
        if (xk6Var != null) {
            while (xk6Var.i() > 0) {
                if (((b59) ((i61) xk6Var.b)).skip(xk6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            b59Var = new b59(i61Var, 16L, dataInputStream.readLong() - 16);
        } else {
            b59Var = new b59(i61Var, 8L, readInt - 8);
        }
        xk6 xk6Var2 = new xk6(b59Var, this, str, (byte) 0);
        this.f = xk6Var2;
        return xk6Var2;
    }

    public final xk6 d(String str) {
        xk6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        et3.d(te4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(yk6 yk6Var) {
        this.b = yk6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        yk6 yk6Var = (yk6) this.e;
        if (yk6Var != null) {
            yk6Var.f = (yk6) this.f;
        } else {
            yk6 yk6Var2 = (yk6) this.b;
            if (yk6Var2 != null) {
                yk6Var2.c = (yk6) this.f;
            }
        }
        yk6 yk6Var3 = (yk6) this.f;
        if (yk6Var3 != null) {
            yk6Var3.e = yk6Var;
        } else {
            yk6 yk6Var4 = (yk6) this.b;
            if (yk6Var4 != null) {
                yk6Var4.d = yk6Var;
            }
        }
        this.b = null;
        this.f = null;
        this.e = null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return getClass().getSimpleName() + "{" + f() + "}";
            default:
                return super.toString();
        }
    }

    public yk6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
