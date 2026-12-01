package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class ycb implements Runnable {
    public final byte a;
    public final cdb b;
    public final vl7 c;

    public ycb(cdb cdbVar, vl7 vl7Var, byte b) {
        this.a = b;
        this.b = cdbVar;
        this.c = vl7Var;
    }

    @Override
    public final void run() {
        ycb ycbVar;
        byte b = this.a;
        vl7 vl7Var = this.c;
        cdb cdbVar = this.b;
        switch (b) {
            case 0:
                vl7Var.a(cdbVar.d1);
                return;
            default:
                cdbVar.getClass();
                try {
                    try {
                        bdb bdbVar = cdbVar.d1;
                        bdb bdbVar2 = bdbVar;
                        if (bdbVar == null) {
                            ?? obj = new Object();
                            cdbVar.d1 = obj;
                            bdbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(cdbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            bdbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            bdbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        cdbVar.d1 = cdbVar.d1;
                        ycbVar = new ycb(cdbVar, vl7Var, (byte) 0);
                    } catch (Exception e) {
                        ae4.g(e, true);
                        cdbVar.d1 = cdbVar.d1;
                        ycbVar = new ycb(cdbVar, vl7Var, (byte) 0);
                    }
                    gl.d3(ycbVar);
                    return;
                } catch (Throwable th) {
                    cdbVar.d1 = cdbVar.d1;
                    gl.d3(new ycb(cdbVar, vl7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
