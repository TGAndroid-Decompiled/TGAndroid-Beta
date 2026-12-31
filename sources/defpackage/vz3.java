package defpackage;

import java.nio.ByteBuffer;
public final class vz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final sca b;
    public volatile byte c = 0;

    public vz3(sca scaVar, int i) {
        this.b = scaVar;
        this.a = i;
    }

    public final int a(int i) {
        lj7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final lj7 b() {
        ThreadLocal threadLocal = d;
        lj7 lj7Var = (lj7) threadLocal.get();
        lj7 lj7Var2 = lj7Var;
        if (lj7Var == null) {
            ?? fpeVar = new fpe();
            threadLocal.set(fpeVar);
            lj7Var2 = fpeVar;
        }
        mj7 mj7Var = (mj7) this.b.b;
        int a = mj7Var.a(6);
        if (a != 0) {
            int i = a + mj7Var.a;
            int i2 = mj7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = mj7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = mj7Var.b;
            lj7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                lj7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                lj7Var2.c = i4;
                lj7Var2.d = lj7Var2.b.getShort(i4);
                return lj7Var2;
            }
            lj7Var2.a = 0;
            lj7Var2.c = 0;
            lj7Var2.d = 0;
        }
        return lj7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        lj7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        lj7 b2 = b();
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
