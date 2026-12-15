package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class x9d {
    public final qxa a;
    public final r99 b;
    public final cia c;
    public final wl4 d;
    public final bn8 e;
    public final bn8 f;
    public mp6 h;
    public cad i;
    public ge9 j;
    public qed k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public bad s;
    public bad t;
    public mf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x9d(boolean z, String str, String str2, String str3, qxa qxaVar) {
        this.a = qxaVar;
        r99 r99Var = new r99((byte) 6);
        r99Var.c = 1;
        r99Var.b = 1;
        this.b = r99Var;
        this.c = new cia(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new x43(this, "PingSender", new cm5((byte) 16));
        this.f = new x43(this, "PongSender", new cm5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            wl4 wl4Var = this.d;
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        bm.f3(new je7(aa5Var, (x9d) wl4Var.b, aa5Var.a, aa5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        qxa qxaVar;
        synchronized (this.b) {
            r99 r99Var = this.b;
            if (r99Var.b == 1) {
                r99Var.b = 2;
            } else {
                throw new y9d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            qxa qxaVar2 = this.a;
            try {
                qxaVar2.a();
                h(qxaVar2.g);
                ArrayList arrayList = this.l;
                mf8 mf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z9d z9dVar = (z9d) obj;
                        if (z9dVar instanceof mf8) {
                            mf8Var = (mf8) z9dVar;
                            break;
                        }
                    }
                }
                this.u = mf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (y9d e) {
                Socket socket = qxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y9d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.f();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = ft8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                r99 r99Var = this.b;
                r99Var.b = 4;
                if (r99Var.c == 1) {
                    r99Var.c = 3;
                }
                g(bad.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, 4, (byte) 1);
            wl4 wl4Var = gv2Var.a.d;
            if (wl4Var != null) {
                ArrayList arrayList = (ArrayList) wl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    aa5 aa5Var = (aa5) obj;
                    try {
                        try {
                            aa5Var.getClass();
                        } catch (Throwable unused) {
                            aa5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gv2Var.start();
        }
    }

    public final void d() {
        boolean z;
        this.e.g();
        this.f.g();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            this.b.b = 5;
        }
        this.d.f();
        wl4 wl4Var = this.d;
        bad badVar = this.s;
        bad badVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) wl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.a((x9d) wl4Var.b, badVar, badVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                aa5Var.getClass();
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.o = true;
            z = this.p;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        bn8 bn8Var = this.e;
        synchronized (bn8Var) {
        }
        bn8Var.e();
        this.f.f();
    }

    public final void finalize() {
        boolean z;
        synchronized (this.b) {
            z = true;
            if (this.b.b != 1) {
                z = false;
            }
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(bad badVar) {
        if (badVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                qed qedVar = this.k;
                if (qedVar == null) {
                    return;
                }
                qedVar.e(badVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        ge9 ge9Var = new ge9(this);
        qed qedVar = new qed(this);
        synchronized (this.g) {
            this.j = ge9Var;
            this.k = qedVar;
        }
        wl4 wl4Var = ge9Var.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wl4 wl4Var2 = qedVar.a.d;
        if (wl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused3) {
                        aa5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ge9Var.start();
        qedVar.start();
    }

    public final void j() {
        ge9 ge9Var;
        qed qedVar;
        synchronized (this.g) {
            ge9Var = this.j;
            qedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ge9Var != null) {
            ge9Var.h();
        }
        if (qedVar != null) {
            qedVar.f();
        }
    }
}
