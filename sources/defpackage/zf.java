package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zf implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public zf(int i, int[] iArr, rj5 rj5Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = rj5Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        int[] iArr;
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                on1 on1Var = (on1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (on1Var != null) {
                    on1Var.run();
                    return;
                }
                return;
            case 1:
                rj5 rj5Var = (rj5) obj;
                String str = LaunchActivity.D1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (rj5Var != null) {
                    rj5Var.run();
                    return;
                }
                return;
            default:
                ((lj7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
        }
    }

    public zf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
