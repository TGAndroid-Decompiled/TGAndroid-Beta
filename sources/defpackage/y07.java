package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class y07 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final df c;

    public y07(df dfVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = dfVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    dfVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    dfVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (dfVar.isShowing()) {
                        dfVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (dfVar.isShowing()) {
                        dfVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    dfVar.show();
                    return;
                }
                return;
        }
    }

    public y07(boolean[] zArr, df dfVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = dfVar;
    }
}
