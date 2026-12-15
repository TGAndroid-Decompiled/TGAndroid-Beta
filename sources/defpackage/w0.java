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

    public w0(int i, xa7 xa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = xa7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        e41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((qmc) obj).a(Integer.valueOf(i3));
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
                ((gw1) obj).i8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                b32Var.g2.getActionBarMenuOnItemClick().b(i3);
                b32Var.h2.v(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                e64 e64Var = (e64) obj;
                if (e64Var.n != null && i3 != e64Var.s) {
                    zhc zhcVar = e64Var.r;
                    if (zhcVar != null) {
                        zhcVar.A = i3;
                    }
                    e64Var.b(i3, true);
                    e64Var.n.a(Integer.valueOf(i3));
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
                ((pe5) obj).h1.x(i3, true);
                return;
            case 10:
                pe5 pe5Var = (pe5) ((oh5) obj).d;
                pe5Var.z0(i3);
                pe5Var.dismiss();
                return;
            case 11:
                wp6 wp6Var = (wp6) obj;
                if (!wp6Var.c.r() && !wp6Var.c.I) {
                    int o0 = wp6Var.o0(i3);
                    if (wp6Var.c.getCurrentPosition() == o0) {
                        e d0 = wp6Var.d0();
                        if (d0 instanceof vp6) {
                            ((vp6) d0).v();
                            return;
                        }
                        return;
                    }
                    wp6Var.v0(o0, true);
                    wp6Var.c.E(o0);
                    return;
                }
                return;
            case 12:
                ((us6) obj).S.j1(i3 + 8);
                return;
            case 13:
                jkb jkbVar = (jkb) obj;
                boolean contains = jkbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = jkbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        jkbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                bm.e0(jkbVar.b, new lc7(jkbVar, (byte) 2));
                return;
            case 14:
                ((jt7) obj).z1(i3);
                return;
            case 15:
                g38 g38Var = (g38) obj;
                if (g38Var.e.getAdapter() instanceof g44) {
                    m54 m54Var = ((g44) g38Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && m54Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        m54Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && m54Var.w1) {
                        m54Var.P(true, true, false);
                        return;
                    }
                }
                g38Var.e.x(i3, false);
                return;
            case 16:
                jg8 jg8Var = (jg8) obj;
                o8 o8Var = jg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    jg8Var.L.d(true);
                }
                if (i3 == 0) {
                    dk.J(jg8Var.getParentActivity(), jg8Var.I.a(), new fg8(jg8Var, (byte) 4));
                    return;
                }
                jg8Var.b0(jg8Var.b, jg8Var.c, true, 0);
                jg8Var.finishFragment();
                return;
            case 17:
                wh8 wh8Var = (wh8) obj;
                o8 o8Var2 = wh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    wh8Var.n0.d(true);
                }
                if (i3 == 0) {
                    dk.J(wh8Var.getParentActivity(), wh8Var.V.a(), new ph8(wh8Var, (byte) 2));
                    return;
                } else {
                    wh8Var.k0(0, true);
                    return;
                }
            case 18:
                xa7 xa7Var = (xa7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new de7(nga.B(i3), xa7.B0(xa7Var.k), xa7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((rw8) obj).b.x(i3, true);
                return;
            case 20:
                iuc iucVar = (iuc) obj;
                if (iucVar.V == null && view.getAlpha() != 0.0f) {
                    iucVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    sy8 sy8Var = profileActivity.O;
                    if (!sy8Var.F1) {
                        if (nsa.x0(sy8Var.getClosestTab())) {
                            sy8 sy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(sy8Var2.x1(sy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new ot8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            nlb D = nlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ry8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (nsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    sy8 sy8Var3 = profileActivity.O;
                    int x1 = sy8Var3.x1(sy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<xa7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i5 = 0; i5 < actionModeSelected.size(); i5++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i5).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        de7 de7Var = new de7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(2131623980, bm.V2(fi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fi6.M0(2131743443, null), de7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                v71 v71Var2 = profileActivity.D5;
                if (v71Var2 != null) {
                    v71Var2.run();
                    profileActivity.D5 = null;
                }
                e41.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<xa7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                profileActivity.O.F(false);
                if (z2) {
                    profileActivity.O.j1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                        zArr2[i7] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.D5 = new v71(profileActivity, e, arrayList3, z2, (byte) 9);
                    qg7 qg7Var = new qg7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = m41.b0(profileActivity).L(2131623990, fi6.G(i, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743443, null), qg7Var).j();
                    } else {
                        j = m41.b0(profileActivity).J(2131623980, fi6.G(i, "StoryArchived", new Object[0]), fi6.M0(2131743443, null), 5000, false, qg7Var).j();
                    }
                    j.w = new bl8(profileActivity, zArr3, (byte) 25);
                    return;
                }
                return;
            case 22:
                q89 q89Var = ((c89) obj).h;
                yb5 yb5Var = q89Var.d;
                ArrayList arrayList4 = q89Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    q89Var.w = true;
                    q89Var.h.a(i3, true);
                    int i8 = ((a89) arrayList4.get(i3)).d;
                    int K0 = yb5Var.K0();
                    if ((yb5Var.m(i8) == null && Math.abs(i8 - K0) > q89Var.r * 9) || !doa.c()) {
                        q89Var.c.H0();
                        h27 h27Var = q89Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        h27Var.b = i2;
                        h27Var.d(i8, 0, false, false);
                        return;
                    }
                    mb6 mb6Var = new mb6(q89Var.getContext());
                    mb6Var.a = ((a89) arrayList4.get(i3)).d;
                    yb5Var.v0(mb6Var);
                    return;
                }
                return;
            case 23:
                rj rjVar = (rj) obj;
                EditTextBoldCursor editTextBoldCursor = rjVar.i1;
                bm.w1(editTextBoldCursor);
                rjVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                rjVar.dismiss();
                return;
            case 24:
                ((pp9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                t0b t0bVar = ((u0b) obj).a2;
                int i10 = t0b.w;
                t0bVar.a(i3);
                return;
            case 27:
                ((t0b) obj).a(i3);
                return;
            default:
                pbb pbbVar = (pbb) obj;
                pbbVar.i0.E(i3);
                pbbVar.q0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
