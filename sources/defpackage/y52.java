package defpackage;

import java.util.ArrayList;
public final class y52 implements e62 {
    public final byte a;
    public final yz2 b;

    public y52(yz2 yz2Var, byte b) {
        this.a = b;
        this.b = yz2Var;
    }

    @Override
    public final String run() {
        byte b = this.a;
        yz2 yz2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yz2Var.e;
                if (arrayList.isEmpty()) {
                    return "";
                }
                return wn8.g().f((String) arrayList.get(0));
            default:
                ArrayList arrayList2 = yz2Var.e;
                if (arrayList2.isEmpty()) {
                    return "";
                }
                return wn8.g().f((String) arrayList2.get(0));
        }
    }
}
