package defpackage;

import android.content.Context;
public final class y9b extends k9b {
    public hq1 H;
    public final int w;
    public final int x;
    public int y;

    public y9b(Context context, int i, int i2, mh0 mh0Var, int i3) {
        super(context, i2, mh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(m9b m9bVar) {
        int i;
        if (m9bVar != null && (i = this.y) >= 0) {
            m9bVar.a(this.w, this.x, i, this.H);
        }
    }
}
