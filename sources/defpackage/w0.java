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

    public w0(int i, pa7 pa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = pa7Var;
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
                ((glc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ri2) view).c(z3, true);
                return;
            case 3:
                ((kw1) obj).l8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                f32Var.g2.getActionBarMenuOnItemClick().b(i3);
                f32Var.h2.w(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                s54 s54Var = (s54) obj;
                if (s54Var.n != null && i3 != s54Var.s) {
                    sgc sgcVar = s54Var.r;
                    if (sgcVar != null) {
                        sgcVar.A = i3;
                    }
                    s54Var.b(i3, true);
                    s54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((bc4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                fd4 fd4Var = (fd4) obj;
                dd4 dd4Var = fd4Var.L;
                if (dd4Var != null && i3 < dd4Var.l.size()) {
                    ((zc4) fd4Var.L.l.get(i3)).getClass();
                    ((zc4) fd4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((ud5) obj).h1.x(i3, true);
                return;
            case 10:
                ud5 ud5Var = (ud5) ((tg5) obj).d;
                ud5Var.z0(i3);
                ud5Var.dismiss();
                return;
            case 11:
                cp6 cp6Var = (cp6) obj;
                if (!cp6Var.c.q() && !cp6Var.c.I) {
                    int n0 = cp6Var.n0(i3);
                    if (cp6Var.c.getCurrentPosition() == n0) {
                        e c0 = cp6Var.c0();
                        if (c0 instanceof bp6) {
                            ((bp6) c0).w();
                            return;
                        }
                        return;
                    }
                    cp6Var.u0(n0, true);
                    cp6Var.c.E(n0);
                    return;
                }
                return;
            case 12:
                ((as6) obj).S.j1(i3 + 8);
                return;
            case 13:
                cjb cjbVar = (cjb) obj;
                boolean contains = cjbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = cjbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        cjbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                bm.e0(cjbVar.b, new io7(cjbVar, (byte) 1));
                return;
            case 14:
                ((zs7) obj).y1(i3);
                return;
            case 15:
                q28 q28Var = (q28) obj;
                if (q28Var.e.getAdapter() instanceof u34) {
                    a54 a54Var = ((u34) q28Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && a54Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a54Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && a54Var.w1) {
                        a54Var.P(true, true, false);
                        return;
                    }
                }
                q28Var.e.x(i3, false);
                return;
            case 16:
                qf8 qf8Var = (qf8) obj;
                o8 o8Var = qf8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    qf8Var.L.d(true);
                }
                if (i3 == 0) {
                    dk.J(qf8Var.getParentActivity(), qf8Var.I.a(), new mf8(qf8Var, (byte) 4));
                    return;
                }
                qf8Var.a0(qf8Var.b, qf8Var.c, true, 0);
                qf8Var.finishFragment();
                return;
            case 17:
                eh8 eh8Var = (eh8) obj;
                o8 o8Var2 = eh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    eh8Var.n0.d(true);
                }
                if (i3 == 0) {
                    dk.J(eh8Var.getParentActivity(), eh8Var.V.a(), new xg8(eh8Var, (byte) 2));
                    return;
                } else {
                    eh8Var.j0(0, true);
                    return;
                }
            case 18:
                pa7 pa7Var = (pa7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new sd7(qfa.B(i3), pa7.B0(pa7Var.k), pa7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((bw8) obj).b.x(i3, true);
                return;
            case 20:
                ysc yscVar = (ysc) obj;
                if (yscVar.V == null && view.getAlpha() != 0.0f) {
                    yscVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    by8 by8Var = profileActivity.O;
                    if (!by8Var.F1) {
                        if (kra.x0(by8Var.getClosestTab())) {
                            by8 by8Var2 = profileActivity.O;
                            profileActivity.O.Y0(by8Var2.x1(by8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new ys8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            gkb D = gkb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ay8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (kra.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    by8 by8Var3 = profileActivity.O;
                    int x1 = by8Var3.x1(by8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    s71 s71Var = profileActivity.D5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<pa7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        sd7 sd7Var = new sd7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(2131623980, bm.V2(kh6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), kh6.M0(2131743473, null), sd7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                s71 s71Var2 = profileActivity.D5;
                if (s71Var2 != null) {
                    s71Var2.run();
                    profileActivity.D5 = null;
                }
                e41.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<pa7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.D5 = new s71(profileActivity, e, arrayList3, z2, (byte) 9);
                    gg7 gg7Var = new gg7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = m41.b0(profileActivity).L(2131623990, kh6.G(i, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743473, null), gg7Var).j();
                    } else {
                        j = m41.b0(profileActivity).J(2131623980, kh6.G(i, "StoryArchived", new Object[0]), kh6.M0(2131743473, null), 5000, false, gg7Var).j();
                    }
                    j.w = new kk8(profileActivity, zArr3, (byte) 25);
                    return;
                }
                return;
            case 22:
                y79 y79Var = ((l79) obj).h;
                gb5 gb5Var = y79Var.d;
                ArrayList arrayList4 = y79Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    y79Var.w = true;
                    y79Var.h.a(i3, true);
                    int i8 = ((j79) arrayList4.get(i3)).d;
                    int K0 = gb5Var.K0();
                    if ((gb5Var.m(i8) == null && Math.abs(i8 - K0) > y79Var.r * 9) || !bna.c()) {
                        y79Var.c.G0();
                        z17 z17Var = y79Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        z17Var.b = i2;
                        z17Var.n(i8, 0, false, false);
                        return;
                    }
                    sa6 sa6Var = new sa6(y79Var.getContext());
                    sa6Var.a = ((j79) arrayList4.get(i3)).d;
                    gb5Var.v0(sa6Var);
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
                ((so9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                pza pzaVar = ((qza) obj).a2;
                int i10 = pza.w;
                pzaVar.a(i3);
                return;
            case 27:
                ((pza) obj).a(i3);
                return;
            default:
                hab habVar = (hab) obj;
                habVar.i0.E(i3);
                habVar.p0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
