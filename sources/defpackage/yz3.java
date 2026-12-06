package defpackage;

import java.nio.ByteBuffer;
public final class yz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final zfa b;
    public volatile byte c = 0;

    public yz3(zfa zfaVar, int i) {
        this.b = zfaVar;
        this.a = i;
    }

    public final int a(int i) {
        uk7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final uk7 b() {
        ThreadLocal threadLocal = d;
        uk7 uk7Var = (uk7) threadLocal.get();
        uk7 uk7Var2 = uk7Var;
        if (uk7Var == null) {
            ?? qpbVar = new qpb();
            threadLocal.set(qpbVar);
            uk7Var2 = qpbVar;
        }
        vk7 vk7Var = (vk7) this.b.a;
        int a = vk7Var.a(6);
        if (a != 0) {
            int i = a + vk7Var.a;
            int i2 = vk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = vk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = vk7Var.b;
            uk7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                uk7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                uk7Var2.c = i4;
                uk7Var2.d = uk7Var2.b.getShort(i4);
                return uk7Var2;
            }
            uk7Var2.a = 0;
            uk7Var2.c = 0;
            uk7Var2.d = 0;
        }
        return uk7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        uk7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        uk7 b2 = b();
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
