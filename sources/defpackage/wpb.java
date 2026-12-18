package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class wpb implements Runnable {
    public final byte a;
    public final aqb b;
    public final hi7 c;

    public wpb(aqb aqbVar, hi7 hi7Var, byte b) {
        this.a = b;
        this.b = aqbVar;
        this.c = hi7Var;
    }

    @Override
    public final void run() {
        wpb wpbVar;
        byte b = this.a;
        hi7 hi7Var = this.c;
        aqb aqbVar = this.b;
        switch (b) {
            case 0:
                hi7Var.a(aqbVar.d1);
                return;
            default:
                aqbVar.getClass();
                try {
                    try {
                        zpb zpbVar = aqbVar.d1;
                        zpb zpbVar2 = zpbVar;
                        if (zpbVar == null) {
                            ?? obj = new Object();
                            aqbVar.d1 = obj;
                            zpbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(aqbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            zpbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            zpbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        aqbVar.d1 = aqbVar.d1;
                        wpbVar = new wpb(aqbVar, hi7Var, (byte) 0);
                    } catch (Exception e) {
                        pj4.g(e, true);
                        aqbVar.d1 = aqbVar.d1;
                        wpbVar = new wpb(aqbVar, hi7Var, (byte) 0);
                    }
                    cm.f3(wpbVar);
                    return;
                } catch (Throwable th) {
                    aqbVar.d1 = aqbVar.d1;
                    cm.f3(new wpb(aqbVar, hi7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
