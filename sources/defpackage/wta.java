package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class wta {
    public static void a(int i, long j, vv0 vv0Var) {
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
        if (Y1 == null) {
            ep7.s1(i).f3(X1, 0, true, new l81(vv0Var, i, X1, (byte) 4));
        } else {
            b(i, X1, Y1, vv0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final vv0 vv0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            vv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = cm.X(LaunchActivity.L1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = ztc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        vta vtaVar = new vta(f);
        int i2 = j6c.F5;
        int v0 = j6c.v0(null, i2, false);
        ee eeVar = alertDialog$Builder.a;
        eeVar.f0 = vtaVar;
        eeVar.g0 = v0;
        eeVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = cm.V2(on6.a0(null, null, 2131753075, muc.r(user), muc.r(user)));
        alertDialog$Builder.j(on6.M0(2131753077, null), new wd() {
            @Override
            public final void p(ee eeVar2, int i3) {
                int i4 = i;
                boolean p = ztc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                vv0 vv0Var2 = vv0Var;
                if (!p) {
                    new m09(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        vv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                wta.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = ep7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new nh8(zArr4, vv0Var2, userFull, (byte) 18));
            }
        });
        alertDialog$Builder.g(on6.M0(2131753076, null), null);
        ee eeVar2 = alertDialog$Builder.a;
        eeVar2.show();
        eeVar2.setOnDismissListener(new j43(zArr2, zArr, context, i, user, vv0Var));
    }

    public static void c() {
        Context context = a.b;
        if (context != null) {
            for (int i = 0; i < 4; i++) {
                context.getSharedPreferences("botemojistatus_" + i, 0).edit().clear().apply();
            }
        }
    }

    public static boolean d(Activity activity, int i, long j) {
        if (activity == null) {
            return false;
        }
        return ny6.w("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final vv0 vv0Var) {
        TLRPC.Document e = rm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new ota(vv0Var, e, (byte) 1));
        } else {
            rm.g(i).b(j, new om() {
                @Override
                public final void a(TLRPC.Document document) {
                    cm.f3(new g11(i, user, document, i2, vv0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, yvc yvcVar) {
        SpannableStringBuilder V2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            yvcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = cm.X(LaunchActivity.L1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = ztc.h(i).f();
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        if (i2 > 0) {
            int i3 = i2 / 86400;
            int i4 = i2 - (86400 * i3);
            int i5 = i4 / 3600;
            int round = Math.round((i4 - (i5 * 3600)) / 60.0f);
            StringBuilder sb = new StringBuilder();
            if (i3 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(on6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(on6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(on6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            V2 = cm.V2(on6.a0(null, null, 2131753072, muc.r(user), sb));
        } else {
            V2 = cm.V2(on6.a0(null, null, 2131753073, muc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        vta vtaVar = new vta(f, document);
        int i6 = j6c.F5;
        int v0 = j6c.v0(null, i6, false);
        ee eeVar = alertDialog$Builder.a;
        eeVar.f0 = vtaVar;
        eeVar.g0 = v0;
        eeVar.h0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.X = V2;
        alertDialog$Builder.j(on6.M0(2131753078, null), new qo0(i, zArr2, document, i2, zArr, yvcVar));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        ee eeVar2 = alertDialog$Builder.a;
        eeVar2.show();
        eeVar2.setOnDismissListener(new yf(zArr2, zArr, yvcVar, (byte) 7));
    }
}
