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

    public w0(int i, z77 z77Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = z77Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        h31 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((phc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((m) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((vh2) view).c(z3, true);
                return;
            case 3:
                ((ov1) obj).k8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                j22Var.g2.getActionBarMenuOnItemClick().b(i3);
                j22Var.h2.w(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                o44 o44Var = (o44) obj;
                if (o44Var.n != null && i3 != o44Var.s) {
                    cdc cdcVar = o44Var.r;
                    if (cdcVar != null) {
                        cdcVar.A = i3;
                    }
                    o44Var.b(i3, true);
                    o44Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((za4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ((fb5) obj).h1.x(i3, true);
                return;
            case 9:
                fb5 fb5Var = (fb5) ((ge5) obj).d;
                fb5Var.z0(i3);
                fb5Var.dismiss();
                return;
            case 10:
                lm6 lm6Var = (lm6) obj;
                if (!lm6Var.c.q() && !lm6Var.c.I) {
                    int m0 = lm6Var.m0(i3);
                    if (lm6Var.c.getCurrentPosition() == m0) {
                        e b0 = lm6Var.b0();
                        if (b0 instanceof km6) {
                            ((km6) b0).u();
                            return;
                        }
                        return;
                    }
                    lm6Var.t0(m0, true);
                    lm6Var.c.E(m0);
                    return;
                }
                return;
            case 11:
                ((jp6) obj).S.f1(i3 + 8);
                return;
            case 12:
                nfb nfbVar = (nfb) obj;
                boolean contains = nfbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = nfbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        nfbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                gl.e0(nfbVar.b, new ul7(nfbVar, (byte) 1));
                return;
            case 13:
                cz7 cz7Var = (cz7) obj;
                if (cz7Var.e.getAdapter() instanceof q24) {
                    w34 w34Var = ((q24) cz7Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && w34Var.x1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w34Var.P(true, false, z);
                        return;
                    } else if (i3 == 0 && w34Var.w1) {
                        w34Var.P(true, true, false);
                        return;
                    }
                }
                cz7Var.e.x(i3, false);
                return;
            case 14:
                cc8 cc8Var = (cc8) obj;
                m8 m8Var = cc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    cc8Var.L.d(true);
                }
                if (i3 == 0) {
                    ij.J(cc8Var.getParentActivity(), cc8Var.I.a(), new yb8(cc8Var, (byte) 4));
                    return;
                }
                cc8Var.Z(cc8Var.b, cc8Var.c, true, 0);
                cc8Var.finishFragment();
                return;
            case 15:
                qd8 qd8Var = (qd8) obj;
                m8 m8Var2 = qd8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    qd8Var.n0.d(true);
                }
                if (i3 == 0) {
                    ij.J(qd8Var.getParentActivity(), qd8Var.V.a(), new jd8(qd8Var, (byte) 2));
                    return;
                } else {
                    qd8Var.i0(0, true);
                    return;
                }
            case 16:
                z77 z77Var = (z77) obj;
                int i4 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    gl.d3(new bb7(kca.B(i3), z77.B0(z77Var.k), z77Var.e1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 17:
                ((os8) obj).b.x(i3, true);
                return;
            case 18:
                jpc jpcVar = (jpc) obj;
                if (jpcVar.V == null && view.getAlpha() != 0.0f) {
                    jpcVar.c(i3, true);
                    return;
                }
                return;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i3 == 0) {
                    vv8 vv8Var = profileActivity.O;
                    if (!vv8Var.F1) {
                        if (coa.t0(vv8Var.getClosestTab())) {
                            vv8 vv8Var2 = profileActivity.O;
                            profileActivity.O.U0(vv8Var2.s1(vv8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().k5()) {
                            profileActivity.showDialog(new kp8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            rgb D = rgb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new uv8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (coa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vv8 vv8Var3 = profileActivity.O;
                    int s1 = vv8Var3.s1(vv8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    v61 v61Var = profileActivity.D5;
                    if (v61Var != null) {
                        v61Var.run();
                        profileActivity.D5 = null;
                    }
                    h31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<z77> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        bb7 bb7Var = new bb7(profileActivity, a, s1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        p31.b0(profileActivity).K(2131623980, gl.T2(ue6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ue6.M0(2131743532, null), bb7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                v61 v61Var2 = profileActivity.D5;
                if (v61Var2 != null) {
                    v61Var2.run();
                    profileActivity.D5 = null;
                }
                h31.e();
                if (profileActivity.O.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<z77> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.D5 = new v61(profileActivity, e, arrayList3, z2, (byte) 9);
                    od7 od7Var = new od7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = p31.b0(profileActivity).L(2131623990, ue6.G(i, "StorySavedTitle", new Object[0]), ue6.M0(2131744130, null), ue6.M0(2131743532, null), od7Var).j();
                    } else {
                        j = p31.b0(profileActivity).J(2131623980, ue6.G(i, "StoryArchived", new Object[0]), ue6.M0(2131743532, null), 5000, false, od7Var).j();
                    }
                    j.w = new fs8(profileActivity, zArr3, (byte) 13);
                    return;
                }
                return;
            case 20:
                e49 e49Var = ((q39) obj).h;
                r85 r85Var = e49Var.d;
                ArrayList arrayList4 = e49Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    e49Var.w = true;
                    e49Var.h.a(i3, true);
                    int i8 = ((o39) arrayList4.get(i3)).d;
                    int K0 = r85Var.K0();
                    if ((r85Var.m(i8) == null && Math.abs(i8 - K0) > e49Var.r * 9) || !sja.c()) {
                        e49Var.c.G0();
                        kz6 kz6Var = e49Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        kz6Var.b = i2;
                        kz6Var.n(i8, 0, false, false);
                        return;
                    }
                    b86 b86Var = new b86(e49Var.getContext());
                    b86Var.a = ((o39) arrayList4.get(i3)).d;
                    r85Var.v0(b86Var);
                    return;
                }
                return;
            case 21:
                wi wiVar = (wi) obj;
                EditTextBoldCursor editTextBoldCursor = wiVar.i1;
                gl.u1(editTextBoldCursor);
                wiVar.j1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                wiVar.dismiss();
                return;
            case 22:
                ((nl9) obj).Q.e4(i3);
                return;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 24:
                awa awaVar = ((bwa) obj).a2;
                int i10 = awa.w;
                awaVar.a(i3);
                return;
            case 25:
                ((awa) obj).a(i3);
                return;
            case 26:
                s6b s6bVar = (s6b) obj;
                s6bVar.i0.E(i3);
                s6bVar.o0(i3, true);
                return;
            case 27:
                kfc kfcVar = (kfc) obj;
                int i11 = kfcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0.e().b(false);
                    kfcVar.updateAppUpdateViews(i3, true);
                    return;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0 e2 = zh0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        kr7.e().k(297, new Object[0]);
                    }
                    kfcVar.updateAppUpdateViews(i3, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        gl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", kfcVar.d, null, false);
                        return;
                    }
                    return;
                }
            default:
                m0d m0dVar = (m0d) obj;
                EditText editText = m0dVar.a;
                TextView[] textViewArr = m0dVar.O;
                TextView textView = textViewArr[i3];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i3].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    m0dVar.a();
                    m0dVar.a();
                    Runnable runnable = m0dVar.r;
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
