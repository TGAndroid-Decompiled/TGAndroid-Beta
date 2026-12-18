package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yj1 extends an9 {
    public final int c;
    public final f6c d;
    public final ak1 e;

    public yj1(ak1 ak1Var, int i, f6c f6cVar) {
        this.e = ak1Var;
        this.c = i;
        this.d = f6cVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.co9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj1.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new co9(new q9c(this.c, 3, this.d, context));
    }

    @Override
    public final void y(co9 co9Var) {
        TLRPC.WallPaper wallPaper;
        ak1 ak1Var = this.e;
        ArrayList arrayList = ak1Var.c;
        int b = co9Var.b();
        View view = co9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            xh2 xh2Var = (xh2) arrayList.get(b);
            q9c q9cVar = (q9c) view;
            q9cVar.h(xh2Var.d, false);
            if (xh2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = ak1Var.w;
            }
            q9cVar.setFallbackWallpaper(wallPaper);
        }
    }
}
