package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y14 extends c04 {
    public final t34 g0;

    public y14(t34 t34Var, Context context, wqb wqbVar, boolean z, l04 l04Var, boolean z2) {
        super(context, wqbVar, true, false, true, z, 0, l04Var, brb.v0(brb.v6, wqbVar), z2);
        this.g0 = t34Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        t34 t34Var = this.g0;
        ArrayList arrayList = t34Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && ye7.t1(t34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            aec.h(aec.t0);
        }
    }

    @Override
    public final boolean g(h24 h24Var) {
        if (!h24Var.f && !this.g0.q1.contains(Long.valueOf(h24Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y14.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            t34 t34Var = this.g0;
            View view = t34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            t34Var.K.invalidate();
        }
    }
}
