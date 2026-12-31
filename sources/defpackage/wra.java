package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class wra implements Runnable {
    public final byte a;
    public final asa b;

    public wra(asa asaVar, byte b) {
        this.a = b;
        this.b = asaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        kgf kgfVar;
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(asaVar.f, DictationAsr.c0()) && asaVar.getParentActivity() != null && asaVar.a != null) {
                    asaVar.m0(asaVar.getParentActivity());
                    asaVar.a.j3.O(true);
                    asaVar.n0();
                    asaVar.o0();
                    return;
                } else if (asaVar.y != DictationAsr.s() && (zaVar = asaVar.a) != null && (kgfVar = zaVar.j3) != null) {
                    kgfVar.O(true);
                    asaVar.o0();
                    return;
                } else {
                    asaVar.q0();
                    return;
                }
            case 1:
                asaVar.showDialog(new gq8((e) asaVar, 8, true));
                return;
            default:
                asaVar.q0();
                return;
        }
    }
}
