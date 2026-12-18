package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class vz6 implements Runnable {
    public final byte a;
    public final yvc b;
    public final Uri c;

    public vz6(yvc yvcVar, Uri uri, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                yvcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                yvcVar.a(uri);
                return;
        }
    }
}
