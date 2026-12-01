package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y6b {
    public final tl a;
    public co2 b;

    public y6b(int i, View view) {
        this.a = new tl(gl.M(i), view);
    }

    public final tl a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final tl b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        tl tlVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                co2 co2Var = this.b;
                if (co2Var == null) {
                    co2Var = new co2(zsb.e1, zsb.i1);
                }
                this.b = co2Var;
                tlVar.g(co2Var, z);
                tlVar.k(null);
                return tlVar;
            } else if (bh3.f(chat.emoji_status) != 0) {
                tlVar.j(bh3.f(chat.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                co2 co2Var2 = this.b;
                if (co2Var2 == null) {
                    co2Var2 = new co2(zsb.e1, zsb.i1);
                }
                this.b = co2Var2;
                tlVar.g(co2Var2, z);
                tlVar.k(null);
                return tlVar;
            } else if (bh3.f(user.emoji_status) != 0) {
                tlVar.j(bh3.f(user.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            } else if (user.premium) {
                tlVar.g(op8.d().e, z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        tlVar.g(null, z);
        tlVar.k(null);
        return tlVar;
    }

    public y6b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
