package defpackage;

import org.telegram.messenger.a;
public final class wj0 implements Runnable {
    public final byte a;
    public final ze[] b;

    public wj0(ze[] zeVarArr, byte b) {
        this.a = b;
        this.b = zeVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze[] zeVarArr = this.b;
        switch (b) {
            case 0:
                ze zeVar = new ze(3, null, a.b);
                zeVarArr[0] = zeVar;
                zeVar.r(500L);
                return;
            case 1:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                return;
            case 3:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                zeVarArr[0] = null;
                return;
            case 4:
                nm.h3(new wj0(zeVarArr, (byte) 6));
                return;
            case 5:
                nm.h3(new wj0(zeVarArr, (byte) 7));
                return;
            case 6:
                zeVarArr[0].dismiss();
                return;
            case 7:
                zeVarArr[0].dismiss();
                return;
            case 8:
                ze zeVar3 = zeVarArr[0];
                if (zeVar3 != null) {
                    zeVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                zeVarArr[0] = null;
                return;
            default:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                zeVarArr[0] = null;
                return;
        }
    }
}
