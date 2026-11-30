package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class znd extends tfd {
    public final god c;

    public znd(god godVar) {
        super((byte) 1);
        this.c = godVar;
    }

    @Override
    public final void T(wr wrVar, String str, String str2, boolean z) {
        god godVar = this.c;
        godVar.u = wrVar;
        godVar.v = str;
        oif oifVar = new oif(new Status(0, null, null, null), wrVar, str, str2, z);
        synchronized (godVar.s) {
            TaskCompletionSource taskCompletionSource = godVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(oifVar);
            }
            godVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        god godVar = this.c;
        god.g(godVar, i);
        if (godVar.E != null) {
            god.k(godVar).post(new jnd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        god.g(this.c, i);
    }

    @Override
    public final void Y(ied iedVar) {
        god.k(this.c).post(new zt4(this, iedVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        god.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 1));
    }

    @Override
    public final void c0(ued uedVar) {
        god.k(this.c).post(new avd(this, uedVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        god.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        god.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        god.H.b("Receive (type=text, ns=%s) %s", str, str2);
        god.k(this.c).post(new xy1(this, str, str2, false, (byte) 6));
    }
}
