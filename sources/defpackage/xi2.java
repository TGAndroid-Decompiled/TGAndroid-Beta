package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class xi2 implements ResultCallback {
    public final oj2 a;
    public final cj2 b;

    public xi2(cj2 cj2Var, oj2 oj2Var) {
        this.b = cj2Var;
        this.a = oj2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        cj2 cj2Var = this.b;
        j38.f(cj2Var.a).d(new ke2(this, d, (byte) 9));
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
