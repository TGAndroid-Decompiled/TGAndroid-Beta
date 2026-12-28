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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public abstract class yhf {
    public static long a;

    public static boolean a(odc odcVar) {
        xic xicVar = odcVar.reason;
        if (!(xicVar instanceof yic) && !(xicVar instanceof bjc)) {
            for (String str : gj7.w1(b6f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
                String[] split = str.split(" ");
                if (split.length >= 2) {
                    String str2 = split[0];
                    if (str2.equals(odcVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final qzc qzcVar, final tub tubVar, final String str, final p5c p5cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final j5 j5Var, boolean z5, boolean z6, boolean z7) {
        ne2 i1;
        vub P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        vub P02;
        cic cicVar;
        if (activity != null) {
            if (qzcVar == null && tubVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (tubVar != null ? 200 : 2000)) {
                if (z5 && tubVar != null && !z4 && (P02 = gj7.w1(j5Var.a).P0(tubVar.id)) != null && (cicVar = P02.groupcall_default_join_as) != null) {
                    final p5c n1 = gj7.w1(j5Var.a).n1(xa7.G1(cicVar));
                    y26.z0(activity, -tubVar.id, j5Var, new ol7() {
                        @Override
                        public final void n(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            tub tubVar2 = tubVar;
                            qzc qzcVar2 = qzcVar;
                            p5c p5cVar2 = n1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            j5 j5Var2 = j5Var;
                            if (!z8 && str2 != null) {
                                whf whfVar = new whf(activity2, tubVar2, qzcVar2, tubVar2, str2, p5cVar2, z9, z10, activity2, eVar2, j5Var2);
                                if (eVar2 != null) {
                                    eVar2.showDialog(whfVar);
                                    return;
                                }
                                return;
                            }
                            yhf.b(qzcVar2, tubVar2, str2, p5cVar2, !z8, z9, z10, false, activity2, eVar2, j5Var2, false, false, false);
                        }
                    });
                } else if (z5 && tubVar != null) {
                    y26.A0(activity, -tubVar.id, j5Var, eVar, !z4 ? 1 : 0, null, new phf(z4, activity, j5Var, tubVar, str, qzcVar, z2, z3, eVar));
                } else if (z6 && !z && (p5cVar instanceof z5c) && tubVar != null && (tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.anonymous && (!pe2.T(tubVar) || tubVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(pe2.W(tubVar) ? 2131742892 : 2131742751, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(pe2.W(tubVar) ? 2131742922 : 2131742814, null);
                    alertDialog$Builder.j(ki6.M0(2131742887, null), new re() {
                        @Override
                        public final void u(ze zeVar2, int i) {
                            yhf.b(qzc.this, tubVar, str, p5cVar, false, z2, z3, z4, activity, eVar, j5Var, false, false, false);
                        }
                    });
                    vs8.z(null, 2131752532, alertDialog$Builder, null);
                } else {
                    if (tubVar != null && p5cVar != null && (P0 = gj7.w1(j5Var.a).P0(tubVar.id)) != null) {
                        if (p5cVar instanceof z5c) {
                            ?? tLObject = new TLObject();
                            P0.groupcall_default_join_as = tLObject;
                            tLObject.user_id = p5cVar.user_id;
                        } else if (p5cVar instanceof v5c) {
                            ?? tLObject2 = new TLObject();
                            P0.groupcall_default_join_as = tLObject2;
                            tLObject2.chat_id = p5cVar.chat_id;
                        } else if (p5cVar instanceof r5c) {
                            ?? tLObject3 = new TLObject();
                            P0.groupcall_default_join_as = tLObject3;
                            tLObject3.channel_id = p5cVar.channel_id;
                        }
                        boolean z8 = P0 instanceof qvb;
                        int i = P0.flags;
                        if (z8) {
                            P0.flags = i | 32768;
                        } else {
                            P0.flags = i | 67108864;
                        }
                    }
                    if (tubVar != null && !z4 && (i1 = gj7.w1(j5Var.a).i1(tubVar.id, false, null)) != null && i1.k()) {
                        mg5.O0((LaunchActivity) activity, j5Var, tubVar, p5cVar, z, str);
                        return;
                    }
                    a = SystemClock.elapsedRealtime();
                    Intent intent = new Intent(activity, VoIPService.class);
                    if (qzcVar != null) {
                        intent.putExtra("user_id", qzcVar.id);
                    } else {
                        intent.putExtra("chat_id", tubVar.id);
                        intent.putExtra("createGroupCall", z4);
                        intent.putExtra("hasFewPeers", z);
                        intent.putExtra("isRtmpStream", z7);
                        intent.putExtra("hash", str);
                        if (p5cVar != null) {
                            intent.putExtra("peerChannelId", p5cVar.channel_id);
                            intent.putExtra("peerChatId", p5cVar.chat_id);
                            intent.putExtra("peerUserId", p5cVar.user_id);
                            intent.putExtra("peerAccessHash", p5cVar.access_hash);
                        }
                    }
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", true);
                    intent.putExtra("video_call", z2);
                    intent.putExtra("can_video_call", z3);
                    intent.putExtra("account", b6f.w0);
                    try {
                        activity.startService(intent);
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                }
            }
        }
    }

    public static int c() {
        boolean z = au3.q(0).N.f;
        boolean z2 = au3.q(0).O.f;
        boolean z3 = au3.q(0).P.f;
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
            if (y21.a) {
                tg4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = y21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(qzc qzcVar, tub tubVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        boolean z4;
        long j;
        j5 j5Var2;
        char c;
        long j2;
        String str2;
        int i;
        String str3;
        int i2;
        String str4;
        if (activity != null) {
            if (qzcVar != null || tubVar != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (qzcVar != null) {
                        j = qzcVar.id;
                    } else {
                        j = -tubVar.id;
                    }
                    long callerId = sharedInstance.getCallerId();
                    if (callerId == j) {
                        j5Var2 = j5Var;
                        if (sharedInstance.getAccount() == j5Var2.a) {
                            if (qzcVar == null && (activity instanceof LaunchActivity)) {
                                if (!TextUtils.isEmpty(str)) {
                                    sharedInstance.setGroupCallHash(str);
                                }
                                mg5.O0((LaunchActivity) activity, j5.a(b6f.w0), null, null, false, null);
                                return;
                            }
                            Intent intent = new Intent(activity, LaunchActivity.class);
                            if (qzcVar != null) {
                                str4 = "voip";
                            } else {
                                str4 = "voip_chat";
                            }
                            activity.startActivity(intent.setAction(str4));
                            return;
                        }
                    } else {
                        j5Var2 = j5Var;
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
                                long n = fj3.n(((d1c) sharedInstance.groupCall.d.n(i3)).peer);
                                if (n != b6f.h(account).e()) {
                                    i4++;
                                    if (sb.length() > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fj3.r(account, n));
                                    if (i4 >= 2) {
                                        break;
                                    }
                                }
                                i3 = i5 + 1;
                            }
                            if (i4 < sharedInstance.groupCall.d.m() - 1) {
                                sb.append(ki6.G((sharedInstance.groupCall.d.m() - 1) - i4, "AndOther", new Object[0]));
                            }
                        } else {
                            j2 = 0;
                        }
                        if (j > j2) {
                            i = 2131742712;
                        } else {
                            i = 2131742711;
                        }
                        str2 = sb.toString();
                    } else {
                        c = 1;
                        j2 = 0;
                        if (callerId > 0) {
                            qzc user = sharedInstance.getUser();
                            str2 = hx2.m(0, user.first_name, user.last_name);
                            if (j > 0) {
                                i = 2131742718;
                            } else {
                                i = 2131742717;
                            }
                        } else {
                            str2 = sharedInstance.getChat().title;
                            if (j > 0) {
                                i = 2131742714;
                            } else {
                                i = 2131742715;
                            }
                        }
                    }
                    if (qzcVar != null) {
                        str3 = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                    } else {
                        str3 = tubVar.title;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    if (callerId < j2) {
                        i2 = 2131742713;
                    } else {
                        i2 = 2131742716;
                    }
                    String M0 = ki6.M0(i2, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    Object[] objArr = new Object[2];
                    objArr[0] = str2;
                    objArr[c] = str3;
                    zeVar.X = nm.X2(ki6.a0(null, null, i, objArr));
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new phf(qzcVar, tubVar, str, z, z2, z3, activity, eVar, j5Var2));
                    vs8.z(null, 2131752532, alertDialog$Builder, null);
                } else if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    if (bool != null) {
                        z4 = bool.booleanValue();
                    } else {
                        z4 = true;
                    }
                    b(qzcVar, tubVar, str, null, false, z, z2, z3, activity, eVar, j5Var, z4, true, false);
                }
            }
        }
    }

    public static void g(Activity activity, int i, h4c h4cVar, boolean z, a1c a1cVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new ca5(activity, i, h4cVar, z, a1cVar, hashSet));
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
        SerializedData serializedData = new SerializedData(h4cVar.getObjectSize());
        h4cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (a1cVar != null) {
            SerializedData serializedData2 = new SerializedData(a1cVar.getObjectSize());
            a1cVar.serializeToStream(serializedData2);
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
            tg4.g(th, true);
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
            i2 = 2131742729;
        } else {
            i2 = 2131742728;
        }
        SpannableStringBuilder X2 = nm.X2(ki6.M0(i2, null));
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        alertDialog$Builder.j(ki6.M0(2131745051, null), new hg(activity, (byte) 4));
        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
        zeVar.setOnDismissListener(new dg(runnable, (byte) 3));
        if (z) {
            i3 = 2131624137;
        } else {
            i3 = 2131624141;
        }
        int i4 = aje.F5;
        alertDialog$Builder.l(i3, 72, aje.v0(null, i4, false), null);
        alertDialog$Builder.m(i4, null);
        alertDialog$Builder.o();
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = gj7.g1();
        LinearLayout m = rh4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        cke.X(textView, aje.d5, null);
        m.addView(textView, nqh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final xfe xfeVar = new xfe(activity);
        xfeVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        xfeVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                xfe xfeVar2 = xfeVar;
                SharedPreferences sharedPreferences = g1;
                switch (b) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        xfeVar2.setChecked(z2);
                        return;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        xfeVar2.setChecked(z4);
                        return;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        xfeVar2.setChecked(z6);
                        return;
                }
            }
        });
        m.addView(xfeVar);
        if (y21.a) {
            final xfe xfeVar2 = new xfe(activity);
            xfeVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            xfeVar2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    xfe xfeVar22 = xfeVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xfeVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xfeVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xfeVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(xfeVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final xfe xfeVar3 = new xfe(activity);
            xfeVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            xfeVar3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    xfe xfeVar22 = xfeVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xfeVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xfeVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xfeVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(xfeVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = ki6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, odc odcVar) {
        for (String str : gj7.w1(b6f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
            String[] split = str.split(" ");
            if (split.length >= 2) {
                String str2 = split[0];
                if (str2.equals(odcVar.call_id + "")) {
                    try {
                        k(activity, null, odcVar.video, odcVar.call_id, Long.parseLong(split[1]), b6f.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, dwe dweVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = y21.a;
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
        int i2 = 1;
        LinearLayout m = rh4.m(activity, 1);
        int M = nm.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        cke.X(textView, aje.d5, null);
        g59.p(textView, 17, null, 2131742701);
        m.addView(textView);
        final ?? view = new View(activity);
        view.c = new Paint();
        view.d = (byte) 5;
        view.e = 0;
        view.a = BitmapFactory.decodeResource(view.getResources(), 2131231467).extractAlpha();
        view.b = BitmapFactory.decodeResource(view.getResources(), 2131231466).extractAlpha();
        m.addView((View) view, nqh.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        z20 z20Var = new z20((byte) 16);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        int i3 = 0;
        while (i3 < 9) {
            if (strArr[i3] != null) {
                ni2 ni2Var = new ni2(activity, i2);
                ni2Var.setClipToPadding(false);
                ni2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = ki6.M0(2131745980, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = ki6.M0(2131745979, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = ki6.M0(2131745985, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = ki6.M0(2131745983, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = ki6.M0(2131745984, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = ki6.M0(2131745987, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = ki6.M0(2131745982, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = ki6.M0(2131745981, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = ki6.M0(2131745986, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ni2Var.e(str3, null, false, false, false);
                ni2Var.setOnClickListener(z20Var);
                ni2Var.setTag(strArr[i3]);
                linearLayout.addView(ni2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, nqh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(ki6.M0(2131742852, null));
        editTextBoldCursor.setInputType(147457);
        cke.X(editTextBoldCursor, aje.d5, null);
        cke.D(editTextBoldCursor, aje.n5, null);
        editTextBoldCursor.setBackground(null);
        cke.F(editTextBoldCursor, aje.o5, aje.p5, aje.k7, null);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, nqh.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ni2 ni2Var2 = new ni2(activity, 1);
        lde ldeVar = new lde(zArr, ni2Var2, (byte) 17);
        ni2Var2.e(ki6.M0(2131752547, null), null, true, false, false);
        ni2Var2.setClipToPadding(false);
        ni2Var2.setOnClickListener(ldeVar);
        m.addView(ni2Var2, nqh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        vs8.y(textView2, aje.l5, null, null, 2131752546);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setOnClickListener(ldeVar);
        m.addView(textView2);
        ni2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = ki6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(ki6.M0(2131745196, null), new t6a((byte) 8));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new ri8(dweVar, (byte) 17));
        final ze zeVar = alertDialog$Builder.a;
        if (y21.a && file4.exists()) {
            vhf vhfVar = new vhf(activity, file4, (byte) 0);
            zeVar.v0 = "Send log";
            zeVar.w0 = vhfVar;
        }
        zeVar.show();
        zeVar.getWindow().setSoftInputMode(3);
        final View d = zeVar.d(-1);
        d.setEnabled(false);
        view.setOnRatingChangeListener(new eo0(d));
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ni2 ni2Var3;
                qj0 qj0Var = qj0.this;
                int rating = qj0Var.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                ze zeVar2 = zeVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        qj0Var.setVisibility(8);
                        textView.setVisibility(8);
                        zeVar2.setTitle(ki6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ni2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(ki6.M0(2131745196, null).toUpperCase());
                        return;
                    }
                }
                int i4 = b6f.w0;
                ?? tLMethod = new TLMethod();
                tLMethod.rating = qj0Var.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    if (((ni2) linearLayout2.getChildAt(i5)).b()) {
                        arrayList.add("#" + ni2Var3.getTag());
                    }
                }
                if (tLMethod.rating < 5) {
                    tLMethod.comment = editTextBoldCursor2.getText().toString();
                } else {
                    tLMethod.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    tLMethod.comment += " " + TextUtils.join(" ", arrayList);
                }
                ?? tLObject = new TLObject();
                tLMethod.peer = tLObject;
                tLObject.access_hash = j2;
                tLObject.id = j;
                tLMethod.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new av(i4, zArr2, file5, (v8e) tLMethod, arrayList, activity));
                zeVar2.dismiss();
            }
        });
    }

    public static void l(tub tubVar, String str, boolean z, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        boolean z2;
        int i;
        int i2;
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(b6f.w0).getConnectionState() != 3) {
            if (Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            if (z2) {
                i = 2131742721;
            } else {
                i = 2131742719;
            }
            String M0 = ki6.M0(i, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (z2) {
                i2 = 2131742800;
            } else {
                i2 = 2131742801;
            }
            zeVar.X = ki6.M0(i2, null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            if (z2) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(ki6.M0(2131742720, null), new uhf(activity, intent, (byte) 0));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        f(null, tubVar, str, false, false, z, bool, activity, eVar, j5Var);
    }

    public static void m(defpackage.qzc r10, boolean r11, boolean r12, android.app.Activity r13, defpackage.rzc r14, defpackage.j5 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yhf.m(qzc, boolean, boolean, android.app.Activity, rzc, j5):void");
    }
}
