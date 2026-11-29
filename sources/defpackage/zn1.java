package defpackage;

import android.content.DialogInterface;
public final class zn1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final ie[] c;
    public final int d;

    public zn1(zv1 zv1Var, ie[] ieVarArr, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = ieVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ie[] ieVarArr = this.c;
        final zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    return;
                }
                return;
            case 1:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    return;
                }
                return;
            default:
                ie ieVar3 = ieVarArr[0];
                if (ieVar3 != null) {
                    ieVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    return;
                }
                return;
        }
    }
}
