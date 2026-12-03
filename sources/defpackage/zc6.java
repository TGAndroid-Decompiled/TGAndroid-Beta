package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class zc6 implements bc9, kic {
    public final ba8 a;

    public zc6(ba8 ba8Var) {
        this.a = ba8Var;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        ba8 ba8Var = this.a;
        su suVar = ba8Var.c;
        ArrayList arrayList = ba8Var.r;
        pd6 pd6Var = ((nd6) view).f;
        int i5 = ba8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= pd6Var.f.size()) {
                break;
            }
            od6 od6Var = (od6) pd6Var.f.get(i7);
            long j2 = od6Var.g;
            if (j2 > 0 && currentTime - od6Var.d <= zj5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(od6Var.a));
            }
            i7++;
        }
        yd6 yd6Var = ba8Var.Q;
        if (yd6Var != null) {
            j = yd6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                od6 od6Var2 = (od6) arrayList.get(i8);
                if (od6Var2.b || !od6Var2.e || od6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(od6Var2.a)) || (ba8Var.x == pd6Var.b && (i4 = ba8Var.y) != 0 && od6Var2.a >= i4)) {
                        i9++;
                    }
                }
                i8++;
            } else {
                i3 = -1;
                break;
            }
        }
        if (i3 < 0) {
            int i10 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                od6 od6Var3 = (od6) arrayList.get(i6);
                if (od6Var3.b || !od6Var3.e || od6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(od6Var3.a))) {
                        i2 = od6Var3.a;
                        break;
                    }
                    i10++;
                }
                i6++;
            }
            i9 = i10;
        } else {
            i2 = i3;
        }
        if (i2 < 0) {
            return;
        }
        ba8Var.x = pd6Var.b;
        ba8Var.y = i2;
        ba8Var.E = true;
        xc9 itemAnimator = suVar.getItemAnimator();
        suVar.setItemAnimator(null);
        ba8Var.d.h1(i9, suVar.getHeight() / 2, true);
        ba8Var.e.g(i9);
        suVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
