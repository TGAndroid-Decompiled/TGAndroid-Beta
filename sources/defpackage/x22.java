package defpackage;

import java.util.ArrayList;
public final class x22 implements d32 {
    public final byte a;
    public final rv2 b;

    public x22(rv2 rv2Var, byte b) {
        this.a = b;
        this.b = rv2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        rv2 rv2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rv2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return oc8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = rv2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return oc8.g().f((String) arrayList2.get(0));
        }
    }
}
