package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class xo3 implements Runnable {
    public final byte a;
    public final jp3 b;

    public xo3(jp3 jp3Var, byte b) {
        this.a = b;
        this.b = jp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp3 jp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.T(jp3Var);
                return;
            default:
                DictationAsr.T(jp3Var);
                return;
        }
    }
}
