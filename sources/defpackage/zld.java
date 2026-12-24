package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class zld extends gld {
    public final lwb b;
    public final TaskCompletionSource c;
    public final gxf d;

    public zld(int i, lwb lwbVar, TaskCompletionSource taskCompletionSource, gxf gxfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = lwbVar;
        this.d = gxfVar;
        if (i == 2 && lwbVar.b) {
            vi6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = l5e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = kbe.a(i2);
                    }
                    a = new e50(str);
                    break;
                } else {
                    if (str == null) {
                        str = kbe.a(i2);
                    }
                    a = new e50(str);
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
    public final void c(zob zobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) zobVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new awb(zobVar, taskCompletionSource));
    }

    @Override
    public final void d(ykd ykdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(ykdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(bmd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final vb4[] f(ykd ykdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(ykd ykdVar) {
        return this.b.b;
    }

    @Override
    public final int h(ykd ykdVar) {
        return this.b.c;
    }
}
