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
public final class xx8 implements ho4, vd, wz7, vx8, xmc, uf9, qb4, wi5, e5b, rl7 {
    public final byte a;
    public final ProfileActivity b;

    public xx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        k19 k19Var = profileActivity.e;
        if (k19Var.x || k19Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = ii6.M0(2131752015, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131752020, null);
        alertDialog$Builder.j(ii6.M0(2131752058, null), new xx8(profileActivity, (byte) 1));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        profileActivity.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, null);
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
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
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new dx(arrayList2, (byte) 13), new dx(profileActivity, (byte) 14), new va8(profileActivity, arrayList2, hashSet, (byte) 15));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.X1((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override
    public final void n(boolean z) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        sv7 notificationCenter = profileActivity.getNotificationCenter();
        int i = sv7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(sv7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                k19 k19Var = profileActivity.e;
                k19Var.w.clear();
                mj7.e1().edit().remove("settingsSearchRecent2").commit();
                k19Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                hoa.k = null;
                hoa.l = null;
                hoa.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                xy8 xy8Var = profileActivity.O;
                if (xy8Var != null) {
                    xy8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (m41.a(profileActivity)) {
                    m41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        RectF rectF = ProfileActivity.s7;
        int i = pddVar.a.f(519).d;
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
            profileActivity.F1();
            mpa mpaVar = profileActivity.O.b0;
            if (mpaVar != null) {
                mpaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return pdd.b;
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.B2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        RectF rectF = ProfileActivity.s7;
        this.b.U3();
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
