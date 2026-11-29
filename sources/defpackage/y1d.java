package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class y1d {
    public final tqa a;
    public final b39 b;
    public final nba c;
    public final bj4 d;
    public final pg8 e;
    public final pg8 f;
    public pk6 h;
    public d2d i;
    public r79 j;
    public w6d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public c2d s;
    public c2d t;
    public c98 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public y1d(boolean z, String str, String str2, String str3, tqa tqaVar) {
        String str4;
        this.a = tqaVar;
        b39 b39Var = new b39((byte) 6);
        b39Var.c = 1;
        b39Var.b = 1;
        this.b = b39Var;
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
        this.e = new k33(this, "PingSender", new jh5((byte) 16));
        this.f = new k33(this, "PongSender", new jh5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            bj4 bj4Var = this.d;
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        hm.c3(new u97(l55Var, (y1d) bj4Var.b, l55Var.a, l55Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        tqa tqaVar;
        synchronized (this.b) {
            b39 b39Var = this.b;
            if (b39Var.b == 1) {
                b39Var.b = 2;
            } else {
                throw new z1d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            tqa tqaVar2 = this.a;
            try {
                tqaVar2.a();
                h(tqaVar2.g);
                ArrayList arrayList = this.l;
                c98 c98Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a2d a2dVar = (a2d) obj;
                        if (a2dVar instanceof c98) {
                            c98Var = (c98) a2dVar;
                            break;
                        }
                    }
                }
                this.u = c98Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (z1d e) {
                Socket socket = tqaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (z1d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.e();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = um8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                b39 b39Var = this.b;
                b39Var.b = 4;
                if (b39Var.c == 1) {
                    b39Var.c = 3;
                }
                g(c2d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            wt2 wt2Var = new wt2("FinishThread", this, 4, (byte) 1);
            bj4 bj4Var = wt2Var.a.d;
            if (bj4Var != null) {
                ArrayList arrayList = (ArrayList) bj4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l55 l55Var = (l55) obj;
                    try {
                        try {
                            l55Var.getClass();
                        } catch (Throwable unused) {
                            l55Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            wt2Var.start();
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
        this.d.e();
        bj4 bj4Var = this.d;
        c2d c2dVar = this.s;
        c2d c2dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) bj4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.a((y1d) bj4Var.b, c2dVar, c2dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                l55Var.getClass();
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
        pg8 pg8Var = this.e;
        synchronized (pg8Var) {
        }
        pg8Var.e();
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

    public final void g(c2d c2dVar) {
        if (c2dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                w6d w6dVar = this.k;
                if (w6dVar == null) {
                    return;
                }
                w6dVar.e(c2dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        r79 r79Var = new r79(this);
        w6d w6dVar = new w6d(this);
        synchronized (this.g) {
            this.j = r79Var;
            this.k = w6dVar;
        }
        bj4 bj4Var = r79Var.a.d;
        int i = 0;
        if (bj4Var != null) {
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        bj4 bj4Var2 = w6dVar.a.d;
        if (bj4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) bj4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused3) {
                        l55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        r79Var.start();
        w6dVar.start();
    }

    public final void j() {
        r79 r79Var;
        w6d w6dVar;
        synchronized (this.g) {
            r79Var = this.j;
            w6dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (r79Var != null) {
            r79Var.h();
        }
        if (w6dVar != null) {
            w6dVar.f();
        }
    }
}
