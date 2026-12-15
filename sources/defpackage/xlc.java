package defpackage;

import java.util.ArrayList;
public final class xlc implements Runnable {
    public final byte a;
    public final dmc b;

    public xlc(dmc dmcVar, byte b) {
        this.a = b;
        this.b = dmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dmc dmcVar = this.b;
        switch (b) {
            case 0:
                dmcVar.X0(true);
                return;
            case 1:
                dmcVar.U1.setVisibility(8);
                return;
            case 2:
                dmcVar.T0();
                dmcVar.b1(true, false);
                return;
            case 3:
                ap7 ap7Var = dmcVar.Q1;
                ap7Var.b.s(ki6.M0(2131745476, null), true);
                return;
            case 4:
                ap7 ap7Var2 = dmcVar.Q1;
                ap7Var2.b.s(ki6.M0(2131749406, null), true);
                return;
            case 5:
                dmcVar.T0();
                dmcVar.b1(true, false);
                return;
            case 6:
                dmcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = dmcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sy6.d0(dmcVar.a).j1);
                    dmcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                dmcVar.T0();
                dmcVar.b1(true, false);
                return;
            case 9:
                dmcVar.a1(true, true);
                return;
            case 10:
                dmcVar.dismiss();
                return;
            default:
                dmcVar.T0();
                dmcVar.b1(true, false);
                return;
        }
    }
}
