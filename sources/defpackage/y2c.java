package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y2c extends kc9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public x2c e;
    public int f;
    public final z2c h;

    public y2c(z2c z2cVar) {
        this.h = z2cVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ug5 ug5Var = (ug5) od9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ug5Var.e(chat, str2, str, z);
        ug5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new ug5(viewGroup.getContext(), 1, 0, false));
    }
}
