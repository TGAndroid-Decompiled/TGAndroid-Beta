package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zp5 extends gg8 {
    public final ArrayList a;
    public final cq5 b;

    public zp5(cq5 cq5Var, ArrayList arrayList) {
        this.b = cq5Var;
        this.a = arrayList;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uq6) this.a.get(0));
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bq5 bq5Var = this.b.b;
        if (bq5Var == null) {
            return null;
        }
        return bq5Var.getCloseIntoObject();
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
