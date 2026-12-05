package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yka extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final lm6 e = new lm6();
    public final fla f;

    public yka(fla flaVar, Context context) {
        this.f = flaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        lm6 lm6Var = this.e;
        lm6Var.b();
        fla flaVar = this.f;
        long j = nic.h(flaVar.a).n;
        if (flaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            lm6Var.k(dialog.id, dialog);
        }
        if (!kh7.s1(flaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) kh7.s1(flaVar.a).E.get(0);
            arrayList.add(dialog2);
            lm6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = kh7.s1(flaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !uh3.B(j2)) {
                    if (uh3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        lm6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = kh7.s1(flaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            lm6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        bw1 bw1Var = flaVar.W1;
        if (bw1Var != null) {
            int i2 = bw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) a10.g(1, arrayList));
                    }
                }
            } else {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            }
        }
        f();
    }

    @Override
    public final int b() {
        int size = this.d.size();
        if (size != 0) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ue9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yka.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        fla flaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (flaVar.Y1 && flaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new ge9(-1, pl.M(f)));
        } else {
            wka wkaVar = new wka(this, context, flaVar.H0);
            wkaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
            view = wkaVar;
        }
        return new ue9(view);
    }
}
