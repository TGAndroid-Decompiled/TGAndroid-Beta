package defpackage;

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
public final class w0 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public w0(int i, fc7 fc7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = fc7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        b41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((cqc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((dj2) view).c(z3, true);
                return;
            case 3:
                ((zv1) obj).k8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                u22Var.g2.getActionBarMenuOnItemClick().b(i3);
                u22Var.h2.v(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                f64 f64Var = (f64) obj;
                if (f64Var.n != null && i3 != f64Var.s) {
                    ykc ykcVar = f64Var.r;
                    if (ykcVar != null) {
                        ykcVar.A = i3;
                    }
                    f64Var.b(i3, true);
                    f64Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((oc4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                sd4 sd4Var = (sd4) obj;
                qd4 qd4Var = sd4Var.L;
                if (qd4Var != null && i3 < qd4Var.l.size()) {
                    ((md4) sd4Var.L.l.get(i3)).getClass();
                    ((md4) sd4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((ff5) obj).h1.x(i3, true);
                return;
            case 10:
                ff5 ff5Var = (ff5) ((ei5) obj).d;
                ff5Var.A0(i3);
                ff5Var.dismiss();
                return;
            case 11:
                qq6 qq6Var = (qq6) obj;
                if (!qq6Var.c.s() && !qq6Var.c.I) {
                    int n0 = qq6Var.n0(i3);
                    if (qq6Var.c.getCurrentPosition() == n0) {
                        e c0 = qq6Var.c0();
                        if (c0 instanceof pq6) {
                            ((pq6) c0).v();
                            return;
                        }
                        return;
                    }
                    qq6Var.v0(n0, true);
                    qq6Var.c.E(n0);
                    return;
                }
                return;
            case 12:
                ((bu6) obj).S.l1(i3 + 8);
                return;
            case 13:
                tmb tmbVar = (tmb) obj;
                boolean contains = tmbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = tmbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        tmbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                bm.e0(tmbVar.b, new qc7(tmbVar, (byte) 3));
                return;
            case 14:
                ((su7) obj).x1(i3);
                return;
            case 15:
                c58 c58Var = (c58) obj;
                if (c58Var.e.getAdapter() instanceof h44) {
                    n54 n54Var = ((h44) c58Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && n54Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        n54Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && n54Var.w1) {
                        n54Var.O(true, true, false);
                        return;
                    }
                }
                c58Var.e.x(i3, false);
                return;
            case 16:
                ei8 ei8Var = (ei8) obj;
                o8 o8Var = ei8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    ei8Var.L.d(true);
                }
                if (i3 == 0) {
                    dk.J(ei8Var.getParentActivity(), ei8Var.I.a(), new ai8(ei8Var, (byte) 4));
                    return;
                }
                ei8Var.a0(ei8Var.b, ei8Var.c, true, 0);
                ei8Var.finishFragment();
                return;
            case 17:
                rj8 rj8Var = (rj8) obj;
                o8 o8Var2 = rj8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    rj8Var.n0.d(true);
                }
                if (i3 == 0) {
                    dk.J(rj8Var.getParentActivity(), rj8Var.V.a(), new kj8(rj8Var, (byte) 2));
                    return;
                } else {
                    rj8Var.j0(0, true);
                    return;
                }
            case 18:
                fc7 fc7Var = (fc7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.g3(new kf7(pia.B(i3), fc7.E0(fc7Var.k), fc7Var.i1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((my8) obj).b.x(i3, true);
                return;
            case 20:
                byc bycVar = (byc) obj;
                if (bycVar.V == null && view.getAlpha() != 0.0f) {
                    bycVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                if (i3 == 0) {
                    o09 o09Var = profileActivity.O;
                    if (!o09Var.o1) {
                        if (kua.z0(o09Var.getClosestTab())) {
                            o09 o09Var2 = profileActivity.O;
                            profileActivity.O.a1(o09Var2.y1(o09Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().n5()) {
                            profileActivity.showDialog(new lv8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            xnb D = xnb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new w19(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (kua.z0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    o09 o09Var3 = profileActivity.O;
                    int y1 = o09Var3.y1(o09Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().Q1().v(y1, a);
                    s71 s71Var = profileActivity.E5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.E5 = null;
                    }
                    b41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<fc7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i5 = 0; i5 < actionModeSelected.size(); i5++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i5).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.E(false);
                    if (!arrayList2.isEmpty()) {
                        kf7 kf7Var = new kf7(profileActivity, a, y1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().Q1().e0(y1, a, arrayList2);
                        j41.b0(profileActivity).K(2131623980, bm.W2(wi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), wi6.M0(2131743362, null), kf7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                s71 s71Var2 = profileActivity.E5;
                if (s71Var2 != null) {
                    s71Var2.run();
                    profileActivity.E5 = null;
                }
                b41.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<fc7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                if (actionModeSelected2 != null) {
                    i = 0;
                    for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                        TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                        if (storyItem2 != null) {
                            arrayList3.add(storyItem2);
                            i++;
                        }
                    }
                } else {
                    i = 0;
                }
                profileActivity.O.E(false);
                if (z2) {
                    profileActivity.O.l1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                        zArr2[i7] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().Q1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.E5 = new s71(profileActivity, e, arrayList3, z2, (byte) 9);
                    rh7 rh7Var = new rh7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = j41.b0(profileActivity).L(2131623990, wi6.G(i, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743362, null), rh7Var).j();
                    } else {
                        j = j41.b0(profileActivity).J(2131623980, wi6.G(i, "StoryArchived", new Object[0]), wi6.M0(2131743362, null), 5000, false, rh7Var).j();
                    }
                    j.w = new d09(profileActivity, zArr3, (byte) 3);
                    return;
                }
                return;
            case 22:
                qa9 qa9Var = ((da9) obj).h;
                jc5 jc5Var = qa9Var.d;
                ArrayList arrayList4 = qa9Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    qa9Var.w = true;
                    qa9Var.h.a(i3, true);
                    int i8 = ((ba9) arrayList4.get(i3)).d;
                    int K0 = jc5Var.K0();
                    if ((jc5Var.m(i8) == null && Math.abs(i8 - K0) > qa9Var.r * 9) || !hqa.c()) {
                        qa9Var.c.I0();
                        q37 q37Var = qa9Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        q37Var.b = i2;
                        q37Var.d(i8, 0, false, false);
                        return;
                    }
                    dc6 dc6Var = new dc6(qa9Var.getContext());
                    dc6Var.a = ((ba9) arrayList4.get(i3)).d;
                    jc5Var.v0(dc6Var);
                    return;
                }
                return;
            case 23:
                rj rjVar = (rj) obj;
                EditTextBoldCursor editTextBoldCursor = rjVar.i1;
                bm.x1(editTextBoldCursor);
                rjVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                rjVar.dismiss();
                return;
            case 24:
                ((sr9) obj).Q.g4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                t2b t2bVar = ((u2b) obj).a2;
                int i10 = t2b.w;
                t2bVar.a(i3);
                return;
            case 27:
                ((t2b) obj).a(i3);
                return;
            default:
                pdb pdbVar = (pdb) obj;
                pdbVar.i0.E(i3);
                pdbVar.q0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
