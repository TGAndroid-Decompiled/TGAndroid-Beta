package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class zs3 implements kv7 {
    public final int a;
    public final File b;
    public xa7 c;
    public final xs3 d;
    public final ys3 e;
    public final ws3 f;

    public zs3(int i, whb whbVar, File file, xs3 xs3Var, ys3 ys3Var, ws3 ws3Var) {
        this.a = i;
        this.b = file;
        this.d = xs3Var;
        this.e = ys3Var;
        this.f = ws3Var;
        if (this.c != null) {
            return;
        }
        ov7.f(i).a(this, ov7.c2);
        ov7.f(i).a(this, ov7.d2);
        ov7.f(i).a(this, ov7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new xa7(i, tL_message, null, false, false);
        whbVar.s(new sm3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ov7.f(i).n(this, ov7.c2);
        ov7.f(i).n(this, ov7.d2);
        ov7.f(i).n(this, ov7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.c2) {
            xa7 xa7Var = (xa7) objArr[0];
        } else if (i == ov7.d2) {
            if (((xa7) objArr[0]) == this.c) {
                String str = (String) objArr[1];
                ((Long) objArr[2]).getClass();
                long longValue = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                f.getClass();
                this.e.a(f);
                if (longValue > 0) {
                    this.d.run();
                    VideoEncodingService videoEncodingService = VideoEncodingService.e;
                    if (videoEncodingService != null) {
                        videoEncodingService.stopSelf();
                    }
                    a(false);
                }
            }
        } else if (i == ov7.e2 && ((xa7) objArr[0]) == this.c) {
            a(false);
            try {
                File file = this.b;
                if (file != null) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
            this.f.run();
        }
    }
}
