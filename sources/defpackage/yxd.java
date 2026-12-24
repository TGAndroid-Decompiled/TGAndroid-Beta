package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class yxd extends qpd {
    public final fyd c;

    public yxd(fyd fydVar) {
        super((byte) 1);
        this.c = fydVar;
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        fyd fydVar = this.c;
        fydVar.u = vsVar;
        fydVar.v = str;
        ksf ksfVar = new ksf(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (fydVar.s) {
            TaskCompletionSource taskCompletionSource = fydVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(ksfVar);
            }
            fydVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        fyd fydVar = this.c;
        fyd.g(fydVar, i);
        if (fydVar.E != null) {
            fyd.k(fydVar).post(new ixd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        fyd.g(this.c, i);
    }

    @Override
    public final void Y(fod fodVar) {
        fyd.k(this.c).post(new dx4(this, fodVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        fyd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 1));
    }

    @Override
    public final void c0(rod rodVar) {
        fyd.k(this.c).post(new y4e(this, rodVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        fyd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        fyd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        fyd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        fyd.k(this.c).post(new uz1(this, str, str2, false, (byte) 5));
    }
}
