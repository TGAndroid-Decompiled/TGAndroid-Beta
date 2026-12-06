package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xi1 implements mkc {
    public final byte a;
    public final bj1 b;

    public xi1(bj1 bj1Var, byte b) {
        this.a = b;
        this.b = bj1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        bj1 bj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof uyb) {
                    view.setBackgroundColor(svb.w0(svb.i5, bj1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof uyb) {
                    uyb uybVar = (uyb) view;
                    if (uybVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = bj1Var.w;
                    }
                    uybVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
