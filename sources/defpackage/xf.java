package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;
public final class xf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xf(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj3;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj2;
                aw7 aw7Var = (aw7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.J0.run();
                aw7Var.run();
                return;
            case 1:
                ((dh1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final pvc pvcVar = (pvc) obj2;
                ArrayList arrayList = pvcVar.b;
                tk8 tk8Var = (tk8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == pvcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n63 n63Var = ip3.J0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            pvc pvcVar2 = pvcVar;
                            switch (b2) {
                                case 0:
                                    pvcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    pvcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tk8Var.s;
                Activity activity = tk8Var.a;
                nvb nvbVar = tk8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 0, nvbVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, fg6.M0(2131753741, null), false, tk8Var.r).setOnClickListener(new os7(tk8Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, nvbVar), n0f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(svb.f0(svb.r1(0.12f, svb.w0(svb.E8, nvbVar)), 2, -1));
                    view2.setMinimumWidth(ul.M(220.0f));
                    view2.setOnClickListener(new sk8(tk8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, n0f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final pvc pvcVar2 = (pvc) obj2;
                ArrayList arrayList4 = pvcVar2.b;
                xz4 xz4Var = (xz4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == pvcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n63 n63Var2 = ip3.J0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            pvc pvcVar22 = pvcVar2;
                            switch (b2) {
                                case 0:
                                    pvcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    pvcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                xz4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                td5 td5Var = (td5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) td5Var.P2.d.f(k97.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    td5Var.m1(groupCallParticipant, k97.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    wc5 wc5Var = td5Var.Q4;
                    if (wc5Var != null) {
                        wc5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        td5Var.O0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                g61 g61Var = (g61) obj3;
                Context context3 = (Context) obj2;
                qy0 qy0Var = (qy0) obj;
                if (!g61Var.R) {
                    g61Var.setLoading(true);
                    int i5 = this.b;
                    g68.a(context3, i5, new f(g61Var, context3, qy0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.s7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    ul.g(str);
                    if (i == profileActivity.P3) {
                        h41.b0(profileActivity).i(fg6.M0(2131752735, null)).j();
                    } else {
                        h41.b0(profileActivity).i(fg6.M0(2131752667, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                l7c l7cVar = (l7c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                qh7 messagesController = l7cVar.getMessagesController();
                long j = -l7cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    l7cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    l7cVar.finishPreviewFragment();
                    if (h41.a(l7cVar)) {
                        h41.z(l7cVar, 4, 0, l7cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public xf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public xf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
