package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class zu0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, uu0 uu0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j2));
            str = ijc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j2));
            if (M0 == null) {
                str = "";
                user = M0;
            } else {
                str = M0.title;
                user = M0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = ul.M(28.0f);
        int M2 = ul.M(28.0f);
        int i4 = svb.Ri;
        ShapeDrawable c0 = svb.c0(M, M2, svb.x0(null, i4, false));
        mwb M3 = qwb.M(i4);
        frameLayout2.setBackground(c0);
        qwb.j(frameLayout2, c0, M3, null, null);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(28.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(user);
        gf0Var.g(user, uc0Var);
        frameLayout2.addView(gf0Var, n0f.e(28, 28, 51));
        gf0 gf0Var2 = new gf0(activity);
        gf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.z9, false), PorterDuff.Mode.SRC_IN));
        gf0Var2.setAnimatedEmojiDrawable(jm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(gf0Var2, n0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(activity);
        qwb.W(ttaVar, svb.j5, null);
        ttaVar.setTextSize(13);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.l(str, false);
        ttaVar.setWidthWrapContent(true);
        frameLayout2.addView(ttaVar, n0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, n0f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = fg6.M0(2131752971, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752972;
        } else {
            i2 = 2131752973;
        }
        wdVar.U = fg6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131745996, null), new xu0(zArr, i, j, j2, uu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
