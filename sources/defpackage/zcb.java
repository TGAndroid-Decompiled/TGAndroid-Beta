package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class zcb implements Runnable {
    public final byte a;
    public final ddb b;
    public final vl7 c;

    public zcb(ddb ddbVar, vl7 vl7Var, byte b) {
        this.a = b;
        this.b = ddbVar;
        this.c = vl7Var;
    }

    @Override
    public final void run() {
        zcb zcbVar;
        byte b = this.a;
        vl7 vl7Var = this.c;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                vl7Var.a(ddbVar.d1);
                return;
            default:
                ddbVar.getClass();
                try {
                    try {
                        cdb cdbVar = ddbVar.d1;
                        cdb cdbVar2 = cdbVar;
                        if (cdbVar == null) {
                            ?? obj = new Object();
                            ddbVar.d1 = obj;
                            cdbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(ddbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            cdbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            cdbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        ddbVar.d1 = ddbVar.d1;
                        zcbVar = new zcb(ddbVar, vl7Var, (byte) 0);
                    } catch (Exception e) {
                        zd4.g(e, true);
                        ddbVar.d1 = ddbVar.d1;
                        zcbVar = new zcb(ddbVar, vl7Var, (byte) 0);
                    }
                    gl.d3(zcbVar);
                    return;
                } catch (Throwable th) {
                    ddbVar.d1 = ddbVar.d1;
                    gl.d3(new zcb(ddbVar, vl7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
