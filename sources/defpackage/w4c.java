package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_acceptTermsOfService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w4c extends FrameLayout {
    public vj6 a;
    public v4c b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        v4c v4cVar = this.b;
        int i = this.e;
        we6 we6Var = (we6) v4cVar;
        we6Var.getClass();
        hwc.h(i).d0 = null;
        hwc.h(i).u(false);
        LaunchActivity launchActivity = we6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) y50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(cn.G).withEndAction(new u46(we6Var, (byte) 6)).start();
        TLMethod_help_acceptTermsOfService tLMethod_help_acceptTermsOfService = new TLMethod_help_acceptTermsOfService();
        tLMethod_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_help_acceptTermsOfService, new lj2((byte) 0));
    }

    public void setDelegate(v4c v4cVar) {
        this.b = v4cVar;
    }
}
