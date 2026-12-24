package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class z51 implements lpc, vd, o03, fib, gf6, bk7, z67, cw2, OnSuccessListener, h1b {
    public final byte a;
    public final boolean b;
    public final Object c;

    public z51(aq8 aq8Var, int i) {
        this.a = (byte) 5;
        this.c = aq8Var;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        ((br8) obj).i0((z00) this.c, this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        j36 j36Var = (j36) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            j36Var.setOnDismissListener(new f36(j36Var, this.b, (byte) 1));
        }
        j36Var.dismiss();
        return false;
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                a61 a61Var = (a61) obj;
                ArrayList arrayList2 = a61Var.k;
                ArrayList arrayList3 = a61Var.j;
                if (z) {
                    a61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    a61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                a61Var.e.run();
                return;
            default:
                kj4 kj4Var = (kj4) obj;
                LongSparseIntArray longSparseIntArray = kj4Var.I;
                kj4Var.E = i;
                if (z) {
                    kj4Var.v0(kj4Var.G, arrayList, true);
                    kj4Var.G = arrayList;
                    for (int i3 = 0; i3 < kj4Var.G.size(); i3++) {
                        kj4Var.H.remove(kj4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!qi3.B(keyAt) && !kj4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    kj4Var.v0(kj4Var.H, arrayList, false);
                    kj4Var.H = arrayList;
                    for (int i6 = 0; i6 < kj4Var.H.size(); i6++) {
                        Long l = (Long) kj4Var.H.get(i6);
                        kj4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                kj4Var.m0();
                kj4Var.l0(false);
                kj4Var.D0();
                return;
        }
    }

    @Override
    public final void f(d1b d1bVar, float f, float f2) {
        j1b j1bVar = (j1b) this.c;
        if (!j1bVar.d && !j1bVar.e && !j1bVar.f && this.b) {
            j1bVar.c(f, f2);
        }
    }

    @Override
    public final void h(boolean z) {
        kj3 kj3Var = (kj3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (kj3Var.b != 1) {
                z2 = false;
            }
            yhb yhbVar = kj3Var.s;
            if (z2) {
                if (!yhbVar.z) {
                    return;
                }
            } else if (!yhbVar.p) {
                return;
            }
            yhbVar.S(z2);
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((oq8) obj).D(((aq8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void k(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(wi6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        long k;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    gk9 u = lv5.u(p07.a(g47Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        i57Var.t();
                        int l0 = i57Var.t.l0();
                        i57Var.t();
                        k = i57Var.t.k();
                        i2 = l0;
                    }
                    return i57Var.o(g47Var, u, i2, k);
                } catch (RuntimeException e) {
                    rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return v1f.b(e);
                }
            default:
                try {
                    lv5 a = l41.a((IBinder) obj);
                    iv5 p = lv5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(p07.a(g47Var.c, bundle));
                    }
                    gk9 f = p.f();
                    if (!z) {
                        i57Var.t();
                        i3 = i57Var.t.l0();
                        i57Var.t();
                        j = i57Var.t.k();
                    }
                    return i57Var.o(g47Var, f, i3, j);
                } catch (RuntimeException e2) {
                    rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return v1f.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = mbf.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((i81) obj).s0(z);
                return;
            case 2:
                zv1 zv1Var = (zv1) obj;
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null) {
                    if (z) {
                        zv1Var.finishFragment();
                        return;
                    } else {
                        ps1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                jg5 jg5Var = ((kf5) obj).b;
                jg5Var.P2.C(0, null);
                UndoView Y0 = jg5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                y1a y1aVar = (y1a) obj;
                y1aVar.c.C(0, null);
                UndoView undoView = y1aVar.J;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public z51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
