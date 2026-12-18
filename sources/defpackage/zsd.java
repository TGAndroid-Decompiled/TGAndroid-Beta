package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zsd extends jsd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public zsd(vj6 vj6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = vj6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new cp(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(iga igaVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(bsd bsdVar) {
        try {
            k(bsdVar);
        } catch (DeadObjectException e) {
            a(etd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(etd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final lf4[] f(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.b;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                if (nsdVar == null) {
                    return null;
                }
                return nsdVar.a.b;
        }
    }

    @Override
    public final boolean g(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.c;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                if (nsdVar != null && nsdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.d;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                if (nsdVar != null) {
                    return nsdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(bsd bsdVar) {
        switch (this.c) {
            case 0:
                nsd nsdVar = (nsd) this.d;
                osd osdVar = nsdVar.a;
                osdVar.e.a.accept(bsdVar.b, this.b);
                vj6 vj6Var = osdVar.a.b;
                if (vj6Var != null) {
                    bsdVar.f.put(vj6Var, nsdVar);
                    return;
                }
                return;
            default:
                nsd nsdVar2 = (nsd) bsdVar.f.remove((vj6) this.d);
                if (nsdVar2 != null) {
                    ((ep9) nsdVar2.b.c).b.accept(bsdVar.b, this.b);
                    nsdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public zsd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public zsd(nsd nsdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = nsdVar;
    }

    private final void i(iga igaVar, boolean z) {
    }

    private final void j(iga igaVar, boolean z) {
    }
}
