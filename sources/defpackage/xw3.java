package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;
public final class xw3 implements r28 {
    public final int a;
    public final File b;
    public qh7 c;
    public final vw3 d;
    public final ww3 e;
    public final uw3 f;

    public xw3(int i, crb crbVar, File file, vw3 vw3Var, ww3 ww3Var, uw3 uw3Var) {
        this.a = i;
        this.b = file;
        this.d = vw3Var;
        this.e = ww3Var;
        this.f = uw3Var;
        if (this.c != null) {
            return;
        }
        v28.f(i).a(this, v28.c2);
        v28.f(i).a(this, v28.d2);
        v28.f(i).a(this, v28.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new qh7(i, tL_message, null, false, false);
        crbVar.s(new jq3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        v28.f(i).n(this, v28.c2);
        v28.f(i).n(this, v28.d2);
        v28.f(i).n(this, v28.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.c2) {
            qh7 qh7Var = (qh7) objArr[0];
        } else if (i == v28.d2) {
            if (((qh7) objArr[0]) == this.c) {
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
        } else if (i == v28.e2 && ((qh7) objArr[0]) == this.c) {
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
