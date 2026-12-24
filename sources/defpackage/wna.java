package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class wna {
    public static void a(int i, long j, dv0 dv0Var) {
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
        TLRPC.UserFull a2 = pk7.u1(i).a2(j);
        if (a2 == null) {
            pk7.u1(i).h3(Z1, 0, true, new r71(dv0Var, i, Z1, (byte) 5));
        } else {
            b(i, Z1, a2, dv0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final dv0 dv0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            dv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = bm.X(LaunchActivity.L1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = znc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        vna vnaVar = new vna(f);
        int i2 = p0c.F5;
        int v0 = p0c.v0(null, i2, false);
        de deVar = alertDialog$Builder.a;
        deVar.c0 = vnaVar;
        deVar.d0 = v0;
        deVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = bm.W2(wi6.a0(null, null, 2131753075, moc.r(user), moc.r(user)));
        alertDialog$Builder.j(wi6.M0(2131753077, null), new vd() {
            @Override
            public final void u(de deVar2, int i3) {
                int i4 = i;
                boolean p = znc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                dv0 dv0Var2 = dv0Var;
                if (!p) {
                    new lv8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        dv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                wna.e(context, i4, user2.id);
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = pk7.u1(i4).s1(user2);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new lc8(zArr4, dv0Var2, userFull, (byte) 18));
            }
        });
        alertDialog$Builder.g(wi6.M0(2131753076, null), null);
        de deVar2 = alertDialog$Builder.a;
        deVar2.show();
        deVar2.setOnDismissListener(new c33(zArr2, zArr, context, i, user, dv0Var));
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
        return j47.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final dv0 dv0Var) {
        TLRPC.Document e = qm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new pna(dv0Var, e, (byte) 1));
        } else {
            qm.g(i).b(j, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    bm.g3(new n01(i, user, document, i2, dv0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, cqc cqcVar) {
        SpannableStringBuilder W2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            cqcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = bm.X(LaunchActivity.L1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = znc.h(i).f();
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
                sb.append(wi6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(wi6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(wi6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            W2 = bm.W2(wi6.a0(null, null, 2131753072, moc.r(user), sb));
        } else {
            W2 = bm.W2(wi6.a0(null, null, 2131753073, moc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        vna vnaVar = new vna(f, document);
        int i6 = p0c.F5;
        int v0 = p0c.v0(null, i6, false);
        de deVar = alertDialog$Builder.a;
        deVar.c0 = vnaVar;
        deVar.d0 = v0;
        deVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = W2;
        alertDialog$Builder.j(wi6.M0(2131753078, null), new xn0(i, zArr2, document, i2, zArr, cqcVar));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        de deVar2 = alertDialog$Builder.a;
        deVar2.show();
        deVar2.setOnDismissListener(new xf(zArr2, zArr, cqcVar, (byte) 7));
    }
}
