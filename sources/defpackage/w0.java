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

    public w0(int i, ab7 ab7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ab7Var;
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
                ((xmc) obj).a(Integer.valueOf(i3));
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
                b32Var.h2.w(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                g64 g64Var = (g64) obj;
                if (g64Var.n != null && i3 != g64Var.s) {
                    gic gicVar = g64Var.r;
                    if (gicVar != null) {
                        gicVar.A = i3;
                    }
                    g64Var.b(i3, true);
                    g64Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((qc4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ud4 ud4Var = (ud4) obj;
                sd4 sd4Var = ud4Var.L;
                if (sd4Var != null && i3 < sd4Var.l.size()) {
                    ((od4) ud4Var.L.l.get(i3)).getClass();
                    ((od4) ud4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((re5) obj).h1.x(i3, true);
                return;
            case 10:
                re5 re5Var = (re5) ((qh5) obj).d;
                re5Var.z0(i3);
                re5Var.dismiss();
                return;
            case 11:
                yp6 yp6Var = (yp6) obj;
                if (!yp6Var.c.r() && !yp6Var.c.I) {
                    int o0 = yp6Var.o0(i3);
                    if (yp6Var.c.getCurrentPosition() == o0) {
                        e d0 = yp6Var.d0();
                        if (d0 instanceof xp6) {
                            ((xp6) d0).w();
                            return;
                        }
                        return;
                    }
                    yp6Var.v0(o0, true);
                    yp6Var.c.E(o0);
                    return;
                }
                return;
            case 12:
                ((ws6) obj).S.j1(i3 + 8);
                return;
            case 13:
                qkb qkbVar = (qkb) obj;
                boolean contains = qkbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = qkbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        qkbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                bm.e0(qkbVar.b, new lb7(qkbVar, (byte) 3));
                return;
            case 14:
                ((mt7) obj).z1(i3);
                return;
            case 15:
                k38 k38Var = (k38) obj;
                if (k38Var.e.getAdapter() instanceof i44) {
                    o54 o54Var = ((i44) k38Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && o54Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        o54Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && o54Var.w1) {
                        o54Var.P(true, true, false);
                        return;
                    }
                }
                k38Var.e.x(i3, false);
                return;
            case 16:
                mg8 mg8Var = (mg8) obj;
                o8 o8Var = mg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    mg8Var.L.d(true);
                }
                if (i3 == 0) {
                    dk.J(mg8Var.getParentActivity(), mg8Var.I.a(), new ig8(mg8Var, (byte) 4));
                    return;
                }
                mg8Var.b0(mg8Var.b, mg8Var.c, true, 0);
                mg8Var.finishFragment();
                return;
            case 17:
                zh8 zh8Var = (zh8) obj;
                o8 o8Var2 = zh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    zh8Var.n0.d(true);
                }
                if (i3 == 0) {
                    dk.J(zh8Var.getParentActivity(), zh8Var.V.a(), new sh8(zh8Var, (byte) 2));
                    return;
                } else {
                    zh8Var.k0(0, true);
                    return;
                }
            case 18:
                ab7 ab7Var = (ab7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new ge7(qga.B(i3), ab7.B0(ab7Var.k), ab7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((uw8) obj).b.x(i3, true);
                return;
            case 20:
                quc qucVar = (quc) obj;
                if (qucVar.V == null && view.getAlpha() != 0.0f) {
                    qucVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    wy8 wy8Var = profileActivity.O;
                    if (!wy8Var.F1) {
                        if (qsa.x0(wy8Var.getClosestTab())) {
                            wy8 wy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(wy8Var2.x1(wy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new rt8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            ulb D = ulb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new vy8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (qsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    wy8 wy8Var3 = profileActivity.O;
                    int x1 = wy8Var3.x1(wy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ab7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        ge7 ge7Var = new ge7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(2131623980, bm.V2(hi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), hi6.M0(2131743443, null), ge7Var).j();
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
                SparseArray<ab7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    tg7 tg7Var = new tg7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = m41.b0(profileActivity).L(2131623990, hi6.G(i, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743443, null), tg7Var).j();
                    } else {
                        j = m41.b0(profileActivity).J(2131623980, hi6.G(i, "StoryArchived", new Object[0]), hi6.M0(2131743443, null), 5000, false, tg7Var).j();
                    }
                    j.w = new el8(profileActivity, zArr3, (byte) 26);
                    return;
                }
                return;
            case 22:
                t89 t89Var = ((f89) obj).h;
                ac5 ac5Var = t89Var.d;
                ArrayList arrayList4 = t89Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    t89Var.w = true;
                    t89Var.h.a(i3, true);
                    int i8 = ((d89) arrayList4.get(i3)).d;
                    int K0 = ac5Var.K0();
                    if ((ac5Var.m(i8) == null && Math.abs(i8 - K0) > t89Var.r * 9) || !goa.c()) {
                        t89Var.c.H0();
                        k27 k27Var = t89Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        k27Var.b = i2;
                        k27Var.d(i8, 0, false, false);
                        return;
                    }
                    ob6 ob6Var = new ob6(t89Var.getContext());
                    ob6Var.a = ((d89) arrayList4.get(i3)).d;
                    ac5Var.v0(ob6Var);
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
                ((tp9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                w0b w0bVar = ((x0b) obj).a2;
                int i10 = w0b.w;
                w0bVar.a(i3);
                return;
            case 27:
                ((w0b) obj).a(i3);
                return;
            default:
                sbb sbbVar = (sbb) obj;
                sbbVar.i0.E(i3);
                sbbVar.q0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
