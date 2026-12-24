package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class zf6 {
    public final me5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public zf6(me5 me5Var) {
        this.a = me5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !pk7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
