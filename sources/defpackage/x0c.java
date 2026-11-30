package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x0c extends qa9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public w0c e;
    public int f;
    public final y0c h;

    public x0c(y0c y0cVar) {
        this.h = y0cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        df5 df5Var = (df5) ub9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        df5Var.e(chat, str2, str, z);
        df5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new df5(viewGroup.getContext(), 1, 0, false));
    }
}
