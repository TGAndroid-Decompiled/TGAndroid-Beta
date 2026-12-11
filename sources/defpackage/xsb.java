package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xsb extends FrameLayout {
    public TextView a;
    public wsb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        wsb wsbVar = this.b;
        int i = this.d;
        h76 h76Var = (h76) wsbVar;
        h76Var.getClass();
        djc.h(i).a0 = null;
        djc.h(i).u(false);
        LaunchActivity launchActivity = h76Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) j10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(am.G).withEndAction(new cb5(h76Var, (byte) 29)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new vg2((byte) 0));
    }

    public void setDelegate(wsb wsbVar) {
        this.b = wsbVar;
    }
}
