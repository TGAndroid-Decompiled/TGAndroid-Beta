package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public xu0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(((bv0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((ng1) obj).p0(i);
                return;
            case 2:
                ((kv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                bb2 bb2Var = (bb2) obj;
                bb2Var.S0 = false;
                bb2Var.b = null;
                bb2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((v44) ((s44) obj).c.b).J.g1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((og5) obj).m1.a).cancelRequest(i, true);
                return;
            case 7:
                ((lk6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((t7a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 9:
                ((yoe) obj).l0(i);
                return;
            default:
                waf wafVar = (waf) obj;
                wafVar.p = false;
                ConnectionsManager.getInstance(wafVar.b).cancelRequest(i, true);
                return;
        }
    }
}
