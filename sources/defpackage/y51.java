package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.Components.UndoView;
public final class y51 implements hjf, te, iy2, a9b, mb6, sf7, f37, zt2, OnSuccessListener, wsa {
    public final byte a;
    public final boolean b;
    public final Object c;

    public y51(wk8 wk8Var, int i) {
        this.a = (byte) 5;
        this.c = wk8Var;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        ((yl8) obj).i0((i10) this.c, this.b);
    }

    @Override
    public final void b(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                z51 z51Var = (z51) obj;
                ArrayList arrayList2 = z51Var.k;
                ArrayList arrayList3 = z51Var.j;
                if (z) {
                    z51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    z51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                z51Var.e.run();
                return;
            default:
                yh4 yh4Var = (yh4) obj;
                LongSparseIntArray longSparseIntArray = yh4Var.L;
                yh4Var.H = i;
                if (z) {
                    yh4Var.B0(yh4Var.J, arrayList, true);
                    yh4Var.J = arrayList;
                    for (int i3 = 0; i3 < yh4Var.J.size(); i3++) {
                        yh4Var.K.remove(yh4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!nth.B(keyAt) && !yh4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    yh4Var.B0(yh4Var.K, arrayList, false);
                    yh4Var.K = arrayList;
                    for (int i6 = 0; i6 < yh4Var.K.size(); i6++) {
                        Long l = (Long) yh4Var.K.get(i6);
                        yh4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                yh4Var.t0();
                yh4Var.s0(false);
                yh4Var.K0();
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        ji3 ji3Var = (ji3) this.c;
        if (!this.b && z) {
            boolean z2 = true;
            if (ji3Var.b != 1) {
                z2 = false;
            }
            t8b t8bVar = ji3Var.s;
            if (z2) {
                if (!t8bVar.z) {
                    return;
                }
            } else if (!t8bVar.p) {
                return;
            }
            t8bVar.S(z2);
        }
    }

    @Override
    public final boolean i(jxb jxbVar) {
        wz5 wz5Var = (wz5) this.c;
        if (jxbVar != null && "INVITE_REQUEST_SENT".equals(jxbVar.text)) {
            wz5Var.setOnDismissListener(new rz5(wz5Var, this.b, (byte) 0));
        }
        wz5Var.dismiss();
        return false;
    }

    @Override
    public final void invoke(Object obj) {
        ((ll8) obj).D(((wk8) this.c).a, this.b ? 1 : 0);
    }

    @Override
    public final void k(ssa ssaVar, float f, float f2) {
        ysa ysaVar = (ysa) this.c;
        if (!ysaVar.d && !ysaVar.e && !ysaVar.f && this.b) {
            ysaVar.c(f, f2);
        }
    }

    @Override
    public final void l(long j) {
        wo woVar = ((mc2) this.c).a.F3;
        if (woVar != null) {
            woVar.t(rf6.M((int) j, this.b), true, true);
        }
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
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
                    wd9 u = vr5.u(ww6.a(l07Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        n17Var.t();
                        int l0 = n17Var.t.l0();
                        n17Var.t();
                        k = n17Var.t.k();
                        i2 = l0;
                    }
                    return n17Var.o(l07Var, u, i2, k);
                } catch (RuntimeException e) {
                    log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return hyh.b(e);
                }
            default:
                try {
                    vr5 a = l41.a((IBinder) obj);
                    tr5 p = vr5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(ww6.a(l07Var.c, bundle));
                    }
                    wd9 g = p.g();
                    if (!z) {
                        n17Var.t();
                        i3 = n17Var.t.l0();
                        n17Var.t();
                        j = n17Var.t.k();
                    }
                    return n17Var.o(l07Var, g, i3, j);
                } catch (RuntimeException e2) {
                    log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return hyh.b(e2);
                }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r2 = (Void) obj;
        SharedPreferences.Editor edit = j7i.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        int i2 = 40;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((h81) obj).y0(z);
                return;
            case 2:
                wu1 wu1Var = (wu1) obj;
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null) {
                    if (z) {
                        wu1Var.finishFragment();
                        return;
                    } else {
                        xr1Var.H();
                        return;
                    }
                }
                return;
            case 7:
                rd5 rd5Var = (rd5) ((aa2) obj).c;
                rd5Var.S2.C(0, null);
                UndoView Y0 = rd5Var.Y0();
                if (z) {
                    i2 = 101;
                }
                Y0.j(i2, 0L, null);
                return;
            default:
                ev9 ev9Var = (ev9) obj;
                ev9Var.c.C(0, null);
                UndoView undoView = ev9Var.M;
                if (z) {
                    i2 = 101;
                }
                undoView.j(i2, 0L, null);
                return;
        }
    }

    public y51(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
