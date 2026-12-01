package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class wla extends tja {
    public final eoa m0;

    public wla(eoa eoaVar, Context context) {
        super(context);
        this.m0 = eoaVar;
    }

    @Override
    public final boolean d(a87 a87Var) {
        ArrayList arrayList;
        long playlistTopicId;
        eoa eoaVar = this.m0;
        tna[] tnaVarArr = eoaVar.w1;
        if (!a87.Q4(a87Var.k) && !a87Var.g4()) {
            if (!a87Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = tnaVarArr[4].a;
            long j = eoaVar.f1;
            playlistTopicId = eoaVar.getPlaylistTopicId();
            return z.q0(arrayList2, a87Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(a87Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = tnaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
