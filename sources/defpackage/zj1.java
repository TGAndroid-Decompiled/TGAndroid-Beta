package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class zj1 implements ResultCallback {
    public final int a;
    public final ak1 b;

    public zj1(ak1 ak1Var, int i) {
        this.b = ak1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        v18.f(this.a).d(new m21(this, (List) obj, (byte) 26));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
