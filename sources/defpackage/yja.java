package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
public final class yja implements Runnable {
    public final byte a;
    public final Object b;

    public yja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zja) obj).a();
                return;
            case 1:
                ((ala) obj).f();
                return;
            case 2:
                new w19(((ama) obj).d.O.f, 14, false).show();
                return;
            case 3:
                int i2 = ema.f0;
                new w19(((ema) obj).O.f, 14, false).show();
                return;
            case 4:
                an.J3(((mma) obj).l1);
                return;
            case 5:
                an.h3((yna) obj);
                return;
            case 6:
                ((nnb) obj).a(null);
                return;
            case 7:
                wpa wpaVar = (wpa) obj;
                wpaVar.getNotificationCenter().a(wpaVar, 141);
                wpaVar.getNotificationCenter().a(wpaVar, 143);
                wpaVar.getNotificationCenter().a(wpaVar, 142);
                wpaVar.getNotificationCenter().a(wpaVar, 147);
                wpaVar.getNotificationCenter().a(wpaVar, 148);
                wpaVar.getNotificationCenter().a(wpaVar, 149);
                wpaVar.getNotificationCenter().a(wpaVar, 139);
                wpaVar.getNotificationCenter().a(wpaVar, 138);
                wpaVar.getNotificationCenter().a(wpaVar, 145);
                wpaVar.getNotificationCenter().a(wpaVar, 146);
                return;
            case 8:
                dr drVar = (dr) obj;
                spa spaVar = (spa) drVar.a;
                Location location = (Location) drVar.f;
                if (location != null) {
                    spaVar.G1(location);
                } else {
                    spaVar.q1();
                }
                drVar.c();
                return;
            case 9:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((oqa) obj).i(createBitmap);
                return;
            case 10:
                ((mqa) obj).a();
                return;
            case 11:
                nqa nqaVar = (nqa) obj;
                try {
                    if (!nqaVar.d.v) {
                        nqaVar.d.h();
                        nqaVar.c += nqaVar.d.x;
                        nqaVar.d.n.release();
                        oqa oqaVar = nqaVar.d;
                        oqaVar.l = false;
                        int i3 = oqaVar.m + 1;
                        oqaVar.m = i3;
                        tq9 tq9Var = oqaVar.a;
                        if (i3 == tq9Var.d) {
                            oqaVar.m = 0;
                            oqaVar.r++;
                        } else {
                            i = i3;
                        }
                        oqa oqaVar2 = nqaVar.d;
                        us4 us4Var = oqaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        oqa oqaVar3 = nqaVar.d;
                        oqaVar2.n = us4Var.l((l14) tq9Var.get(i), myLooper, oqaVar3, oqaVar3.d);
                        nqaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    nqaVar.d.a(qe4.a(1000, e));
                    return;
                }
            case 12:
                ((SessionsActivity) obj).u0();
                return;
            case 13:
                ((hwa) obj).b.S0(1);
                return;
            case 14:
                ((y24) obj).setVisibility(8);
                return;
            case 15:
                kxa kxaVar = (kxa) obj;
                y24[] y24VarArr = kxaVar.a;
                if (kxaVar.b != 1) {
                    for (y24 y24Var : y24VarArr) {
                        i5b i5bVar = (i5b) y24Var.e;
                        i5bVar.setAlpha(1.0f);
                        i5bVar.setScaleX(1.0f);
                        i5bVar.setScaleY(1.0f);
                        ((i5b) y24Var.f).setAlpha(0.0f);
                    }
                    kxaVar.I = false;
                    an.i3(kxaVar.K, 4000L);
                    return;
                }
                kxaVar.I = !kxaVar.I;
                int length = y24VarArr.length;
                while (i < length) {
                    y24 y24Var2 = y24VarArr[i];
                    i5b i5bVar2 = (i5b) y24Var2.f;
                    ((i5b) y24Var2.e).setPivotX(0.0f);
                    i5bVar2.setPivotX(0.0f);
                    boolean z = kxaVar.I;
                    i5b i5bVar3 = (i5b) y24Var2.e;
                    if (z) {
                        i5bVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        i5bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        i5bVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        i5bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                an.i3(kxaVar.K, 4000L);
                return;
            case 16:
                s1b s1bVar = ((tya) obj).L;
                if (s1bVar.r1) {
                    s1bVar.r1(false);
                    return;
                }
                return;
            case 17:
                ((zza) obj).a.D1(false);
                return;
            case 18:
                e eVar = ((f0b) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 19:
                ((yja) obj).run();
                return;
            case 20:
                d1b d1bVar = (d1b) obj;
                ArrayList arrayList = d1bVar.f;
                if (d1bVar.h) {
                    d1bVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((hba) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((hba) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    iba J1 = d1bVar.y.k1.getMessagesController().J1();
                    ArrayList d = iba.d(J1.j);
                    int i4 = J1.a;
                    if (mfe.h(i4).p()) {
                        f = kq7.w1(i4).r4.z2.f();
                    } else {
                        f = kq7.w1(i4).r4.y2.f();
                    }
                    if (arrayList2.size() <= f && !iba.j(d, arrayList2)) {
                        J1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((e1b) obj).F();
                return;
            case 22:
                ((v1b) obj).i();
                return;
            case 23:
                sh8 sh8Var = (sh8) obj;
                synchronized (((ArrayDeque) sh8Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) sh8Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) sh8Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 24:
                gl2 gl2Var = (gl2) obj;
                ((k5b) gl2Var.c).d.a(gl2Var.b);
                return;
            case 25:
                ((b6b) obj).E();
                return;
            case 26:
                ((y7b) obj).f();
                return;
            case 27:
                ((iab) obj).onBackPressed();
                return;
            case 28:
                xwe xweVar = (xwe) obj;
                uze uzeVar = xweVar.c.s0;
                if (uzeVar != null) {
                    TL_wallet.nftItem nftitem = xweVar.b;
                    if (uzeVar.B()) {
                        uzeVar.e0(uzeVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            default:
                ywe yweVar = (ywe) obj;
                uze uzeVar2 = yweVar.b.s0;
                if (uzeVar2 != null) {
                    uzeVar2.d0(yweVar.a);
                    return;
                }
                return;
        }
    }
}
