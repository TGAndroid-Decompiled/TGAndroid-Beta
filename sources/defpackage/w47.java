package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class w47 implements Runnable {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public w47(gr2 gr2Var, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        this.b = gr2Var;
        this.c = cancellationToken;
        this.d = cancellationTokenSource;
        this.e = callable;
        this.f = taskCompletionSource;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj3;
                String str = (String) obj4;
                d57 d57Var = (d57) obj;
                if (d57Var.C0 == this) {
                    d57Var.C0 = null;
                    s8d s8dVar = d57Var.A0;
                    if (s8dVar == null && !d57Var.z0) {
                        d57Var.u0 = str;
                        TLObject g2 = gg7Var.g2(str);
                        if (g2 instanceof s8d) {
                            d57Var.R((s8d) g2);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = d57Var.u0;
                        d57Var.x0 = ConnectionsManager.getInstance(d57Var.f).sendRequest(tLMethod, new gv0((Object) this, str, (Object) gg7Var, (Object) ((wi7) obj2), (byte) 9));
                        return;
                    } else if (!d57Var.z0) {
                        d57Var.T(true, s8dVar, (String) obj5, "");
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                gr2 gr2Var = (gr2) obj5;
                CancellationToken cancellationToken = (CancellationToken) obj4;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj3;
                Callable callable = (Callable) obj2;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                AtomicBoolean atomicBoolean = (AtomicBoolean) gr2Var.c;
                try {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            gr2Var.h();
                            atomicBoolean.set(true);
                        }
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        }
                        Object call = callable.call();
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        } else {
                            taskCompletionSource.setResult(call);
                            return;
                        }
                    } catch (RuntimeException e) {
                        throw new yj7("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    } else {
                        taskCompletionSource.setException(e2);
                        return;
                    }
                }
        }
    }

    public w47(d57 d57Var, String str, String str2, gg7 gg7Var, wi7 wi7Var) {
        this.f = d57Var;
        this.b = str;
        this.c = str2;
        this.d = gg7Var;
        this.e = wi7Var;
    }
}
