package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class xva implements Runnable {
    public final byte a;
    public final bwa b;

    public xva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override
    public final void run() {
        wa waVar;
        ahc ahcVar;
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(bwaVar.n, DictationAsr.P()) && bwaVar.getParentActivity() != null && bwaVar.a != null) {
                    bwaVar.e0(bwaVar.getParentActivity());
                    bwaVar.a.g3.O(true);
                    bwaVar.f0();
                    bwaVar.g0();
                    return;
                } else if (bwaVar.x != DictationAsr.m() && (waVar = bwaVar.a) != null && (ahcVar = waVar.g3) != null) {
                    ahcVar.O(true);
                    bwaVar.g0();
                    return;
                } else {
                    bwaVar.i0();
                    return;
                }
            case 1:
                bwaVar.showDialog(new mr8((e) bwaVar, 8, true));
                return;
            default:
                bwaVar.i0();
                return;
        }
    }
}
