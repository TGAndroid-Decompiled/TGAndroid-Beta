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

    public w0(int i, e97 e97Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = e97Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        u31 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((fkc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ii2) view).c(z3, true);
                return;
            case 3:
                ((bw1) obj).l8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                w22Var.g2.getActionBarMenuOnItemClick().b(i3);
                w22Var.h2.v(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                k54 k54Var = (k54) obj;
                if (k54Var.n != null && i3 != k54Var.s) {
                    rfc rfcVar = k54Var.r;
                    if (rfcVar != null) {
                        rfcVar.A = i3;
                    }
                    k54Var.b(i3, true);
                    k54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((tb4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                xc4 xc4Var = (xc4) obj;
                vc4 vc4Var = xc4Var.L;
                if (vc4Var != null && i3 < vc4Var.l.size()) {
                    ((rc4) xc4Var.L.l.get(i3)).getClass();
                    ((rc4) xc4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((jc5) obj).h1.x(i3, true);
                return;
            case 10:
                jc5 jc5Var = (jc5) ((jf5) obj).d;
                jc5Var.z0(i3);
                jc5Var.dismiss();
                return;
            case 11:
                qn6 qn6Var = (qn6) obj;
                if (!qn6Var.c.r() && !qn6Var.c.I) {
                    int n0 = qn6Var.n0(i3);
                    if (qn6Var.c.getCurrentPosition() == n0) {
                        e c0 = qn6Var.c0();
                        if (c0 instanceof pn6) {
                            ((pn6) c0).v();
                            return;
                        }
                        return;
                    }
                    qn6Var.u0(n0, true);
                    qn6Var.c.D(n0);
                    return;
                }
                return;
            case 12:
                ((pq6) obj).S.j1(i3 + 8);
                return;
            case 13:
                xhb xhbVar = (xhb) obj;
                boolean contains = xhbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = xhbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        xhbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                pl.e0(xhbVar.b, new wm7(xhbVar, (byte) 1));
                return;
            case 14:
                ((lr7) obj).s1(i3);
                return;
            case 15:
                d18 d18Var = (d18) obj;
                if (d18Var.e.getAdapter() instanceof m34) {
                    s44 s44Var = ((m34) d18Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && s44Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        s44Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && s44Var.w1) {
                        s44Var.P(true, true, false);
                        return;
                    }
                }
                d18Var.e.x(i3, false);
                return;
            case 16:
                ee8 ee8Var = (ee8) obj;
                n8 n8Var = ee8Var.L;
                if (n8Var != null && n8Var.isShowing()) {
                    ee8Var.L.d(true);
                }
                if (i3 == 0) {
                    rj.J(ee8Var.getParentActivity(), ee8Var.I.a(), new ae8(ee8Var, (byte) 4));
                    return;
                }
                ee8Var.a0(ee8Var.b, ee8Var.c, true, 0);
                ee8Var.finishFragment();
                return;
            case 17:
                sf8 sf8Var = (sf8) obj;
                n8 n8Var2 = sf8Var.n0;
                if (n8Var2 != null && n8Var2.isShowing()) {
                    sf8Var.n0.d(true);
                }
                if (i3 == 0) {
                    rj.J(sf8Var.getParentActivity(), sf8Var.V.a(), new lf8(sf8Var, (byte) 2));
                    return;
                } else {
                    sf8Var.j0(0, true);
                    return;
                }
            case 18:
                e97 e97Var = (e97) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    pl.e3(new fc7(kea.B(i3), e97.B0(e97Var.k), e97Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((qu8) obj).b.x(i3, true);
                return;
            case 20:
                yrc yrcVar = (yrc) obj;
                if (yrcVar.V == null && view.getAlpha() != 0.0f) {
                    yrcVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                if (i3 == 0) {
                    wx8 wx8Var = profileActivity.O;
                    if (!wx8Var.F1) {
                        if (bqa.x0(wx8Var.getClosestTab())) {
                            wx8 wx8Var2 = profileActivity.O;
                            profileActivity.O.Y0(wx8Var2.x1(wx8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new mr8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            bjb D = bjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new vx8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (bqa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    wx8 wx8Var3 = profileActivity.O;
                    int x1 = wx8Var3.x1(wx8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    i71 i71Var = profileActivity.D5;
                    if (i71Var != null) {
                        i71Var.run();
                        profileActivity.D5 = null;
                    }
                    u31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<e97> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        fc7 fc7Var = new fc7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        c41.b0(profileActivity).K(2131623980, pl.U2(ag6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ag6.M0(2131743481, null), fc7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                i71 i71Var2 = profileActivity.D5;
                if (i71Var2 != null) {
                    i71Var2.run();
                    profileActivity.D5 = null;
                }
                u31.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<e97> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.D5 = new i71(profileActivity, e, arrayList3, z2, (byte) 9);
                    me7 me7Var = new me7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = c41.b0(profileActivity).L(2131623990, ag6.G(i, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743481, null), me7Var).j();
                    } else {
                        j = c41.b0(profileActivity).J(2131623980, ag6.G(i, "StoryArchived", new Object[0]), ag6.M0(2131743481, null), 5000, false, me7Var).j();
                    }
                    j.w = new ro8(profileActivity, zArr3, (byte) 24);
                    return;
                }
                return;
            case 22:
                j69 j69Var = ((v59) obj).h;
                v95 v95Var = j69Var.d;
                ArrayList arrayList4 = j69Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    j69Var.w = true;
                    j69Var.h.a(i3, true);
                    int i8 = ((t59) arrayList4.get(i3)).d;
                    int K0 = v95Var.K0();
                    if ((v95Var.m(i8) == null && Math.abs(i8 - K0) > j69Var.r * 9) || !tla.c()) {
                        j69Var.c.G0();
                        p07 p07Var = j69Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        p07Var.b = i2;
                        p07Var.n(i8, 0, false, false);
                        return;
                    }
                    h96 h96Var = new h96(j69Var.getContext());
                    h96Var.a = ((t59) arrayList4.get(i3)).d;
                    v95Var.v0(h96Var);
                    return;
                }
                return;
            case 23:
                fj fjVar = (fj) obj;
                EditTextBoldCursor editTextBoldCursor = fjVar.i1;
                pl.v1(editTextBoldCursor);
                fjVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                fjVar.dismiss();
                return;
            case 24:
                ((nn9) obj).Q.e4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                lya lyaVar = ((mya) obj).a2;
                int i10 = lya.w;
                lyaVar.a(i3);
                return;
            case 27:
                ((lya) obj).a(i3);
                return;
            default:
                c9b c9bVar = (c9b) obj;
                c9bVar.i0.D(i3);
                c9bVar.p0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
