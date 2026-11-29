package defpackage;

import android.net.Uri;
public final class zk implements Runnable {
    public final byte a;
    public final bl b;

    public zk(bl blVar, byte b) {
        this.a = b;
        this.b = blVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bl blVar = this.b;
        switch (b) {
            case 0:
                blVar.a.unregisterReceiver(blVar.d);
                return;
            case 1:
                blVar.a();
                return;
            default:
                Uri uri = bl.g;
                blVar.b();
                return;
        }
    }
}
