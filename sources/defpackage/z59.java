package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class z59 implements rm9 {
    public int a = 0;
    public final Context b;
    public final ProfileActivity c;

    public z59(ProfileActivity profileActivity, Context context) {
        this.c = profileActivity;
        this.b = context;
    }

    public final void a(Context context, int i) {
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j;
        Long l;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = v18.u1;
        if (i == 0) {
            this.c.getUserConfig().Y = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.v7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.v7;
            profileActivity2.getContactsController().A(0L, false);
        } else if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.v7;
            profileActivity3.getContactsController().K();
        } else if (i == 3) {
            this.c.getMessagesController().A0();
        } else if (i == 4) {
            g31.a = !g31.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g31.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.v7;
            profileActivity4.x4();
            this.c.d.f();
            if (g31.a) {
                wz8.r(a.s, new StringBuilder("app start time = "));
                try {
                    pj4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else if (i == 5) {
            hwa.u0 = !hwa.u0;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putBoolean("inappCamera", hwa.u0);
            edit.apply();
        } else if (i == 6) {
            sr7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.b(new qp7(messagesStorage, (byte) 15));
            DictationLid.b();
            ngf.a();
            hwa.C(false);
            ny6.h(ny6.h(ny6.h(ny6.h(ny6.h(ny6.h(ny6.h(ny6.h(ny6.h(ep7.e1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            taf.a();
            i6 = ((e) this.c).currentAccount;
            ep7.s1(i6).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            hwa.I = 0;
            hwa.N = 0;
            hwa.Q = false;
            hwa.O = false;
            hwa.P = false;
            hwa.Y0 = 3;
            hwa.Z0 = 3;
            hwa.a1 = 3;
            hwa.r1 = 3;
            hwa.a0 = 2;
            hwa.P(2);
            hwa.G(false);
            hwa.F(false);
            hwa.B(false);
            i7 = ((e) this.c).currentAccount;
            ki2 e2 = ki2.e(i7);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i11, new Object[0]);
            au9.h0();
            i8 = ((e) this.c).currentAccount;
            jm8.e(i8).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().d4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            ny6.h(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str6 : sharedPreferences.getAll().keySet()) {
                if (str6.contains("show_gift_for_") || str6.contains("bdayhint_") || str6.contains("bdayanim_") || str6.startsWith("ask_paid_message_") || str6.startsWith("topicssidetabs")) {
                    edit2.remove(str6);
                }
            }
            edit2.apply();
            i9 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = ep7.s1(i9).c4.edit();
            i10 = ((e) this.c).currentAccount;
            for (String str7 : ep7.s1(i10).c4.getAll().keySet()) {
                if (str7.startsWith("dialog_bar_botver")) {
                    edit3.remove(str7);
                }
            }
            edit3.apply();
        } else if (i == 7) {
            u5d.i(this.c.getParentActivity());
        } else if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
        } else if (i == 10) {
            sr7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.b(new lp7(messagesStorage2, -1, (byte) 2));
        } else if (i == 11) {
            hwa.U = !hwa.U;
            SharedPreferences.Editor edit4 = ep7.e1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", hwa.U);
            edit4.apply();
        } else if (i == 12) {
            hwa.f1 = null;
            hwa.x();
            v18.e().k(v18.V4, new Object[0]);
        } else if (i == 13) {
            Set set = this.c.getMessagesController().A3;
            set.add("VALIDATE_PHONE_NUMBER");
            set.add("VALIDATE_PASSWORD");
            this.c.getNotificationCenter().k(i11, new Object[0]);
        } else {
            try {
                if (i == 14) {
                    a.b.deleteDatabase("webview.db");
                    a.b.deleteDatabase("webviewCache.db");
                    WebStorage.getInstance().deleteAllData();
                    WebView webView = new WebView(a.b);
                    webView.clearHistory();
                    webView.destroy();
                } else if (i == 15) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.removeAllCookies(null);
                    cookieManager.flush();
                } else if (i == 16) {
                    hwa.J();
                    Activity parentActivity = this.c.getParentActivity();
                    if (hwa.F0) {
                        i5 = 2131751577;
                    } else {
                        i5 = 2131751578;
                    }
                    Toast.makeText(parentActivity, on6.M0(i5, null), 0).show();
                } else if (i == 17) {
                    hwa.V = !hwa.V;
                    SharedPreferences.Editor edit5 = ep7.e1().edit();
                    edit5.putBoolean("forceDisableTabletMode", hwa.V);
                    edit5.apply();
                    Activity X = cm.X(context);
                    Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                    X.finishAffinity();
                    X.startActivity(launchIntentForPackage);
                    System.exit(0);
                } else if (i == 18) {
                    q8f.a((LaunchActivity) this.c.getParentActivity(), !hwa.t1, true);
                } else if (i == 19) {
                    this.c.getMessagesController().a3(true);
                    TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                    tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                    tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                    this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new x59(this, (byte) 0));
                } else if (i == 20) {
                    int i12 = ConnectionsManager.CPU_COUNT;
                    int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                    StringBuilder sb = new StringBuilder();
                    int i13 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    long j6 = 0;
                    long j7 = 0;
                    long j8 = 0;
                    long j9 = 0;
                    long j10 = 0;
                    long j11 = 0;
                    while (true) {
                        j = j3;
                        if (i13 >= i12) {
                            break;
                        }
                        Long k1 = cm.k1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_min_freq");
                        Long k12 = cm.k1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_cur_freq");
                        Long k13 = cm.k1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_max_freq");
                        Long k14 = cm.k1("/sys/devices/system/cpu/cpu" + i13 + "/cpu_capacity");
                        sb.append("#");
                        sb.append(i13);
                        sb.append(" ");
                        if (k1 != null) {
                            sb.append("min=");
                            long longValue = k1.longValue();
                            i4 = i13;
                            sb.append(longValue / 1000);
                            sb.append(" ");
                            j5++;
                            j4 = (k1.longValue() / 1000) + j4;
                        } else {
                            i4 = i13;
                        }
                        if (k12 != null) {
                            sb.append("cur=");
                            j2 = j4;
                            sb.append(k12.longValue() / 1000);
                            sb.append(" ");
                            j6 += k12.longValue() / 1000;
                            j7++;
                        } else {
                            j2 = j4;
                        }
                        if (k13 != null) {
                            sb.append("max=");
                            sb.append(k13.longValue() / 1000);
                            sb.append(" ");
                            j8 = (k13.longValue() / 1000) + j8;
                            j9++;
                        }
                        if (k14 != null) {
                            sb.append("cpc=");
                            sb.append(k14);
                            sb.append(" ");
                            j10 = k14.longValue() + j10;
                            j11++;
                        }
                        sb.append("\n");
                        i13 = i4 + 1;
                        j3 = j;
                        j4 = j2;
                    }
                    long j12 = j4;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Build.MANUFACTURER);
                    sb2.append(", ");
                    sb2.append(Build.MODEL);
                    sb2.append(" (");
                    sb2.append(Build.PRODUCT);
                    sb2.append(", ");
                    sb2.append(Build.DEVICE);
                    sb2.append(")  (android ");
                    int i14 = Build.VERSION.SDK_INT;
                    sb2.append(i14);
                    sb2.append(")\n");
                    if (i14 >= 31) {
                        sb2.append("SoC: ");
                        sb2.append(Build.SOC_MANUFACTURER);
                        sb2.append(", ");
                        sb2.append(Build.SOC_MODEL);
                        sb2.append("\n");
                    }
                    String l1 = cm.l1("/sys/kernel/gpu/gpu_model");
                    if (l1 != null) {
                        sb2.append("GPU: ");
                        sb2.append(l1);
                        Long k15 = cm.k1("/sys/kernel/gpu/gpu_min_clock");
                        Long k16 = cm.k1("/sys/kernel/gpu/gpu_mm_min_clock");
                        Long k17 = cm.k1("/sys/kernel/gpu/gpu_max_clock");
                        if (k15 != null) {
                            sb2.append(", min=");
                            long longValue2 = k15.longValue();
                            l = k16;
                            sb2.append(longValue2 / 1000);
                        } else {
                            l = k16;
                        }
                        if (l != null) {
                            sb2.append(", mmin=");
                            sb2.append(l.longValue() / 1000);
                        }
                        if (k17 != null) {
                            sb2.append(", max=");
                            sb2.append(k17.longValue() / 1000);
                        }
                        sb2.append("\n");
                    }
                    ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                    sb2.append("GLES Version: ");
                    sb2.append(deviceConfigurationInfo.getGlEsVersion());
                    sb2.append("\nMemory: class=");
                    sb2.append(cm.j0(memoryClass << 20, false, false));
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                    sb2.append(", total=");
                    sb2.append(cm.j0(memoryInfo.totalMem, false, false));
                    sb2.append(", avail=");
                    sb2.append(cm.j0(memoryInfo.availMem, false, false));
                    sb2.append(", low?=");
                    sb2.append(memoryInfo.lowMemory);
                    sb2.append(" (threshold=");
                    sb2.append(cm.j0(memoryInfo.threshold, false, false));
                    sb2.append(")\nCurrent class: ");
                    sb2.append(hwa.w(hwa.o()));
                    sb2.append(", measured: ");
                    sb2.append(hwa.w(hwa.u()));
                    if (i14 >= 31) {
                        sb2.append(", suggest=");
                        sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                    }
                    sb2.append("\n");
                    sb2.append(i12);
                    sb2.append(" CPUs");
                    if (j5 > j) {
                        sb2.append(", avgMinFreq=");
                        sb2.append(j12 / j5);
                    }
                    if (j7 > j) {
                        sb2.append(", avgCurFreq=");
                        sb2.append(j6 / j7);
                    }
                    if (j9 > j) {
                        sb2.append(", avgMaxFreq=");
                        sb2.append(j8 / j9);
                    }
                    if (j11 > j) {
                        sb2.append(", avgCapacity=");
                        sb2.append(j10 / j11);
                    }
                    sb2.append("\n");
                    sb2.append((CharSequence) sb);
                    ProfileActivity.e3("video/avc", sb2);
                    ProfileActivity.e3("video/hevc", sb2);
                    ProfileActivity.e3("video/x-vnd.on2.vp8", sb2);
                    ProfileActivity.e3("video/x-vnd.on2.vp9", sb2);
                    this.c.showDialog(new y59(this, this.c.getParentActivity(), sb2.toString()));
                } else if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.D0, this.c.getParentActivity());
                    alertDialog$Builder.a.V = "Force performance class";
                    int o = hwa.o();
                    int u = hwa.u();
                    if (o == 2) {
                        str = "**HIGH**";
                    } else {
                        str = "HIGH";
                    }
                    String str8 = "";
                    if (u != 2) {
                        str2 = "";
                    } else {
                        str2 = " (measured)";
                    }
                    SpannableStringBuilder V2 = cm.V2(str.concat(str2));
                    if (o == 1) {
                        str3 = "**AVERAGE**";
                    } else {
                        str3 = "AVERAGE";
                    }
                    if (u != 1) {
                        str4 = "";
                    } else {
                        str4 = " (measured)";
                    }
                    SpannableStringBuilder V22 = cm.V2(str3.concat(str4));
                    if (o == 0) {
                        str5 = "**LOW**";
                    } else {
                        str5 = "LOW";
                    }
                    if (u == 0) {
                        str8 = " (measured)";
                    }
                    alertDialog$Builder.e(new CharSequence[]{V2, V22, cm.V2(str5.concat(str8))}, new jd3(u, (byte) 1));
                    wz8.z("Cancel", 2131752564, alertDialog$Builder, null);
                } else if (i == 23) {
                    boolean g0 = ox3.g0(this.c.getParentActivity());
                    ep7.e1().edit().putBoolean("dual_available", !g0).apply();
                    Activity parentActivity2 = this.c.getParentActivity();
                    if (!g0) {
                        i3 = 2131751592;
                    } else {
                        i3 = 2131751594;
                    }
                    Toast.makeText(parentActivity2, on6.M0(i3, null), 0).show();
                } else if (i == 24) {
                    hwa.M();
                    for (int i15 = 0; i15 < this.c.getParentLayout().getFragmentStack().size(); i15++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i15)).clearSheets();
                    }
                } else if (i == 25) {
                    hwa.L();
                } else if (i == 26) {
                    hwa.K();
                } else if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                } else if (i == 29) {
                    tq0.a();
                    ss0.b();
                    lr0.a();
                    wta.c();
                } else if (i == 30) {
                    k60.a();
                } else if (i == 32) {
                    hwa.I();
                } else if (i == 33) {
                    hwa.N0 = !hwa.N0;
                    SharedPreferences.Editor edit6 = ep7.e1().edit();
                    edit6.putBoolean("debugVideoQualities", hwa.N0);
                    edit6.apply();
                } else if (i == 34) {
                    hwa.R0 = !hwa.R0;
                    cm.a = null;
                    SharedPreferences.Editor edit7 = ep7.e1().edit();
                    edit7.putBoolean("useSystemBoldFont", hwa.R0);
                    edit7.apply();
                } else if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    ep7.s1(i2).a3(true);
                } else if (i == 36) {
                    hwa.m = !hwa.m;
                    SharedPreferences.Editor edit8 = ep7.e1().edit();
                    edit8.putBoolean("forceForumTabs", hwa.m);
                    edit8.apply();
                } else if (i == 37) {
                    pj4.j();
                    pj4.c(true);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.ChatParticipant chatParticipant;
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        char c;
        String str7;
        String str8;
        int i4;
        ProfileActivity profileActivity = this.c;
        if (i == profileActivity.D3) {
            int i5 = this.a + 1;
            this.a = i5;
            if (i5 < 2) {
                boolean z = g31.a;
                try {
                    Toast.makeText(profileActivity.getParentActivity(), on6.M0(2131751584, "DebugMenuLongPress"), 0).show();
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return true;
                }
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
            String M0 = on6.M0(2131751605, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            String M02 = on6.M0(2131751588, null);
            String M03 = on6.M0(2131751582, null);
            String M04 = on6.M0(2131751581, null);
            String M05 = on6.M0(2131751580, null);
            boolean z2 = g31.a;
            if (hwa.u0) {
                str = "DebugMenuDisableCamera";
                i2 = 2131751599;
            } else {
                str = "DebugMenuEnableCamera";
                i2 = 2131751591;
            }
            String M06 = on6.M0(i2, str);
            String M07 = on6.M0(2131751602, "DebugMenuClearMediaCache");
            String M08 = on6.M0(2131751604, null);
            a.t();
            a.m();
            String M09 = on6.M0(2131751603, "DebugMenuCheckAppUpdate");
            String M010 = on6.M0(2131751583, "DebugMenuReadAllDialogs");
            String M011 = on6.M0(2131751600, null);
            if (hwa.F0) {
                i3 = 2131751597;
            } else {
                i3 = 2131751589;
            }
            String M012 = on6.M0(i3, null);
            cm.S1();
            if (ox3.g0(profileActivity.getParentActivity())) {
                str2 = "DebugMenuDualOff";
            } else {
                str2 = "DebugMenuDualOn";
            }
            String N0 = on6.N0(str2);
            if (hwa.X) {
                str3 = "back to TextureView in stories";
            } else {
                str3 = "use SurfaceView in stories";
            }
            if (!hwa.Z) {
                str4 = "Enable Invoice Payment";
            } else {
                str4 = "Disable Invoice Payment";
            }
            if (hwa.r0) {
                str5 = "Disabled adaptive browser colors";
            } else {
                str5 = "Enable adaptive browser colors";
            }
            if (hwa.N0) {
                str6 = "Disable video qualities debug";
            } else {
                str6 = "Enable video qualities debug";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                if (hwa.R0) {
                    i4 = 2131751596;
                } else {
                    i4 = 2131751579;
                }
                c = 28;
                str7 = on6.M0(i4, null);
            } else {
                c = 28;
                str7 = null;
            }
            if (!hwa.m) {
                str8 = "Force Forum Tabs";
            } else {
                str8 = "Do Not Force Forum Tabs";
            }
            String str9 = str8;
            CharSequence[] charSequenceArr = new CharSequence[38];
            charSequenceArr[0] = M02;
            charSequenceArr[1] = M03;
            charSequenceArr[2] = M04;
            charSequenceArr[3] = M05;
            charSequenceArr[4] = null;
            charSequenceArr[5] = M06;
            charSequenceArr[6] = M07;
            charSequenceArr[7] = M08;
            charSequenceArr[8] = null;
            charSequenceArr[9] = M09;
            charSequenceArr[10] = M010;
            charSequenceArr[11] = null;
            charSequenceArr[12] = null;
            charSequenceArr[13] = null;
            charSequenceArr[14] = null;
            charSequenceArr[15] = M011;
            charSequenceArr[16] = M012;
            charSequenceArr[17] = null;
            charSequenceArr[18] = null;
            charSequenceArr[19] = null;
            charSequenceArr[20] = null;
            charSequenceArr[21] = null;
            charSequenceArr[22] = null;
            charSequenceArr[23] = N0;
            charSequenceArr[24] = str3;
            charSequenceArr[25] = null;
            charSequenceArr[26] = str4;
            charSequenceArr[27] = null;
            charSequenceArr[c] = null;
            charSequenceArr[29] = "Clear Mini Apps Permissions and Files";
            charSequenceArr[30] = null;
            charSequenceArr[31] = null;
            charSequenceArr[32] = str5;
            charSequenceArr[33] = str6;
            charSequenceArr[34] = str7;
            charSequenceArr[35] = "Reload app config";
            charSequenceArr[36] = str9;
            charSequenceArr[37] = "Make Memory Dump";
            alertDialog$Builder.e(charSequenceArr, new ji(this, this.b, (byte) 9));
            alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
            profileActivity.showDialog(eeVar);
            return true;
        } else if (i >= profileActivity.A4 && i < profileActivity.B4) {
            boolean isEmpty = profileActivity.G2.isEmpty();
            ArrayList arrayList = profileActivity.X4;
            if (!isEmpty) {
                chatParticipant = (TLRPC.ChatParticipant) arrayList.get(((Integer) profileActivity.G2.get(i - profileActivity.A4)).intValue());
            } else {
                chatParticipant = (TLRPC.ChatParticipant) arrayList.get(i - profileActivity.A4);
            }
            return profileActivity.h(chatParticipant, true, false, view);
        } else if (i == profileActivity.Y2) {
            if (profileActivity.g2(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.z2;
            if (userFull == null) {
                return false;
            }
            try {
                cm.g(UserInfoActivity.k0(userFull.birthday));
                d51.b0(profileActivity).i(on6.M0(2131753702, null)).j();
                return true;
            } catch (Exception e2) {
                pj4.g(e2, true);
                return true;
            }
        } else if (i == profileActivity.L3) {
            profileActivity.f2(i, view);
            return true;
        } else if (profileActivity.g2(i, view)) {
            return true;
        } else {
            return profileActivity.y3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
        }
    }
}
