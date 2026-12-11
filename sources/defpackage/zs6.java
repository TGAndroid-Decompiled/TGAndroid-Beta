package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class zs6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ce c;

    public zs6(ce ceVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = ceVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        ce ceVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (!zArr[0]) {
                    ceVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                if (!zArr[0]) {
                    ceVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                try {
                    if (ceVar.isShowing()) {
                        ceVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.J1;
                try {
                    if (ceVar.isShowing()) {
                        ceVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }

    public zs6(boolean[] zArr, ce ceVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ceVar;
    }
}
