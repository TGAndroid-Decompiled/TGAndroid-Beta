package defpackage;

import android.content.DialogInterface;
public final class wb2 implements Runnable {
    public final byte a;
    public final ec2 b;
    public final ze[] c;
    public final int d;

    public wb2(ec2 ec2Var, ze[] zeVarArr, int i, byte b) {
        this.a = b;
        this.b = ec2Var;
        this.c = zeVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ze[] zeVarArr = this.c;
        final ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            ec2 ec2Var2 = ec2Var;
                            switch (b2) {
                                case 0:
                                    ec2Var2.k0(i2);
                                    return;
                                default:
                                    ec2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    ec2Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
            default:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            ec2 ec2Var2 = ec2Var;
                            switch (b2) {
                                case 0:
                                    ec2Var2.k0(i2);
                                    return;
                                default:
                                    ec2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    ec2Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
        }
    }
}
