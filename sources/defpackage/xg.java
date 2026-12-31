package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xg implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xg(int i, int[] iArr, b36 b36Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = b36Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        int[] iArr;
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                om1 om1Var = (om1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (om1Var != null) {
                    om1Var.run();
                    return;
                }
                return;
            case 1:
                b36 b36Var = (b36) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (b36Var != null) {
                    b36Var.run();
                    return;
                }
                return;
            case 2:
                ((gg7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
            default:
                zif zifVar = (zif) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = zifVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                jt4 jt4Var = zifVar.c;
                String str2 = zifVar.d;
                c0 c0Var = new c0(jt4Var, i3, (byte) 1);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = str2;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new h65(c0Var, (byte) 2));
                return;
        }
    }

    public xg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public xg(boolean[] zArr, zif zifVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = zifVar;
        this.b = i;
    }
}
