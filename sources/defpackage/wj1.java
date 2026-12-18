package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wj1 implements yvc {
    public final byte a;
    public final ak1 b;

    public wj1(ak1 ak1Var, byte b) {
        this.a = b;
        this.b = ak1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        ak1 ak1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof q9c) {
                    view.setBackgroundColor(j6c.u0(j6c.c5, ak1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof q9c) {
                    q9c q9cVar = (q9c) view;
                    if (q9cVar.K.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = ak1Var.w;
                    }
                    q9cVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
