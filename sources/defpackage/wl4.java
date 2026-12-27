package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class wl4 implements Runnable {
    public final byte a;
    public final am4 b;

    public wl4(am4 am4Var, byte b) {
        this.a = b;
        this.b = am4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        am4 am4Var = this.b;
        switch (b) {
            case 0:
                am4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                am4Var.i = a.p();
                if (a41.a) {
                    mk4.b("start upload on slow network = " + am4Var.i);
                }
                if (!am4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    am4Var.d();
                    i++;
                }
                am4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = am4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(am4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                am4Var.q.clear();
                return;
            default:
                am4Var.e();
                return;
        }
    }
}
