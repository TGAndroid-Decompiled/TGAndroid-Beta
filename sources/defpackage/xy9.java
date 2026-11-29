package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class xy9 implements Runnable {
    public final byte a;
    public final Object b;

    public xy9(Object obj, byte b) {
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
                ((iz9) obj).f.setVisibility(8);
                return;
            case 1:
                ((hk3) obj).q();
                return;
            case 2:
                p0a p0aVar = (p0a) obj;
                ArrayList arrayList = p0aVar.f;
                if (!arrayList.isEmpty()) {
                    p0aVar.getMessagesController().Y3(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 3:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((gg8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 4:
                d1a d1aVar = (d1a) ((dr8) obj).b;
                d1aVar.R = true;
                d1aVar.O.invalidate();
                return;
            case 5:
                ((g1a) obj).k();
                return;
            case 6:
                bd2 bd2Var = ((q1a) obj).n;
                if (bd2Var != null) {
                    bd2Var.invalidate();
                    return;
                }
                return;
            case 7:
                v1a v1aVar = (v1a) obj;
                v1aVar.q = false;
                v1aVar.b.run();
                return;
            case 8:
                hm.P3(((x2a) obj).c, true, true);
                return;
            case 9:
                ncc nccVar = ((u4a) obj).d2;
                if (nccVar != null) {
                    nccVar.O(true);
                    return;
                }
                return;
            case 10:
                ((n4a) obj).a();
                return;
            case 11:
                ((n5a) obj).f();
                return;
            case 12:
                new jn8(((n6a) obj).d.L.f, 14, false).show();
                return;
            case 13:
                int i2 = r6a.c0;
                new jn8(((r6a) obj).L.f, 14, false).show();
                return;
            case 14:
                hm.E3(((z6a) obj).m1);
                return;
            case 15:
                hm.c3((i8a) obj);
                return;
            case 16:
                ((a7b) obj).a(null);
                return;
            case 17:
                jaa jaaVar = (jaa) obj;
                jaaVar.getNotificationCenter().a(jaaVar, 139);
                jaaVar.getNotificationCenter().a(jaaVar, 141);
                jaaVar.getNotificationCenter().a(jaaVar, 140);
                jaaVar.getNotificationCenter().a(jaaVar, 145);
                jaaVar.getNotificationCenter().a(jaaVar, 146);
                jaaVar.getNotificationCenter().a(jaaVar, 147);
                jaaVar.getNotificationCenter().a(jaaVar, 137);
                jaaVar.getNotificationCenter().a(jaaVar, 136);
                jaaVar.getNotificationCenter().a(jaaVar, 143);
                jaaVar.getNotificationCenter().a(jaaVar, 144);
                return;
            case 18:
                eq eqVar = (eq) obj;
                faa faaVar = (faa) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    faaVar.O(location);
                } else {
                    faaVar.L();
                }
                eqVar.c();
                return;
            case 19:
                ((SessionsActivity) obj).m0();
                return;
            case 20:
                ((jga) obj).b.X0(1);
                return;
            case 21:
                ((ex3) obj).setVisibility(8);
                return;
            case 22:
                mha mhaVar = (mha) obj;
                ex3[] ex3VarArr = mhaVar.a;
                if (mhaVar.b != 1) {
                    for (ex3 ex3Var : ex3VarArr) {
                        yoa yoaVar = (yoa) ex3Var.e;
                        yoaVar.setAlpha(1.0f);
                        yoaVar.setScaleX(1.0f);
                        yoaVar.setScaleY(1.0f);
                        ((yoa) ex3Var.f).setAlpha(0.0f);
                    }
                    mhaVar.F = false;
                    hm.d3(mhaVar.H, 4000L);
                    return;
                }
                mhaVar.F = !mhaVar.F;
                int length = ex3VarArr.length;
                while (i < length) {
                    ex3 ex3Var2 = ex3VarArr[i];
                    yoa yoaVar2 = (yoa) ex3Var2.f;
                    ((yoa) ex3Var2.e).setPivotX(0.0f);
                    yoaVar2.setPivotX(0.0f);
                    boolean z = mhaVar.F;
                    yoa yoaVar3 = (yoa) ex3Var2.e;
                    if (z) {
                        yoaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        yoaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        yoaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        yoaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                hm.d3(mhaVar.H, 4000L);
                return;
            case 23:
                zla zlaVar = ((wia) obj).H;
                if (zlaVar.F1) {
                    zlaVar.l1(false);
                    return;
                }
                return;
            case 24:
                ((eka) obj).a.z1(false);
                return;
            case 25:
                e eVar = ((lka) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 26:
                ((xy9) obj).run();
                return;
            case 27:
                kla klaVar = (kla) obj;
                ArrayList arrayList2 = klaVar.f;
                if (klaVar.h) {
                    klaVar.h = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        if (((fw9) arrayList2.get(i)).b) {
                            arrayList3.add(Long.valueOf(((fw9) arrayList2.get(i)).a));
                        }
                        i++;
                    }
                    gw9 G1 = klaVar.y.y1.getMessagesController().G1();
                    ArrayList d = gw9.d(G1.j);
                    int i3 = G1.a;
                    if (aec.h(i3).p()) {
                        f = ye7.t1(i3).m4.q2.f();
                    } else {
                        f = ye7.t1(i3).m4.p2.f();
                    }
                    if (arrayList3.size() <= f && !gw9.j(d, arrayList3)) {
                        G1.o(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ((lla) obj).F();
                return;
            default:
                ((dma) obj).h();
                return;
        }
    }
}
