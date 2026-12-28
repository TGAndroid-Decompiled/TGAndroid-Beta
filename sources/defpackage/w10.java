package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class w10 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public w10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        n10 n10Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y10 y10Var = (y10) obj;
                y10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            vs8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        y10Var.b(2);
                        oa4 oa4Var = y10Var.c;
                        if (oa4Var != null) {
                            oa4Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    oa4 oa4Var2 = y10Var.c;
                    if (oa4Var2 != null) {
                        oa4Var2.h.b(33, -1, 0).b();
                    }
                    y10Var.a();
                    y10Var.b(1);
                    return;
                } else if (i != -2 && ((n10Var = y10Var.d) == null || n10Var.a != 1)) {
                    y10Var.b(4);
                    return;
                } else {
                    oa4 oa4Var3 = y10Var.c;
                    if (oa4Var3 != null) {
                        oa4Var3.h.b(33, 0, 0).b();
                    }
                    y10Var.b(3);
                    return;
                }
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (i != 1) {
                    mediaController.Z = false;
                    return;
                }
                return;
        }
    }
}
