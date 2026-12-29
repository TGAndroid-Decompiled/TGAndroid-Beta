package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
public final class wbb {
    public final an a;
    public wo2 b;

    public wbb(int i, View view) {
        this.a = new an(nm.M(i), view);
    }

    public final an a(k2d k2dVar, bxb bxbVar, int i, boolean z) {
        an anVar = this.a;
        if (bxbVar != null) {
            if (bxbVar.verified) {
                wo2 wo2Var = this.b;
                if (wo2Var == null) {
                    wo2Var = new wo2(yle.c1, yle.g1);
                }
                this.b = wo2Var;
                anVar.g(wo2Var, z);
                anVar.k(null);
                return anVar;
            } else if (gj3.f(bxbVar.emoji_status) != 0) {
                anVar.j(gj3.f(bxbVar.emoji_status), z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            }
        }
        if (k2dVar != null) {
            if (k2dVar.verified) {
                wo2 wo2Var2 = this.b;
                if (wo2Var2 == null) {
                    wo2Var2 = new wo2(yle.c1, yle.g1);
                }
                this.b = wo2Var2;
                anVar.g(wo2Var2, z);
                anVar.k(null);
                return anVar;
            } else if (gj3.f(k2dVar.emoji_status) != 0) {
                anVar.j(gj3.f(k2dVar.emoji_status), z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            } else if (k2dVar.premium) {
                anVar.g(hv8.d().e, z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            }
        }
        anVar.g(null, z);
        anVar.k(null);
        return anVar;
    }

    public final an b(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof k2d) {
            return a((k2d) tLObject, null, i, z);
        }
        if (tLObject instanceof bxb) {
            return a(null, (bxb) tLObject, i, z);
        }
        return a(null, null, i, z);
    }

    public wbb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
