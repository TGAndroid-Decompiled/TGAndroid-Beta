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

    public w0(int i, s67 s67Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = s67Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        v31 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((rfc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ai2) view).c(z3, true);
                return;
            case 3:
                ((zv1) obj).m8(i3);
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.b.U2.getActionBarMenuOnItemClick().b(i3);
                chatAttachAlertPhotoLayout.x.U(null, null);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                l44 l44Var = (l44) obj;
                if (l44Var.n != null && i3 != l44Var.s) {
                    ebc ebcVar = l44Var.r;
                    if (ebcVar != null) {
                        ebcVar.A = i3;
                    }
                    l44Var.b(i3, true);
                    l44Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ra4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((z95) obj).l1.x(i3, true);
                return;
            case 9:
                z95 z95Var = (z95) ((ad5) obj).d;
                z95Var.F0(i3);
                z95Var.dismiss();
                return;
            case 10:
                fl6 fl6Var = (fl6) obj;
                if (!fl6Var.c.s()) {
                    jlc jlcVar = fl6Var.c;
                    if (!jlcVar.I) {
                        if (jlcVar.getCurrentPosition() == i3) {
                            e c0 = fl6Var.c0();
                            if (c0 instanceof el6) {
                                ((el6) c0).u();
                                return;
                            }
                            return;
                        }
                        fl6Var.u0(i3, true);
                        fl6Var.c.F(i3);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((co6) obj).S.f1(i3 + 8);
                return;
            case 12:
                odb odbVar = (odb) obj;
                boolean contains = odbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = odbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        odbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                hm.d0(odbVar.b, new nk7(odbVar, (byte) 1));
                return;
            case 13:
                ex7 ex7Var = (ex7) obj;
                if (ex7Var.e.getAdapter() instanceof n24) {
                    t34 t34Var = ((n24) ex7Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && t34Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t34Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && t34Var.w1) {
                        t34Var.O(true, true, false);
                        return;
                    }
                }
                ex7Var.e.x(i3, false);
                return;
            case 14:
                fa8 fa8Var = (fa8) obj;
                m8 m8Var = fa8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    fa8Var.L.d(true);
                }
                if (i3 == 0) {
                    jk.I(fa8Var.getParentActivity(), fa8Var.I.a(), new ba8(fa8Var, (byte) 4));
                    return;
                }
                fa8Var.a0(fa8Var.b, fa8Var.c, true, 0);
                fa8Var.finishFragment();
                return;
            case 15:
                sb8 sb8Var = (sb8) obj;
                m8 m8Var2 = sb8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    sb8Var.n0.d(true);
                }
                if (i3 == 0) {
                    jk.I(sb8Var.getParentActivity(), sb8Var.V.a(), new lb8(sb8Var, (byte) 2));
                    return;
                } else {
                    sb8Var.j0(0, true);
                    return;
                }
            case 16:
                s67 s67Var = (s67) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    hm.c3(new u97(jaa.B(i3), s67.B0(s67Var.k), s67Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 17:
                ((mq8) obj).b.x(i3, true);
                return;
            case 18:
                jnc jncVar = (jnc) obj;
                if (jncVar.V == null && view.getAlpha() != 0.0f) {
                    jncVar.c(i3, true);
                    return;
                }
                return;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                if (i3 == 0) {
                    vt8 vt8Var = profileActivity.O;
                    if (!vt8Var.F1) {
                        if (zla.t0(vt8Var.getClosestTab())) {
                            vt8 vt8Var2 = profileActivity.O;
                            profileActivity.O.U0(vt8Var2.s1(vt8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new jn8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            seb D = seb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ut8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (zla.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vt8 vt8Var3 = profileActivity.O;
                    int s1 = vt8Var3.s1(vt8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().P1().v(s1, a);
                    j71 j71Var = profileActivity.I5;
                    if (j71Var != null) {
                        j71Var.run();
                        profileActivity.I5 = null;
                    }
                    v31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<s67> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        u97 u97Var = new u97(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().P1().e0(s1, a, arrayList2);
                        d41.b0(profileActivity).K(2131623980, hm.S2(nd6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), nd6.M0(2131743508, null), u97Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                j71 j71Var2 = profileActivity.I5;
                if (j71Var2 != null) {
                    j71Var2.run();
                    profileActivity.I5 = null;
                }
                v31.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<s67> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.O.f1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                        zArr2[i7] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().P1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.I5 = new j71(profileActivity, e, arrayList3, z2, (byte) 9);
                    ic7 ic7Var = new ic7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = d41.b0(profileActivity).L(2131623990, nd6.G(i, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743508, null), ic7Var).j();
                    } else {
                        j = d41.b0(profileActivity).J(2131623980, nd6.G(i, "StoryArchived", new Object[0]), nd6.M0(2131743508, null), 5000, false, ic7Var).j();
                    }
                    j.w = new lr8(profileActivity, zArr3, (byte) 10);
                    return;
                }
                return;
            case 20:
                g29 g29Var = ((r19) obj).h;
                m75 m75Var = g29Var.d;
                ArrayList arrayList4 = g29Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    g29Var.w = true;
                    g29Var.h.a(i3, true);
                    int i8 = ((p19) arrayList4.get(i3)).d;
                    int K0 = m75Var.K0();
                    if ((m75Var.m(i8) == null && Math.abs(i8 - K0) > g29Var.r * 9) || !rha.c()) {
                        g29Var.c.E0();
                        ey6 ey6Var = g29Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        ey6Var.b = i2;
                        ey6Var.m(i8, 0, false, false);
                        return;
                    }
                    w66 w66Var = new w66(g29Var.getContext());
                    w66Var.a = ((p19) arrayList4.get(i3)).d;
                    m75Var.v0(w66Var);
                    return;
                }
                return;
            case 21:
                xj xjVar = (xj) obj;
                EditTextBoldCursor editTextBoldCursor = xjVar.m1;
                hm.t1(editTextBoldCursor);
                xjVar.n1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                xjVar.dismiss();
                return;
            case 22:
                ((qj9) obj).Q.a4(i3);
                return;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 24:
                aua auaVar = ((bua) obj).e2;
                int i10 = aua.w;
                auaVar.a(i3);
                return;
            case 25:
                ((aua) obj).a(i3);
                return;
            case 26:
                q4b q4bVar = (q4b) obj;
                q4bVar.i0.F(i3);
                q4bVar.p0(i3, true);
                return;
            case 27:
                mdc mdcVar = (mdc) obj;
                int i11 = mdcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    pi0.e().b(false);
                    mdcVar.updateAppUpdateViews(i3, true);
                    return;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    pi0 e2 = pi0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        op7.e().k(297, new Object[0]);
                    }
                    mdcVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        hm.s2(g, "Telegram.apk", "application/vnd.android.package-archive", mdcVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                eyc eycVar = (eyc) obj;
                EditText editText = eycVar.a;
                TextView[] textViewArr = eycVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    eycVar.a();
                    eycVar.a();
                    Runnable runnable = eycVar.r;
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
