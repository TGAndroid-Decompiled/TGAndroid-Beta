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

    public w0(int i, y57 y57Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = y57Var;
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
                ((gfc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((bh2) view).c(z3, true);
                return;
            case 3:
                ((cv1) obj).l8(i3);
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.b.U2.getActionBarMenuOnItemClick().b(i3);
                chatAttachAlertPhotoLayout.x.U(null, null);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                p34 p34Var = (p34) obj;
                if (p34Var.n != null && i3 != p34Var.s) {
                    tac tacVar = p34Var.r;
                    if (tacVar != null) {
                        tacVar.A = i3;
                    }
                    p34Var.b(i3, true);
                    p34Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((y94) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((e95) obj).l1.x(i3, true);
                return;
            case 9:
                e95 e95Var = (e95) ((ec5) obj).d;
                e95Var.F0(i3);
                e95Var.dismiss();
                return;
            case 10:
                kk6 kk6Var = (kk6) obj;
                if (!kk6Var.c.s() && !kk6Var.c.I) {
                    int l0 = kk6Var.l0(i3);
                    if (kk6Var.c.getCurrentPosition() == l0) {
                        e a0 = kk6Var.a0();
                        if (a0 instanceof jk6) {
                            ((jk6) a0).v();
                            return;
                        }
                        return;
                    }
                    kk6Var.s0(l0, true);
                    kk6Var.c.F(l0);
                    return;
                }
                return;
            case 11:
                ((jn6) obj).S.f1(i3 + 8);
                return;
            case 12:
                fdb fdbVar = (fdb) obj;
                boolean contains = fdbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = fdbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        fdbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                gl.e0(fdbVar.b, new sj7(fdbVar, (byte) 1));
                return;
            case 13:
                uw7 uw7Var = (uw7) obj;
                if (uw7Var.e.getAdapter() instanceof r14) {
                    x24 x24Var = ((r14) uw7Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && x24Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        x24Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && x24Var.w1) {
                        x24Var.O(true, true, false);
                        return;
                    }
                }
                uw7Var.e.x(i3, false);
                return;
            case 14:
                u98 u98Var = (u98) obj;
                m8 m8Var = u98Var.J;
                if (m8Var != null && m8Var.isShowing()) {
                    u98Var.J.d(true);
                }
                if (i3 == 0) {
                    ij.I(u98Var.getParentActivity(), u98Var.G.a(), new q98(u98Var, (byte) 2));
                    return;
                }
                u98Var.Y(u98Var.b, u98Var.c, true, 0);
                u98Var.finishFragment();
                return;
            case 15:
                jb8 jb8Var = (jb8) obj;
                m8 m8Var2 = jb8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    jb8Var.n0.d(true);
                }
                if (i3 == 0) {
                    ij.I(jb8Var.getParentActivity(), jb8Var.V.a(), new bb8(jb8Var, (byte) 2));
                    return;
                } else {
                    jb8Var.h0(0, true);
                    return;
                }
            case 16:
                y57 y57Var = (y57) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    gl.d3(new y87(eaa.B(i3), y57.B0(y57Var.k), y57Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 17:
                ((fq8) obj).b.x(i3, true);
                return;
            case 18:
                ymc ymcVar = (ymc) obj;
                if (ymcVar.V == null && view.getAlpha() != 0.0f) {
                    ymcVar.c(i3, true);
                    return;
                }
                return;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i3 == 0) {
                    mt8 mt8Var = profileActivity.O;
                    if (!mt8Var.F1) {
                        if (sla.t0(mt8Var.getClosestTab())) {
                            mt8 mt8Var2 = profileActivity.O;
                            profileActivity.O.U0(mt8Var2.s1(mt8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().k5()) {
                            profileActivity.showDialog(new an8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            jeb D = jeb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new lt8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (sla.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    mt8 mt8Var3 = profileActivity.O;
                    int s1 = mt8Var3.s1(mt8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    k61 k61Var = profileActivity.D5;
                    if (k61Var != null) {
                        k61Var.run();
                        profileActivity.D5 = null;
                    }
                    w21.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<y57> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        y87 y87Var = new y87(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        e31.b0(profileActivity).K(2131623980, gl.T2(sc6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), sc6.M0(2131743532, null), y87Var).j();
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
                SparseArray<y57> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    lb7 lb7Var = new lb7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = e31.b0(profileActivity).L(2131623990, sc6.G(i, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743532, null), lb7Var).j();
                    } else {
                        j = e31.b0(profileActivity).J(2131623980, sc6.G(i, "StoryArchived", new Object[0]), sc6.M0(2131743532, null), 5000, false, lb7Var).j();
                    }
                    j.w = new wp8(profileActivity, zArr3, (byte) 12);
                    return;
                }
                return;
            case 20:
                x19 x19Var = ((j19) obj).h;
                r65 r65Var = x19Var.d;
                ArrayList arrayList4 = x19Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    x19Var.w = true;
                    x19Var.h.a(i3, true);
                    int i8 = ((h19) arrayList4.get(i3)).d;
                    int K0 = r65Var.K0();
                    if ((r65Var.m(i8) == null && Math.abs(i8 - K0) > x19Var.r * 9) || !kha.c()) {
                        x19Var.c.F0();
                        lx6 lx6Var = x19Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        lx6Var.b = i2;
                        lx6Var.k(i8, 0, false, false);
                        return;
                    }
                    b66 b66Var = new b66(x19Var.getContext());
                    b66Var.a = ((h19) arrayList4.get(i3)).d;
                    r65Var.v0(b66Var);
                    return;
                }
                return;
            case 21:
                wi wiVar = (wi) obj;
                EditTextBoldCursor editTextBoldCursor = wiVar.m1;
                gl.u1(editTextBoldCursor);
                wiVar.n1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                wiVar.dismiss();
                return;
            case 22:
                ((gj9) obj).Q.b4(i3);
                return;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 24:
                rta rtaVar = ((sta) obj).e2;
                int i10 = rta.w;
                rtaVar.a(i3);
                return;
            case 25:
                ((rta) obj).a(i3);
                return;
            case 26:
                k4b k4bVar = (k4b) obj;
                k4bVar.i0.F(i3);
                k4bVar.n0(i3, true);
                return;
            case 27:
                bdc bdcVar = (bdc) obj;
                int i11 = bdcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ph0.e().b(false);
                    bdcVar.updateAppUpdateViews(i3, true);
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
                        ep7.e().k(297, new Object[0]);
                    }
                    bdcVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        gl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", bdcVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                uxc uxcVar = (uxc) obj;
                EditText editText = uxcVar.a;
                TextView[] textViewArr = uxcVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    uxcVar.a();
                    uxcVar.a();
                    Runnable runnable = uxcVar.r;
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
