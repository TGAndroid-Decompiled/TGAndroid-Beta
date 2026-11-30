package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class x96 {
    public final m85 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public x96(m85 m85Var) {
        this.a = m85Var;
    }

    public static boolean a() {
        if (!DictationAsr.G() || !ce7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
