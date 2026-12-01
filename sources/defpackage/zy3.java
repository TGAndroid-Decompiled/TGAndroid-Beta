package defpackage;

import java.nio.ByteBuffer;
public final class zy3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final rda b;
    public volatile byte c = 0;

    public zy3(rda rdaVar, int i) {
        this.b = rdaVar;
        this.a = i;
    }

    public final int a(int i) {
        jj7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final jj7 b() {
        ThreadLocal threadLocal = d;
        jj7 jj7Var = (jj7) threadLocal.get();
        jj7 jj7Var2 = jj7Var;
        if (jj7Var == null) {
            ?? bnbVar = new bnb();
            threadLocal.set(bnbVar);
            jj7Var2 = bnbVar;
        }
        kj7 kj7Var = (kj7) this.b.a;
        int a = kj7Var.a(6);
        if (a != 0) {
            int i = a + kj7Var.a;
            int i2 = kj7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = kj7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = kj7Var.b;
            jj7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                jj7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                jj7Var2.c = i4;
                jj7Var2.d = jj7Var2.b.getShort(i4);
                return jj7Var2;
            }
            jj7Var2.a = 0;
            jj7Var2.c = 0;
            jj7Var2.d = 0;
        }
        return jj7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        jj7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        jj7 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i3 = a2 + b2.a;
            i2 = b2.b.getInt(b2.b.getInt(i3) + i3);
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
