package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class xya extends vwa {
    public final a1b p0;

    public xya(a1b a1bVar, Context context, z6c z6cVar) {
        super(0, z6cVar, context);
        this.p0 = a1bVar;
    }

    @Override
    public final boolean d(qh7 qh7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        a1b a1bVar = this.p0;
        p0b[] p0bVarArr = a1bVar.i1;
        if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
            if (!qh7Var.U3()) {
                return false;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList2 = p0bVarArr[4].a;
            long j = a1bVar.V0;
            playlistTopicId = a1bVar.getPlaylistTopicId();
            return x.m0(arrayList2, qh7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.x().Q(qh7Var);
        MediaController x2 = MediaController.x();
        if (Q) {
            arrayList = p0bVarArr[4].a;
        } else {
            arrayList = null;
        }
        x2.q0(arrayList, false);
        return Q;
    }
}
