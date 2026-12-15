package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wub extends FrameLayout {
    public TextView a;
    public vub b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        vub vubVar = this.b;
        int i = this.d;
        j86 j86Var = (j86) vubVar;
        j86Var.getClass();
        ilc.h(i).a0 = null;
        ilc.h(i).u(false);
        LaunchActivity launchActivity = j86Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) o40.h(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new g76(j86Var, (byte) 1)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new eh2((byte) 0));
    }

    public void setDelegate(vub vubVar) {
        this.b = vubVar;
    }
}
