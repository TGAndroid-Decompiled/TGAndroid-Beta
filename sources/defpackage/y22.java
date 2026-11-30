package defpackage;

import java.util.ArrayList;
public final class y22 implements e32 {
    public final byte a;
    public final tv2 b;

    public y22(tv2 tv2Var, byte b) {
        this.a = b;
        this.b = tv2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = tv2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return ka8.f().e((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = tv2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return ka8.f().e((String) arrayList2.get(0));
        }
    }
}
