package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class z8g extends g8g {
    public final uhe b;
    public final TaskCompletionSource c;
    public final ll2 d;

    public z8g(int i, uhe uheVar, TaskCompletionSource taskCompletionSource, ll2 ll2Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = uheVar;
        this.d = ll2Var;
        if (i == 2 && uheVar.b) {
            ej6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 14:
                a = rsg.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = nfh.a(i2);
                    }
                    a = new y50(str);
                    break;
                } else {
                    if (str == null) {
                        str = nfh.a(i2);
                    }
                    a = new y50(str);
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
    public final void c(uk9 uk9Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) uk9Var.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new ul9(uk9Var, taskCompletionSource));
    }

    @Override
    public final void d(y7g y7gVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(y7gVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(b9g.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final tc4[] f(y7g y7gVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(y7g y7gVar) {
        return this.b.b;
    }

    @Override
    public final int h(y7g y7gVar) {
        return this.b.c;
    }
}
