package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class zhb implements Runnable {
    public final byte a;
    public final dib b;
    public final lb7 c;

    public zhb(dib dibVar, lb7 lb7Var, byte b) {
        this.a = b;
        this.b = dibVar;
        this.c = lb7Var;
    }

    @Override
    public final void run() {
        zhb zhbVar;
        byte b = this.a;
        lb7 lb7Var = this.c;
        dib dibVar = this.b;
        switch (b) {
            case 0:
                lb7Var.a(dibVar.d1);
                return;
            default:
                dibVar.getClass();
                try {
                    try {
                        cib cibVar = dibVar.d1;
                        cib cibVar2 = cibVar;
                        if (cibVar == null) {
                            ?? obj = new Object();
                            dibVar.d1 = obj;
                            cibVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(dibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            cibVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            cibVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        dibVar.d1 = dibVar.d1;
                        zhbVar = new zhb(dibVar, lb7Var, (byte) 0);
                    } catch (Exception e) {
                        bg4.g(e, true);
                        dibVar.d1 = dibVar.d1;
                        zhbVar = new zhb(dibVar, lb7Var, (byte) 0);
                    }
                    bm.f3(zhbVar);
                    return;
                } catch (Throwable th) {
                    dibVar.d1 = dibVar.d1;
                    bm.f3(new zhb(dibVar, lb7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
