package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class zv extends tz7 {
    public final bw c;

    public zv(bw bwVar) {
        this.c = bwVar;
    }

    @Override
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override
    public final int c(Object obj) {
        if (this.c.e.items.contains(((yv) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(goc gocVar, int i) {
        jw jwVar;
        bw bwVar = this.c;
        px pxVar = bwVar.y;
        o oVar = bwVar.E;
        TL_iv.PageBlock pageBlock = bwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ov ovVar = new ov(bwVar.getContext(), oVar, pxVar, 1);
            ovVar.a((TL_iv.pageBlockPhoto) pageBlock, pxVar.F.cached_page, false, true);
            jwVar = ovVar;
        } else {
            jw jwVar2 = new jw(bwVar.getContext(), oVar, pxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            jwVar2.b(pageblockvideo, (kw) oVar.E.f(pageblockvideo.video_id), false, true);
            jwVar = jwVar2;
        }
        gocVar.addView(jwVar);
        ?? obj = new Object();
        obj.b = jwVar;
        obj.a = pageBlock;
        return obj;
    }
}
