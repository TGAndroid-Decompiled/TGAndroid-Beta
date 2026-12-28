package defpackage;

import android.content.Context;
import android.view.View;
public final class y35 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        hba hbaVar = (hba) view;
        hbaVar.setUser((qzc) d3fVar.H);
        CharSequence charSequence = d3fVar.n;
        if (charSequence != null) {
            hbaVar.setSubtitle(charSequence);
            hbaVar.setSubtitleColorKey(aje.l5);
        }
        hbaVar.setOptions(d3fVar.E);
        hbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        hba hbaVar = new hba(context, false, false, wieVar, false);
        hbaVar.setCellBackgroundVisible(false);
        return hbaVar;
    }
}
