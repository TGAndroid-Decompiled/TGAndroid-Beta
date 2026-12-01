package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ycd extends icd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public ycd(cb6 cb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = cb6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new zn(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(mob mobVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(acd acdVar) {
        try {
            k(acdVar);
        } catch (DeadObjectException e) {
            a(ddd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(ddd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ga4[] f(acd acdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mcd) obj).a.b;
            default:
                mcd mcdVar = (mcd) acdVar.f.get((cb6) obj);
                if (mcdVar == null) {
                    return null;
                }
                return mcdVar.a.b;
        }
    }

    @Override
    public final boolean g(acd acdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mcd) obj).a.c;
            default:
                mcd mcdVar = (mcd) acdVar.f.get((cb6) obj);
                if (mcdVar != null && mcdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(acd acdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mcd) obj).a.d;
            default:
                mcd mcdVar = (mcd) acdVar.f.get((cb6) obj);
                if (mcdVar != null) {
                    return mcdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(acd acdVar) {
        switch (this.c) {
            case 0:
                mcd mcdVar = (mcd) this.d;
                ncd ncdVar = mcdVar.a;
                ncdVar.e.a.accept(acdVar.b, this.b);
                cb6 cb6Var = ncdVar.a.b;
                if (cb6Var != null) {
                    acdVar.f.put(cb6Var, mcdVar);
                    return;
                }
                return;
            default:
                mcd mcdVar2 = (mcd) acdVar.f.remove((cb6) this.d);
                if (mcdVar2 != null) {
                    ((wd9) mcdVar2.b.c).b.accept(acdVar.b, this.b);
                    mcdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public ycd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public ycd(mcd mcdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = mcdVar;
    }

    private final void i(mob mobVar, boolean z) {
    }

    private final void j(mob mobVar, boolean z) {
    }
}
