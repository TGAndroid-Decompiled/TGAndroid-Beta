package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w24 extends a14 {
    public final r44 g0;

    public w24(r44 r44Var, Context context, rtb rtbVar, boolean z, j14 j14Var, boolean z2) {
        super(context, rtbVar, true, false, true, z, 0, j14Var, wtb.v0(wtb.v6, rtbVar), z2);
        this.g0 = r44Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        r44 r44Var = this.g0;
        ArrayList arrayList = r44Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && yg7.s1(r44Var.d1).Z3.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            xgc.h(xgc.t0);
        }
    }

    @Override
    public final boolean g(f34 f34Var) {
        if (!f34Var.f && !this.g0.q1.contains(Long.valueOf(f34Var.b.id))) {
            return false;
        }
        return true;
    }

    @Override
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    @Override
    public final boolean h(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w24.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            r44 r44Var = this.g0;
            View view = r44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            r44Var.K.invalidate();
        }
    }
}
