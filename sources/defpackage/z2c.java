package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z2c extends lc9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public y2c e;
    public int f;
    public final a3c h;

    public z2c(a3c a3cVar) {
        this.h = a3cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        wg5 wg5Var = (wg5) pd9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        wg5Var.e(chat, str2, str, z);
        wg5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new wg5(viewGroup.getContext(), 1, 0, false));
    }
}
