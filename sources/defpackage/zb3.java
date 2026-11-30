package defpackage;

import java.util.Map;
public final class zb3 implements an8 {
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
                tt5 tt5Var = (tt5) obj;
                if (!tt5Var.b.equals("com.apple.iTunes") || !tt5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
