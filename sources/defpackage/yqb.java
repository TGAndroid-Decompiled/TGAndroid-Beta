package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class yqb implements Runnable {
    public final byte a;
    public final crb b;
    public final bi7 c;

    public yqb(crb crbVar, bi7 bi7Var, byte b) {
        this.a = b;
        this.b = crbVar;
        this.c = bi7Var;
    }

    @Override
    public final void run() {
        yqb yqbVar;
        byte b = this.a;
        bi7 bi7Var = this.c;
        crb crbVar = this.b;
        switch (b) {
            case 0:
                bi7Var.a(crbVar.d1);
                return;
            default:
                crbVar.getClass();
                try {
                    try {
                        brb brbVar = crbVar.d1;
                        brb brbVar2 = brbVar;
                        if (brbVar == null) {
                            ?? obj = new Object();
                            crbVar.d1 = obj;
                            brbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(crbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            brbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            brbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        crbVar.d1 = crbVar.d1;
                        yqbVar = new yqb(crbVar, bi7Var, (byte) 0);
                    } catch (Exception e) {
                        rk4.g(e, true);
                        crbVar.d1 = crbVar.d1;
                        yqbVar = new yqb(crbVar, bi7Var, (byte) 0);
                    }
                    cn.g3(yqbVar);
                    return;
                } catch (Throwable th) {
                    crbVar.d1 = crbVar.d1;
                    cn.g3(new yqb(crbVar, bi7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
