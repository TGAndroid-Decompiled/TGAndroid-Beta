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

    public w0(int i, k97 k97Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = k97Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        z31 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((mkc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ni2) view).c(z3, true);
                return;
            case 3:
                ((gw1) obj).l8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                b32Var.g2.getActionBarMenuOnItemClick().b(i3);
                b32Var.h2.w(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                o54 o54Var = (o54) obj;
                if (o54Var.n != null && i3 != o54Var.s) {
                    yfc yfcVar = o54Var.r;
                    if (yfcVar != null) {
                        yfcVar.A = i3;
                    }
                    o54Var.b(i3, true);
                    o54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((xb4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                bd4 bd4Var = (bd4) obj;
                zc4 zc4Var = bd4Var.L;
                if (zc4Var != null && i3 < zc4Var.l.size()) {
                    ((vc4) bd4Var.L.l.get(i3)).getClass();
                    ((vc4) bd4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((pc5) obj).h1.x(i3, true);
                return;
            case 10:
                pc5 pc5Var = (pc5) ((pf5) obj).d;
                pc5Var.z0(i3);
                pc5Var.dismiss();
                return;
            case 11:
                wn6 wn6Var = (wn6) obj;
                if (!wn6Var.c.r() && !wn6Var.c.I) {
                    int n0 = wn6Var.n0(i3);
                    if (wn6Var.c.getCurrentPosition() == n0) {
                        e c0 = wn6Var.c0();
                        if (c0 instanceof vn6) {
                            ((vn6) c0).w();
                            return;
                        }
                        return;
                    }
                    wn6Var.u0(n0, true);
                    wn6Var.c.E(n0);
                    return;
                }
                return;
            case 12:
                ((vq6) obj).S.j1(i3 + 8);
                return;
            case 13:
                gib gibVar = (gib) obj;
                boolean contains = gibVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = gibVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        gibVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                ul.e0(gibVar.b, new cn7(gibVar, (byte) 1));
                return;
            case 14:
                ((rr7) obj).v1(i3);
                return;
            case 15:
                k18 k18Var = (k18) obj;
                if (k18Var.e.getAdapter() instanceof q34) {
                    w44 w44Var = ((q34) k18Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && w44Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w44Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && w44Var.w1) {
                        w44Var.P(true, true, false);
                        return;
                    }
                }
                k18Var.e.x(i3, false);
                return;
            case 16:
                le8 le8Var = (le8) obj;
                o8 o8Var = le8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    le8Var.L.d(true);
                }
                if (i3 == 0) {
                    xj.J(le8Var.getParentActivity(), le8Var.I.a(), new he8(le8Var, (byte) 4));
                    return;
                }
                le8Var.a0(le8Var.b, le8Var.c, true, 0);
                le8Var.finishFragment();
                return;
            case 17:
                zf8 zf8Var = (zf8) obj;
                o8 o8Var2 = zf8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    zf8Var.n0.d(true);
                }
                if (i3 == 0) {
                    xj.J(zf8Var.getParentActivity(), zf8Var.V.a(), new sf8(zf8Var, (byte) 2));
                    return;
                } else {
                    zf8Var.j0(0, true);
                    return;
                }
            case 18:
                k97 k97Var = (k97) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ul.e3(new nc7(vea.B(i3), k97.B0(k97Var.k), k97Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((wu8) obj).b.x(i3, true);
                return;
            case 20:
                gsc gscVar = (gsc) obj;
                if (gscVar.V == null && view.getAlpha() != 0.0f) {
                    gscVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    vw8 vw8Var = profileActivity.O;
                    if (!vw8Var.F1) {
                        if (oqa.x0(vw8Var.getClosestTab())) {
                            vw8 vw8Var2 = profileActivity.O;
                            profileActivity.O.Y0(vw8Var2.x1(vw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new tr8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            kjb D = kjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new uw8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (oqa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vw8 vw8Var3 = profileActivity.O;
                    int x1 = vw8Var3.x1(vw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    n71 n71Var = profileActivity.D5;
                    if (n71Var != null) {
                        n71Var.run();
                        profileActivity.D5 = null;
                    }
                    z31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<k97> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        nc7 nc7Var = new nc7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        h41.b0(profileActivity).K(2131623980, ul.U2(fg6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fg6.M0(2131743482, null), nc7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                n71 n71Var2 = profileActivity.D5;
                if (n71Var2 != null) {
                    n71Var2.run();
                    profileActivity.D5 = null;
                }
                z31.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<k97> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.D5 = new n71(profileActivity, e, arrayList3, z2, (byte) 9);
                    af7 af7Var = new af7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = h41.b0(profileActivity).L(2131623990, fg6.G(i, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743482, null), af7Var).j();
                    } else {
                        j = h41.b0(profileActivity).J(2131623980, fg6.G(i, "StoryArchived", new Object[0]), fg6.M0(2131743482, null), 5000, false, af7Var).j();
                    }
                    j.w = new yo8(profileActivity, zArr3, (byte) 22);
                    return;
                }
                return;
            case 22:
                s69 s69Var = ((e69) obj).h;
                ba5 ba5Var = s69Var.d;
                ArrayList arrayList4 = s69Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    s69Var.w = true;
                    s69Var.h.a(i3, true);
                    int i8 = ((c69) arrayList4.get(i3)).d;
                    int K0 = ba5Var.K0();
                    if ((ba5Var.m(i8) == null && Math.abs(i8 - K0) > s69Var.r * 9) || !fma.c()) {
                        s69Var.c.G0();
                        v07 v07Var = s69Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        v07Var.b = i2;
                        v07Var.o(i8, 0, false, false);
                        return;
                    }
                    m96 m96Var = new m96(s69Var.getContext());
                    m96Var.a = ((c69) arrayList4.get(i3)).d;
                    ba5Var.v0(m96Var);
                    return;
                }
                return;
            case 23:
                lj ljVar = (lj) obj;
                EditTextBoldCursor editTextBoldCursor = ljVar.i1;
                ul.v1(editTextBoldCursor);
                ljVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                ljVar.dismiss();
                return;
            case 24:
                ((yn9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                uya uyaVar = ((vya) obj).a2;
                int i10 = uya.w;
                uyaVar.a(i3);
                return;
            case 27:
                ((uya) obj).a(i3);
                return;
            default:
                l9b l9bVar = (l9b) obj;
                l9bVar.i0.E(i3);
                l9bVar.p0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
