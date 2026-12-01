package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class w0a implements Runnable {
    public final byte a;
    public final Object b;

    public w0a(Object obj, byte b) {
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
                ((x0a) obj).invalidateSelf();
                return;
            case 1:
                ((j1a) obj).f.setVisibility(8);
                return;
            case 2:
                ((fk3) obj).p();
                return;
            case 3:
                q2a q2aVar = (q2a) obj;
                ArrayList arrayList = q2aVar.f;
                if (!arrayList.isEmpty()) {
                    q2aVar.getMessagesController().X3(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 4:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ji8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 5:
                e3a e3aVar = (e3a) ((ic9) obj).b;
                e3aVar.R = true;
                e3aVar.O.invalidate();
                return;
            case 6:
                ((h3a) obj).k();
                return;
            case 7:
                yc2 yc2Var = ((r3a) obj).n;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                    return;
                }
                return;
            case 8:
                w3a w3aVar = (w3a) obj;
                w3aVar.q = false;
                w3aVar.b.run();
                return;
            case 9:
                gl.Q3(((y4a) obj).c, true, true);
                return;
            case 10:
                oec oecVar = ((w6a) obj).Z1;
                if (oecVar != null) {
                    oecVar.O(true);
                    return;
                }
                return;
            case 11:
                ((p6a) obj).a();
                return;
            case 12:
                ((q7a) obj).f();
                return;
            case 13:
                new np8(((q8a) obj).d.L.f, 14, false).show();
                return;
            case 14:
                int i2 = u8a.c0;
                new np8(((u8a) obj).L.f, 14, false).show();
                return;
            case 15:
                gl.F3(((c9a) obj).i1);
                return;
            case 16:
                gl.d3((laa) obj);
                return;
            case 17:
                ((e9b) obj).a(null);
                return;
            case 18:
                nca ncaVar = (nca) obj;
                ncaVar.getNotificationCenter().a(ncaVar, 139);
                ncaVar.getNotificationCenter().a(ncaVar, 141);
                ncaVar.getNotificationCenter().a(ncaVar, 140);
                ncaVar.getNotificationCenter().a(ncaVar, 145);
                ncaVar.getNotificationCenter().a(ncaVar, 146);
                ncaVar.getNotificationCenter().a(ncaVar, 147);
                ncaVar.getNotificationCenter().a(ncaVar, 137);
                ncaVar.getNotificationCenter().a(ncaVar, 136);
                ncaVar.getNotificationCenter().a(ncaVar, 143);
                ncaVar.getNotificationCenter().a(ncaVar, 144);
                return;
            case 19:
                dp dpVar = (dp) obj;
                jca jcaVar = (jca) dpVar.a;
                Location location = (Location) dpVar.f;
                if (location != null) {
                    jcaVar.V(location);
                } else {
                    jcaVar.R();
                }
                dpVar.c();
                return;
            case 20:
                ((SessionsActivity) obj).l0();
                return;
            case 21:
                ((oia) obj).b.R0(1);
                return;
            case 22:
                ((ix3) obj).setVisibility(8);
                return;
            case 23:
                qja qjaVar = (qja) obj;
                ix3[] ix3VarArr = qjaVar.a;
                if (qjaVar.b != 1) {
                    for (ix3 ix3Var : ix3VarArr) {
                        dra draVar = (dra) ix3Var.e;
                        draVar.setAlpha(1.0f);
                        draVar.setScaleX(1.0f);
                        draVar.setScaleY(1.0f);
                        ((dra) ix3Var.f).setAlpha(0.0f);
                    }
                    qjaVar.F = false;
                    gl.e3(qjaVar.H, 4000L);
                    return;
                }
                qjaVar.F = !qjaVar.F;
                int length = ix3VarArr.length;
                while (i < length) {
                    ix3 ix3Var2 = ix3VarArr[i];
                    dra draVar2 = (dra) ix3Var2.f;
                    ((dra) ix3Var2.e).setPivotX(0.0f);
                    draVar2.setPivotX(0.0f);
                    boolean z = qjaVar.F;
                    dra draVar3 = (dra) ix3Var2.e;
                    if (z) {
                        draVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        draVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        draVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        draVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                gl.e3(qjaVar.H, 4000L);
                return;
            case 24:
                eoa eoaVar = ((ala) obj).H;
                if (eoaVar.F1) {
                    eoaVar.l1(false);
                    return;
                }
                return;
            case 25:
                ((jma) obj).a.z1(false);
                return;
            case 26:
                e eVar = ((qma) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 27:
                ((w0a) obj).run();
                return;
            case 28:
                pna pnaVar = (pna) obj;
                ArrayList arrayList2 = pnaVar.f;
                if (pnaVar.h) {
                    pnaVar.h = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        if (((fy9) arrayList2.get(i)).b) {
                            arrayList3.add(Long.valueOf(((fy9) arrayList2.get(i)).a));
                        }
                        i++;
                    }
                    gy9 F1 = pnaVar.y.y1.getMessagesController().F1();
                    ArrayList d = gy9.d(F1.j);
                    int i3 = F1.a;
                    if (bgc.h(i3).p()) {
                        f = fg7.s1(i3).l4.r2.f();
                    } else {
                        f = fg7.s1(i3).l4.q2.f();
                    }
                    if (arrayList3.size() <= f && !gy9.j(d, arrayList3)) {
                        F1.o(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((qna) obj).F();
                return;
        }
    }
}
