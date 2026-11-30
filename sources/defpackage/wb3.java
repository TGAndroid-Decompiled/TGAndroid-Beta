package defpackage;

import java.util.Map;
public final class wb3 implements rl8 {
    public final byte a;

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                if (((Map.Entry) obj).getKey() == null) {
                    return false;
                }
                return true;
            case 1:
                if (((String) obj) == null) {
                    return false;
                }
                return true;
            default:
                qs5 qs5Var = (qs5) obj;
                if (!qs5Var.b.equals("com.apple.iTunes") || !qs5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
