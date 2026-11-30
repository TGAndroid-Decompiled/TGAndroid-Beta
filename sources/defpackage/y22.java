package defpackage;

import java.util.ArrayList;
public final class y22 implements e32 {
    public final byte a;
    public final rv2 b;

    public y22(rv2 rv2Var, byte b) {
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
                return d98.f().e((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = rv2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return d98.f().e((String) arrayList2.get(0));
        }
    }
}
