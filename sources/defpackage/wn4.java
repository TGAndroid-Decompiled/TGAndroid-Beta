package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class wn4 implements c43 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final vm6 c;
    public final int d;
    public final Runnable[] e;

    public wn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, vm6 vm6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = vm6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void onResult(Object obj) {
        t05 t05Var = (t05) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) t05Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                ?? tLMethod = new TLMethod();
                tLMethod.google_token = string;
                int i = this.d;
                dv2 dv2Var = new dv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = dv2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }

    @Override
    public final void r(Object obj) {
        q05 q05Var = (q05) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = q05Var instanceof cv7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(q05Var instanceof n05) && !(q05Var instanceof r05)) {
            taskCompletionSource.trySetException(q05Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }
}
