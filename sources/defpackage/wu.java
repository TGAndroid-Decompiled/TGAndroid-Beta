package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class wu extends sc9 {
    public final zu c;

    public wu(zu zuVar) {
        this.c = zuVar;
    }

    @Override
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        if (!(arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto)) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        zu zuVar = this.c;
        yu yuVar = zuVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            kw kwVar = (kw) view;
            kwVar.U = (m87) yuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            kwVar.b(pageblockvideo, (lw) zuVar.y.E.f(pageblockvideo.video_id), false, true);
            return;
        }
        pv pvVar = (pv) view;
        pvVar.S = (m87) yuVar.b.get(pageBlock);
        pvVar.a((TL_iv.pageBlockPhoto) pageBlock, zuVar.x.F.cached_page, false, true);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View pvVar;
        zu zuVar = this.c;
        qx qxVar = zuVar.x;
        o oVar = zuVar.y;
        if (i != 0) {
            pvVar = new kw(zuVar.getContext(), oVar, qxVar, 2);
        } else {
            pvVar = new pv(zuVar.getContext(), oVar, qxVar, 2);
        }
        return new pd9(pvVar);
    }
}
