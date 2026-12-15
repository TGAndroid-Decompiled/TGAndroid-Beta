package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class zvf extends gmd {
    public final AtomicReference c;
    public final bi9 d;

    public zvf(qwf qwfVar) {
        super((byte) 1);
        this.c = new AtomicReference(qwfVar);
        this.d = new bi9(qwfVar.i, (byte) 3);
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwfVar.F = vsVar;
        qwfVar.T = vsVar.a;
        qwfVar.U = str2;
        qwfVar.L = str;
        synchronized (qwf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((qwf) this.c.get()) == null) {
            return;
        }
        synchronized (qwf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar != null) {
            qwfVar.T = null;
            qwfVar.U = null;
            qwfVar.D(i);
            if (qwfVar.H != null) {
                this.d.post(new pg0(qwfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwfVar.D(i);
    }

    @Override
    public final void Y(vkd vkdVar) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new n1e(qwfVar, vkdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((qwf) this.c.get()) == null) {
            return;
        }
        qwf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(hld hldVar) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new n1e(qwfVar, hldVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        qwf qwfVar = null;
        qwf qwfVar2 = (qwf) this.c.getAndSet(null);
        if (qwfVar2 != null) {
            qwfVar2.R = -1;
            qwfVar2.S = -1;
            qwfVar2.F = null;
            qwfVar2.L = null;
            qwfVar2.P = 0.0d;
            qwfVar2.E();
            qwfVar2.M = false;
            qwfVar2.Q = null;
            qwfVar = qwfVar2;
        }
        if (qwfVar != null) {
            qwf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = qwfVar.C.get();
                lrd lrdVar = qwfVar.k;
                lrdVar.sendMessage(lrdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwfVar.C(i, j);
    }

    @Override
    public final void g0() {
        qwf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        qwf qwfVar = (qwf) this.c.get();
        if (qwfVar == null) {
            return;
        }
        qwf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(qwfVar, str, str2, false, (byte) 10));
    }
}
