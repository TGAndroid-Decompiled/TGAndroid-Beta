package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class x6d {
    public final dva a;
    public final e79 b;
    public final ofa c;
    public final bl4 d;
    public final rk8 e;
    public final rk8 f;
    public bn6 h;
    public c7d i;
    public tb9 j;
    public tbd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public b7d s;
    public b7d t;
    public bd8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x6d(boolean z, String str, String str2, String str3, dva dvaVar) {
        String str4;
        this.a = dvaVar;
        e79 e79Var = new e79((byte) 6);
        e79Var.c = 1;
        e79Var.b = 1;
        this.b = e79Var;
        ?? obj = new Object();
        obj.a = str;
        obj.b = str2;
        obj.c = str3;
        if (z) {
            str4 = "wss";
        } else {
            str4 = "ws";
        }
        URI.create(str4 + "://" + str2 + str3);
        this.c = obj;
        ?? obj2 = new Object();
        obj2.c = new ArrayList();
        obj2.a = true;
        obj2.b = this;
        this.d = obj2;
        this.e = new b43(this, "PingSender", new tj5((byte) 16));
        this.f = new b43(this, "PongSender", new tj5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            bl4 bl4Var = this.d;
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        pl.e3(new fc7(u75Var, (x6d) bl4Var.b, u75Var.a, u75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        dva dvaVar;
        synchronized (this.b) {
            e79 e79Var = this.b;
            if (e79Var.b == 1) {
                e79Var.b = 2;
            } else {
                throw new y6d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            dva dvaVar2 = this.a;
            try {
                dvaVar2.a();
                h(dvaVar2.g);
                ArrayList arrayList = this.l;
                bd8 bd8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z6d z6dVar = (z6d) obj;
                        if (z6dVar instanceof bd8) {
                            bd8Var = (bd8) z6dVar;
                            break;
                        }
                    }
                }
                this.u = bd8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (y6d e) {
                Socket socket = dvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y6d e2) {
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
            int F = xq8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                e79 e79Var = this.b;
                e79Var.b = 4;
                if (e79Var.c == 1) {
                    e79Var.c = 3;
                }
                g(b7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            mu2 mu2Var = new mu2("FinishThread", this, 4, (byte) 1);
            bl4 bl4Var = mu2Var.a.d;
            if (bl4Var != null) {
                ArrayList arrayList = (ArrayList) bl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    u75 u75Var = (u75) obj;
                    try {
                        try {
                            u75Var.getClass();
                        } catch (Throwable unused) {
                            u75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mu2Var.start();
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
        bl4 bl4Var = this.d;
        b7d b7dVar = this.s;
        b7d b7dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) bl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.a((x6d) bl4Var.b, b7dVar, b7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                u75Var.getClass();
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
        rk8 rk8Var = this.e;
        synchronized (rk8Var) {
        }
        rk8Var.e();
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

    public final void g(b7d b7dVar) {
        if (b7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                tbd tbdVar = this.k;
                if (tbdVar == null) {
                    return;
                }
                tbdVar.e(b7dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        tb9 tb9Var = new tb9(this);
        tbd tbdVar = new tbd(this);
        synchronized (this.g) {
            this.j = tb9Var;
            this.k = tbdVar;
        }
        bl4 bl4Var = tb9Var.a.d;
        int i = 0;
        if (bl4Var != null) {
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        bl4 bl4Var2 = tbdVar.a.d;
        if (bl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) bl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused3) {
                        u75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        tb9Var.start();
        tbdVar.start();
    }

    public final void j() {
        tb9 tb9Var;
        tbd tbdVar;
        synchronized (this.g) {
            tb9Var = this.j;
            tbdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (tb9Var != null) {
            tb9Var.h();
        }
        if (tbdVar != null) {
            tbdVar.f();
        }
    }
}
