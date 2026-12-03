package defpackage;

import android.graphics.RectF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.HttpGetFileTask;
public final class w0 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public w0(int i, s87 s87Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = s87Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        t31 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((pic) obj).a(Integer.valueOf(i3));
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
                j54 j54Var = (j54) obj;
                if (j54Var.n != null && i3 != j54Var.s) {
                    bec becVar = j54Var.r;
                    if (becVar != null) {
                        becVar.A = i3;
                    }
                    j54Var.b(i3, true);
                    j54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((tb4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((zb5) obj).h1.x(i3, true);
                return;
            case 9:
                zb5 zb5Var = (zb5) ((af5) obj).d;
                zb5Var.z0(i3);
                zb5Var.dismiss();
                return;
            case 10:
                en6 en6Var = (en6) obj;
                if (!en6Var.c.q() && !en6Var.c.I) {
                    int n0 = en6Var.n0(i3);
                    if (en6Var.c.getCurrentPosition() == n0) {
                        e c0 = en6Var.c0();
                        if (c0 instanceof dn6) {
                            ((dn6) c0).v();
                            return;
                        }
                        return;
                    }
                    en6Var.u0(n0, true);
                    en6Var.c.D(n0);
                    return;
                }
                return;
            case 11:
                ((cq6) obj).S.f1(i3 + 8);
                return;
            case 12:
                jgb jgbVar = (jgb) obj;
                boolean contains = jgbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = jgbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        jgbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                ol.e0(jgbVar.b, new km7(jgbVar, (byte) 1));
                return;
            case 13:
                ((wq7) obj).W0(i3);
                return;
            case 14:
                vz7 vz7Var = (vz7) obj;
                if (vz7Var.e.getAdapter() instanceof l34) {
                    r44 r44Var = ((l34) vz7Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && r44Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r44Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && r44Var.w1) {
                        r44Var.P(true, true, false);
                        return;
                    }
                }
                vz7Var.e.x(i3, false);
                return;
            case 15:
                vc8 vc8Var = (vc8) obj;
                m8 m8Var = vc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    vc8Var.L.d(true);
                }
                if (i3 == 0) {
                    qj.J(vc8Var.getParentActivity(), vc8Var.I.a(), new rc8(vc8Var, (byte) 4));
                    return;
                }
                vc8Var.a0(vc8Var.b, vc8Var.c, true, 0);
                vc8Var.finishFragment();
                return;
            case 16:
                je8 je8Var = (je8) obj;
                m8 m8Var2 = je8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    je8Var.n0.d(true);
                }
                if (i3 == 0) {
                    qj.J(je8Var.getParentActivity(), je8Var.V.a(), new ce8(je8Var, (byte) 2));
                    return;
                } else {
                    je8Var.j0(0, true);
                    return;
                }
            case 17:
                s87 s87Var = (s87) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ol.d3(new tb7(cda.B(i3), s87.B0(s87Var.k), s87Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 18:
                ((gt8) obj).b.x(i3, true);
                return;
            case 19:
                jqc jqcVar = (jqc) obj;
                if (jqcVar.V == null && view.getAlpha() != 0.0f) {
                    jqcVar.c(i3, true);
                    return;
                }
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i3 == 0) {
                    pw8 pw8Var = profileActivity.O;
                    if (!pw8Var.F1) {
                        if (toa.t0(pw8Var.getClosestTab())) {
                            pw8 pw8Var2 = profileActivity.O;
                            profileActivity.O.U0(pw8Var2.s1(pw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().j5()) {
                            profileActivity.showDialog(new cq8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            nhb D = nhb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ow8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (toa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    pw8 pw8Var3 = profileActivity.O;
                    int s1 = pw8Var3.s1(pw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    h71 h71Var = profileActivity.D5;
                    if (h71Var != null) {
                        h71Var.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<s87> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        tb7 tb7Var = new tb7(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        b41.b0(profileActivity).K(2131623980, ol.T2(of6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), of6.M0(2131743526, null), tb7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                h71 h71Var2 = profileActivity.D5;
                if (h71Var2 != null) {
                    h71Var2.run();
                    profileActivity.D5 = null;
                }
                t31.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<s87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                if (actionModeSelected2 != null) {
                    int i6 = 0;
                    for (int i7 = 0; i7 < actionModeSelected2.size(); i7++) {
                        TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i7).l;
                        if (storyItem2 != null) {
                            arrayList3.add(storyItem2);
                            i6++;
                        }
                    }
                    i = i6;
                } else {
                    i = 0;
                }
                profileActivity.O.E(false);
                if (z2) {
                    profileActivity.O.f1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i8);
                        zArr2[i8] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.D5 = new h71(profileActivity, e, arrayList3, z2, (byte) 9);
                    ge7 ge7Var = new ge7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = b41.b0(profileActivity).L(2131623990, of6.G(i, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743526, null), ge7Var).j();
                    } else {
                        j = b41.b0(profileActivity).J(2131623980, of6.G(i, "StoryArchived", new Object[0]), of6.M0(2131743526, null), 5000, false, ge7Var).j();
                    }
                    j.w = new ms8(profileActivity, zArr3, (byte) 14);
                    return;
                }
                return;
            case 21:
                z49 z49Var = ((k49) obj).h;
                l95 l95Var = z49Var.d;
                ArrayList arrayList4 = z49Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    z49Var.w = true;
                    z49Var.h.a(i3, true);
                    int i9 = ((i49) arrayList4.get(i3)).d;
                    int K0 = l95Var.K0();
                    if ((l95Var.m(i9) == null && Math.abs(i9 - K0) > z49Var.r * 9) || !lka.c()) {
                        z49Var.c.G0();
                        d07 d07Var = z49Var.f;
                        if (K0 < i9) {
                            i2 = 0;
                        }
                        d07Var.b = i2;
                        d07Var.o(i9, 0, false, false);
                        return;
                    }
                    v86 v86Var = new v86(z49Var.getContext());
                    v86Var.a = ((i49) arrayList4.get(i3)).d;
                    l95Var.v0(v86Var);
                    return;
                }
                return;
            case 22:
                ej ejVar = (ej) obj;
                EditTextBoldCursor editTextBoldCursor = ejVar.i1;
                ol.u1(editTextBoldCursor);
                ejVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                ejVar.dismiss();
                return;
            case 23:
                ((gm9) obj).Q.f4(i3);
                return;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i10 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 25:
                wwa wwaVar = ((xwa) obj).a2;
                int i11 = wwa.w;
                wwaVar.a(i3);
                return;
            case 26:
                ((wwa) obj).a(i3);
                return;
            case 27:
                o7b o7bVar = (o7b) obj;
                o7bVar.i0.D(i3);
                o7bVar.p0(i3, true);
                return;
            case 28:
                jgc jgcVar = (jgc) obj;
                int i12 = jgcVar.b.i.q;
                if (i12 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0.e().b(false);
                    jgcVar.updateAppUpdateViews(i3, true);
                    return;
                } else if (i12 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0 e2 = mi0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        ds7.e().k(297, new Object[0]);
                    }
                    jgcVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        ol.t2(g, "Telegram.apk", "application/vnd.android.package-archive", jgcVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                k1d k1dVar = (k1d) obj;
                EditText editText = k1dVar.a;
                TextView[] textViewArr = k1dVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    k1dVar.a();
                    k1dVar.a();
                    Runnable runnable = k1dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
