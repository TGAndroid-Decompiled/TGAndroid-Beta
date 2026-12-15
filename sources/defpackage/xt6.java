package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class xt6 implements Runnable {
    public final byte a;
    public final xmc b;
    public final Uri c;

    public xt6(xmc xmcVar, Uri uri, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                xmcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                xmcVar.a(uri);
                return;
        }
    }
}
