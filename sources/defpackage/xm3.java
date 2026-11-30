package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class xm3 implements Runnable {
    public final byte a;
    public final an3 b;

    public xm3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(an3Var);
                return;
            default:
                DictationAsr.J(an3Var);
                return;
        }
    }
}
