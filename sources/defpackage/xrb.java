package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class xrb implements Runnable {
    public final byte a;
    public final bsb b;
    public final sj7 c;

    public xrb(bsb bsbVar, sj7 sj7Var, byte b) {
        this.a = b;
        this.b = bsbVar;
        this.c = sj7Var;
    }

    @Override
    public final void run() {
        xrb xrbVar;
        byte b = this.a;
        sj7 sj7Var = this.c;
        bsb bsbVar = this.b;
        switch (b) {
            case 0:
                sj7Var.a(bsbVar.d1);
                return;
            default:
                bsbVar.getClass();
                try {
                    try {
                        asb asbVar = bsbVar.d1;
                        asb asbVar2 = asbVar;
                        if (asbVar == null) {
                            ?? obj = new Object();
                            bsbVar.d1 = obj;
                            asbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(bsbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            asbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            asbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        bsbVar.d1 = bsbVar.d1;
                        xrbVar = new xrb(bsbVar, sj7Var, (byte) 0);
                    } catch (Exception e) {
                        tk4.g(e, true);
                        bsbVar.d1 = bsbVar.d1;
                        xrbVar = new xrb(bsbVar, sj7Var, (byte) 0);
                    }
                    cn.g3(xrbVar);
                    return;
                } catch (Throwable th) {
                    bsbVar.d1 = bsbVar.d1;
                    cn.g3(new xrb(bsbVar, sj7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
