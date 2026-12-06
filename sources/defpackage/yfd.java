package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class yfd extends ffd {
    public final orb b;
    public final TaskCompletionSource c;
    public final grf d;

    public yfd(int i, orb orbVar, TaskCompletionSource taskCompletionSource, grf grfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = orbVar;
        this.d = grfVar;
        if (i == 2 && orbVar.b) {
            eg6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = kzd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = c6e.a(i2);
                    }
                    a = new y40(str);
                    break;
                } else {
                    if (str == null) {
                        str = c6e.a(i2);
                    }
                    a = new y40(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override
    public final void c(bec becVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) becVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new cxa(becVar, taskCompletionSource));
    }

    @Override
    public final void d(xed xedVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(xedVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(agd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final eb4[] f(xed xedVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(xed xedVar) {
        return this.b.b;
    }

    @Override
    public final int h(xed xedVar) {
        return this.b.c;
    }
}
