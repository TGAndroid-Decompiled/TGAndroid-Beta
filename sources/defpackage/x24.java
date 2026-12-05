package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x24 extends b14 {
    public final s44 g0;

    public x24(s44 s44Var, Context context, hvb hvbVar, boolean z, k14 k14Var, boolean z2) {
        super(context, hvbVar, true, false, true, z, 0, k14Var, lvb.v0(lvb.v6, hvbVar), z2);
        this.g0 = s44Var;
    }

    @Override
    public final boolean d() {
        return this.g0.V0;
    }

    @Override
    public final void e() {
        s44 s44Var = this.g0;
        ArrayList arrayList = s44Var.o1;
        if (arrayList.size() > 0 && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null && kh7.s1(s44Var.d1).b4.getLong("emoji_featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            nic.h(nic.t0);
        }
    }

    @Override
    public final boolean g(g34 g34Var) {
        if (!g34Var.f && !this.g0.q1.contains(Long.valueOf(g34Var.b.id))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.h(int):boolean");
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            s44 s44Var = this.g0;
            View view = s44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            s44Var.K.invalidate();
        }
    }
}
