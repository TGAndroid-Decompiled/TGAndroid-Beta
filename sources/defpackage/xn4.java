package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class xn4 implements d43 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final dn6 c;
    public final int d;
    public final Runnable[] e;

    public xn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, dn6 dn6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = dn6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void onResult(Object obj) {
        u05 u05Var = (u05) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) u05Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                ?? tLMethod = new TLMethod();
                tLMethod.google_token = string;
                int i = this.d;
                ev2 ev2Var = new ev2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = ev2Var;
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
        r05 r05Var = (r05) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = r05Var instanceof iw7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(r05Var instanceof o05) && !(r05Var instanceof s05)) {
            taskCompletionSource.trySetException(r05Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }
}
