package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class ycd extends hdd {
    public final ug0 b;

    public ycd(int i, ug0 ug0Var) {
        super(i);
        this.b = ug0Var;
    }

    @Override
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, rw6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(qob qobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ug0 ug0Var = this.b;
        ((Map) qobVar.b).put(ug0Var, valueOf);
        ug0Var.b(new wdd(qobVar, ug0Var));
    }

    @Override
    public final void d(ecd ecdVar) {
        try {
            ug0 ug0Var = this.b;
            try {
                try {
                    ug0Var.n(ecdVar.b);
                } catch (DeadObjectException e) {
                    ug0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ug0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
