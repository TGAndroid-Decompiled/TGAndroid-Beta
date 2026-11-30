package defpackage;

import java.nio.ByteBuffer;
public final class yx3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final hba b;
    public volatile byte c = 0;

    public yx3(hba hbaVar, int i) {
        this.b = hbaVar;
        this.a = i;
    }

    public final int a(int i) {
        fh7 b = b();
        int a = b.a(16);
        if (a != 0) {
            ByteBuffer byteBuffer = b.b;
            int i2 = a + b.a;
            return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
        }
        return 0;
    }

    public final fh7 b() {
        ThreadLocal threadLocal = d;
        fh7 fh7Var = (fh7) threadLocal.get();
        fh7 fh7Var2 = fh7Var;
        if (fh7Var == null) {
            ?? okbVar = new okb();
            threadLocal.set(okbVar);
            fh7Var2 = okbVar;
        }
        gh7 gh7Var = (gh7) this.b.a;
        int a = gh7Var.a(6);
        if (a != 0) {
            int i = a + gh7Var.a;
            int i2 = gh7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = gh7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = gh7Var.b;
            fh7Var2.b = byteBuffer;
            if (byteBuffer != null) {
                fh7Var2.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                fh7Var2.c = i4;
                fh7Var2.d = fh7Var2.b.getShort(i4);
                return fh7Var2;
            }
            fh7Var2.a = 0;
            fh7Var2.c = 0;
            fh7Var2.d = 0;
        }
        return fh7Var2;
    }

    public final String toString() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        fh7 b = b();
        int a = b.a(4);
        if (a != 0) {
            i = b.b.getInt(a + b.a);
        } else {
            i = 0;
        }
        sb.append(Integer.toHexString(i));
        sb.append(", codepoints:");
        fh7 b2 = b();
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
