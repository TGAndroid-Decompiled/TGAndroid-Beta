package defpackage;

import org.telegram.ui.ActionBar.e;
public final class wf2 implements Runnable {
    public final byte a;
    public final ng2 b;

    public wf2(ng2 ng2Var, byte b) {
        this.a = b;
        this.b = ng2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng2 ng2Var = this.b;
        switch (b) {
            case 0:
                ng2Var.m1.f();
                return;
            case 1:
                ng2Var.z0(true);
                return;
            case 2:
                kw1 kw1Var = ng2Var.q1;
                e e0 = hab.e0(kw1Var.getMessagesController().M0(Long.valueOf(-kw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(kw1Var.getResourceProvider());
                obj.c = new vc((byte) 23);
                obj.d = new wf2(ng2Var, (byte) 3);
                obj.b = new wf2(ng2Var, (byte) 4);
                obj.e = true;
                ng2Var.M1 = e0;
                kw1Var.showAsSheet(e0, obj);
                return;
            case 3:
                ng2Var.D0();
                return;
            case 4:
                ng2Var.M1 = null;
                return;
            case 5:
                ng2Var.D0();
                return;
            case 6:
                ng2Var.M1 = null;
                return;
            default:
                ng2Var.J1.c(ng2Var.v1);
                return;
        }
    }
}
