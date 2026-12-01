package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class wla extends uja {
    public final foa m0;

    public wla(foa foaVar, Context context) {
        super(context);
        this.m0 = foaVar;
    }

    @Override
    public final boolean d(z77 z77Var) {
        ArrayList arrayList;
        long playlistTopicId;
        foa foaVar = this.m0;
        una[] unaVarArr = foaVar.w1;
        if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
            if (!z77Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = unaVarArr[4].a;
            long j = foaVar.f1;
            playlistTopicId = foaVar.getPlaylistTopicId();
            return z.q0(arrayList2, z77Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(z77Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = unaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
