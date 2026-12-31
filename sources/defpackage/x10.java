package defpackage;

import java.util.Map;
public final class x10 implements xo8 {
    public final byte a;

    public x10(byte b) {
        this.a = b;
    }

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((y10) obj).a.m;
            case 1:
                if (((Map.Entry) obj).getKey() == null) {
                    return false;
                }
                return true;
            case 2:
                if (((String) obj) == null) {
                    return false;
                }
                return true;
            case 3:
                if (((d94) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((d94) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                hv5 hv5Var = (hv5) obj;
                if (!hv5Var.b.equals("com.apple.iTunes") || !hv5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return m1i.a(((uw3) obj).a, new x10((byte) 9));
            case 7:
                return m1i.a(((uw3) obj).a, new x10((byte) 8));
            case 8:
                return !((tw3) obj).f.b.isEmpty();
            default:
                return !((tw3) obj).f.a.isEmpty();
        }
    }
}
