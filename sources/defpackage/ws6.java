package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class ws6 extends ps6 {
    public static wq3 b0;
    public static wq3 c0;
    public int B;
    public final int C;
    public long D;
    public int E;
    public int F;
    public int G;
    public long H;
    public String I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public long N;
    public Boolean O;
    public long P;
    public int Q;
    public boolean R;
    public TLRPC.VideoSize S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public vs6 Z;
    public ArrayList a0;

    public ws6(int i, String str, int i2, boolean z, int i3, int i4) {
        this.Q = -1;
        this.B = 0;
        this.C = i;
        this.D = 0L;
        this.I = str;
        this.F = i3;
        this.G = i4;
        this.H = 0L;
        if (z) {
            this.E = i2;
        } else {
            this.J = i2;
        }
        this.b = z;
    }

    @Override
    public final String a() {
        return this.I;
    }

    @Override
    public final boolean d() {
        if (this.V) {
            return this.W;
        }
        synchronized (this) {
            if (!this.V) {
                if (!this.b) {
                    k();
                }
                this.V = true;
            }
        }
        return this.W;
    }

    @Override
    public final void e() {
        if (this.b && this.i != null) {
            new File(this.i).delete();
            this.i = null;
        }
        this.M = false;
        this.N = 0L;
        super.e();
    }

    public final ws6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ws6 ws6Var = new ws6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ws6Var.K = this.K;
        ws6Var.L = this.L;
        ws6Var.M = this.M;
        ws6Var.N = this.N;
        ws6Var.R = this.R;
        ws6Var.S = this.S;
        ws6Var.T = this.T;
        ws6Var.U = this.U;
        ws6Var.O = this.O;
        ws6Var.a = this.a;
        ws6Var.c = this.c;
        ws6Var.h = this.h;
        ws6Var.i = this.i;
        ws6Var.j = this.j;
        ws6Var.k = this.k;
        ws6Var.l = this.l;
        ws6Var.n = this.n;
        ws6Var.o = this.o;
        ws6Var.p = this.p;
        ws6Var.q = this.q;
        ws6Var.r = this.r;
        ws6Var.s = this.s;
        ws6Var.t = this.t;
        ws6Var.u = this.u;
        ws6Var.v = this.v;
        ws6Var.w = this.w;
        ws6Var.m = this.m;
        ws6Var.x = this.x;
        ws6Var.A = this.A;
        ws6Var.g = this.g;
        ws6Var.z = this.z;
        ws6Var.M = this.M;
        ws6Var.N = this.N;
        ws6Var.V = this.V;
        ws6Var.W = this.W;
        ws6Var.m = this.m;
        ws6Var.P = this.P;
        return ws6Var;
    }

    public final void g() {
        if (this.I != null) {
            try {
                new File(this.I).delete();
            } catch (Exception unused) {
            }
        }
        if (this.l != null) {
            try {
                new File(this.l).delete();
            } catch (Exception unused2) {
            }
        }
        if (this.j != null) {
            try {
                new File(this.j).delete();
            } catch (Exception unused3) {
            }
        }
        if (this.h != null) {
            try {
                new File(this.h).delete();
            } catch (Exception unused4) {
            }
        }
        if (this.i != null) {
            try {
                new File(this.i).delete();
            } catch (Exception unused5) {
            }
        }
        if (this.k != null) {
            try {
                new File(this.k).delete();
            } catch (Exception unused6) {
            }
        }
    }

    public final boolean h() {
        if (!this.V) {
            if (!this.b || this.X) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        Boolean bool = this.O;
        if (bool == null) {
            return !tla.d1;
        }
        return bool.booleanValue();
    }

    public final boolean j(Runnable runnable, boolean z) {
        if (h()) {
            return true;
        }
        if (runnable != null) {
            ArrayList arrayList = this.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a0 = arrayList;
            }
            if (!arrayList.contains(runnable)) {
                this.a0.add(runnable);
            }
        }
        if (z) {
            if (!this.Y) {
                this.Y = true;
                this.X = true;
                vs6 vs6Var = this.Z;
                if (vs6Var != null) {
                    b0.cancelRunnable(vs6Var);
                    this.Z = null;
                }
                wq3 wq3Var = c0;
                if (wq3Var == null) {
                    wq3Var = new wq3("livePhotoUrgentQueue", true);
                    c0 = wq3Var;
                }
                wq3Var.postRunnable(new vs6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            wq3 wq3Var2 = b0;
            if (wq3Var2 == null) {
                wq3Var2 = new wq3("livePhotoQueue", true);
                b0 = wq3Var2;
            }
            vs6 vs6Var2 = new vs6(this, (byte) 0);
            this.Z = vs6Var2;
            wq3Var2.postRunnable(vs6Var2);
        }
        return false;
    }

    public final void k() {
        qz0 qz0Var;
        oi2 oi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        zl7 zl7Var = null;
        try {
            qz0Var = qz0.b(new File(this.I));
        } catch (Exception e) {
            ef4.g(e, true);
            qz0Var = null;
        }
        if (qz0Var != null) {
            long j = qz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = qz0Var.b;
            }
        } else {
            try {
                String b = new z74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        oi2Var = vqd.a(b);
                    } catch (NumberFormatException | o48 | XmlPullParserException unused) {
                        qnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null) {
                        yf9 yf9Var = (yf9) oi2Var.c;
                        zl7 zl7Var2 = null;
                        for (int i = 0; i < yf9Var.d; i++) {
                            zl7 zl7Var3 = (zl7) yf9Var.get(i);
                            String str = zl7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                zl7Var = zl7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                zl7Var2 = zl7Var3;
                            }
                        }
                        if (zl7Var != null && zl7Var2 != null && zl7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - zl7Var2.c;
                                this.P = oi2Var.b;
                            } catch (Exception e2) {
                                ef4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ef4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        io9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public ws6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.Q = -1;
        this.B = i;
        this.C = i2;
        this.D = j;
        this.I = str;
        this.F = i5;
        this.G = i6;
        this.H = j2;
        this.E = i4;
        this.J = i3;
        this.b = z;
    }
}
