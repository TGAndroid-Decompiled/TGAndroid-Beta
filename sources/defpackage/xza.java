package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class xza extends wxa {
    public final a2b p0;

    public xza(a2b a2bVar, Context context, h8c h8cVar) {
        super(0, h8cVar, context);
        this.p0 = a2bVar;
    }

    @Override
    public final boolean d(fi7 fi7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        a2b a2bVar = this.p0;
        p1b[] p1bVarArr = a2bVar.i1;
        if (!fi7.d5(fi7Var.k) && !fi7Var.s4()) {
            if (!fi7Var.U3()) {
                return false;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList2 = p1bVarArr[4].a;
            long j = a2bVar.V0;
            playlistTopicId = a2bVar.getPlaylistTopicId();
            return x.m0(arrayList2, fi7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.x().Q(fi7Var);
        MediaController x2 = MediaController.x();
        if (Q) {
            arrayList = p1bVarArr[4].a;
        } else {
            arrayList = null;
        }
        x2.q0(arrayList, false);
        return Q;
    }
}
