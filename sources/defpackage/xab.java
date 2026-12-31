package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class xab implements Runnable {
    public final byte a;
    public final bbb b;
    public final i87 c;

    public xab(bbb bbbVar, i87 i87Var, byte b) {
        this.a = b;
        this.b = bbbVar;
        this.c = i87Var;
    }

    @Override
    public final void run() {
        xab xabVar;
        byte b = this.a;
        i87 i87Var = this.c;
        bbb bbbVar = this.b;
        switch (b) {
            case 0:
                i87Var.a(bbbVar.d1);
                return;
            default:
                bbbVar.getClass();
                try {
                    try {
                        abb abbVar = bbbVar.d1;
                        abb abbVar2 = abbVar;
                        if (abbVar == null) {
                            ?? obj = new Object();
                            bbbVar.d1 = obj;
                            abbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(bbbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            abbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            abbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        bbbVar.d1 = bbbVar.d1;
                        xabVar = new xab(bbbVar, i87Var, (byte) 0);
                    } catch (Exception e) {
                        qe4.g(e, true);
                        bbbVar.d1 = bbbVar.d1;
                        xabVar = new xab(bbbVar, i87Var, (byte) 0);
                    }
                    pm.h3(xabVar);
                    return;
                } catch (Throwable th) {
                    bbbVar.d1 = bbbVar.d1;
                    pm.h3(new xab(bbbVar, i87Var, (byte) 0));
                    throw th;
                }
        }
    }
}
