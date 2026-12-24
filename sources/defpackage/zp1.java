package defpackage;

import android.content.DialogInterface;
public final class zp1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final ef[] c;
    public final int d;

    public zp1(yx1 yx1Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b2) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    return;
                }
                return;
            case 1:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b2) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    return;
                }
                return;
            default:
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    efVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b2) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    return;
                }
                return;
        }
    }
}
