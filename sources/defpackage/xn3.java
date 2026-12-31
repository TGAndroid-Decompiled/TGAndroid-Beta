package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class xn3 implements Runnable {
    public final byte a;
    public final oh2 b;

    public xn3(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                io3[] io3VarArr = DictationAsr.a;
                io3 io3Var = (io3) oh2Var.b;
                if (DictationAsr.o(io3Var) != 0) {
                    DictationAsr.s0(io3Var);
                    return;
                }
                return;
            default:
                DictationAsr.O0((io3) oh2Var.b, false, new Object());
                return;
        }
    }
}
