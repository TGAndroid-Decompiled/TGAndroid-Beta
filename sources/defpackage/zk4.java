package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class zk4 implements Runnable {
    public final byte a;
    public final dl4 b;

    public zk4(dl4 dl4Var, byte b) {
        this.a = b;
        this.b = dl4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        dl4 dl4Var = this.b;
        switch (b) {
            case 0:
                dl4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                dl4Var.i = a.p();
                if (g31.a) {
                    pj4.b("start upload on slow network = " + dl4Var.i);
                }
                if (!dl4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    dl4Var.d();
                    i++;
                }
                dl4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = dl4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(dl4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                dl4Var.q.clear();
                return;
            default:
                dl4Var.e();
                return;
        }
    }
}
