package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class yl6 {
    public final yj5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public yl6(yj5 yj5Var) {
        this.a = yj5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !cq7.g1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
