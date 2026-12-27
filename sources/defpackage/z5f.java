package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class z5f {
    public final b7b a;
    public final ai9 b;
    public final ira c;
    public final mq4 d;
    public final zu8 e;
    public final zu8 f;
    public vv6 h;
    public e6f i;
    public pm9 j;
    public vaf k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public d6f s;
    public d6f t;
    public kn8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public z5f(boolean z, String str, String str2, String str3, b7b b7bVar) {
        this.a = b7bVar;
        ai9 ai9Var = new ai9((byte) 6);
        ai9Var.c = 1;
        ai9Var.b = 1;
        this.b = ai9Var;
        this.c = new ira(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new x63(this, "PingSender", new ceh((byte) 16));
        this.f = new x63(this, "PongSender", new ceh((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            mq4 mq4Var = this.d;
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        an.h3(new zk7(qf5Var, (z5f) mq4Var.b, qf5Var.a, qf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        b7b b7bVar;
        synchronized (this.b) {
            ai9 ai9Var = this.b;
            if (ai9Var.b == 1) {
                ai9Var.b = 2;
            } else {
                throw new a6f(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            b7b b7bVar2 = this.a;
            try {
                b7bVar2.a();
                h(b7bVar2.g);
                ArrayList arrayList = this.l;
                kn8 kn8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        b6f b6fVar = (b6f) obj;
                        if (b6fVar instanceof kn8) {
                            kn8Var = (kn8) b6fVar;
                            break;
                        }
                    }
                }
                this.u = kn8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (a6f e) {
                Socket socket = b7bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (a6f e2) {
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
            int F = g19.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                ai9 ai9Var = this.b;
                ai9Var.b = 4;
                if (ai9Var.c == 1) {
                    ai9Var.c = 3;
                }
                g(d6f.a(1000, null));
                this.d.e();
                j();
                return;
            }
            hx2 hx2Var = new hx2("FinishThread", this, 4, (byte) 1);
            mq4 mq4Var = hx2Var.a.d;
            if (mq4Var != null) {
                ArrayList arrayList = (ArrayList) mq4Var.q();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qf5 qf5Var = (qf5) obj;
                    try {
                        try {
                            qf5Var.getClass();
                        } catch (Throwable unused) {
                            qf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            hx2Var.start();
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
        mq4 mq4Var = this.d;
        d6f d6fVar = this.s;
        d6f d6fVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) mq4Var.q();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.a((z5f) mq4Var.b, d6fVar, d6fVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                qf5Var.getClass();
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
        zu8 zu8Var = this.e;
        synchronized (zu8Var) {
        }
        zu8Var.e();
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

    public final void g(d6f d6fVar) {
        if (d6fVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                vaf vafVar = this.k;
                if (vafVar == null) {
                    return;
                }
                vafVar.e(d6fVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5f.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        pm9 pm9Var = new pm9(this);
        vaf vafVar = new vaf(this);
        synchronized (this.g) {
            this.j = pm9Var;
            this.k = vafVar;
        }
        mq4 mq4Var = pm9Var.a.d;
        int i = 0;
        if (mq4Var != null) {
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        mq4 mq4Var2 = vafVar.a.d;
        if (mq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) mq4Var2.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                qf5 qf5Var2 = (qf5) obj2;
                try {
                    try {
                        qf5Var2.getClass();
                    } catch (Throwable unused3) {
                        qf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        pm9Var.start();
        vafVar.start();
    }

    public final void j() {
        pm9 pm9Var;
        vaf vafVar;
        synchronized (this.g) {
            pm9Var = this.j;
            vafVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (pm9Var != null) {
            pm9Var.h();
        }
        if (vafVar != null) {
            vafVar.f();
        }
    }
}
