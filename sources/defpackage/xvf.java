package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class xvf extends emd {
    public final AtomicReference c;
    public final ai9 d;

    public xvf(owf owfVar) {
        super((byte) 1);
        this.c = new AtomicReference(owfVar);
        this.d = new ai9(owfVar.i, (byte) 3);
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owfVar.F = vsVar;
        owfVar.T = vsVar.a;
        owfVar.U = str2;
        owfVar.L = str;
        synchronized (owf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((owf) this.c.get()) == null) {
            return;
        }
        synchronized (owf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        owf owfVar = (owf) this.c.get();
        if (owfVar != null) {
            owfVar.T = null;
            owfVar.U = null;
            owfVar.D(i);
            if (owfVar.H != null) {
                this.d.post(new pg0(owfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owfVar.D(i);
    }

    @Override
    public final void Y(tkd tkdVar) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new l1e(owfVar, tkdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((owf) this.c.get()) == null) {
            return;
        }
        owf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(fld fldVar) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new l1e(owfVar, fldVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        owf owfVar = null;
        owf owfVar2 = (owf) this.c.getAndSet(null);
        if (owfVar2 != null) {
            owfVar2.R = -1;
            owfVar2.S = -1;
            owfVar2.F = null;
            owfVar2.L = null;
            owfVar2.P = 0.0d;
            owfVar2.E();
            owfVar2.M = false;
            owfVar2.Q = null;
            owfVar = owfVar2;
        }
        if (owfVar != null) {
            owf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = owfVar.C.get();
                jrd jrdVar = owfVar.k;
                jrdVar.sendMessage(jrdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owfVar.C(i, j);
    }

    @Override
    public final void g0() {
        owf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        owf owfVar = (owf) this.c.get();
        if (owfVar == null) {
            return;
        }
        owf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(owfVar, str, str2, false, (byte) 10));
    }
}
