package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wk1 extends to9 {
    public final int c;
    public final h8c d;
    public final yk1 e;

    public wk1(yk1 yk1Var, int i, h8c h8cVar) {
        this.e = yk1Var;
        this.c = i;
        this.d = h8cVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.vp9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk1.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vp9(new sbc(this.c, 3, this.d, context));
    }

    @Override
    public final void y(vp9 vp9Var) {
        TLRPC.WallPaper wallPaper;
        yk1 yk1Var = this.e;
        ArrayList arrayList = yk1Var.c;
        int b = vp9Var.b();
        View view = vp9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            bj2 bj2Var = (bj2) arrayList.get(b);
            sbc sbcVar = (sbc) view;
            sbcVar.h(bj2Var.d, false);
            if (bj2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = yk1Var.w;
            }
            sbcVar.setFallbackWallpaper(wallPaper);
        }
    }
}
