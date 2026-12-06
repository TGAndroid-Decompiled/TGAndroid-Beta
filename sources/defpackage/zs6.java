package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class zs6 implements vm8 {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public zs6(m27 m27Var, in8 in8Var) {
        this.b = new WeakReference(m27Var);
        this.c = new WeakReference(in8Var);
    }

    @Override
    public final void A(int i, wm8 wm8Var, wm8 wm8Var2) {
        u9c u9cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                at6 at6Var = (at6) obj;
                if (i == 1) {
                    long j = at6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        at6Var.c(j, wm8Var.f);
                    }
                    if (((x84) this.b).g()) {
                        j2 = wm8Var2.f;
                    }
                    at6Var.c = j2;
                    ul.r(at6Var.e);
                    return;
                }
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) obj).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i2 = en8Var.b;
                        iha ihaVar = en8Var.c;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j3 = en8Var.C;
                        long j4 = en8Var.D;
                        long j5 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar2 = en8Var.G;
                        try {
                            if (!uzbVar.p()) {
                                u9cVar = u9cVar2;
                                if (ihaVar.a.b >= uzbVar.o()) {
                                    z = false;
                                    u4f.p(z);
                                    a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j3, j4, j5, x9cVar, u9cVar);
                                    a.c.a(true, true);
                                    e37 e37Var = (e37) a.h.l.e;
                                    m27 m27Var = e37Var.j;
                                    m27Var.t();
                                    e37Var.q0(m27Var.t);
                                    return;
                                }
                            } else {
                                u9cVar = u9cVar2;
                            }
                            e37 e37Var2 = (e37) a.h.l.e;
                            m27 m27Var2 = e37Var2.j;
                            m27Var2.t();
                            e37Var2.q0(m27Var2.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        u4f.p(z);
                        a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j3, j4, j5, x9cVar, u9cVar);
                        a.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void B(by6 by6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var2 = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var2, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(by6 by6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    en8 en8Var = a.s;
                    j84 j84Var = en8Var.a;
                    int i = en8Var.b;
                    iha ihaVar = en8Var.c;
                    wm8 wm8Var = en8Var.d;
                    wm8 wm8Var2 = en8Var.e;
                    int i2 = en8Var.f;
                    im8 im8Var = en8Var.g;
                    int i3 = en8Var.h;
                    boolean z2 = en8Var.i;
                    uzb uzbVar = en8Var.j;
                    int i4 = en8Var.k;
                    foc focVar = en8Var.l;
                    float f = en8Var.n;
                    float f2 = en8Var.o;
                    int i5 = en8Var.p;
                    t00 t00Var = en8Var.q;
                    q63 q63Var = en8Var.r;
                    bh3 bh3Var = en8Var.s;
                    int i6 = en8Var.t;
                    boolean z3 = en8Var.u;
                    boolean z4 = en8Var.v;
                    int i7 = en8Var.w;
                    boolean z5 = en8Var.x;
                    boolean z6 = en8Var.y;
                    int i8 = en8Var.z;
                    int i9 = en8Var.A;
                    by6 by6Var2 = en8Var.B;
                    long j = en8Var.C;
                    long j2 = en8Var.D;
                    long j3 = en8Var.E;
                    x9c x9cVar = en8Var.F;
                    u9c u9cVar = en8Var.G;
                    if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u4f.p(z);
                    a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(by6Var);
                        return;
                    } catch (RemoteException e) {
                        vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(uzb uzbVar, int i) {
        u9c u9cVar;
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    in8 in8Var = (in8) ((WeakReference) this.c).get();
                    if (in8Var != null) {
                        iha R0 = in8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            en8 en8Var = a.s;
                            j84 j84Var = en8Var.a;
                            int i2 = en8Var.b;
                            iha ihaVar = en8Var.c;
                            int i3 = en8Var.f;
                            im8 im8Var = en8Var.g;
                            int i4 = en8Var.h;
                            boolean z2 = en8Var.i;
                            uzb uzbVar2 = en8Var.j;
                            int i5 = en8Var.k;
                            foc focVar = en8Var.l;
                            by6 by6Var = en8Var.m;
                            float f = en8Var.n;
                            float f2 = en8Var.o;
                            int i6 = en8Var.p;
                            t00 t00Var = en8Var.q;
                            q63 q63Var = en8Var.r;
                            bh3 bh3Var = en8Var.s;
                            int i7 = en8Var.t;
                            boolean z3 = en8Var.u;
                            boolean z4 = en8Var.v;
                            int i8 = en8Var.w;
                            boolean z5 = en8Var.x;
                            boolean z6 = en8Var.y;
                            int i9 = en8Var.z;
                            int i10 = en8Var.A;
                            by6 by6Var2 = en8Var.B;
                            long j = en8Var.C;
                            long j2 = en8Var.D;
                            long j3 = en8Var.E;
                            x9c x9cVar = en8Var.F;
                            u9c u9cVar2 = en8Var.G;
                            wm8 wm8Var = en8Var.e;
                            wm8 wm8Var2 = R0.a;
                            if (!uzbVar2.p()) {
                                u9cVar = u9cVar2;
                                if (ihaVar.a.b >= uzbVar2.o()) {
                                    z = false;
                                    u4f.p(z);
                                    a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i3, im8Var, i4, z2, focVar, uzbVar2, i5, by6Var, f, f2, t00Var, i6, q63Var, bh3Var, i7, z3, z4, i8, i9, i10, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                                }
                            } else {
                                u9cVar = u9cVar2;
                            }
                            z = true;
                            u4f.p(z);
                            a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i3, im8Var, i4, z2, focVar, uzbVar2, i5, by6Var, f, f2, t00Var, i6, q63Var, bh3Var, i7, z3, z4, i8, i9, i10, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        }
                        a.s = a.s.c(uzbVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(uzbVar);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(j84 j84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(j84 j84Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(ig9 ig9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void J(im8 im8Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(tm8 tm8Var) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        a.f(tm8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(rk7 rk7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        a.d(new pm0(i, i2, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void P(boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                x84 x84Var = (x84) this.b;
                at6 at6Var = (at6) obj;
                pa6 pa6Var = at6Var.e;
                if (z) {
                    at6Var.c = x84Var.k();
                } else {
                    long k = x84Var.k();
                    long j = at6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        at6Var.c(j, k);
                    }
                    at6Var.c = -9223372036854775807L;
                }
                ul.r(pa6Var);
                if (!z) {
                    ul.f3(pa6Var, 60000L);
                    return;
                }
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) obj).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z3 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z4 = en8Var.u;
                        boolean z5 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j2 = en8Var.C;
                        long j3 = en8Var.D;
                        long j4 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u4f.p(z2);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z3, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z4, z5, i7, i8, i9, z, z6, by6Var2, j2, j3, j4, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final m27 a() {
        return (m27) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(foc focVar) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    en8 en8Var = a.s;
                    j84 j84Var = en8Var.a;
                    int i = en8Var.b;
                    iha ihaVar = en8Var.c;
                    wm8 wm8Var = en8Var.d;
                    wm8 wm8Var2 = en8Var.e;
                    int i2 = en8Var.f;
                    im8 im8Var = en8Var.g;
                    int i3 = en8Var.h;
                    boolean z2 = en8Var.i;
                    uzb uzbVar = en8Var.j;
                    int i4 = en8Var.k;
                    by6 by6Var = en8Var.m;
                    float f = en8Var.n;
                    float f2 = en8Var.o;
                    int i5 = en8Var.p;
                    t00 t00Var = en8Var.q;
                    q63 q63Var = en8Var.r;
                    bh3 bh3Var = en8Var.s;
                    int i6 = en8Var.t;
                    boolean z3 = en8Var.u;
                    boolean z4 = en8Var.v;
                    int i7 = en8Var.w;
                    boolean z5 = en8Var.x;
                    boolean z6 = en8Var.y;
                    int i8 = en8Var.z;
                    int i9 = en8Var.A;
                    by6 by6Var2 = en8Var.B;
                    long j = en8Var.C;
                    long j2 = en8Var.D;
                    long j3 = en8Var.E;
                    x9c x9cVar = en8Var.F;
                    u9c u9cVar = en8Var.G;
                    if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u4f.p(z);
                    a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        a.s = en8Var.b(en8Var.w, i, en8Var.v);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i2 = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i3 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i4 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i5 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i3, im8Var, i4, z2, focVar, uzbVar, i5, by6Var, f, f2, t00Var, i, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(um8 um8Var) {
        byte b = this.a;
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i2 = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i3 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i2, ihaVar, wm8Var, wm8Var2, i3, im8Var, i, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(t00 t00Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            m27Var.t.H().getClass();
                            ((u17) e37Var.p.b).a.setPlaybackToLocal(t00Var.b());
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(u9c u9cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(u9cVar);
                        a.c.a(true, true);
                        a.d(new eg6(u9cVar, (byte) 16));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z3 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z4 = en8Var.u;
                        boolean z5 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z6 = en8Var.x;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u4f.p(z2);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z3, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z4, z5, i7, i8, i9, z6, z, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    f27 f27Var = a.g.b;
                    ys5 M = f27Var.M();
                    for (int i = 0; i < M.size(); i++) {
                        l17 l17Var = (l17) M.get(i);
                        f27Var.E0();
                        uu2 uu2Var = (uu2) ((ht) f27Var.c).get(l17Var);
                        a.c(l17Var, new eg6((byte) 15));
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        a.s = en8Var.b(i, en8Var.z, z);
                        a.c.a(true, true);
                        try {
                            e37 e37Var = (e37) a.h.l.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(float f) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    en8 en8Var = a.s;
                    j84 j84Var = en8Var.a;
                    int i = en8Var.b;
                    iha ihaVar = en8Var.c;
                    wm8 wm8Var = en8Var.d;
                    wm8 wm8Var2 = en8Var.e;
                    int i2 = en8Var.f;
                    im8 im8Var = en8Var.g;
                    int i3 = en8Var.h;
                    boolean z2 = en8Var.i;
                    uzb uzbVar = en8Var.j;
                    int i4 = en8Var.k;
                    foc focVar = en8Var.l;
                    by6 by6Var = en8Var.m;
                    float f2 = en8Var.n;
                    int i5 = en8Var.p;
                    t00 t00Var = en8Var.q;
                    q63 q63Var = en8Var.r;
                    bh3 bh3Var = en8Var.s;
                    int i6 = en8Var.t;
                    boolean z3 = en8Var.u;
                    boolean z4 = en8Var.v;
                    int i7 = en8Var.w;
                    boolean z5 = en8Var.x;
                    boolean z6 = en8Var.y;
                    int i8 = en8Var.z;
                    int i9 = en8Var.A;
                    by6 by6Var2 = en8Var.B;
                    long j = en8Var.C;
                    long j2 = en8Var.D;
                    long j3 = en8Var.E;
                    x9c x9cVar = en8Var.F;
                    u9c u9cVar = en8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u4f.p(z);
                    a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, tx6 tx6Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(tx6Var);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    in8 in8Var = (in8) ((WeakReference) this.c).get();
                    if (in8Var != null) {
                        en8 en8Var = a.s;
                        j84 U = in8Var.U();
                        int i2 = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i3 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i4 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i5 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i6 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i7 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i8 = en8Var.w;
                        boolean z5 = en8Var.y;
                        int i9 = en8Var.z;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(U, i2, ihaVar, wm8Var, wm8Var2, i3, im8Var, i4, z2, focVar, uzbVar, i5, by6Var, f, f2, t00Var, i6, q63Var, bh3Var, i7, z3, z4, i8, i9, i, z6, z5, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            d80 d80Var = a.h.l;
                            in8Var.U();
                            e37 e37Var = (e37) d80Var.e;
                            m27 m27Var = e37Var.j;
                            m27Var.t();
                            e37Var.q0(m27Var.t);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        q63 q63Var = en8Var.r;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        u4f.p(z2);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(q63 q63Var) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        en8 en8Var = a.s;
                        j84 j84Var = en8Var.a;
                        int i = en8Var.b;
                        iha ihaVar = en8Var.c;
                        wm8 wm8Var = en8Var.d;
                        wm8 wm8Var2 = en8Var.e;
                        int i2 = en8Var.f;
                        im8 im8Var = en8Var.g;
                        int i3 = en8Var.h;
                        boolean z2 = en8Var.i;
                        uzb uzbVar = en8Var.j;
                        int i4 = en8Var.k;
                        foc focVar = en8Var.l;
                        by6 by6Var = en8Var.m;
                        float f = en8Var.n;
                        float f2 = en8Var.o;
                        int i5 = en8Var.p;
                        t00 t00Var = en8Var.q;
                        bh3 bh3Var = en8Var.s;
                        int i6 = en8Var.t;
                        boolean z3 = en8Var.u;
                        boolean z4 = en8Var.v;
                        int i7 = en8Var.w;
                        boolean z5 = en8Var.x;
                        boolean z6 = en8Var.y;
                        int i8 = en8Var.z;
                        int i9 = en8Var.A;
                        by6 by6Var2 = en8Var.B;
                        long j = en8Var.C;
                        long j2 = en8Var.D;
                        long j3 = en8Var.E;
                        x9c x9cVar = en8Var.F;
                        u9c u9cVar = en8Var.G;
                        if (!uzbVar.p() && ihaVar.a.b >= uzbVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        u4f.p(z);
                        a.s = new en8(j84Var, i, ihaVar, wm8Var, wm8Var2, i2, im8Var, i3, z2, focVar, uzbVar, i4, by6Var, f, f2, t00Var, i5, q63Var, bh3Var, i6, z3, z4, i7, i8, i9, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(x9c x9cVar) {
        switch (this.a) {
            case 0:
                return;
            default:
                m27 a = a();
                if (a != null) {
                    a.t();
                    if (((in8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(x9cVar);
                        a.c.a(true, false);
                        a.d(new eg6(x9cVar, (byte) 14));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void h0() {
    }

    public zs6(at6 at6Var, x84 x84Var) {
        this.c = at6Var;
        this.b = x84Var;
    }

    private final void I(um8 um8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(by6 by6Var) {
    }

    private final void T(rk7 rk7Var) {
    }

    private final void U(rk7 rk7Var) {
    }

    private final void W(im8 im8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(j84 j84Var) {
    }

    private final void a0(j84 j84Var) {
    }

    private final void b0(j84 j84Var) {
    }

    private final void e0(by6 by6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(t00 t00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(tm8 tm8Var) {
    }

    private final void o0(u9c u9cVar) {
    }

    private final void p0(x9c x9cVar) {
    }

    private final void q0(foc focVar) {
    }

    private final void r0(float f) {
    }

    private final void s(q63 q63Var) {
    }

    private final void u(ig9 ig9Var) {
    }

    private final void w(ig9 ig9Var) {
    }

    private final void y(um8 um8Var) {
    }

    private final void R(int i, tx6 tx6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(uzb uzbVar, int i) {
    }
}
