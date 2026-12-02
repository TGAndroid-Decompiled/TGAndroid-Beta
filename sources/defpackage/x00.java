package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class x00 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public x00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        n00 n00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a10 a10Var = (a10) obj;
                a10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            z00.p(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        a10Var.b(2);
                        d94 d94Var = a10Var.c;
                        if (d94Var != null) {
                            d94Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    d94 d94Var2 = a10Var.c;
                    if (d94Var2 != null) {
                        d94Var2.h.b(33, -1, 0).b();
                    }
                    a10Var.a();
                    a10Var.b(1);
                    return;
                } else if (i != -2 && ((n00Var = a10Var.d) == null || n00Var.a != 1)) {
                    a10Var.b(4);
                    return;
                } else {
                    d94 d94Var3 = a10Var.c;
                    if (d94Var3 != null) {
                        d94Var3.h.b(33, 0, 0).b();
                    }
                    a10Var.b(3);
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
