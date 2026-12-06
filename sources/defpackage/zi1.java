package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zi1 extends be9 {
    public final int c;
    public final nvb d;
    public final bj1 e;

    public zi1(bj1 bj1Var, int i, nvb nvbVar) {
        this.e = bj1Var;
        this.c = i;
        this.d = nvbVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.e.c.size();
    }

    @Override
    public final void t(defpackage.ef9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi1.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ef9(new uyb(this.c, 3, this.d, context));
    }

    @Override
    public final void y(ef9 ef9Var) {
        TLRPC.WallPaper wallPaper;
        bj1 bj1Var = this.e;
        ArrayList arrayList = bj1Var.c;
        int b = ef9Var.b();
        View view = ef9Var.a;
        if (b >= 0 && b < arrayList.size()) {
            ig2 ig2Var = (ig2) arrayList.get(b);
            uyb uybVar = (uyb) view;
            uybVar.h(ig2Var.d, false);
            if (ig2Var.a.b) {
                wallPaper = null;
            } else {
                wallPaper = bj1Var.w;
            }
            uybVar.setFallbackWallpaper(wallPaper);
        }
    }
}
