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

    public w0(int i, t87 t87Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = t87Var;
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
                ((qic) obj).a(Integer.valueOf(i3));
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
                    cec cecVar = j54Var.r;
                    if (cecVar != null) {
                        cecVar.A = i3;
                    }
                    j54Var.b(i3, true);
                    j54Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ub4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((ac5) obj).h1.x(i3, true);
                return;
            case 9:
                ac5 ac5Var = (ac5) ((bf5) obj).d;
                ac5Var.z0(i3);
                ac5Var.dismiss();
                return;
            case 10:
                fn6 fn6Var = (fn6) obj;
                if (!fn6Var.c.q() && !fn6Var.c.I) {
                    int n0 = fn6Var.n0(i3);
                    if (fn6Var.c.getCurrentPosition() == n0) {
                        e c0 = fn6Var.c0();
                        if (c0 instanceof en6) {
                            ((en6) c0).v();
                            return;
                        }
                        return;
                    }
                    fn6Var.u0(n0, true);
                    fn6Var.c.D(n0);
                    return;
                }
                return;
            case 11:
                ((dq6) obj).S.f1(i3 + 8);
                return;
            case 12:
                kgb kgbVar = (kgb) obj;
                boolean contains = kgbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = kgbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        kgbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                ol.e0(kgbVar.b, new lm7(kgbVar, (byte) 1));
                return;
            case 13:
                ((xq7) obj).W0(i3);
                return;
            case 14:
                wz7 wz7Var = (wz7) obj;
                if (wz7Var.e.getAdapter() instanceof l34) {
                    r44 r44Var = ((l34) wz7Var.e.getAdapter()).c;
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
                wz7Var.e.x(i3, false);
                return;
            case 15:
                wc8 wc8Var = (wc8) obj;
                m8 m8Var = wc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    wc8Var.L.d(true);
                }
                if (i3 == 0) {
                    qj.J(wc8Var.getParentActivity(), wc8Var.I.a(), new sc8(wc8Var, (byte) 4));
                    return;
                }
                wc8Var.a0(wc8Var.b, wc8Var.c, true, 0);
                wc8Var.finishFragment();
                return;
            case 16:
                ke8 ke8Var = (ke8) obj;
                m8 m8Var2 = ke8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    ke8Var.n0.d(true);
                }
                if (i3 == 0) {
                    qj.J(ke8Var.getParentActivity(), ke8Var.V.a(), new de8(ke8Var, (byte) 2));
                    return;
                } else {
                    ke8Var.j0(0, true);
                    return;
                }
            case 17:
                t87 t87Var = (t87) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ol.d3(new ub7(dda.B(i3), t87.B0(t87Var.k), t87Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 18:
                ((ht8) obj).b.x(i3, true);
                return;
            case 19:
                kqc kqcVar = (kqc) obj;
                if (kqcVar.V == null && view.getAlpha() != 0.0f) {
                    kqcVar.c(i3, true);
                    return;
                }
                return;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i3 == 0) {
                    qw8 qw8Var = profileActivity.O;
                    if (!qw8Var.F1) {
                        if (uoa.t0(qw8Var.getClosestTab())) {
                            qw8 qw8Var2 = profileActivity.O;
                            profileActivity.O.U0(qw8Var2.s1(qw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().j5()) {
                            profileActivity.showDialog(new dq8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            ohb D = ohb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new pw8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (uoa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    qw8 qw8Var3 = profileActivity.O;
                    int s1 = qw8Var3.s1(qw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    h71 h71Var = profileActivity.D5;
                    if (h71Var != null) {
                        h71Var.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<t87> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        ub7 ub7Var = new ub7(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        b41.b0(profileActivity).K(2131623980, ol.T2(pf6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), pf6.M0(2131743526, null), ub7Var).j();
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
                SparseArray<t87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    he7 he7Var = new he7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = b41.b0(profileActivity).L(2131623990, pf6.G(i, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743526, null), he7Var).j();
                    } else {
                        j = b41.b0(profileActivity).J(2131623980, pf6.G(i, "StoryArchived", new Object[0]), pf6.M0(2131743526, null), 5000, false, he7Var).j();
                    }
                    j.w = new ns8(profileActivity, zArr3, (byte) 14);
                    return;
                }
                return;
            case 21:
                a59 a59Var = ((l49) obj).h;
                m95 m95Var = a59Var.d;
                ArrayList arrayList4 = a59Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    a59Var.w = true;
                    a59Var.h.a(i3, true);
                    int i9 = ((j49) arrayList4.get(i3)).d;
                    int K0 = m95Var.K0();
                    if ((m95Var.m(i9) == null && Math.abs(i9 - K0) > a59Var.r * 9) || !mka.c()) {
                        a59Var.c.G0();
                        e07 e07Var = a59Var.f;
                        if (K0 < i9) {
                            i2 = 0;
                        }
                        e07Var.b = i2;
                        e07Var.o(i9, 0, false, false);
                        return;
                    }
                    w86 w86Var = new w86(a59Var.getContext());
                    w86Var.a = ((j49) arrayList4.get(i3)).d;
                    m95Var.v0(w86Var);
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
                ((hm9) obj).Q.f4(i3);
                return;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i10 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 25:
                xwa xwaVar = ((ywa) obj).a2;
                int i11 = xwa.w;
                xwaVar.a(i3);
                return;
            case 26:
                ((xwa) obj).a(i3);
                return;
            case 27:
                p7b p7bVar = (p7b) obj;
                p7bVar.i0.D(i3);
                p7bVar.p0(i3, true);
                return;
            case 28:
                kgc kgcVar = (kgc) obj;
                int i12 = kgcVar.b.i.q;
                if (i12 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0.e().b(false);
                    kgcVar.updateAppUpdateViews(i3, true);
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
                        es7.e().k(297, new Object[0]);
                    }
                    kgcVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        ol.t2(g, "Telegram.apk", "application/vnd.android.package-archive", kgcVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                l1d l1dVar = (l1d) obj;
                EditText editText = l1dVar.a;
                TextView[] textViewArr = l1dVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    l1dVar.a();
                    l1dVar.a();
                    Runnable runnable = l1dVar.r;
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
