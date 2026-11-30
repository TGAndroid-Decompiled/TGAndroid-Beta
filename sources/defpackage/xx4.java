package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xx4 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p5a p5aVar = (p5a) view;
        p5aVar.setUser((TLRPC.User) tacVar.H);
        CharSequence charSequence = tacVar.n;
        if (charSequence != null) {
            p5aVar.setSubtitle(charSequence);
            p5aVar.setSubtitleColorKey(pqb.r5);
        }
        p5aVar.setOptions(tacVar.E);
        p5aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        p5a p5aVar = new p5a(context, false, false, kqbVar, false);
        p5aVar.setCellBackgroundVisible(false);
        return p5aVar;
    }
}
