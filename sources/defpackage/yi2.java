package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class yi2 implements ResultCallback {
    public final oj2 a;
    public final cj2 b;

    public yi2(cj2 cj2Var, oj2 oj2Var) {
        this.b = cj2Var;
        this.a = oj2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        oj2 oj2Var = this.a;
        if (oj2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = oj2Var.d(i | 5);
        cj2 cj2Var = this.b;
        j38.f(cj2Var.a).d(new ke2(this, d, (byte) 10));
        cj2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
