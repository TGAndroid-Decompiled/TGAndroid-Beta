package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wg implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wg(int i, int[] iArr, j66 j66Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = j66Var;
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
                gn1 gn1Var = (gn1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (gn1Var != null) {
                    gn1Var.run();
                    return;
                }
                return;
            case 1:
                j66 j66Var = (j66) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (j66Var != null) {
                    j66Var.run();
                    return;
                }
                return;
            case 2:
                ((gj7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
            default:
                d7f d7fVar = (d7f) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = d7fVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                wv4 wv4Var = d7fVar.c;
                String str2 = d7fVar.d;
                c0 c0Var = new c0(wv4Var, i3, (byte) 1);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = str2;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new b95(c0Var, (byte) 2));
                return;
        }
    }

    public wg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public wg(boolean[] zArr, d7f d7fVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = d7fVar;
        this.b = i;
    }
}
