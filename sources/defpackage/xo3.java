package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class xo3 implements Runnable {
    public final byte a;
    public final np3 b;

    public xo3(np3 np3Var, byte b) {
        this.a = b;
        this.b = np3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        np3 np3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(np3Var);
                return;
            default:
                DictationAsr.e0(np3Var);
                return;
        }
    }
}
