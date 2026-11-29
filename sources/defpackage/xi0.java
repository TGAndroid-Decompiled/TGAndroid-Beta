package defpackage;

import org.telegram.messenger.a;
public final class xi0 implements Runnable {
    public final byte a;
    public final ie[] b;

    public xi0(ie[] ieVarArr, byte b) {
        this.a = b;
        this.b = ieVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie[] ieVarArr = this.b;
        switch (b) {
            case 0:
                ie ieVar = new ie(3, null, a.b);
                ieVarArr[0] = ieVar;
                ieVar.q(500L);
                return;
            case 1:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                return;
            case 3:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ieVarArr[0] = null;
                return;
            case 4:
                hm.c3(new xi0(ieVarArr, (byte) 6));
                return;
            case 5:
                hm.c3(new xi0(ieVarArr, (byte) 7));
                return;
            case 6:
                ieVarArr[0].dismiss();
                return;
            case 7:
                ieVarArr[0].dismiss();
                return;
            case 8:
                ie ieVar3 = ieVarArr[0];
                if (ieVar3 != null) {
                    ieVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                ieVarArr[0] = null;
                return;
            default:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                ieVarArr[0] = null;
                return;
        }
    }
}
