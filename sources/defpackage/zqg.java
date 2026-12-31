package defpackage;

import android.util.Log;
public final class zqg implements Runnable {
    public final byte a;
    public final nrg b;

    public zqg(nrg nrgVar, byte b) {
        this.a = b;
        this.b = nrgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nrg nrgVar = this.b;
        switch (b) {
            case 0:
                ii6 ii6Var = nrg.i;
                Log.i(ii6Var.a, ii6Var.d("transfer with type = %d has timed out", Integer.valueOf(nrgVar.e)));
                nrgVar.b(101);
                return;
            default:
                y6g y6gVar = new y6g(nrgVar, (byte) 6);
                tda tdaVar = nrgVar.f;
                z6i.h(tdaVar);
                tdaVar.a(y6gVar);
                return;
        }
    }
}
