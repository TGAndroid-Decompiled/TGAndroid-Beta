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

    public w0(int i, ca7 ca7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ca7Var;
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
                ((xkc) obj).a(Integer.valueOf(i3));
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
                ((hw1) obj).m8(i3);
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
                q54 q54Var = (q54) obj;
                if (q54Var.n != null && i3 != q54Var.s) {
                    ggc ggcVar = q54Var.r;
                    if (ggcVar != null) {
                        ggcVar.A = i3;
                    }
                    q54Var.b(i3, true);
                    q54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ac4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ed4 ed4Var = (ed4) obj;
                cd4 cd4Var = ed4Var.L;
                if (cd4Var != null && i3 < cd4Var.l.size()) {
                    ((yc4) ed4Var.L.l.get(i3)).getClass();
                    ((yc4) ed4Var.L.l.get(i3)).c.run();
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
                bp6 bp6Var = (bp6) obj;
                if (!bp6Var.c.p() && !bp6Var.c.I) {
                    int o0 = bp6Var.o0(i3);
                    if (bp6Var.c.getCurrentPosition() == o0) {
                        e d0 = bp6Var.d0();
                        if (d0 instanceof ap6) {
                            ((ap6) d0).w();
                            return;
                        }
                        return;
                    }
                    bp6Var.v0(o0, true);
                    bp6Var.c.C(o0);
                    return;
                }
                return;
            case 12:
                ((zr6) obj).S.j1(i3 + 8);
                return;
            case 13:
                xib xibVar = (xib) obj;
                boolean contains = xibVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = xibVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        xibVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                am.e0(xibVar.b, new vn7(xibVar, (byte) 1));
                return;
            case 14:
                ((ms7) obj).A1(i3);
                return;
            case 15:
                e28 e28Var = (e28) obj;
                if (e28Var.e.getAdapter() instanceof s34) {
                    y44 y44Var = ((s34) e28Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && y44Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        y44Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && y44Var.w1) {
                        y44Var.P(true, true, false);
                        return;
                    }
                }
                e28Var.e.x(i3, false);
                return;
            case 16:
                hf8 hf8Var = (hf8) obj;
                o8 o8Var = hf8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    hf8Var.L.d(true);
                }
                if (i3 == 0) {
                    ck.J(hf8Var.getParentActivity(), hf8Var.I.a(), new df8(hf8Var, (byte) 4));
                    return;
                }
                hf8Var.b0(hf8Var.b, hf8Var.c, true, 0);
                hf8Var.finishFragment();
                return;
            case 17:
                vg8 vg8Var = (vg8) obj;
                o8 o8Var2 = vg8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    vg8Var.n0.d(true);
                }
                if (i3 == 0) {
                    ck.J(vg8Var.getParentActivity(), vg8Var.V.a(), new og8(vg8Var, (byte) 2));
                    return;
                } else {
                    vg8Var.k0(0, true);
                    return;
                }
            case 18:
                ca7 ca7Var = (ca7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    am.f3(new gd7(ifa.B(i3), ca7.B0(ca7Var.k), ca7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((sv8) obj).b.x(i3, true);
                return;
            case 20:
                psc pscVar = (psc) obj;
                if (pscVar.V == null && view.getAlpha() != 0.0f) {
                    pscVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    sx8 sx8Var = profileActivity.O;
                    if (!sx8Var.F1) {
                        if (era.x0(sx8Var.getClosestTab())) {
                            sx8 sx8Var2 = profileActivity.O;
                            profileActivity.O.Y0(sx8Var2.x1(sx8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new os8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            bkb D = bkb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new rx8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (era.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    sx8 sx8Var3 = profileActivity.O;
                    int x1 = sx8Var3.x1(sx8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    s71 s71Var = profileActivity.D5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ca7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        gd7 gd7Var = new gd7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(2131623980, am.V2(jh6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), jh6.M0(2131743459, null), gd7Var).j();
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
                SparseArray<ca7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    tf7 tf7Var = new tf7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = m41.b0(profileActivity).L(2131623990, jh6.G(i, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743459, null), tf7Var).j();
                    } else {
                        j = m41.b0(profileActivity).J(2131623980, jh6.G(i, "StoryArchived", new Object[0]), jh6.M0(2131743459, null), 5000, false, tf7Var).j();
                    }
                    j.w = new bk8(profileActivity, zArr3, (byte) 25);
                    return;
                }
                return;
            case 22:
                o79 o79Var = ((b79) obj).h;
                gb5 gb5Var = o79Var.d;
                ArrayList arrayList4 = o79Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    o79Var.w = true;
                    o79Var.h.a(i3, true);
                    int i8 = ((z69) arrayList4.get(i3)).d;
                    int K0 = gb5Var.K0();
                    if ((gb5Var.m(i8) == null && Math.abs(i8 - K0) > o79Var.r * 9) || !uma.c()) {
                        o79Var.c.G0();
                        n17 n17Var = o79Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        n17Var.b = i2;
                        n17Var.d(i8, 0, false, false);
                        return;
                    }
                    qa6 qa6Var = new qa6(o79Var.getContext());
                    qa6Var.a = ((z69) arrayList4.get(i3)).d;
                    gb5Var.v0(qa6Var);
                    return;
                }
                return;
            case 23:
                qj qjVar = (qj) obj;
                EditTextBoldCursor editTextBoldCursor = qjVar.i1;
                am.w1(editTextBoldCursor);
                qjVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                qjVar.dismiss();
                return;
            case 24:
                ((ko9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                jza jzaVar = ((kza) obj).a2;
                int i10 = jza.w;
                jzaVar.a(i3);
                return;
            case 27:
                ((jza) obj).a(i3);
                return;
            default:
                cab cabVar = (cab) obj;
                cabVar.i0.C(i3);
                cabVar.q0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
