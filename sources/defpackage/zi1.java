package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zi1 implements cqc {
    public final byte a;
    public final dj1 b;

    public zi1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        dj1 dj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof v3c) {
                    view.setBackgroundColor(p0c.u0(p0c.c5, dj1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof v3c) {
                    v3c v3cVar = (v3c) view;
                    if (v3cVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = dj1Var.w;
                    }
                    v3cVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
