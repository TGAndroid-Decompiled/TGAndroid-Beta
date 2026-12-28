package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public final class zia extends UndoView {
    public final SessionsActivity n0;

    public zia(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            aqb aqbVar = (aqb) getCurrentInfoObject();
            ?? tLMethod = new TLMethod();
            tLMethod.hash = aqbVar.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new eh7(this, aqbVar, (byte) 23));
        }
        super.d(i, z);
    }
}
