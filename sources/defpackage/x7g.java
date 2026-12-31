package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class x7g {
    public final cra a;
    public final n59 b;
    public final sca c;
    public final gk4 d;
    public final nj8 e;
    public final nj8 f;
    public rm6 h;
    public c8g i;
    public v99 j;
    public pcg k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public b8g s;
    public b8g t;
    public cc8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x7g(boolean z, String str, String str2, String str3, cra craVar) {
        this.a = craVar;
        n59 n59Var = new n59((byte) 6);
        n59Var.c = 1;
        n59Var.b = 1;
        this.b = n59Var;
        this.c = new sca(str, str2, str3, z);
        this.d = new gk4(this);
        this.e = new m23(this, "PingSender", new jri((byte) 16));
        this.f = new m23(this, "PongSender", new jri((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            gk4 gk4Var = this.d;
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        pm.h3(new bb7(u85Var, (x7g) gk4Var.c, u85Var.a, u85Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        cra craVar;
        synchronized (this.b) {
            n59 n59Var = this.b;
            if (n59Var.b == 1) {
                n59Var.b = 2;
            } else {
                throw new y7g(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.h();
        try {
            cra craVar2 = this.a;
            try {
                craVar2.a();
                h(craVar2.g);
                ArrayList arrayList = this.l;
                cc8 cc8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z7g z7gVar = (z7g) obj;
                        if (z7gVar instanceof cc8) {
                            cc8Var = (cc8) z7gVar;
                            break;
                        }
                    }
                }
                this.u = cc8Var;
                this.b.b = 3;
                this.d.h();
                i();
            } catch (y7g e) {
                Socket socket = craVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y7g e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.h();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = qp8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                n59 n59Var = this.b;
                n59Var.b = 4;
                if (n59Var.c == 1) {
                    n59Var.c = 3;
                }
                g(b8g.a(1000, null));
                this.d.h();
                j();
                return;
            }
            at2 at2Var = new at2("FinishThread", this, 4, (byte) 1);
            gk4 gk4Var = at2Var.a.d;
            if (gk4Var != null) {
                ArrayList arrayList = (ArrayList) gk4Var.v();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    u85 u85Var = (u85) obj;
                    try {
                        try {
                            u85Var.getClass();
                        } catch (Throwable unused) {
                            u85Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            at2Var.start();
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
        this.d.h();
        gk4 gk4Var = this.d;
        b8g b8gVar = this.s;
        b8g b8gVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) gk4Var.v();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.a((x7g) gk4Var.c, b8gVar, b8gVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                u85Var.getClass();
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
        nj8 nj8Var = this.e;
        synchronized (nj8Var) {
        }
        nj8Var.e();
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

    public final void g(b8g b8gVar) {
        if (b8gVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                pcg pcgVar = this.k;
                if (pcgVar == null) {
                    return;
                }
                pcgVar.e(b8gVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7g.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        v99 v99Var = new v99(this);
        pcg pcgVar = new pcg(this);
        synchronized (this.g) {
            this.j = v99Var;
            this.k = pcgVar;
        }
        gk4 gk4Var = v99Var.a.d;
        int i = 0;
        if (gk4Var != null) {
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        gk4 gk4Var2 = pcgVar.a.d;
        if (gk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) gk4Var2.v();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused3) {
                        u85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        v99Var.start();
        pcgVar.start();
    }

    public final void j() {
        v99 v99Var;
        pcg pcgVar;
        synchronized (this.g) {
            v99Var = this.j;
            pcgVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (v99Var != null) {
            v99Var.h();
        }
        if (pcgVar != null) {
            pcgVar.f();
        }
    }
}
