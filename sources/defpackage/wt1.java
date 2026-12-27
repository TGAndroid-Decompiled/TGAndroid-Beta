package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wt1 extends df7 {
    public boolean c0;
    public final rx1 d0;

    public wt1(rx1 rx1Var, Context context, long j, long j2, rx1 rx1Var2, krd krdVar) {
        super(context, j, j2, rx1Var2, krdVar);
        this.d0 = rx1Var;
        this.c0 = true;
    }

    @Override
    public final boolean a() {
        rx1 rx1Var = this.d0;
        if (rx1Var.X.getVisibility() == 0 && !rx1Var.G3) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void j() {
        this.d0.td();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        rx1 rx1Var = this.d0;
        if (rx1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                rx1Var.Za(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] k1 = vh7.k1(botInlineResult);
            gs1 gs1Var = rx1Var.sb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            i24.E0(rx1Var, null, gs1Var, str2, str3, str4, str4, k1[0], k1[1], -1, rx1Var.g8());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        rx1 rx1Var = this.d0;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            ue7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.u0;
                if (str2 != null && str2.equals("gif")) {
                    str = qo6.M0(2131745326, null);
                } else {
                    str = null;
                }
            }
            eu1Var.setCaption(str);
            wz1 wz1Var = rx1Var.e0.H2;
            if (wz1Var != null) {
                if (z) {
                    wz1Var.e = true;
                    wz1Var.b = System.currentTimeMillis();
                    wz1Var.invalidateSelf();
                    return;
                }
                wz1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        rx1 rx1Var = this.d0;
        if (rx1Var.w5 && ((getAdapter().V == null || rx1Var.x5 || rx1Var.y5) && rx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                String M0 = qo6.M0(2131689472, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745256, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                rx1Var.showDialog(dfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        rx1Var.td();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.c0 != z) {
            rx1 rx1Var = this.d0;
            czb czbVar = rx1Var.w1;
            if (!rx1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            an.U3(czbVar, z2, false);
            this.c0 = z;
        }
    }
}
