package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zhc extends to9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public yhc e;
    public int f;
    public final aic h;

    public zhc(aic aicVar) {
        this.h = aicVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mp5 mp5Var = (mp5) vp9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        mp5Var.e(chat, str2, str, z);
        mp5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new mp5(viewGroup.getContext(), 1, 0, false));
    }
}
