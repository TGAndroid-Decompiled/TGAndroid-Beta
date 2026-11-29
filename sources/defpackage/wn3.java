package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.StringReader;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.ui.ActionBar.e;
public final class wn3 implements iz8, ILocationServiceProvider, ds5, yt4, ne7, e1a, kic, ea8, de9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public wn3(bj4 bj4Var, zgc zgcVar, ji7 ji7Var) {
        ti7 ti7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = bj4Var;
        this.d = new ArrayList();
        ji7 ji7Var2 = ji7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            ti7Var = ti7.ECI;
            if (ji7Var2 == null) {
                break;
            }
            int i4 = ji7Var2.c;
            int i5 = b2 + ji7Var2.d;
            ji7 ji7Var3 = ji7Var2.e;
            int i6 = i3;
            ti7 ti7Var2 = ji7Var2.a;
            if ((ti7Var2 == ti7.BYTE && ji7Var3 == null && i4 != 0) || (ji7Var3 != null && i4 != ji7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (ji7Var3 != null && ji7Var3.a == ti7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new ki7(this, ti7Var2, ji7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new ki7(this, ti7Var, ji7Var2.b, ji7Var2.c, 0));
            }
            i3 = i;
            ji7Var2 = ji7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = bj4Var.a;
        w54 w54Var = (w54) bj4Var.d;
        if (z2) {
            ki7 ki7Var = (ki7) ((ArrayList) this.d).get(0);
            if (ki7Var != null && ki7Var.a != ti7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new ki7(this, ti7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((ki7) ((ArrayList) this.d).get(0)).a == ti7Var ? 1 : 0, new ki7(this, ti7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = zgcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = um8.F(i2);
        if (F != 0) {
            if (F != 1) {
                i = 27;
                i9 = 40;
            } else {
                i = 10;
            }
        } else {
            i9 = 9;
        }
        int x = x(zgcVar);
        while (i8 < i9 && !p44.d(x, zgc.c(i8), w54Var)) {
            i8++;
        }
        while (i8 > i && p44.d(x, zgc.c(i8 - 1), w54Var)) {
            i8--;
        }
        this.b = zgc.c(i8);
    }

    public static StringBuilder C(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] H;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            wn3 wn3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            wn3Var = new wn3((byte) 20, z2);
                            wn3Var.d = new ArrayList();
                            wn3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && wn3Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        if (indexOf >= 0) {
                            strArr = new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()};
                        } else {
                            strArr = new String[]{readLine.trim()};
                        }
                        if (strArr.length >= 2 && wn3Var != null) {
                            if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                                String[] split = strArr[z2 ? 1 : 0].split(";");
                                int length = split.length;
                                int i = z2 ? 1 : 0;
                                String str3 = null;
                                String str4 = null;
                                char c2 = z2;
                                while (i < length) {
                                    String[] split2 = split[i].split("=");
                                    sb = null;
                                    try {
                                        if (split2.length != 2) {
                                            c = c2;
                                        } else {
                                            c = c2;
                                            if (split2[c2].equals("CHARSET")) {
                                                str4 = split2[1];
                                            } else if (split2[c].equals("ENCODING")) {
                                                str3 = split2[1];
                                            }
                                        }
                                        i++;
                                        c2 = c;
                                    } catch (Throwable unused) {
                                        return sb;
                                    }
                                }
                                z = c2;
                                wn3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (H = hm.H(hm.g1((String) wn3Var.c))) != null && H.length != 0) {
                                    wn3Var.c = new String(H, str4);
                                }
                                wn3Var.c = ((String) wn3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) wn3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) wn3Var.d).add(str5);
                                            z = r17;
                                        }
                                    }
                                }
                            }
                        } else {
                            z = z2 ? 1 : 0;
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) wn3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) wn3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(o98.f().e(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) wn3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(o98.f().e((String) ((ArrayList) wn3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) wn3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) wn3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String q(String str, HashMap hashMap) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        if (entry.getValue() == null) {
            str2 = "";
        } else {
            str2 = URLEncoder.encode((String) entry.getValue(), "UTF-8");
        }
        sb.append(str2);
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            if (entry2.getValue() == null) {
                str3 = "";
            } else {
                str3 = URLEncoder.encode((String) entry2.getValue(), "UTF-8");
            }
            sb.append(str3);
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (str.contains("?")) {
            if (!str.endsWith("&")) {
                sb2 = "&".concat(sb2);
            }
            return str.concat(sb2);
        }
        return te4.y(str, "?", sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String B() {
        if (z()) {
            String str = (String) this.c;
            this.c = null;
            return str;
        }
        no5.n();
        return null;
    }

    public final void D(dh9 dh9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(dh9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) dh9Var, (dh9) serializable);
    }

    public final void E(tb0 tb0Var, int i, boolean z) {
        Long l;
        char c;
        lb0 lb0Var = (lb0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = tb0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        dp8 dp8Var = tb0Var.c;
        adler32.update(allocate.putInt(ep8.a(dp8Var)).array());
        byte[] bArr = tb0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        zve.a(tb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((wu9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ep8.a(dp8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(lb0Var.a(dp8Var, longValue, i));
            Set set = ((mb0) lb0Var.b.get(dp8Var)).c;
            Long l2 = l;
            if (set.contains(xw9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(xw9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(xw9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ep8.a(dp8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(lb0Var.a(dp8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = tb0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = zve.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override
    public final void a() {
        ((dr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override
    public final void b(n08 n08Var) {
        long d;
        long j;
        ((wvb) this.c).getClass();
        String str = ifc.a;
        wvb wvbVar = (wvb) this.c;
        synchronized (wvbVar) {
            long j2 = wvbVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + wvbVar.b;
            } else {
                d = wvbVar.d();
            }
            j = d;
        }
        long e = ((wvb) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            np4 np4Var = (np4) this.b;
            if (e != np4Var.y) {
                mp4 a = np4Var.a();
                a.x = e;
                np4 np4Var2 = new np4(a);
                this.b = np4Var2;
                ((y4c) this.d).g(np4Var2);
            }
            int a2 = n08Var.a();
            ((y4c) this.d).e(a2, n08Var);
            ((y4c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(wvb wvbVar, j94 j94Var, m9c m9cVar) {
        this.c = wvbVar;
        m9cVar.a();
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 5);
        this.d = e0;
        e0.g((np4) this.b);
    }

    @Override
    public final void checkLocationSettings(kl5 kl5Var, uu2 uu2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((l25) kl5Var).a);
        tb4 tb4Var = (tb4) this.c;
        mf6 mf6Var = new mf6(arrayList, false, false);
        tb4Var.getClass();
        xmb b = ymb.b();
        b.a = new e29(mf6Var, (byte) 28);
        b.d = (char) 2426;
        tb4Var.e(0, b.a()).addOnCompleteListener(new i25(uu2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        rfc rfcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (rfcVar = (rfc) this.c) != null) {
            zArr[0] = true;
            rfcVar.a(Boolean.TRUE);
        }
        hm.d3(new i((d41) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo4get() {
        Context context = (Context) ((a54) this.b).b;
        sy2 sy2Var = (sy2) ((a54) this.c).b;
        ica icaVar = (ica) ((iz8) this.d).mo4get();
        context.getClass();
        sy2Var.getClass();
        icaVar.getClass();
        return nk4.a(icaVar, new ha9(new a2(icaVar, (byte) 4), (byte) 1), nhe.a(sy2Var), new mk4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(uu2 uu2Var) {
        tb4 tb4Var = (tb4) this.b;
        tb4Var.getClass();
        xmb b = ymb.b();
        b.a = dee.d;
        b.d = (char) 2414;
        tb4Var.e(0, b.a()).addOnCompleteListener(new i25(uu2Var, (byte) 0));
    }

    @Override
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        ap apVar = lf6.a;
        ap apVar2 = tb4.r;
        y15 y15Var = y15.c;
        wo woVar = xo.g;
        this.b = new z15(context, apVar2, woVar, y15Var);
        this.c = new z15(context, apVar2, woVar, y15Var);
    }

    @Override
    public final void j(Throwable th) {
        n07 n07Var = (n07) this.d;
        qt qtVar = n07Var.h;
        o07 o07Var = (o07) this.b;
        Future future = (Future) qtVar.remove(o07Var);
        n07Var.i.remove(o07Var);
    }

    @Override
    public final Object k() {
        return null;
    }

    @Override
    public final void l(boolean z) {
        ((dr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override
    public final void m(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((iaa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.c(new as8(str2, (sfc) this.b, (e) this.c, (rfc) this.d, (byte) 6));
    }

    public final void o() {
        oz6 oz6Var = (oz6) this.b;
        if (oz6Var != null) {
            int i = ((t15) this.d).n.d;
            bz6 bz6Var = (bz6) oz6Var.b;
            bz6Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            bz6Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final kl5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final ll5 onCreateLocationServicesAPI(Context context, hl5 hl5Var, final il5 il5Var) {
        List list;
        boolean z;
        poa poaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? poaVar2 = new poa(0);
        ?? poaVar3 = new poa(0);
        Object obj = a25.d;
        mt5 mt5Var = nad.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = lf6.a;
        hze.i(apVar, "Api must not be null");
        ll5 ll5Var = null;
        poaVar3.put(apVar, null);
        switch (apVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new k25(hl5Var));
        arrayList2.add(new d25() {
            @Override
            public final void onConnectionFailed(cu2 cu2Var) {
                hf6 hf6Var = (hf6) il5.this;
                if (!hf6Var.M) {
                    hf6Var.L = Boolean.FALSE;
                    if (hf6Var.E) {
                        hf6Var.E = false;
                        hf6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        hze.a("must call addApi() to add at least one API", !poaVar3.isEmpty());
        una unaVar = una.a;
        ap apVar2 = nad.b;
        if (poaVar3.containsKey(apVar2)) {
            unaVar = (una) poaVar3.get(apVar2);
        }
        q0c q0cVar = new q0c(hashSet, poaVar2, packageName, name, unaVar);
        Map map = (Map) q0cVar.c;
        poa poaVar4 = new poa(0);
        poa poaVar5 = new poa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ot) poaVar3.keySet()).iterator();
        ap apVar3 = null;
        poa poaVar6 = poaVar4;
        poa poaVar7 = poaVar3;
        while (true) {
            nt ntVar = (nt) it;
            if (ntVar.hasNext()) {
                ll5 ll5Var2 = ll5Var;
                ap apVar4 = (ap) ntVar.next();
                Object obj2 = poaVar7.get(apVar4);
                if (map.get(apVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                poaVar6.put(apVar4, Boolean.valueOf(z));
                poa poaVar8 = poaVar5;
                hbd hbdVar = new hbd(apVar4, z);
                arrayList3.add(hbdVar);
                Map map2 = map;
                q0c q0cVar2 = q0cVar;
                Looper looper = mainLooper;
                ap apVar5 = apVar3;
                poa poaVar9 = poaVar6;
                poa poaVar10 = poaVar7;
                w15 a = apVar4.a.a(context2, looper, q0cVar2, obj2, hbdVar, hbdVar);
                poaVar8.put(apVar4.b, a);
                w15 w15Var = a;
                w15Var.getClass();
                if (w15Var instanceof acd) {
                    if (apVar5 == null) {
                        mainLooper = looper;
                        q0cVar = q0cVar2;
                        poaVar5 = poaVar8;
                        apVar3 = apVar4;
                        map = map2;
                        poaVar = poaVar9;
                        z2 = false;
                        z3 = true;
                        ll5Var = ll5Var2;
                    } else {
                        String str = apVar4.c;
                        String str2 = apVar5.c;
                        okb.g(ow6.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return ll5Var2;
                    }
                } else {
                    ll5Var = ll5Var2;
                    mainLooper = looper;
                    q0cVar = q0cVar2;
                    poaVar5 = poaVar8;
                    apVar3 = apVar5;
                    map = map2;
                    poaVar = poaVar9;
                    z2 = false;
                    z3 = true;
                }
                poaVar7 = poaVar10;
                poaVar6 = poaVar;
            } else {
                q0c q0cVar3 = q0cVar;
                qt qtVar = poaVar6;
                qt qtVar2 = poaVar5;
                ap apVar6 = apVar3;
                ll5 ll5Var3 = ll5Var;
                Looper looper2 = mainLooper;
                if (apVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = apVar6.c;
                    if (!equals) {
                        okb.g(te4.y("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ll5Var3;
                    }
                }
                m9d m9dVar = new m9d(context2, new ReentrantLock(), looper2, q0cVar3, qtVar, arrayList, arrayList2, qtVar2, m9d.f(qtVar2.values(), true), arrayList3);
                Set set = e25.a;
                synchronized (set) {
                    set.add(m9dVar);
                }
                a54 a54Var = new a54((byte) 7, false);
                a54Var.b = m9dVar;
                return a54Var;
            }
        }
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
        bdb bdbVar = ((ap8) this.d).O;
        if (bdbVar != null) {
            bdbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        zab zabVar = (zab) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        ap8 ap8Var = (ap8) this.d;
        n10 n10Var = ap8Var.I;
        if (n10Var != null && n10Var.g) {
            int i = ap8Var.f;
            int i2 = ap8Var.h;
            n10Var.d = true;
            n10Var.e = i;
            n10Var.f = i2;
            iv4 iv4Var = (iv4) n10Var.c;
            if (iv4Var != null) {
                iv4Var.a(Integer.valueOf(i), Integer.valueOf(n10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            ap8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = ap8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (zabVar.M0 == ap8Var.a) {
                    zabVar.M0 = null;
                }
                ap8Var.a = null;
                ap8Var.invalidate();
                return;
            }
            return;
        }
        mhc mhcVar = ap8Var.n;
        if (mhcVar != null) {
            if (n10Var == null || !n10Var.g) {
                mhcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new h78(this, zabVar, (byte) 22)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ap8 ap8Var = (ap8) this.d;
        mic micVar = ap8Var.e;
        if (micVar == null) {
            return;
        }
        boolean c0 = micVar.c0();
        zo8 zo8Var = ap8Var.L;
        if (c0) {
            hm.c3(zo8Var);
        } else {
            hm.r(zo8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        sy6 sy6Var = (sy6) obj;
        Future future = (Future) ((n07) this.d).h.remove((o07) this.b);
        List<m07> list = (List) ((n07) this.d).i.remove((o07) this.b);
        if (!((n07) this.d).j.i() && sy6Var != null) {
            oz6 oz6Var = ((n07) this.d).g;
            uy6 uy6Var = (uy6) this.c;
            oz6Var.i(uy6Var.a, uy6Var, sy6Var.a, sy6Var.b);
            vz6 vz6Var = ((n07) this.d).j;
            uy6 uy6Var2 = (uy6) this.c;
            if (!vz6Var.x || !vz6.j(uy6Var2)) {
                vz6Var.e.getClass();
            }
            n07 n07Var = (n07) this.d;
            d1 d1Var = n07Var.m;
            uy6 uy6Var3 = (uy6) this.c;
            long j = n07Var.t;
            d1Var.removeMessages(1001, uy6Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, uy6Var3), j);
            if (list != null) {
                for (m07 m07Var : list) {
                    try {
                        m07Var.a((uy6) this.c);
                    } catch (RemoteException e) {
                        rid.g("MediaSessionLegacyStub", "Exception in " + ((uy6) this.c), e);
                    }
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ap8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ap8 ap8Var = (ap8) this.d;
        zab zabVar = (zab) this.b;
        if (zabVar != null) {
            yab V = ap8Var.e.V(zabVar.d1);
            zabVar.d1 = V;
            mhc mhcVar = ap8Var.n;
            if (mhcVar != null) {
                mhcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        ap8Var.f = i4;
        int i5 = (int) (i2 * f);
        ap8Var.h = i5;
        if (zabVar != null && (zabVar.k0 != i4 || zabVar.l0 != i5)) {
            zabVar.k0 = i4;
            zabVar.l0 = i5;
            zabVar.z();
        }
        ap8Var.a();
        mhc mhcVar2 = ap8Var.n;
        if (mhcVar2 != null) {
            int i6 = ap8Var.f;
            int i7 = ap8Var.h;
            mhcVar2.d = i6;
            mhcVar2.e = i7;
            vg4 vg4Var = mhcVar2.b;
            if (vg4Var != null) {
                vg4Var.postRunnable(new sg4(vg4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void p(Canvas canvas, RectF rectF, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[0] == null) {
            Paint paint = new Paint(1);
            paintArr[0] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[0].setShader((LinearGradient) this.c);
        paintArr[0].setAlpha((int) (f * 255.0f));
        canvas.drawRect(rectF, paintArr[0]);
    }

    public final void r(Canvas canvas, RectF rectF, int i, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        Matrix matrix = (Matrix) this.d;
        if (f <= 0.0f) {
            return;
        }
        if (((LinearGradient) this.c) == null) {
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-65536, 16711680}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader((LinearGradient) this.c);
        matrix.reset();
        if (i == 0) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(-90.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 1) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 2) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(90.0f);
            matrix.postTranslate(rectF.right, rectF.top);
        } else if (i == 3) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(rectF.left, rectF.bottom);
        }
        ((LinearGradient) this.c).setLocalMatrix(matrix);
        paintArr[i].setAlpha((int) (255.0f * f));
        canvas.drawRect(rectF, paintArr[i]);
    }

    @Override
    public final synchronized void removeLocationUpdates(jl5 jl5Var) {
        j25 j25Var = (j25) ((HashMap) this.d).remove(jl5Var);
        if (j25Var != null) {
            tb4 tb4Var = (tb4) this.b;
            tb4Var.getClass();
            String simpleName = j25.class.getSimpleName();
            hze.g(simpleName, "Listener type must not be empty");
            tb4Var.c(new w96(j25Var, simpleName), 2418).continueWith(up3.c, vi7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(kl5 kl5Var, jl5 jl5Var) {
        j25 j25Var = (j25) ((HashMap) this.d).remove(jl5Var);
        if (j25Var != null) {
            tb4 tb4Var = (tb4) this.b;
            tb4Var.getClass();
            String simpleName = j25.class.getSimpleName();
            hze.g(simpleName, "Listener type must not be empty");
            tb4Var.c(new w96(j25Var, simpleName), 2418).continueWith(up3.c, vi7.e);
        }
        j25 j25Var2 = new j25(jl5Var);
        ((HashMap) this.d).put(jl5Var, j25Var2);
        ((tb4) this.b).j(((l25) kl5Var).a, j25Var2, Looper.getMainLooper());
    }

    public final jk5 s() {
        HttpsURLConnection httpsURLConnection;
        oz6.x();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String q = q((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(q);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(q).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new jk5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String t() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((un3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                b59 b59Var = (b59) this.b;
                sb.append(b59Var.b);
                sb.append(", ");
                sb.append(b59Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((qj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                ki7 ki7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ki7 ki7Var2 = (ki7) obj;
                    if (ki7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(ki7Var2.toString());
                    ki7Var = ki7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                do4 do4Var = (do4) this.b;
                String str = "";
                while (true) {
                    do4Var = (do4) do4Var.c;
                    if (do4Var != null) {
                        Object obj2 = do4Var.b;
                        sb3.append(str);
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb3.append(obj2);
                        }
                        str = ", ";
                    } else {
                        sb3.append('}');
                        return sb3.toString();
                    }
                }
                break;
            case 28:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final al5 u(bl5 bl5Var) {
        InflaterInputStream inflaterInputStream;
        int i = bl5Var.c;
        InputStream inputStream = (b59) this.b;
        if (bl5Var.d) {
            tk3 tk3Var = (tk3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((i61) tk3Var.b).read(bArr, i2, i - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            int i3 = 0;
            boolean z = false;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (!z || b != 0) {
                    bArr[i3] = b;
                    i3++;
                }
                if (b == -1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            inputStream = new ByteArrayInputStream(bArr, 0, i3);
            i = i3;
        }
        if (!bl5Var.f) {
            if (bl5Var.e) {
                i = bl5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new al5(inflaterInputStream, bl5Var.b, i, (dl5) this.c, bl5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final ByteBuffer v() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap != null) {
            if (bitmap == null) {
                return null;
            }
            int width = bitmap.getWidth();
            int height = ((Bitmap) this.d).getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            ((Bitmap) this.d).getPixels(iArr, 0, width, 0, 0, width, height);
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) ((Color.blue(iArr[i2]) * 0.114f) + (Color.green(iArr[i2]) * 0.587f) + (Color.red(iArr[i2]) * 0.299f));
            }
            return ByteBuffer.wrap(bArr);
        }
        return (ByteBuffer) this.c;
    }

    public final Paint w(float f, int i) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader(null);
        paintArr[i].setColor(-65536);
        paintArr[i].setAlpha((int) (f * 255.0f));
        return paintArr[i];
    }

    public final int x(zgc zgcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ki7 ki7Var = (ki7) obj;
            int i3 = ki7Var.d;
            ti7 ti7Var = ki7Var.a;
            int a = ti7Var.a(zgcVar);
            int i4 = a + 4;
            int ordinal = ti7Var.ordinal();
            int i5 = 4;
            if (ordinal != 1) {
                int i6 = 6;
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                i4 += i3 * 13;
                            }
                        } else {
                            i4 = a + 12;
                        }
                    } else {
                        i4 += ki7Var.a() << 3;
                    }
                } else {
                    int i7 = ((i3 / 2) * 11) + i4;
                    if (i3 % 2 != 1) {
                        i6 = 0;
                    }
                    i4 = i7 + i6;
                }
            } else {
                int i8 = ((i3 / 3) * 10) + i4;
                int i9 = i3 % 3;
                if (i9 != 1) {
                    if (i9 == 2) {
                        i5 = 7;
                    } else {
                        i5 = 0;
                    }
                }
                i4 = i8 + i5;
            }
            i += i4;
        }
        return i;
    }

    public final boolean y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn3.y():boolean");
    }

    public final boolean z() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (((String) this.c) != null) {
            return true;
        }
        if (!arrayDeque.isEmpty()) {
            String str = (String) arrayDeque.poll();
            str.getClass();
            this.c = str;
            return true;
        }
        do {
            String readLine = ((BufferedReader) this.b).readLine();
            this.c = readLine;
            if (readLine != null) {
                trim = readLine.trim();
                this.c = trim;
            } else {
                return false;
            }
        } while (trim.isEmpty());
        return true;
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    @Override
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    public wn3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public wn3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public wn3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wn3(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new HashMap();
                return;
            case 8:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 14:
                this.c = "    ";
                this.b = "type";
                this.d = qj2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public wn3(InputStream inputStream, long j, int i, dl5 dl5Var) {
        this.a = (byte) 11;
        b59 b59Var = new b59(inputStream, j, i);
        this.b = b59Var;
        this.d = new tk3(b59Var, (byte) 11);
        this.c = dl5Var;
    }

    public wn3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public wn3(String str, eh9[] eh9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = eh9VarArr;
        this.d = null;
    }

    public wn3(FirebaseMessagingService firebaseMessagingService, mv6 mv6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = mv6Var;
    }

    public wn3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public wn3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                mp4 mp4Var = new mp4();
                mp4Var.r = hi7.n("video/mp2t");
                mp4Var.s = hi7.n(str);
                this.b = new np4(mp4Var);
                return;
            default:
                do4 do4Var = new do4((byte) 12);
                this.b = do4Var;
                this.d = do4Var;
                this.c = str;
                return;
        }
    }

    public wn3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public wn3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public wn3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public wn3(byte b, boolean z) {
        this.a = b;
    }

    public wn3(n07 n07Var, o07 o07Var, k07 k07Var, uy6 uy6Var) {
        this.a = (byte) 18;
        this.d = n07Var;
        this.b = o07Var;
        this.c = uy6Var;
    }
}
