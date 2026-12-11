package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class ys6 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final int d;
    public final Object e;

    public ys6(Object obj, int i, long j, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.e;
                int i = this.b;
                long j = this.c;
                int i2 = this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                mediaController.x1 = null;
                if (mediaController.y1) {
                    MediaController.i0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = uma.p();
                    mediaController.e1.user_id = djc.h(i).e();
                    mediaController.e1.mime_type = "audio/ogg";
                    uma.x();
                    try {
                        b40 b40Var = new b40(a.b, gf4.A(1), new ft6(mediaController));
                        mediaController.w1 = b40Var;
                        p40 p40Var = b40Var.b;
                        p40Var.getClass();
                        p40.s();
                        if (p40Var.G == 1 && p40Var.g()) {
                            p40Var.h.b("start requested");
                            p40Var.d();
                            p40Var.u(2);
                            p40Var.w(0L, -1L, null);
                            if (o21.a) {
                                lf4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Unable to start AudioRecorderV2");
                    } catch (Exception e) {
                        lf4.e("AudioRecorderV2 failed", e);
                        ru7.f(mediaController.g1).k(159, Integer.valueOf(mediaController.f1));
                        mediaController.t(false);
                        return;
                    }
                }
                return;
            default:
                zk7 zk7Var = (zk7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = zk7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    SQLiteDatabase sQLiteDatabase2 = zk7Var.b;
                    sQLiteDatabase2.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zk7Var.p(e2, true);
                    return;
                }
        }
    }
}
