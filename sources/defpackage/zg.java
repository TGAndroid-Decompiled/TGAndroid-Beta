package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zg implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public zg(int i, int[] iArr, hc6 hc6Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = hc6Var;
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
                ro1 ro1Var = (ro1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (ro1Var != null) {
                    ro1Var.run();
                    return;
                }
                return;
            case 1:
                hc6 hc6Var = (hc6) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (hc6Var != null) {
                    hc6Var.run();
                    return;
                }
                return;
            case 2:
                ((kq7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
            default:
                rge rgeVar = (rge) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = rgeVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                wz4 wz4Var = rgeVar.c;
                String str2 = rgeVar.d;
                c0 c0Var = new c0(wz4Var, i3, (byte) 1);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = str2;
                tLMethod.collectible = tLObject;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new ed5(c0Var, (byte) 2));
                return;
        }
    }

    public zg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public zg(boolean[] zArr, rge rgeVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = rgeVar;
        this.b = i;
    }
}
