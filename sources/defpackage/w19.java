package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class w19 implements gi3 {
    public final e a;
    public final Context b;
    public final o09 c;

    public w19(o09 o09Var, e eVar, Context context) {
        this.c = o09Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(ki3 ki3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ki3Var.getDialogId(), new jgb(this.c));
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
        bgb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, si3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = si3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new jgb(this.c), false);
    }

    @Override
    public final void o(ki3 ki3Var) {
    }

    @Override
    public final void v(ki3 ki3Var) {
    }

    @Override
    public final void w(ki3 ki3Var) {
    }
}
