package defpackage;

import java.nio.ByteBuffer;
public final class vy3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final nba b;
    public volatile byte c = 0;

    public vy3(nba nbaVar, int i) {
        this.b = nbaVar;
        this.a = i;
    }

    public final int a(int i) {
        bi7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final bi7 b() {
        ThreadLocal threadLocal = d;
        bi7 bi7Var = (bi7) threadLocal.get();
        bi7 bi7Var2 = bi7Var;
        if (bi7Var == null) {
            ?? zkbVar = new zkb();
            threadLocal.set(zkbVar);
            bi7Var2 = zkbVar;
        }
        ci7 ci7Var = (ci7) this.b.a;
        int a = ci7Var.a(6);
        if (a != 0) {
            int i = a + ci7Var.a;
            int i2 = ci7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ci7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ci7Var.b;
            bi7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                bi7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                bi7Var2.c = i4;
                bi7Var2.d = bi7Var2.b.getShort(i4);
                return bi7Var2;
            }
            bi7Var2.a = 0;
            bi7Var2.c = 0;
            bi7Var2.d = 0;
        }
        return bi7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        bi7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        bi7 b2 = b();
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
