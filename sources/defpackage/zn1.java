package defpackage;

import android.content.DialogInterface;
public final class zn1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final qd[] c;
    public final int d;

    public zn1(bw1 bw1Var, qd[] qdVarArr, int i, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = qdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        qd[] qdVarArr = this.c;
        final bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            case 1:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            default:
                qd qdVar3 = qdVarArr[0];
                if (qdVar3 != null) {
                    qdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
