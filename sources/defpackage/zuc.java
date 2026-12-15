package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public abstract class zuc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            for (String str : ij7.s1(wkc.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
                String[] split = str.split(" ");
                if (split.length >= 2) {
                    String str2 = split[0];
                    if (str2.equals(tL_messageActionPhoneCall.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final TLRPC.User user, final TLRPC.Chat chat, final String str, final TLRPC.InputPeer inputPeer, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final k5 k5Var, boolean z5, boolean z6, boolean z7) {
        ze2 g1;
        TLRPC.ChatFull N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull N02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? 200 : 2000)) {
                if (z5 && chat != null && !z4 && (N02 = ij7.s1(k5Var.a).N0(chat.id)) != null && (peer = N02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer j1 = ij7.s1(k5Var.a).j1(xa7.C1(peer));
                    l26.y0(activity, -chat.id, k5Var, new nl7() {
                        @Override
                        public final void n(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = j1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (!z8 && str2 != null) {
                                xuc xucVar = new xuc(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                                if (eVar2 != null) {
                                    eVar2.showDialog(xucVar);
                                    return;
                                }
                                return;
                            }
                            zuc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                        }
                    });
                } else if (z5 && chat != null) {
                    l26.z0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new suc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                } else if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!bf2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fi6.M0(bf2.W(chat) ? 2131743001 : 2131742860, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(bf2.W(chat) ? 2131743031 : 2131742923, null);
                    alertDialog$Builder.j(fi6.M0(2131742996, null), new vd() {
                        @Override
                        public final void o(de deVar2, int i) {
                            zuc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    zs8.z(null, 2131752564, alertDialog$Builder, null);
                } else {
                    if (chat != null && inputPeer != null && (N0 = ij7.s1(k5Var.a).N0(chat.id)) != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            N0.groupcall_default_join_as = tL_peerUser;
                            tL_peerUser.user_id = inputPeer.user_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                            N0.groupcall_default_join_as = tL_peerChat;
                            tL_peerChat.chat_id = inputPeer.chat_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                            N0.groupcall_default_join_as = tL_peerChannel;
                            tL_peerChannel.channel_id = inputPeer.channel_id;
                        }
                        boolean z8 = N0 instanceof TLRPC.TL_chatFull;
                        int i = N0.flags;
                        if (z8) {
                            N0.flags = i | 32768;
                        } else {
                            N0.flags = i | 67108864;
                        }
                    }
                    if (chat != null && !z4 && (g1 = ij7.s1(k5Var.a).g1(chat.id, false, null)) != null && g1.k()) {
                        sf5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
                        return;
                    }
                    a = SystemClock.elapsedRealtime();
                    Intent intent = new Intent(activity, VoIPService.class);
                    if (user != null) {
                        intent.putExtra("user_id", user.id);
                    } else {
                        intent.putExtra("chat_id", chat.id);
                        intent.putExtra("createGroupCall", z4);
                        intent.putExtra("hasFewPeers", z);
                        intent.putExtra("isRtmpStream", z7);
                        intent.putExtra("hash", str);
                        if (inputPeer != null) {
                            intent.putExtra("peerChannelId", inputPeer.channel_id);
                            intent.putExtra("peerChatId", inputPeer.chat_id);
                            intent.putExtra("peerUserId", inputPeer.user_id);
                            intent.putExtra("peerAccessHash", inputPeer.access_hash);
                        }
                    }
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", true);
                    intent.putExtra("video_call", z2);
                    intent.putExtra("can_video_call", z3);
                    intent.putExtra("account", wkc.t0);
                    try {
                        activity.startService(intent);
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                }
            }
        }
    }

    public static int c() {
        boolean z = it3.q(0).K.f;
        boolean z2 = it3.q(0).L.f;
        boolean z3 = it3.q(0).M.f;
        if (z || z2 || z3) {
            if (z && !z2 && !z3) {
                return 3;
            }
            if (z && z2 && !z3) {
                return 1;
            }
            if (z && z2 && z3) {
                return 2;
            }
            if (o21.a) {
                zf4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
            }
        }
        return 0;
    }

    public static String d(String str) {
        Calendar calendar = Calendar.getInstance();
        return new File(a.b.getExternalFilesDir(null), String.format(Locale.US, "logs/%02d_%02d_%04d_%02d_%02d_%02d_%s.txt", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), str)).getAbsolutePath();
    }

    public static String e(String str) {
        File file = new File(a.b.getCacheDir(), "voip_logs");
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z = o21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        boolean z4;
        long j;
        k5 k5Var2;
        char c;
        long j2;
        String str2;
        int i;
        String str3;
        int i2;
        String str4;
        if (activity != null) {
            if (user != null || chat != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (user != null) {
                        j = user.id;
                    } else {
                        j = -chat.id;
                    }
                    long callerId = sharedInstance.getCallerId();
                    if (callerId == j) {
                        k5Var2 = k5Var;
                        if (sharedInstance.getAccount() == k5Var2.a) {
                            if (user == null && (activity instanceof LaunchActivity)) {
                                if (!TextUtils.isEmpty(str)) {
                                    sharedInstance.setGroupCallHash(str);
                                }
                                sf5.N0((LaunchActivity) activity, k5.a(wkc.t0), null, null, false, null);
                                return;
                            }
                            Intent intent = new Intent(activity, LaunchActivity.class);
                            if (user != null) {
                                str4 = "voip";
                            } else {
                                str4 = "voip_chat";
                            }
                            activity.startActivity(intent.setAction(str4));
                            return;
                        }
                    } else {
                        k5Var2 = k5Var;
                    }
                    if (sharedInstance.isConference()) {
                        StringBuilder sb = new StringBuilder();
                        c = 1;
                        if (sharedInstance.groupCall != null) {
                            int account = sharedInstance.getAccount();
                            int i3 = 0;
                            int i4 = 0;
                            j2 = 0;
                            while (i3 < sharedInstance.groupCall.d.m()) {
                                int i5 = i3;
                                long n = ri3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i3)).peer);
                                if (n != wkc.h(account).e()) {
                                    i4++;
                                    if (sb.length() > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ri3.r(account, n));
                                    if (i4 >= 2) {
                                        break;
                                    }
                                }
                                i3 = i5 + 1;
                            }
                            if (i4 < sharedInstance.groupCall.d.m() - 1) {
                                sb.append(fi6.G((sharedInstance.groupCall.d.m() - 1) - i4, "AndOther", new Object[0]));
                            }
                        } else {
                            j2 = 0;
                        }
                        if (j > j2) {
                            i = 2131742821;
                        } else {
                            i = 2131742820;
                        }
                        str2 = sb.toString();
                    } else {
                        c = 1;
                        j2 = 0;
                        if (callerId > 0) {
                            TLRPC.User user2 = sharedInstance.getUser();
                            str2 = by2.m(0, user2.first_name, user2.last_name);
                            if (j > 0) {
                                i = 2131742827;
                            } else {
                                i = 2131742826;
                            }
                        } else {
                            str2 = sharedInstance.getChat().title;
                            if (j > 0) {
                                i = 2131742823;
                            } else {
                                i = 2131742824;
                            }
                        }
                    }
                    if (user != null) {
                        str3 = by2.m(0, user.first_name, user.last_name);
                    } else {
                        str3 = chat.title;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    if (callerId < j2) {
                        i2 = 2131742822;
                    } else {
                        i2 = 2131742825;
                    }
                    String M0 = fi6.M0(i2, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    Object[] objArr = new Object[2];
                    objArr[0] = str2;
                    objArr[c] = str3;
                    deVar.U = bm.V2(fi6.a0(null, null, i, objArr));
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new suc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
                    zs8.z(null, 2131752564, alertDialog$Builder, null);
                } else if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    if (bool != null) {
                        z4 = bool.booleanValue();
                    } else {
                        z4 = true;
                    }
                    b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, z4, true, false);
                }
            }
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new k85(activity, i, inputGroupCall, z, groupCall, hashSet));
            return;
        }
        a = SystemClock.elapsedRealtime();
        Intent intent = new Intent(activity, VoIPService.class);
        intent.putExtra("chat_id", 0L);
        int i2 = 0;
        intent.putExtra("createGroupCall", false);
        intent.putExtra("hasFewPeers", false);
        intent.putExtra("isRtmpStream", false);
        intent.putExtra("hash", (String) null);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", true);
        intent.putExtra("video_call", false);
        SerializedData serializedData = new SerializedData(inputGroupCall.getObjectSize());
        inputGroupCall.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (groupCall != null) {
            SerializedData serializedData2 = new SerializedData(groupCall.getObjectSize());
            groupCall.serializeToStream(serializedData2);
            intent.putExtra("joinConferenceCall", serializedData2.toByteArray());
        }
        if (hashSet != null) {
            long[] jArr = new long[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jArr[i2] = ((Long) it.next()).longValue();
                i2++;
            }
            intent.putExtra("inviteUsers", jArr);
        }
        intent.putExtra("account", i);
        intent.putExtra("video_call", z);
        intent.putExtra("can_video_call", true);
        try {
            activity.startService(intent);
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z;
        int i2;
        int i3;
        if (i == 102) {
            z = true;
        } else {
            z = false;
        }
        if (activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") && (!z || activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        if (z) {
            i2 = 2131742838;
        } else {
            i2 = 2131742837;
        }
        SpannableStringBuilder V2 = bm.V2(fi6.M0(i2, null));
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(fi6.M0(2131745129, null), new jf(activity, (byte) 4));
        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
        deVar.setOnDismissListener(new pe(runnable, (byte) 3));
        if (z) {
            i3 = 2131624120;
        } else {
            i3 = 2131624124;
        }
        int i4 = vxb.F5;
        alertDialog$Builder.l(i3, 72, vxb.v0(null, i4, false), null);
        alertDialog$Builder.m(i4, null);
        alertDialog$Builder.o();
    }

    public static void i(Activity activity) {
        final SharedPreferences e1 = ij7.e1();
        LinearLayout k = zu2.k(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        xyb.X(textView, vxb.d5, null);
        k.addView(textView, x2f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final tub tubVar = new tub(activity);
        tubVar.f("Force TCP", e1.getBoolean("dbg_force_tcp_in_calls", false), false);
        tubVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                tub tubVar2 = tubVar;
                SharedPreferences sharedPreferences = e1;
                switch (b) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        tubVar2.setChecked(z2);
                        return;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        tubVar2.setChecked(z4);
                        return;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        tubVar2.setChecked(z6);
                        return;
                }
            }
        });
        k.addView(tubVar);
        if (o21.a) {
            final tub tubVar2 = new tub(activity);
            tubVar2.f("Dump detailed stats", e1.getBoolean("dbg_dump_call_stats", false), false);
            tubVar2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    tub tubVar22 = tubVar2;
                    SharedPreferences sharedPreferences = e1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tubVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tubVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tubVar22.setChecked(z6);
                            return;
                    }
                }
            });
            k.addView(tubVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final tub tubVar3 = new tub(activity);
            tubVar3.f("Enable ConnectionService", e1.getBoolean("dbg_force_connection_service", false), false);
            tubVar3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    tub tubVar22 = tubVar3;
                    SharedPreferences sharedPreferences = e1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tubVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tubVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tubVar22.setChecked(z6);
                            return;
                    }
                }
            });
            k.addView(tubVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = fi6.M0(2131751604, null);
        alertDialog$Builder.n(k);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, koc kocVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = o21.a;
        File file2 = new File(a.b.getExternalFilesDir(null), "logs");
        String[] list = file2.list();
        if (list != null) {
            for (String str4 : list) {
                if (str4.endsWith("voip" + j + ".txt")) {
                    file = new File(file2, str4);
                    break;
                }
            }
        }
        File file3 = new File(a.b.getCacheDir(), "voip_logs");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        file = new File(file3, j + ".log");
        final File file4 = file;
        final int[] iArr = {0};
        LinearLayout k = zu2.k(activity, 1);
        int M = bm.M(16.0f);
        k.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        xyb.X(textView, vxb.d5, null);
        ms9.p(textView, 17, null, 2131742810);
        k.addView(textView);
        final ?? view = new View(activity);
        view.c = new Paint();
        view.d = (byte) 5;
        view.e = 0;
        view.a = BitmapFactory.decodeResource(view.getResources(), 2131231464).extractAlpha();
        view.b = BitmapFactory.decodeResource(view.getResources(), 2131231463).extractAlpha();
        k.addView((View) view, x2f.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        f20 f20Var = new f20((byte) 16);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (strArr[i2] != null) {
                dj2 dj2Var = new dj2(activity, 1);
                dj2Var.setClipToPadding(false);
                dj2Var.setTag(strArr[i2]);
                switch (i2) {
                    case 0:
                        M0 = fi6.M0(2131746058, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = fi6.M0(2131746057, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = fi6.M0(2131746063, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = fi6.M0(2131746061, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = fi6.M0(2131746062, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = fi6.M0(2131746065, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = fi6.M0(2131746060, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = fi6.M0(2131746059, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = fi6.M0(2131746064, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                dj2Var.e(str3, null, false, false, false);
                dj2Var.setOnClickListener(f20Var);
                dj2Var.setTag(strArr[i2]);
                linearLayout.addView(dj2Var);
            }
        }
        k.addView(linearLayout, x2f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(fi6.M0(2131742961, null));
        editTextBoldCursor.setInputType(147457);
        xyb.X(editTextBoldCursor, vxb.d5, null);
        xyb.D(editTextBoldCursor, vxb.n5, null);
        editTextBoldCursor.setBackground(null);
        xyb.F(editTextBoldCursor, vxb.o5, vxb.p5, vxb.k7, null);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        k.addView(editTextBoldCursor, x2f.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final dj2 dj2Var2 = new dj2(activity, 1);
        yrb yrbVar = new yrb(zArr, dj2Var2, (byte) 17);
        dj2Var2.e(fi6.M0(2131752579, null), null, true, false, false);
        dj2Var2.setClipToPadding(false);
        dj2Var2.setOnClickListener(yrbVar);
        k.addView(dj2Var2, x2f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        zs8.y(textView2, vxb.l5, null, null, 2131752578);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setOnClickListener(yrbVar);
        k.addView(textView2);
        dj2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = fi6.M0(2131752589, null);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(fi6.M0(2131745274, null), new gja((byte) 3));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.a.setOnDismissListener(new vi8(kocVar, (byte) 16));
        final de deVar = alertDialog$Builder.a;
        if (o21.a && file4.exists()) {
            u0a u0aVar = new u0a(activity, file4, (byte) 26);
            deVar.s0 = "Send log";
            deVar.t0 = u0aVar;
        }
        deVar.show();
        deVar.getWindow().setSoftInputMode(3);
        final View d = deVar.d(-1);
        d.setEnabled(false);
        view.setOnRatingChangeListener(new nn0(d));
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                dj2 dj2Var3;
                aj0 aj0Var = aj0.this;
                int rating = aj0Var.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                de deVar2 = deVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        aj0Var.setVisibility(8);
                        textView.setVisibility(8);
                        deVar2.setTitle(fi6.M0(2131752580, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            dj2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(fi6.M0(2131745274, null).toUpperCase());
                        return;
                    }
                }
                int i3 = wkc.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = aj0Var.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < linearLayout2.getChildCount(); i4++) {
                    if (((dj2) linearLayout2.getChildAt(i4)).b()) {
                        arrayList.add("#" + dj2Var3.getTag());
                    }
                }
                if (setcallrating.rating < 5) {
                    setcallrating.comment = editTextBoldCursor2.getText().toString();
                } else {
                    setcallrating.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    setcallrating.comment += " " + TextUtils.join(" ", arrayList);
                }
                TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
                setcallrating.peer = tL_inputPhoneCall;
                tL_inputPhoneCall.access_hash = j2;
                tL_inputPhoneCall.id = j;
                setcallrating.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new ou(i3, zArr2, file5, setcallrating, arrayList, activity));
                deVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        for (String str : ij7.s1(wkc.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
            String[] split = str.split(" ");
            if (split.length >= 2) {
                String str2 = split[0];
                if (str2.equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), wkc.t0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void l(TLRPC.Chat chat, String str, boolean z, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        int i;
        int i2;
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(wkc.t0).getConnectionState() != 3) {
            boolean z2 = false;
            if (Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0) {
                z2 = true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            if (z2) {
                i = 2131742830;
            } else {
                i = 2131742828;
            }
            String M0 = fi6.M0(i, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (z2) {
                i2 = 2131742909;
            } else {
                i2 = 2131742910;
            }
            deVar.U = fi6.M0(i2, null);
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
            if (z2) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(fi6.M0(2131742829, null), new wuc(activity, intent, (byte) 1));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
    }

    public static void m(org.telegram.tgnet.TLRPC.User r10, boolean r11, boolean r12, android.app.Activity r13, org.telegram.tgnet.TLRPC.UserFull r14, defpackage.k5 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuc.m(org.telegram.tgnet.TLRPC$User, boolean, boolean, android.app.Activity, org.telegram.tgnet.TLRPC$UserFull, k5):void");
    }
}
