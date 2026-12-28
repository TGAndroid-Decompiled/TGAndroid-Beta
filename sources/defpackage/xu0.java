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
                ((mg1) obj).p0(i);
                return;
            case 2:
                ((kv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                ab2 ab2Var = (ab2) obj;
                ab2Var.S0 = false;
                ab2Var.b = null;
                ab2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((u44) ((r44) obj).c.b).J.g1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((mg5) obj).m1.a).cancelRequest(i, true);
                return;
            case 7:
                ((qj6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((y5a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 9:
                ((zle) obj).l0(i);
                return;
            default:
                d7f d7fVar = (d7f) obj;
                d7fVar.p = false;
                ConnectionsManager.getInstance(d7fVar.b).cancelRequest(i, true);
                return;
        }
    }
}
