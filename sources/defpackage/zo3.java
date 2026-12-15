package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class zo3 implements Runnable {
    public final byte a;
    public final lp3 b;

    public zo3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                jp3[] jp3VarArr = DictationAsr.a;
                jp3 jp3Var = (jp3) lp3Var.b;
                if (DictationAsr.i(jp3Var) != 0) {
                    DictationAsr.g0(jp3Var);
                    return;
                }
                return;
            default:
                DictationAsr.B0((jp3) lp3Var.b, false, new Object());
                return;
        }
    }
}
