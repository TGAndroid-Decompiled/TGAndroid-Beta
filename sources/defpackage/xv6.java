package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class xv6 extends pv6 {
    public static xr3 b0;
    public static xr3 c0;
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
    public wv6 Z;
    public ArrayList a0;

    public xv6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final xv6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        xv6 xv6Var = new xv6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        xv6Var.K = this.K;
        xv6Var.L = this.L;
        xv6Var.M = this.M;
        xv6Var.N = this.N;
        xv6Var.R = this.R;
        xv6Var.S = this.S;
        xv6Var.T = this.T;
        xv6Var.U = this.U;
        xv6Var.O = this.O;
        xv6Var.a = this.a;
        xv6Var.c = this.c;
        xv6Var.h = this.h;
        xv6Var.i = this.i;
        xv6Var.j = this.j;
        xv6Var.k = this.k;
        xv6Var.l = this.l;
        xv6Var.n = this.n;
        xv6Var.o = this.o;
        xv6Var.p = this.p;
        xv6Var.q = this.q;
        xv6Var.r = this.r;
        xv6Var.s = this.s;
        xv6Var.t = this.t;
        xv6Var.u = this.u;
        xv6Var.v = this.v;
        xv6Var.w = this.w;
        xv6Var.m = this.m;
        xv6Var.x = this.x;
        xv6Var.A = this.A;
        xv6Var.g = this.g;
        xv6Var.z = this.z;
        xv6Var.M = this.M;
        xv6Var.N = this.N;
        xv6Var.V = this.V;
        xv6Var.W = this.W;
        xv6Var.m = this.m;
        xv6Var.P = this.P;
        return xv6Var;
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
            return !hqa.f1;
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
                wv6 wv6Var = this.Z;
                if (wv6Var != null) {
                    b0.cancelRunnable(wv6Var);
                    this.Z = null;
                }
                xr3 xr3Var = c0;
                if (xr3Var == null) {
                    xr3Var = new xr3("livePhotoUrgentQueue", true);
                    c0 = xr3Var;
                }
                xr3Var.postRunnable(new wv6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            xr3 xr3Var2 = b0;
            if (xr3Var2 == null) {
                xr3Var2 = new xr3("livePhotoQueue", true);
                b0 = xr3Var2;
            }
            wv6 wv6Var2 = new wv6(this, (byte) 0);
            this.Z = wv6Var2;
            xr3Var2.postRunnable(wv6Var2);
        }
        return false;
    }

    public final void k() {
        wz0 wz0Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        dp7 dp7Var = null;
        try {
            wz0Var = wz0.b(new File(this.I));
        } catch (Exception e) {
            zf4.g(e, true);
            wz0Var = null;
        }
        if (wz0Var != null) {
            long j = wz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = wz0Var.b;
            }
        } else {
            try {
                String b = new u84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = ywd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | p88 unused) {
                        rtd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        gk9 gk9Var = (gk9) jj2Var.c;
                        dp7 dp7Var2 = null;
                        for (int i = 0; i < gk9Var.d; i++) {
                            dp7 dp7Var3 = (dp7) gk9Var.get(i);
                            String str = dp7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                dp7Var = dp7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                dp7Var2 = dp7Var3;
                            }
                        }
                        if (dp7Var != null && dp7Var2 != null && dp7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - dp7Var2.c;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        nu9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public xv6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
