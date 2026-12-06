package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
public final class xv8 implements nn4, td, by7, vv8, kkc, sd9, wa4, ug5, x2b, xj7 {
    public final byte a;
    public final ProfileActivity b;

    public xv8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        gz8 gz8Var = profileActivity.e;
        if (gz8Var.x || gz8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = fg6.M0(2131752014, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752019, null);
        alertDialog$Builder.j(fg6.M0(2131752057, null), new xv8(profileActivity, (byte) 1));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        profileActivity.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.s7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new yw(arrayList2, (byte) 13), new yw(profileActivity, (byte) 14), new ic8(profileActivity, arrayList2, hashSet, (byte) 12));
    }

    @Override
    public final void i(boolean z) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        yt7 notificationCenter = profileActivity.getNotificationCenter();
        int i = yt7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(yt7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.W1((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        RectF rectF = ProfileActivity.s7;
        this.b.T3();
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                gz8 gz8Var = profileActivity.e;
                gz8Var.w.clear();
                qh7.e1().edit().remove("settingsSearchRecent2").commit();
                gz8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                fma.k = null;
                fma.l = null;
                fma.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                vw8 vw8Var = profileActivity.O;
                if (vw8Var != null) {
                    vw8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (h41.a(profileActivity)) {
                    h41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.A2()) {
            return false;
        }
        return true;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        RectF rectF = ProfileActivity.s7;
        int i = zadVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.i7 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.i7 + profileActivity.h7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.E1();
            mna mnaVar = profileActivity.O.b0;
            if (mnaVar != null) {
                mnaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return zad.b;
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
