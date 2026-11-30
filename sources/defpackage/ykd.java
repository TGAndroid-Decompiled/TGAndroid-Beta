package defpackage;

import android.util.Log;
public final class ykd implements Runnable {
    public final byte a;
    public final mld b;

    public ykd(mld mldVar, byte b) {
        this.a = b;
        this.b = mldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mld mldVar = this.b;
        switch (b) {
            case 0:
                mf6 mf6Var = mld.i;
                Log.i(mf6Var.a, mf6Var.d("transfer with type = %d has timed out", Integer.valueOf(mldVar.e)));
                mldVar.b(101);
                return;
            default:
                gh9 gh9Var = new gh9(mldVar, (byte) 26);
                oca ocaVar = mldVar.f;
                vye.h(ocaVar);
                ocaVar.a(gh9Var);
                return;
        }
    }
}
