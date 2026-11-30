package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wi9 implements w42, z12 {
    public final gj9 a;
    public final s12 b;

    public wi9(gj9 gj9Var, s12 s12Var) {
        this.a = gj9Var;
        this.b = s12Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        s12 s12Var = this.b;
        if (messageMedia != null && messageMedia.geo != null) {
            TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            pageblockmap.w = 600;
            pageblockmap.h = 400;
            this.a.Q.Q1(pageblockmap);
            s12Var.a(true);
            return;
        }
        s12Var.a(true);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.Q.Z1((y57) arrayList.get(0));
        }
        this.b.a(true);
    }
}
