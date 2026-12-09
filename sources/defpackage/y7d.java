package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class y7d {
    public final hwa a;
    public final t89 b;
    public final uga c;
    public final hl4 d;
    public final fm8 e;
    public final fm8 f;
    public mo6 h;
    public d8d i;
    public hd9 j;
    public scd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public c8d s;
    public c8d t;
    public ne8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public y7d(boolean z, String str, String str2, String str3, hwa hwaVar) {
        this.a = hwaVar;
        t89 t89Var = new t89((byte) 6);
        t89Var.c = 1;
        t89Var.b = 1;
        this.b = t89Var;
        this.c = new uga(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new m43(this, "PingSender", new dl5((byte) 16));
        this.f = new m43(this, "PongSender", new dl5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            hl4 hl4Var = this.d;
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        bm.f3(new sd7(f95Var, (y7d) hl4Var.b, f95Var.a, f95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        hwa hwaVar;
        synchronized (this.b) {
            t89 t89Var = this.b;
            if (t89Var.b == 1) {
                t89Var.b = 2;
            } else {
                throw new z7d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            hwa hwaVar2 = this.a;
            try {
                hwaVar2.a();
                h(hwaVar2.g);
                ArrayList arrayList = this.l;
                ne8 ne8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a8d a8dVar = (a8d) obj;
                        if (a8dVar instanceof ne8) {
                            ne8Var = (ne8) a8dVar;
                            break;
                        }
                    }
                }
                this.u = ne8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (z7d e) {
                Socket socket = hwaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (z7d e2) {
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
            int F = js8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                t89 t89Var = this.b;
                t89Var.b = 4;
                if (t89Var.c == 1) {
                    t89Var.c = 3;
                }
                g(c8d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            vu2 vu2Var = new vu2("FinishThread", this, 4, (byte) 1);
            hl4 hl4Var = vu2Var.a.d;
            if (hl4Var != null) {
                ArrayList arrayList = (ArrayList) hl4Var.s();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f95 f95Var = (f95) obj;
                    try {
                        try {
                            f95Var.getClass();
                        } catch (Throwable unused) {
                            f95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            vu2Var.start();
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
        hl4 hl4Var = this.d;
        c8d c8dVar = this.s;
        c8d c8dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) hl4Var.s();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.a((y7d) hl4Var.b, c8dVar, c8dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                f95Var.getClass();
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
        fm8 fm8Var = this.e;
        synchronized (fm8Var) {
        }
        fm8Var.e();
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

    public final void g(c8d c8dVar) {
        if (c8dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                scd scdVar = this.k;
                if (scdVar == null) {
                    return;
                }
                scdVar.e(c8dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        hd9 hd9Var = new hd9(this);
        scd scdVar = new scd(this);
        synchronized (this.g) {
            this.j = hd9Var;
            this.k = scdVar;
        }
        hl4 hl4Var = hd9Var.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        hl4 hl4Var2 = scdVar.a.d;
        if (hl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var2.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused3) {
                        f95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        hd9Var.start();
        scdVar.start();
    }

    public final void j() {
        hd9 hd9Var;
        scd scdVar;
        synchronized (this.g) {
            hd9Var = this.j;
            scdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (hd9Var != null) {
            hd9Var.h();
        }
        if (scdVar != null) {
            scdVar.f();
        }
    }
}
