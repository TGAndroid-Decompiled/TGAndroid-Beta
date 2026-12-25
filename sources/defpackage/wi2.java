package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class wi2 implements ResultCallback {
    public final mj2 a;
    public final aj2 b;

    public wi2(aj2 aj2Var, mj2 mj2Var) {
        this.b = aj2Var;
        this.a = mj2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        mj2 mj2Var = this.a;
        if (mj2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = mj2Var.d(i | 5);
        aj2 aj2Var = this.b;
        v28.f(aj2Var.a).d(new je2(this, d, (byte) 10));
        aj2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
