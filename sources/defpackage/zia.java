package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class zia implements zq4, sh7, ak3 {
    public final yma a;

    public zia(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.w0(str);
    }

    public final void b(boolean z) {
        yma ymaVar = this.a;
        if (!z) {
            ymaVar.requestLayout();
        }
        ymaVar.setVisibleHeight(ymaVar.Q1);
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        UndoView undoView;
        yma ymaVar = this.a;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        e eVar = ymaVar.y1;
        ArrayList arrayList2 = new ArrayList();
        boolean z3 = true;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (i3 < 0) {
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < sparseArrayArr[i3].size(); i5++) {
                arrayList3.add(Integer.valueOf(sparseArrayArr[i3].keyAt(i5)));
            }
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            while (i4 < size) {
                Object obj = arrayList3.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0) {
                    arrayList2.add((a77) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        ymaVar.d1 = 0;
        ymaVar.l1(false);
        jma jmaVar = ymaVar.U;
        if (jmaVar != null) {
            jmaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((th7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((th7) arrayList.get(0)).a;
            Bundle l = ls2.l("scrollToTopOnResume", true);
            if (ig3.B(j)) {
                l.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (ig3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(l, gk3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(lq7.s, new Object[0]);
            cv1 cv1Var = new cv1(l);
            up4.a(cv1Var, (th7) arrayList.get(0));
            gk3Var.presentFragment(cv1Var, true);
            cv1Var.bc(arrayList2);
            return true;
        }
        ymaVar.J1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((th7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(iba.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        gk3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((th7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }
}
