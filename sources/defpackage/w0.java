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

    public w0(int i, a77 a77Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = a77Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        w21 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ngc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ch2) view).c(z3, true);
                return;
            case 3:
                ((cv1) obj).k8(i3);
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
                s34 s34Var = (s34) obj;
                if (s34Var.n != null && i3 != s34Var.s) {
                    acc accVar = s34Var.r;
                    if (accVar != null) {
                        accVar.A = i3;
                    }
                    s34Var.b(i3, true);
                    s34Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ea4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((ia5) obj).l1.x(i3, true);
                return;
            case 9:
                ia5 ia5Var = (ia5) ((id5) obj).d;
                ia5Var.F0(i3);
                ia5Var.dismiss();
                return;
            case 10:
                ol6 ol6Var = (ol6) obj;
                if (!ol6Var.c.s() && !ol6Var.c.I) {
                    int m0 = ol6Var.m0(i3);
                    if (ol6Var.c.getCurrentPosition() == m0) {
                        e b0 = ol6Var.b0();
                        if (b0 instanceof nl6) {
                            ((nl6) b0).u();
                            return;
                        }
                        return;
                    }
                    ol6Var.t0(m0, true);
                    ol6Var.c.F(m0);
                    return;
                }
                return;
            case 11:
                ((lo6) obj).S.f1(i3 + 8);
                return;
            case 12:
                meb mebVar = (meb) obj;
                boolean contains = mebVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = mebVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        mebVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                hl.e0(mebVar.b, new uk7(mebVar, (byte) 1));
                return;
            case 13:
                by7 by7Var = (by7) obj;
                if (by7Var.e.getAdapter() instanceof u14) {
                    a34 a34Var = ((u14) by7Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && a34Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a34Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && a34Var.w1) {
                        a34Var.O(true, true, false);
                        return;
                    }
                }
                by7Var.e.x(i3, false);
                return;
            case 14:
                bb8 bb8Var = (bb8) obj;
                m8 m8Var = bb8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    bb8Var.L.d(true);
                }
                if (i3 == 0) {
                    jj.I(bb8Var.getParentActivity(), bb8Var.I.a(), new xa8(bb8Var, (byte) 4));
                    return;
                }
                bb8Var.Z(bb8Var.b, bb8Var.c, true, 0);
                bb8Var.finishFragment();
                return;
            case 15:
                qc8 qc8Var = (qc8) obj;
                m8 m8Var2 = qc8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    qc8Var.n0.d(true);
                }
                if (i3 == 0) {
                    jj.I(qc8Var.getParentActivity(), qc8Var.V.a(), new ic8(qc8Var, (byte) 2));
                    return;
                } else {
                    qc8Var.i0(0, true);
                    return;
                }
            case 16:
                a77 a77Var = (a77) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    hl.d3(new aa7(kba.B(i3), a77.B0(a77Var.k), a77Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 17:
                ((nr8) obj).b.x(i3, true);
                return;
            case 18:
                hoc hocVar = (hoc) obj;
                if (hocVar.V == null && view.getAlpha() != 0.0f) {
                    hocVar.c(i3, true);
                    return;
                }
                return;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i3 == 0) {
                    vu8 vu8Var = profileActivity.O;
                    if (!vu8Var.F1) {
                        if (yma.t0(vu8Var.getClosestTab())) {
                            vu8 vu8Var2 = profileActivity.O;
                            profileActivity.O.U0(vu8Var2.s1(vu8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().k5()) {
                            profileActivity.showDialog(new io8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            qfb D = qfb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new uu8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (yma.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vu8 vu8Var3 = profileActivity.O;
                    int s1 = vu8Var3.s1(vu8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    k61 k61Var = profileActivity.D5;
                    if (k61Var != null) {
                        k61Var.run();
                        profileActivity.D5 = null;
                    }
                    w21.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<a77> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        aa7 aa7Var = new aa7(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        e31.b0(profileActivity).K(2131623980, hl.T2(xd6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), xd6.M0(2131743532, null), aa7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                k61 k61Var2 = profileActivity.D5;
                if (k61Var2 != null) {
                    k61Var2.run();
                    profileActivity.D5 = null;
                }
                w21.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<a77> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.D5 = new k61(profileActivity, e, arrayList3, z2, (byte) 9);
                    nc7 nc7Var = new nc7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = e31.b0(profileActivity).L(2131623990, xd6.G(i, "StorySavedTitle", new Object[0]), xd6.M0(2131744130, null), xd6.M0(2131743532, null), nc7Var).j();
                    } else {
                        j = e31.b0(profileActivity).J(2131623980, xd6.G(i, "StoryArchived", new Object[0]), xd6.M0(2131743532, null), 5000, false, nc7Var).j();
                    }
                    j.w = new er8(profileActivity, zArr3, (byte) 13);
                    return;
                }
                return;
            case 20:
                f39 f39Var = ((q29) obj).h;
                u75 u75Var = f39Var.d;
                ArrayList arrayList4 = f39Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    f39Var.w = true;
                    f39Var.h.a(i3, true);
                    int i8 = ((o29) arrayList4.get(i3)).d;
                    int K0 = u75Var.K0();
                    if ((u75Var.m(i8) == null && Math.abs(i8 - K0) > f39Var.r * 9) || !qia.c()) {
                        f39Var.c.F0();
                        my6 my6Var = f39Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        my6Var.b = i2;
                        my6Var.k(i8, 0, false, false);
                        return;
                    }
                    f76 f76Var = new f76(f39Var.getContext());
                    f76Var.a = ((o29) arrayList4.get(i3)).d;
                    u75Var.v0(f76Var);
                    return;
                }
                return;
            case 21:
                xi xiVar = (xi) obj;
                EditTextBoldCursor editTextBoldCursor = xiVar.m1;
                hl.u1(editTextBoldCursor);
                xiVar.n1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                xiVar.dismiss();
                return;
            case 22:
                ((nk9) obj).Q.b4(i3);
                return;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 24:
                zua zuaVar = ((ava) obj).e2;
                int i10 = zua.w;
                zuaVar.a(i3);
                return;
            case 25:
                ((zua) obj).a(i3);
                return;
            case 26:
                q5b q5bVar = (q5b) obj;
                q5bVar.i0.F(i3);
                q5bVar.o0(i3, true);
                return;
            case 27:
                iec iecVar = (iec) obj;
                int i11 = iecVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ph0.e().b(false);
                    iecVar.updateAppUpdateViews(i3, true);
                    return;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ph0 e2 = ph0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        lq7.e().k(297, new Object[0]);
                    }
                    iecVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        hl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", iecVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                mzc mzcVar = (mzc) obj;
                EditText editText = mzcVar.a;
                TextView[] textViewArr = mzcVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    mzcVar.a();
                    mzcVar.a();
                    Runnable runnable = mzcVar.r;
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
