package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public abstract class zr4 {
    public static final int a = 0;

    public static void a(hw1 hw1Var, yk7 yk7Var) {
        TLRPC.TL_forumTopic f;
        if (yk7Var.b != 0 && (f = hw1Var.getMessagesController().j4.f(-yk7Var.a, yk7Var.b)) != null) {
            if (yk7Var.a > 0) {
                if (rjc.w(hw1Var.getMessagesController().X1(Long.valueOf(yk7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ca7(hw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    hw1Var.Qb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    hw1Var.getMessagesController().Y4(-yk7Var.a, yk7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-yk7Var.a));
            if (M0 == null) {
                return;
            }
            if (ve2.p0(M0)) {
                if (ve2.A(djc.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    hw1Var.A4 = i;
                    hw1Var.B4 = i2;
                    hw1Var.C4 = Math.max(1, i);
                    hw1Var.s4 = fi3.n(f.from_id);
                    hw1Var.kd();
                    hw1Var.Cd(false);
                    hw1Var.Rc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new ca7(hw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                hw1Var.Qb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            hw1Var.getMessagesController().Y4(-yk7Var.a, yk7Var.b);
        }
    }

    public static void b(ca7 ca7Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = ca7Var.k;
        int i = ca7Var.K1;
        if (ca7.B0(message) <= 0 && (f = li7.s1(i).j4.f(-ca7.B0(ca7Var.k), ca7.c2(i, ca7Var.k, true, false))) != null) {
            Drawable drawable = ca7Var.i2[0];
            if (drawable instanceof wr4) {
                ((wr4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, ca7 ca7Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return am.J2(jh6.M0(2131743575, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long a1 = ca7Var.a1();
                boolean D = fi3.D(a1);
                int i3 = ca7Var.K1;
                if (D) {
                    user = li7.s1(i3).X1(Long.valueOf(a1));
                    M0 = null;
                } else {
                    M0 = li7.s1(i3).M0(Long.valueOf(-a1));
                    user = null;
                }
                if (user != null) {
                    str = px2.m(0, user.first_name, user.last_name);
                } else if (M0 != null) {
                    str = M0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743593;
                    } else {
                        i2 = 2131743579;
                    }
                    return am.J2(jh6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743576;
                    } else {
                        i = 2131743571;
                    }
                    return am.J2(am.J2(jh6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return am.J2(am.J2(jh6.M0(2131743572, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return am.J2(am.J2(jh6.M0(2131743573, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return am.J2(am.J2(jh6.M0(2131743574, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static yr4 d(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232155;
        } else {
            i2 = 2131232154;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static zo2 e(int i, String str) {
        String str2;
        wr4 wr4Var = new wr4(i);
        j86 j86Var = new j86(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        j86Var.a(str2);
        zo2 zo2Var = new zo2(wr4Var, j86Var, 0, 0);
        zo2Var.x = true;
        return zo2Var;
    }

    public static zo2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != ca7.c2(((ca7) arrayList.get(i)).K1, ((ca7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static hw1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic f;
        if (eVar != null && tL_forumTopic != null) {
            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(j));
            bundle.putLong("chat_id", j);
            if (i != 0) {
                bundle.putInt("message_id", i);
            } else if (tL_forumTopic.read_inbox_max_id == 0) {
                bundle.putInt("message_id", tL_forumTopic.id);
            }
            bundle.putInt("unread_count", tL_forumTopic.unread_count);
            bundle.putBoolean("historyPreloaded", false);
            hw1 hw1Var = new hw1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ca7(eVar.getCurrentAccount(), message, false, false));
                hw1Var.Qb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    hw1Var.e8 = i;
                }
                return hw1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, li7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (ve2.p0(chat)) {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return jh6.a0(null, null, 2131748073, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return jh6.a0(null, null, 2131748073, str2);
        }
        if (chat == null) {
            return null;
        }
        return chat.title;
    }

    public static CharSequence k(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
        int color;
        int textSize;
        int textSize2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (forumTopic instanceof TLRPC.TL_forumTopic) {
            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) forumTopic;
            Paint.FontMetricsInt fontMetricsInt = null;
            if (tL_forumTopic.id == 1) {
                try {
                    Context context = a.b;
                    if (textPaint == null) {
                        color = jwb.x0(null, jwb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    yr4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = am.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = am.M(14.0f);
                    } else {
                        textSize2 = (int) textPaint.getTextSize();
                    }
                    d.setBounds(0, 0, textSize, textSize2);
                    spannableStringBuilder.append((CharSequence) " ");
                    if (drawableArr != null) {
                        drawableArr[0] = d;
                    }
                    spannableStringBuilder.setSpan(new ImageSpan(d, 2), 0, 1, 33);
                } catch (Exception unused) {
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                spannableStringBuilder.append((CharSequence) " ");
                long j = tL_forumTopic.icon_emoji_id;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                an anVar = new an(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(anVar, 0, 1, 33);
                anVar.top = true;
                anVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                zo2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof j86) {
                    ((j86) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    wo2 wo2Var = new wo2(0, f);
                    wo2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                } else {
                    spannableStringBuilder.setSpan(new ImageSpan(f), 0, 1, 33);
                }
            }
            if (!TextUtils.isEmpty(tL_forumTopic.title)) {
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
            }
            return spannableStringBuilder;
        }
        return "DELETED";
    }

    public static boolean l(ca7 ca7Var) {
        if (ca7Var != null && (ca7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
            return true;
        }
        return false;
    }

    public static ArrayList m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = fi3.n(tL_monoForumDialog.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = tL_monoForumDialog.top_message;
                tL_forumTopic.read_inbox_max_id = tL_monoForumDialog.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = tL_monoForumDialog.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = tL_monoForumDialog.unread_reactions_count;
                tL_forumTopic.unread_count = tL_monoForumDialog.unread_count;
                tL_forumTopic.draft = tL_monoForumDialog.draft;
                tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                tL_forumTopic.from_id = tL_monoForumDialog.peer;
                tL_forumTopic.nopaid_messages_exception = tL_monoForumDialog.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void n(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        hw1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, zc0 zc0Var, lf0 lf0Var) {
        TLObject tLObject;
        if (ve2.p0(chat)) {
            tLObject = li7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        zc0Var.p(chat);
        lf0Var.g(tLObject, zc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, zc0 zc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (ve2.p0(chat)) {
            chat2 = li7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        zc0Var.p(chat);
        imageReceiver.U(chat2, zc0Var, null);
    }

    public static void q(lf0 lf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, ewb ewbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && lf0Var != null) {
            if (tL_forumTopic.id == 1) {
                lf0Var.setAnimatedEmojiDrawable(null);
                Context context = lf0Var.getContext();
                int i2 = jwb.v8;
                yr4 d = d(context, 0.75f, jwb.w0(i2, ewbVar), z2);
                lf0Var.setImageDrawable(d);
                if (d != null) {
                    hxb.x(lf0Var, d, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                lf0Var.setImageDrawable(null);
                pm pmVar = lf0Var.e;
                if (pmVar == null || tL_forumTopic.icon_emoji_id != pmVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    pm pmVar2 = new pm(i, djc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(jwb.x0(null, jwb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = jwb.n0(ewbVar);
                    }
                    pmVar2.setColorFilter(n0);
                    lf0Var.setAnimatedEmojiDrawable(pmVar2);
                }
            } else {
                lf0Var.setAnimatedEmojiDrawable(null);
                lf0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof hw1) {
            hw1 hw1Var = (hw1) lastFragment;
            if ((-hw1Var.a()) == j && hw1Var.getMessagesController().M0(Long.valueOf(j)).forum && hw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) hw1Var.getParentLayout()).h()) {
                    am.g3(new jq1(hw1Var, (byte) 9), 500L);
                } else {
                    z7c.N0(hw1Var);
                }
            }
        }
        if (lastFragment instanceof z7c) {
            z7c z7cVar = (z7c) lastFragment;
            long j2 = z7cVar.a;
            if ((-(-j2)) == j && !z7cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (z7cVar.getParentLayout() != null && ((ActionBarLayout) z7cVar.getParentLayout()).h()) {
                    am.g3(new xr4(z7cVar, (byte) 0), 500L);
                    return;
                }
                z7cVar.I = true;
                hw1 hw1Var2 = new hw1(xz6.k(j2, "chat_id"));
                hw1Var2.Ma = true;
                z7cVar.presentFragment(hw1Var2);
            }
        }
    }
}
