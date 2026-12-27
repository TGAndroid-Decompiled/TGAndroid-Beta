package defpackage;

import java.util.ArrayList;
public final class w11 {
    public final byte a;
    public final q21 b;
    public final int c;

    public w11(q21 q21Var, int i, byte b) {
        this.a = b;
        this.b = q21Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final q21 q21Var = this.b;
                f21 f21Var = q21Var.a;
                final int i = this.c;
                f21Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        q21 q21Var2 = q21Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = q21Var2.P;
                                f21 f21Var2 = q21Var2.a;
                                if (i2 == q21Var2.b && q21Var2.c == 1) {
                                    if (j2 <= 0) {
                                        q21.d(q21Var2.m);
                                        q21Var2.m = f21Var2.j(new z11(q21Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    q21Var2.j = j2;
                                    q21Var2.k = f21Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(q21Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        q21.d(q21Var2.m);
                                        q21Var2.m = f21Var2.j(new z11(q21Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    q21Var2.c = (byte) 2;
                                    long j3 = q21Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = g19.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        f21Var2.a(o.toString());
                                        q21Var2.g = min;
                                        q21Var2.e = q21.m(min);
                                    } else if (!q21Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = g19.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(q21Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        f21Var2.a(o2.toString());
                                        q21Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            q21Var2.f((l21) obj);
                                        }
                                        arrayList.clear();
                                        q21Var2.h = false;
                                        q21Var2.g = min;
                                        q21Var2.e = q21.m(min);
                                    } else if (min <= j3) {
                                        q21Var2.e = Math.max(q21Var2.e, q21Var2.b());
                                        StringBuilder o3 = g19.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(q21Var2.e);
                                        f21Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = g19.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        f21Var2.a(o4.toString());
                                        q21Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            q21Var2.f((l21) obj2);
                                        }
                                        arrayList.clear();
                                        q21Var2.h = false;
                                        q21Var2.g = min;
                                        q21Var2.e = q21.m(min);
                                    }
                                    q21Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == q21Var2.b) {
                                    q21Var2.s = false;
                                    if (q21Var2.c == 2 && j2 > 0) {
                                        q21Var2.j = j2;
                                        q21Var2.k = q21Var2.a.h();
                                        q21Var2.E();
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, 0L);
                return;
            default:
                final q21 q21Var2 = this.b;
                f21 f21Var2 = q21Var2.a;
                final int i2 = this.c;
                f21Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        q21 q21Var22 = q21Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = q21Var22.P;
                                f21 f21Var22 = q21Var22.a;
                                if (i22 == q21Var22.b && q21Var22.c == 1) {
                                    if (j2 <= 0) {
                                        q21.d(q21Var22.m);
                                        q21Var22.m = f21Var22.j(new z11(q21Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    q21Var22.j = j2;
                                    q21Var22.k = f21Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(q21Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        q21.d(q21Var22.m);
                                        q21Var22.m = f21Var22.j(new z11(q21Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    q21Var22.c = (byte) 2;
                                    long j3 = q21Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = g19.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        f21Var22.a(o.toString());
                                        q21Var22.g = min;
                                        q21Var22.e = q21.m(min);
                                    } else if (!q21Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = g19.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(q21Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        f21Var22.a(o2.toString());
                                        q21Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            q21Var22.f((l21) obj);
                                        }
                                        arrayList.clear();
                                        q21Var22.h = false;
                                        q21Var22.g = min;
                                        q21Var22.e = q21.m(min);
                                    } else if (min <= j3) {
                                        q21Var22.e = Math.max(q21Var22.e, q21Var22.b());
                                        StringBuilder o3 = g19.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(q21Var22.e);
                                        f21Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = g19.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        f21Var22.a(o4.toString());
                                        q21Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            q21Var22.f((l21) obj2);
                                        }
                                        arrayList.clear();
                                        q21Var22.h = false;
                                        q21Var22.g = min;
                                        q21Var22.e = q21.m(min);
                                    }
                                    q21Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == q21Var22.b) {
                                    q21Var22.s = false;
                                    if (q21Var22.c == 2 && j2 > 0) {
                                        q21Var22.j = j2;
                                        q21Var22.k = q21Var22.a.h();
                                        q21Var22.E();
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, 0L);
                return;
        }
    }
}
