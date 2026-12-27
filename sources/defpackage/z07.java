package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class z07 implements Runnable {
    public final byte a;
    public final qhe b;
    public final Uri c;

    public z07(qhe qheVar, Uri uri, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                qheVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                qheVar.a(uri);
                return;
        }
    }
}
