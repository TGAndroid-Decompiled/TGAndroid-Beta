package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class y00 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public y00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        o00 o00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                b10 b10Var = (b10) obj;
                b10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            a10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        b10Var.b(2);
                        e94 e94Var = b10Var.c;
                        if (e94Var != null) {
                            e94Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    e94 e94Var2 = b10Var.c;
                    if (e94Var2 != null) {
                        e94Var2.h.b(33, -1, 0).b();
                    }
                    b10Var.a();
                    b10Var.b(1);
                    return;
                } else if (i != -2 && ((o00Var = b10Var.d) == null || o00Var.a != 1)) {
                    b10Var.b(4);
                    return;
                } else {
                    e94 e94Var3 = b10Var.c;
                    if (e94Var3 != null) {
                        e94Var3.h.b(33, 0, 0).b();
                    }
                    b10Var.b(3);
                    return;
                }
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i != 1) {
                    mediaController.W = false;
                    return;
                }
                return;
        }
    }
}
