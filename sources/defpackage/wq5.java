package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wq5 extends kh8 {
    public final ArrayList a;
    public final zq5 b;

    public wq5(zq5 zq5Var, ArrayList arrayList) {
        this.b = zq5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((sr6) this.a.get(0));
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yq5 yq5Var = this.b.b;
        if (yq5Var == null) {
            return null;
        }
        return yq5Var.getCloseIntoObject();
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }
}
