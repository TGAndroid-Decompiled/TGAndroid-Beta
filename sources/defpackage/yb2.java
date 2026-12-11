package defpackage;

import android.content.DialogInterface;
public final class yb2 implements Runnable {
    public final byte a;
    public final kc2 b;
    public final ce[] c;
    public final int d;

    public yb2(kc2 kc2Var, ce[] ceVarArr, int i, byte b) {
        this.a = b;
        this.b = kc2Var;
        this.c = ceVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ce[] ceVarArr = this.c;
        final kc2 kc2Var = this.b;
        switch (b) {
            case 0:
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            kc2 kc2Var2 = kc2Var;
                            switch (b2) {
                                case 0:
                                    kc2Var2.d0(i2);
                                    return;
                                default:
                                    kc2Var2.b0(i2);
                                    return;
                            }
                        }
                    });
                    kc2Var.showDialog(ceVarArr[0]);
                    return;
                }
                return;
            default:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            kc2 kc2Var2 = kc2Var;
                            switch (b2) {
                                case 0:
                                    kc2Var2.d0(i2);
                                    return;
                                default:
                                    kc2Var2.b0(i2);
                                    return;
                            }
                        }
                    });
                    kc2Var.showDialog(ceVarArr[0]);
                    return;
                }
                return;
        }
    }
}
