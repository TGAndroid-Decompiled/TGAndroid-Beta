package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class yt6 implements Runnable {
    public final byte a;
    public final qmc b;
    public final Uri c;

    public yt6(qmc qmcVar, Uri uri, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                qmcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                qmcVar.a(uri);
                return;
        }
    }
}
