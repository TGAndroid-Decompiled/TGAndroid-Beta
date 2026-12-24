package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class xk1 implements ResultCallback {
    public final int a;
    public final yk1 b;

    public xk1(yk1 yk1Var, int i) {
        this.b = yk1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        j38.f(this.a).d(new h31(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
