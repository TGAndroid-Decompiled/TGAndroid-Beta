package defpackage;

import android.content.DialogInterface;
public final class zd2 implements Runnable {
    public final byte a;
    public final le2 b;
    public final df[] c;
    public final int d;

    public zd2(le2 le2Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = le2Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final le2 le2Var = this.b;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            le2 le2Var2 = le2Var;
                            switch (b2) {
                                case 0:
                                    le2Var2.k0(i2);
                                    return;
                                default:
                                    le2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    le2Var.showDialog(dfVarArr[0]);
                    return;
                }
                return;
            default:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            le2 le2Var2 = le2Var;
                            switch (b2) {
                                case 0:
                                    le2Var2.k0(i2);
                                    return;
                                default:
                                    le2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    le2Var.showDialog(dfVarArr[0]);
                    return;
                }
                return;
        }
    }
}
