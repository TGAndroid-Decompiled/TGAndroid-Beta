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
public final class zx8 implements ho4, vd, yz7, xx8, anc, wf9, qb4, yi5, g5b, tl7 {
    public final byte a;
    public final ProfileActivity b;

    public zx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        m19 m19Var = profileActivity.e;
        if (m19Var.x || m19Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = ki6.M0(2131752015, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131752020, null);
        alertDialog$Builder.j(ki6.M0(2131752058, null), new zx8(profileActivity, (byte) 1));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        profileActivity.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, null);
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
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new dx(arrayList2, (byte) 13), new dx(profileActivity, (byte) 14), new xa8(profileActivity, arrayList2, hashSet, (byte) 15));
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
        uv7 notificationCenter = profileActivity.getNotificationCenter();
        int i = uv7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(uv7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                m19 m19Var = profileActivity.e;
                m19Var.w.clear();
                oj7.e1().edit().remove("settingsSearchRecent2").commit();
                m19Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                joa.k = null;
                joa.l = null;
                joa.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                zy8 zy8Var = profileActivity.O;
                if (zy8Var != null) {
                    zy8Var.J();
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
    public final rdd r1(View view, rdd rddVar) {
        RectF rectF = ProfileActivity.s7;
        int i = rddVar.a.f(519).d;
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
            opa opaVar = profileActivity.O.b0;
            if (opaVar != null) {
                opaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return rdd.b;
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
