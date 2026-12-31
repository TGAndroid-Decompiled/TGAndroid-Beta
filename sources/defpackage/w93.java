package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public final class w93 extends mgf {
    public static void k0(String str, StringBuilder sb) {
        String[] supportedTypes;
        ArrayList arrayList;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= supportedTypes.length) {
                            break;
                        } else if (supportedTypes[i2].equals(str)) {
                            if (codecInfoAt.isEncoder()) {
                                arrayList = arrayList3;
                            } else {
                                arrayList = arrayList2;
                            }
                            arrayList.add(Integer.valueOf(i));
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                sb.append("\n");
                sb.append(arrayList2.size());
                sb.append("+");
                sb.append(arrayList3.size());
                sb.append(" ");
                sb.append(str.substring(6));
                sb.append(" codecs:\n");
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(((Integer) arrayList2.get(i3)).intValue());
                    sb.append("{d} ");
                    sb.append(codecInfoAt2.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt2.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt2.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt2.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType.getMaxSupportedInstances());
                    sb.append(")");
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    if (i4 > 0 || !arrayList2.isEmpty()) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt3 = MediaCodecList.getCodecInfoAt(((Integer) arrayList3.get(i4)).intValue());
                    sb.append("{e} ");
                    sb.append(codecInfoAt3.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt3.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt3.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt3.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt3.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType2.getMaxSupportedInstances());
                    sb.append(")");
                }
                sb.append("\n");
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        arrayList.add(aff.v("Contacts and chats"));
        arrayList.add(aff.e(1, rf6.M0(2131751552, null)));
        arrayList.add(aff.e(2, rf6.M0(2131751546, null)));
        arrayList.add(aff.e(3, rf6.M0(2131751545, null)));
        arrayList.add(aff.e(4, rf6.M0(2131751544, null)));
        arrayList.add(aff.e(5, rf6.M0(2131751547, null)));
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("Data"));
        arrayList.add(aff.e(8, rf6.M0(2131751566, null)));
        arrayList.add(aff.e(45, "Forget all hints"));
        arrayList.add(aff.e(35, "Reload app config"));
        boolean z = n21.a;
        arrayList.add(aff.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("App"));
        a.t();
        a.m();
        arrayList.add(aff.e(10, rf6.M0(2131751567, null)));
        arrayList.add(aff.e(37, "Make Memory Dump"));
        arrayList.add(aff.E(null));
        arrayList.add(aff.v(rf6.M0(2131745006, null)));
        arrayList.add(aff.e(51, rf6.M0(2131745513, null)));
        arrayList.add(aff.e(52, rf6.M0(2131753872, null)));
        arrayList.add(aff.e(53, rf6.M0(2131748972, null)));
        arrayList.add(aff.e(54, "Offline map"));
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("Interface"));
        pm.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            aff i = aff.i(34, rf6.M0(2131751543, null));
            i.N(oia.R0);
            arrayList.add(i);
        }
        aff i2 = aff.i(36, "Force Forum Tabs");
        i2.N(oia.m);
        arrayList.add(i2);
        aff i3 = aff.i(39, "Frame metrics");
        i3.N(oia.n);
        arrayList.add(i3);
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("Camera and media"));
        aff i4 = aff.i(7, rf6.M0(2131751555, null));
        i4.N(oia.t0);
        arrayList.add(i4);
        aff i5 = aff.i(23, rf6.M0(2131751557, null));
        i5.N(au3.g0(getParentActivity()));
        arrayList.add(i5);
        aff i6 = aff.i(24, "SurfaceView in stories");
        i6.N(oia.W);
        arrayList.add(i6);
        aff i7 = aff.i(33, "Video qualities debug");
        i7.N(oia.N0);
        arrayList.add(i7);
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("Calls"));
        arrayList.add(aff.e(9, rf6.M0(2131751568, null)));
        arrayList.add(aff.E(null));
        arrayList.add(aff.v("WebView"));
        arrayList.add(aff.e(15, rf6.M0(2131751564, null)));
        aff i8 = aff.i(16, rf6.M0(2131751553, null));
        i8.N(oia.F0);
        arrayList.add(i8);
        aff i9 = aff.i(32, "Adaptive browser colors");
        i9.N(oia.q0);
        arrayList.add(i9);
        aff i10 = aff.i(26, "Invoice Payment");
        i10.N(oia.Y);
        arrayList.add(i10);
        arrayList.add(aff.E(null));
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131751569, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        boolean z;
        int i;
        long j;
        Long l;
        long j2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        String str6;
        int i3 = ws7.u1;
        int i4 = affVar.d;
        String str7 = "";
        int i5 = 0;
        switch (i4) {
            case 1:
                z = true;
                getUserConfig().Y = true;
                getUserConfig().u(false);
                getContactsController().l();
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                break;
            case 3:
                getContactsController().K();
                z = true;
                break;
            case 4:
                getMessagesController().B0();
                z = true;
                break;
            case 5:
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new mg7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                n21.a = !n21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", n21.a).commit();
                if (n21.a) {
                    qp8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        qe4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        qe4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                oia.t0 = !oia.t0;
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putBoolean("inappCamera", oia.t0);
                edit.apply();
                z = true;
                break;
            case 8:
                wi7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new sg7(messagesStorage2, (byte) 15));
                gf2 e2 = gf2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                y4i.a();
                z = true;
                break;
            case 9:
                pei.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                oia.T = !oia.T;
                SharedPreferences.Editor edit2 = gg7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", oia.T);
                edit2.apply();
                break;
            case 12:
                oia.f1 = null;
                oia.z();
                ws7.e().k(ws7.Z4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i3, new Object[0]);
                z = true;
                break;
            case 14:
                a.b.deleteDatabase("webview.db");
                a.b.deleteDatabase("webviewCache.db");
                WebStorage.getInstance().deleteAllData();
                try {
                    WebView webView = new WebView(a.b);
                    webView.clearHistory();
                    webView.destroy();
                } catch (Exception unused) {
                }
                z = true;
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                break;
            case 16:
                oia.L();
                Activity parentActivity = getParentActivity();
                if (oia.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(parentActivity, rf6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                oia.U = !oia.U;
                SharedPreferences.Editor edit3 = gg7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", oia.U);
                edit3.apply();
                Activity parentActivity2 = getParentActivity();
                if (parentActivity2 != null) {
                    Intent launchIntentForPackage = parentActivity2.getPackageManager().getLaunchIntentForPackage(parentActivity2.getPackageName());
                    parentActivity2.finishAffinity();
                    parentActivity2.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                break;
            case 18:
                ixh.a((LaunchActivity) getParentActivity(), !oia.t1, true);
                z = true;
                break;
            case 19:
                getMessagesController().c3(true);
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PHONE_NUMBER";
                tLMethod.peer = new TLObject();
                getConnectionsManager().sendRequest(tLMethod, new u93(this, (byte) 0));
                z = true;
                break;
            case 20:
                int i6 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                while (i7 < i6) {
                    StringBuilder sb2 = new StringBuilder("/sys/devices/system/cpu/cpu");
                    sb2.append(i7);
                    long j11 = j3;
                    sb2.append("/cpufreq/cpuinfo_min_freq");
                    Long l1 = pm.l1(sb2.toString());
                    Long l12 = pm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = pm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = pm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i7);
                    sb.append(" ");
                    if (l1 != null) {
                        sb.append("min=");
                        l = l12;
                        sb.append(l1.longValue() / 1000);
                        sb.append(" ");
                        j2 = (l1.longValue() / 1000) + j11;
                        j4++;
                    } else {
                        l = l12;
                        j2 = j11;
                    }
                    long j12 = j2;
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j6++;
                        j5 = (l.longValue() / 1000) + j5;
                    }
                    if (l13 != null) {
                        sb.append("max=");
                        sb.append(l13.longValue() / 1000);
                        sb.append(" ");
                        j8++;
                        j7 = (l13.longValue() / 1000) + j7;
                    }
                    if (l14 != null) {
                        sb.append("cpc=");
                        sb.append(l14);
                        sb.append(" ");
                        j10++;
                        j9 = l14.longValue() + j9;
                    }
                    sb.append("\n");
                    i7++;
                    j3 = j12;
                }
                long j13 = j3;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i8 = Build.VERSION.SDK_INT;
                sb3.append(i8);
                sb3.append(")\n");
                if (i8 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String m1 = pm.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = pm.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = pm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = pm.l1("/sys/kernel/gpu/gpu_max_clock");
                    if (l15 != null) {
                        sb3.append(", min=");
                        j = j4;
                        sb3.append(l15.longValue() / 1000);
                    } else {
                        j = j4;
                    }
                    if (l16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(l16.longValue() / 1000);
                    }
                    if (l17 != null) {
                        sb3.append(", max=");
                        sb3.append(l17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    j = j4;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(pm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(pm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(pm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(pm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(oia.w(oia.o()));
                sb3.append(", measured: ");
                sb3.append(oia.w(oia.u()));
                if (i8 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i6);
                sb3.append(" CPUs");
                if (j > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j13 / j);
                }
                if (j6 > 0) {
                    sb3.append(", avgCurFreq=");
                    sb3.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb3.append(", avgMaxFreq=");
                    sb3.append(j7 / j8);
                }
                if (j10 > 0) {
                    sb3.append(", avgCapacity=");
                    sb3.append(j9 / j10);
                }
                sb3.append("\n");
                sb3.append((CharSequence) sb);
                k0("video/avc", sb3);
                k0("video/hevc", sb3);
                k0("video/x-vnd.on2.vp8", sb3);
                k0("video/x-vnd.on2.vp9", sb3);
                showDialog(new v(this, getParentActivity(), sb3.toString(), (byte) 2));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = oia.o();
                int u = oia.u();
                if (o == 2) {
                    str = "**HIGH**";
                } else {
                    str = "HIGH";
                }
                if (u != 2) {
                    str2 = "";
                } else {
                    str2 = " (measured)";
                }
                SpannableStringBuilder X2 = pm.X2(str.concat(str2));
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
                SpannableStringBuilder X22 = pm.X2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str7 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{X2, X22, pm.X2(str5.concat(str7))}, new v93(u, (byte) 0));
                qp8.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 31:
            case 38:
            case 40:
            case 42:
            case 46:
            case 50:
            default:
                return;
            case 23:
                boolean g0 = au3.g0(getParentActivity());
                gg7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751556;
                    } else {
                        i2 = 2131751558;
                    }
                    Toast.makeText(parentActivity3, rf6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                oia.O();
                while (i5 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i5)).clearSheets();
                    i5++;
                }
                z = true;
                break;
            case 25:
                oia.N();
                z = true;
                break;
            case 26:
                oia.M();
                z = true;
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                break;
            case 29:
                iq0.a();
                gs0.b();
                ar0.a();
                ega.c();
                z = true;
                break;
            case 30:
                z1h.a();
                z = true;
                break;
            case 32:
                oia.K();
                z = true;
                break;
            case 33:
                oia.N0 = !oia.N0;
                SharedPreferences.Editor edit4 = gg7.g1().edit();
                edit4.putBoolean("debugVideoQualities", oia.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                oia.R0 = !oia.R0;
                pm.a = null;
                SharedPreferences.Editor edit5 = gg7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", oia.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                gg7.w1(this.currentAccount).c3(true);
                z = true;
                break;
            case 36:
                oia.m = !oia.m;
                SharedPreferences.Editor edit6 = gg7.g1().edit();
                edit6.putBoolean("forceForumTabs", oia.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                qe4.j();
                qe4.c(true);
                z = true;
                break;
            case 39:
                oia.n = !oia.n;
                SharedPreferences.Editor edit7 = gg7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", oia.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !oia.c1;
                oia.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 43:
                while (i5 < 4) {
                    if (zhf.h(i5).o()) {
                        wi7 c0 = wi7.c0(i5);
                        c0.a.b(new sg7(c0, (byte) 3));
                    }
                    i5++;
                }
                j41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                oia.G0 = !oia.G0;
                gg7.g1().edit().putBoolean("widgetStaticLayers", oia.G0).apply();
                z = true;
                break;
            case 45:
                oia.E(false);
                zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(gg7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                zyh.a();
                DictationLid.b();
                y4i.a();
                i9i.a(this.currentAccount);
                gg7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                gg7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                oia.H = 0;
                oia.M = 0;
                oia.P = false;
                oia.N = false;
                oia.O = false;
                oia.Y0 = 3;
                oia.Z0 = 3;
                oia.a1 = 3;
                oia.r1 = 3;
                oia.Z = 2;
                oia.R(2);
                oia.I(false);
                oia.H(false);
                oia.D(false);
                getNotificationCenter().k(i3, new Object[0]);
                mi9.f0();
                jc8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str8 : sharedPreferences.getAll().keySet()) {
                    if (str8.contains("show_gift_for_") || str8.contains("bdayhint_") || str8.contains("bdayanim_") || str8.startsWith("ask_paid_message_") || str8.startsWith("topicssidetabs")) {
                        edit9.remove(str8);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = gg7.w1(this.currentAccount).c4.edit();
                for (String str9 : gg7.w1(this.currentAccount).c4.getAll().keySet()) {
                    if (str9.startsWith("dialog_bar_botver")) {
                        edit10.remove(str9);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 47:
                String[] strArr = {"", "java", "opensles", "auto"};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i9 = 0;
                while (true) {
                    if (i9 < 4) {
                        if (strArr[i9].equals(debugOverride)) {
                            i5 = i9;
                        } else {
                            i9++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i5 + 1) % 4]);
                this.a.j3.O(true);
                z = true;
                break;
            case 48:
                String[] strArr2 = {"", "reference", "custom"};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i10 = 0;
                while (true) {
                    if (i10 < 3) {
                        if (strArr2[i10].equals(debugOverride2)) {
                            i5 = i10;
                        } else {
                            i10++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i5 + 1) % 3]);
                this.a.j3.O(true);
                z = true;
                break;
            case 49:
                pm.h3(new sg7(wi7.c0(this.currentAccount), (byte) 1));
                j41.b0(this).Q(2131624084, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 51:
                presentFragment(new lt9(null, (byte) 0));
                z = true;
                break;
            case 52:
                presentFragment(new lt9(null, (byte) 1));
                z = true;
                break;
            case 53:
                ?? mgfVar = new mgf();
                mgfVar.e = true;
                presentFragment((e) mgfVar);
                z = true;
                break;
            case 54:
                presentFragment(new yw7());
                z = true;
                break;
            case 55:
                aoa.l0(this, new ud((byte) 10));
                z = true;
                break;
            case 56:
            case 57:
            case 58:
                if (i4 != 57) {
                    if (i4 == 58) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                }
                if (i5 == 0) {
                    str6 = "Matched";
                } else if (i5 == 2) {
                    str6 = "Number mismatch";
                } else {
                    str6 = "SIM missing";
                }
                hoa n = hoa.n(this.currentAccount);
                if (!n.r()) {
                    j41.b0(this).Q(2131624084, 36, "This session is not the SIM binding primary: nothing is reported").j();
                } else {
                    Utilities.d.b(new he4(n, new mw1(this, str6, (byte) 14), i5, (byte) 15));
                }
                z = true;
                break;
        }
        if (affVar.a == 4) {
            this.a.j3.O(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        DictationLid.b();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
