package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ys3 implements Runnable {
    public final byte a;
    public final dt3 b;

    public ys3(dt3 dt3Var, byte b) {
        this.a = b;
        this.b = dt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dt3 dt3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(dt3Var);
                return;
            default:
                DictationAsr.e0(dt3Var);
                return;
        }
    }
}
