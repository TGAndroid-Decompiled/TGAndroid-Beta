package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class y99 implements rl3 {
    public final e a;
    public final Context b;
    public final r89 c;

    public y99(r89 r89Var, e eVar, Context context) {
        this.c = r89Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(vl3 vl3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(vl3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), vl3Var.getDialogId(), new vpb(this.c));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void r() {
        boolean z;
        e eVar = this.a;
        npb S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, dm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new vpb(this.c), false);
    }

    @Override
    public final void o(vl3 vl3Var) {
    }

    @Override
    public final void u(vl3 vl3Var) {
    }

    @Override
    public final void v(vl3 vl3Var) {
    }
}
