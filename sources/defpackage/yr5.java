package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yr5 extends ij8 {
    public final ArrayList a;
    public final bs5 b;

    public yr5(bs5 bs5Var, ArrayList arrayList) {
        this.b = bs5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ws6) this.a.get(0));
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        as5 as5Var = this.b.b;
        if (as5Var == null) {
            return null;
        }
        return as5Var.getCloseIntoObject();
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
