package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z4c extends gx5 {
    public final long q2;
    public final b5c r2;

    public z4c(b5c b5cVar, Context context, int i, zl6 zl6Var, long j, e eVar, long j2) {
        super(context, i, zl6Var, j, eVar, null);
        this.r2 = b5cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && ne2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
