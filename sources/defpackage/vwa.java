package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class vwa implements Runnable {
    public final byte a;
    public final zwa b;

    public vwa(zwa zwaVar, byte b) {
        this.a = b;
        this.b = zwaVar;
    }

    @Override
    public final void run() {
        ya yaVar;
        rhc rhcVar;
        byte b = this.a;
        zwa zwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(zwaVar.n, DictationAsr.P()) && zwaVar.getParentActivity() != null && zwaVar.a != null) {
                    zwaVar.f0(zwaVar.getParentActivity());
                    zwaVar.a.h3.O(true);
                    zwaVar.g0();
                    zwaVar.h0();
                    return;
                } else if (zwaVar.x != DictationAsr.m() && (yaVar = zwaVar.a) != null && (rhcVar = yaVar.h3) != null) {
                    rhcVar.O(true);
                    zwaVar.h0();
                    return;
                } else {
                    zwaVar.j0();
                    return;
                }
            case 1:
                zwaVar.showDialog(new os8((e) zwaVar, 8, true));
                return;
            default:
                zwaVar.j0();
                return;
        }
    }
}
