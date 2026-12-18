package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public final class yra extends UndoView {
    public final SessionsActivity n0;

    public yra(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) getCurrentInfoObject();
            TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
            resetauthorization.hash = tL_authorization.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new ym7(this, tL_authorization, (byte) 22));
        }
        super.d(i, z);
    }
}
