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

    public w0(int i, db7 db7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = db7Var;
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
                ((cnc) obj).a(Integer.valueOf(i3));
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
                h64 h64Var = (h64) obj;
                if (h64Var.n != null && i3 != h64Var.s) {
                    kic kicVar = h64Var.r;
                    if (kicVar != null) {
                        kicVar.A = i3;
                    }
                    h64Var.b(i3, true);
                    h64Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((rc4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                vd4 vd4Var = (vd4) obj;
                td4 td4Var = vd4Var.L;
                if (td4Var != null && i3 < td4Var.l.size()) {
                    ((pd4) vd4Var.L.l.get(i3)).getClass();
                    ((pd4) vd4Var.L.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((ue5) obj).h1.x(i3, true);
                return;
            case 10:
                ue5 ue5Var = (ue5) ((th5) obj).d;
                ue5Var.z0(i3);
                ue5Var.dismiss();
                return;
            case 11:
                bq6 bq6Var = (bq6) obj;
                if (!bq6Var.c.r() && !bq6Var.c.I) {
                    int o0 = bq6Var.o0(i3);
                    if (bq6Var.c.getCurrentPosition() == o0) {
                        e d0 = bq6Var.d0();
                        if (d0 instanceof aq6) {
                            ((aq6) d0).w();
                            return;
                        }
                        return;
                    }
                    bq6Var.v0(o0, true);
                    bq6Var.c.E(o0);
                    return;
                }
                return;
            case 12:
                ((zs6) obj).S.j1(i3 + 8);
                return;
            case 13:
                vkb vkbVar = (vkb) obj;
                boolean contains = vkbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = vkbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        vkbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                bm.e0(vkbVar.b, new ob7(vkbVar, (byte) 3));
                return;
            case 14:
                ((pt7) obj).z1(i3);
                return;
            case 15:
                n38 n38Var = (n38) obj;
                if (n38Var.e.getAdapter() instanceof j44) {
                    p54 p54Var = ((j44) n38Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && p54Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        p54Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && p54Var.w1) {
                        p54Var.P(true, true, false);
                        return;
                    }
                }
                n38Var.e.x(i3, false);
                return;
            case 16:
                pg8 pg8Var = (pg8) obj;
                o8 o8Var = pg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    pg8Var.L.d(true);
                }
                if (i3 == 0) {
                    dk.J(pg8Var.getParentActivity(), pg8Var.I.a(), new lg8(pg8Var, (byte) 4));
                    return;
                }
                pg8Var.b0(pg8Var.b, pg8Var.c, true, 0);
                pg8Var.finishFragment();
                return;
            case 17:
                ci8 ci8Var = (ci8) obj;
                o8 o8Var2 = ci8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    ci8Var.n0.d(true);
                }
                if (i3 == 0) {
                    dk.J(ci8Var.getParentActivity(), ci8Var.V.a(), new vh8(ci8Var, (byte) 2));
                    return;
                } else {
                    ci8Var.k0(0, true);
                    return;
                }
            case 18:
                db7 db7Var = (db7) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new je7(tga.B(i3), db7.B0(db7Var.k), db7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((xw8) obj).b.x(i3, true);
                return;
            case 20:
                uuc uucVar = (uuc) obj;
                if (uucVar.V == null && view.getAlpha() != 0.0f) {
                    uucVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i3 == 0) {
                    zy8 zy8Var = profileActivity.O;
                    if (!zy8Var.F1) {
                        if (tsa.x0(zy8Var.getClosestTab())) {
                            zy8 zy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(zy8Var2.x1(zy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new ut8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            zlb D = zlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new yy8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (tsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    zy8 zy8Var3 = profileActivity.O;
                    int x1 = zy8Var3.x1(zy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<db7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        je7 je7Var = new je7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(2131623980, bm.V2(ki6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ki6.M0(2131743443, null), je7Var).j();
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
                SparseArray<db7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    wg7 wg7Var = new wg7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = m41.b0(profileActivity).L(2131623990, ki6.G(i, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743443, null), wg7Var).j();
                    } else {
                        j = m41.b0(profileActivity).J(2131623980, ki6.G(i, "StoryArchived", new Object[0]), ki6.M0(2131743443, null), 5000, false, wg7Var).j();
                    }
                    j.w = new hl8(profileActivity, zArr3, (byte) 26);
                    return;
                }
                return;
            case 22:
                w89 w89Var = ((i89) obj).h;
                dc5 dc5Var = w89Var.d;
                ArrayList arrayList4 = w89Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    w89Var.w = true;
                    w89Var.h.a(i3, true);
                    int i8 = ((g89) arrayList4.get(i3)).d;
                    int K0 = dc5Var.K0();
                    if ((dc5Var.m(i8) == null && Math.abs(i8 - K0) > w89Var.r * 9) || !joa.c()) {
                        w89Var.c.H0();
                        n27 n27Var = w89Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        n27Var.b = i2;
                        n27Var.d(i8, 0, false, false);
                        return;
                    }
                    rb6 rb6Var = new rb6(w89Var.getContext());
                    rb6Var.a = ((g89) arrayList4.get(i3)).d;
                    dc5Var.v0(rb6Var);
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
                ((wp9) obj).Q.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                z0b z0bVar = ((a1b) obj).a2;
                int i10 = z0b.w;
                z0bVar.a(i3);
                return;
            case 27:
                ((z0b) obj).a(i3);
                return;
            default:
                vbb vbbVar = (vbb) obj;
                vbbVar.i0.E(i3);
                vbbVar.q0(i3, true);
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
