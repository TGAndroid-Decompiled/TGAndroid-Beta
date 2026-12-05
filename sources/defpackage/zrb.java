package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zrb extends FrameLayout {
    public TextView a;
    public yrb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        yrb yrbVar = this.b;
        int i = this.d;
        y56 y56Var = (y56) yrbVar;
        y56Var.getClass();
        nic.h(i).a0 = null;
        nic.h(i).u(false);
        LaunchActivity launchActivity = y56Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) a10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(pl.G).withEndAction(new xc5(y56Var, (byte) 27)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new ng2((byte) 0));
    }

    public void setDelegate(yrb yrbVar) {
        this.b = yrbVar;
    }
}
