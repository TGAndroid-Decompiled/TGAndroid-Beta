package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class yb6 {
    public final na5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public yb6(na5 na5Var) {
        this.a = na5Var;
    }

    public static boolean a() {
        if (!DictationAsr.G() || !fg7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
