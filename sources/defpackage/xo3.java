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
public final class xo3 implements e59, ILocationServiceProvider, vv5, hw4, mi7, i6a, boc, pf8, oj9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public xo3(hl4 hl4Var, omc omcVar, im7 im7Var) {
        sm7 sm7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 22;
        this.c = hl4Var;
        this.d = new ArrayList();
        im7 im7Var2 = im7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            sm7Var = sm7.ECI;
            if (im7Var2 == null) {
                break;
            }
            int i4 = im7Var2.c;
            int i5 = b2 + im7Var2.d;
            im7 im7Var3 = im7Var2.e;
            int i6 = i3;
            sm7 sm7Var2 = im7Var2.a;
            if ((sm7Var2 == sm7.BYTE && im7Var3 == null && i4 != 0) || (im7Var3 != null && i4 != im7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (im7Var3 != null && im7Var3.a == sm7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var2, im7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var, im7Var2.b, im7Var2.c, 0));
            }
            i3 = i;
            im7Var2 = im7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = hl4Var.a;
        b74 b74Var = (b74) hl4Var.d;
        if (z2) {
            jm7 jm7Var = (jm7) ((ArrayList) this.d).get(0);
            if (jm7Var != null && jm7Var.a != sm7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((jm7) ((ArrayList) this.d).get(0)).a == sm7Var ? 1 : 0, new jm7(this, sm7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = omcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = js8.F(i2);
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
        int x = x(omcVar);
        while (i8 < i9 && !w54.d(x, omc.c(i8), b74Var)) {
            i8++;
        }
        while (i8 > i && w54.d(x, omc.c(i8 - 1), b74Var)) {
            i8--;
        }
        this.b = omc.c(i8);
    }

    public static StringBuilder C(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            xo3 xo3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            xo3Var = new xo3((byte) 20, z2);
                            xo3Var.d = new ArrayList();
                            xo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && xo3Var != null) {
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
                        if (strArr.length >= 2 && xo3Var != null) {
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
                                xo3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.j1((String) xo3Var.c))) != null && I.length != 0) {
                                    xo3Var.c = new String(I, str4);
                                }
                                xo3Var.c = ((String) xo3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) xo3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) xo3Var.d).add(str5);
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
                mf4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) xo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) xo3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(ze8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) xo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ze8.g().f((String) ((ArrayList) xo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) xo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) xo3Var.c);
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
        return bh4.y(str, "?", sb2);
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
        pb5.o();
        return null;
    }

    public final void D(fm9 fm9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(fm9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) fm9Var, (fm9) serializable);
    }

    public final void E(bc0 bc0Var, int i, boolean z) {
        Long l;
        char c;
        tb0 tb0Var = (tb0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = bc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        su8 su8Var = bc0Var.c;
        adler32.update(allocate.putInt(tu8.a(su8Var)).array());
        byte[] bArr = bc0Var.b;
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
                        e2f.a(bc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((a0a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(tu8.a(su8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(tb0Var.a(su8Var, longValue, i));
            Set set = ((ub0) tb0Var.b.get(su8Var)).c;
            Long l2 = l;
            if (set.contains(b2a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(b2a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(b2a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", tu8.a(su8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(tb0Var.a(su8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = bc0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = e2f.c("JobInfoScheduler");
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
        ((pr1) this.b).c(false);
        ((e) this.c).presentFragment(new kw1((Bundle) this.d));
    }

    @Override
    public final void b(z58 z58Var) {
        long d;
        long j;
        ((i1c) this.c).getClass();
        String str = wkc.a;
        i1c i1cVar = (i1c) this.c;
        synchronized (i1cVar) {
            long j2 = i1cVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + i1cVar.b;
            } else {
                d = i1cVar.d();
            }
            j = d;
        }
        long e = ((i1c) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            ur4 ur4Var = (ur4) this.b;
            if (e != ur4Var.y) {
                tr4 a = ur4Var.a();
                a.x = e;
                ur4 ur4Var2 = new ur4(a);
                this.b = ur4Var2;
                ((jac) this.d).g(ur4Var2);
            }
            int a2 = z58Var.a();
            ((jac) this.d).e(a2, z58Var);
            ((jac) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
        this.c = i1cVar;
        yecVar.a();
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 5);
        this.d = m0;
        m0.g((ur4) this.b);
    }

    @Override
    public final void checkLocationSettings(dp5 dp5Var, vv2 vv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((w55) dp5Var).a);
        ae4 ae4Var = (ae4) this.c;
        jj6 jj6Var = new jj6(arrayList, false, false);
        ae4Var.getClass();
        isb b = jsb.b();
        b.a = new awd(jj6Var, (byte) 0);
        b.d = (char) 2426;
        ae4Var.e(0, b.a()).addOnCompleteListener(new t55(vv2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        glc glcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (glcVar = (glc) this.c) != null) {
            zArr[0] = true;
            glcVar.a(Boolean.TRUE);
        }
        bm.g3(new i((m41) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo9get() {
        Context context = (Context) ((bw5) this.b).a;
        tz2 tz2Var = (tz2) ((bw5) this.c).a;
        pha phaVar = (pha) ((e59) this.d).mo9get();
        context.getClass();
        tz2Var.getClass();
        phaVar.getClass();
        return rm4.a(phaVar, new wl8(new a2(phaVar, (byte) 4), (byte) 8), vne.a(tz2Var), new qm4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(vv2 vv2Var) {
        ae4 ae4Var = (ae4) this.b;
        ae4Var.getClass();
        isb b = jsb.b();
        b.a = yje.d;
        b.d = (char) 2414;
        ae4Var.e(0, b.a()).addOnCompleteListener(new t55(vv2Var, (byte) 0));
    }

    @Override
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override
    public final void i(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((pfa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new nx8(str, (hlc) this.b, (e) this.c, (glc) this.d));
    }

    @Override
    public final void init(Context context) {
        zo zoVar = ij6.a;
        zo zoVar2 = ae4.r;
        j55 j55Var = j55.c;
        vo voVar = wo.g;
        this.b = new k55(context, zoVar2, voVar, j55Var);
        this.c = new k55(context, zoVar2, voVar, j55Var);
    }

    @Override
    public final void k(Throwable th) {
        i47 i47Var = (i47) this.d;
        ot otVar = i47Var.h;
        j47 j47Var = (j47) this.b;
        Future future = (Future) otVar.remove(j47Var);
        i47Var.i.remove(j47Var);
    }

    @Override
    public final Object l() {
        return null;
    }

    @Override
    public final void m(boolean z) {
        ((pr1) this.b).c(false);
        ((e) this.c).presentFragment(new kw1((Bundle) this.d));
    }

    public final void o() {
        j37 j37Var = (j37) this.b;
        if (j37Var != null) {
            int i = ((e55) this.d).n.d;
            w27 w27Var = (w27) j37Var.b;
            w27Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            w27Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final dp5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final ep5 onCreateLocationServicesAPI(Context context, ap5 ap5Var, final bp5 bp5Var) {
        List list;
        boolean z;
        hua huaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? huaVar2 = new hua(0);
        ?? huaVar3 = new hua(0);
        Object obj = l55.d;
        ex5 ex5Var = jgd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zo zoVar = ij6.a;
        o5f.i(zoVar, "Api must not be null");
        ep5 ep5Var = null;
        huaVar3.put(zoVar, null);
        switch (zoVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new v55(ap5Var));
        arrayList2.add(new o55() {
            @Override
            public final void onConnectionFailed(bv2 bv2Var) {
                ej6 ej6Var = (ej6) bp5.this;
                if (!ej6Var.M) {
                    ej6Var.L = Boolean.FALSE;
                    if (ej6Var.E) {
                        ej6Var.E = false;
                        ej6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        o5f.a("must call addApi() to add at least one API", !huaVar3.isEmpty());
        fta ftaVar = fta.a;
        zo zoVar2 = jgd.b;
        if (huaVar3.containsKey(zoVar2)) {
            ftaVar = (fta) huaVar3.get(zoVar2);
        }
        rg4 rg4Var = new rg4(hashSet, huaVar2, packageName, name, ftaVar);
        Map map = (Map) rg4Var.d;
        hua huaVar4 = new hua(0);
        hua huaVar5 = new hua(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((mt) huaVar3.keySet()).iterator();
        zo zoVar3 = null;
        hua huaVar6 = huaVar4;
        hua huaVar7 = huaVar3;
        while (true) {
            lt ltVar = (lt) it;
            if (ltVar.hasNext()) {
                ep5 ep5Var2 = ep5Var;
                zo zoVar4 = (zo) ltVar.next();
                Object obj2 = huaVar7.get(zoVar4);
                if (map.get(zoVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                huaVar6.put(zoVar4, Boolean.valueOf(z));
                hua huaVar8 = huaVar5;
                dhd dhdVar = new dhd(zoVar4, z);
                arrayList3.add(dhdVar);
                Map map2 = map;
                rg4 rg4Var2 = rg4Var;
                Looper looper = mainLooper;
                zo zoVar5 = zoVar3;
                hua huaVar9 = huaVar6;
                hua huaVar10 = huaVar7;
                h55 a = zoVar4.a.a(context2, looper, rg4Var2, obj2, dhdVar, dhdVar);
                huaVar8.put(zoVar4.b, a);
                h55 h55Var = a;
                h55Var.getClass();
                if (h55Var instanceof whd) {
                    if (zoVar5 == null) {
                        mainLooper = looper;
                        rg4Var = rg4Var2;
                        huaVar5 = huaVar8;
                        zoVar3 = zoVar4;
                        map = map2;
                        huaVar = huaVar9;
                        z2 = false;
                        z3 = true;
                        ep5Var = ep5Var2;
                    } else {
                        String str = zoVar4.c;
                        String str2 = zoVar5.c;
                        bqb.d(j07.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return ep5Var2;
                    }
                } else {
                    ep5Var = ep5Var2;
                    mainLooper = looper;
                    rg4Var = rg4Var2;
                    huaVar5 = huaVar8;
                    zoVar3 = zoVar5;
                    map = map2;
                    huaVar = huaVar9;
                    z2 = false;
                    z3 = true;
                }
                huaVar7 = huaVar10;
                huaVar6 = huaVar;
            } else {
                rg4 rg4Var3 = rg4Var;
                ot otVar = huaVar6;
                ot otVar2 = huaVar5;
                zo zoVar6 = zoVar3;
                ep5 ep5Var3 = ep5Var;
                Looper looper2 = mainLooper;
                if (zoVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = zoVar6.c;
                    if (!equals) {
                        bqb.d(bh4.y("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ep5Var3;
                    }
                }
                ifd ifdVar = new ifd(context2, new ReentrantLock(), looper2, rg4Var3, otVar, arrayList, arrayList2, otVar2, ifd.f(otVar2.values(), true), arrayList3);
                Set set = p55.a;
                synchronized (set) {
                    set.add(ifdVar);
                }
                so4 so4Var = new so4((byte) 5, false);
                so4Var.b = ifdVar;
                return so4Var;
            }
        }
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
        pib pibVar = ((pu8) this.d).O;
        if (pibVar != null) {
            pibVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        pgb pgbVar = (pgb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        pu8 pu8Var = (pu8) this.d;
        w10 w10Var = pu8Var.I;
        if (w10Var != null && w10Var.g) {
            int i = pu8Var.f;
            int i2 = pu8Var.h;
            w10Var.d = true;
            w10Var.e = i;
            w10Var.f = i2;
            sx4 sx4Var = (sx4) w10Var.c;
            if (sx4Var != null) {
                sx4Var.a(Integer.valueOf(i), Integer.valueOf(w10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            pu8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = pu8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (pgbVar.M0 == pu8Var.a) {
                    pgbVar.M0 = null;
                }
                pu8Var.a = null;
                pu8Var.invalidate();
                return;
            }
            return;
        }
        cnc cncVar = pu8Var.n;
        if (cncVar != null) {
            if (w10Var == null || !w10Var.g) {
                cncVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new kk8(this, pgbVar, (byte) 10)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pu8 pu8Var = (pu8) this.d;
        doc docVar = pu8Var.e;
        if (docVar == null) {
            return;
        }
        boolean c0 = docVar.c0();
        ou8 ou8Var = pu8Var.L;
        if (c0) {
            bm.f3(ou8Var);
        } else {
            bm.r(ou8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        n27 n27Var = (n27) obj;
        Future future = (Future) ((i47) this.d).h.remove((j47) this.b);
        List<h47> list = (List) ((i47) this.d).i.remove((j47) this.b);
        if (!((i47) this.d).j.i() && n27Var != null) {
            j37 j37Var = ((i47) this.d).g;
            p27 p27Var = (p27) this.c;
            j37Var.d(p27Var.a, p27Var, n27Var.a, n27Var.b);
            q37 q37Var = ((i47) this.d).j;
            p27 p27Var2 = (p27) this.c;
            if (!q37Var.x || !q37.j(p27Var2)) {
                q37Var.e.getClass();
            }
            i47 i47Var = (i47) this.d;
            d1 d1Var = i47Var.m;
            p27 p27Var3 = (p27) this.c;
            long j = i47Var.t;
            d1Var.removeMessages(1001, p27Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, p27Var3), j);
            if (list != null) {
                for (h47 h47Var : list) {
                    try {
                        h47Var.a((p27) this.c);
                    } catch (RemoteException e) {
                        ood.g("MediaSessionLegacyStub", "Exception in " + ((p27) this.c), e);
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
        ((pu8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        pu8 pu8Var = (pu8) this.d;
        pgb pgbVar = (pgb) this.b;
        if (pgbVar != null) {
            ogb V = pu8Var.e.V(pgbVar.d1);
            pgbVar.d1 = V;
            cnc cncVar = pu8Var.n;
            if (cncVar != null) {
                cncVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        pu8Var.f = i4;
        int i5 = (int) (i2 * f);
        pu8Var.h = i5;
        if (pgbVar != null && (pgbVar.k0 != i4 || pgbVar.l0 != i5)) {
            pgbVar.k0 = i4;
            pgbVar.l0 = i5;
            pgbVar.z();
        }
        pu8Var.a();
        cnc cncVar2 = pu8Var.n;
        if (cncVar2 != null) {
            int i6 = pu8Var.f;
            int i7 = pu8Var.h;
            cncVar2.d = i6;
            cncVar2.e = i7;
            dj4 dj4Var = cncVar2.b;
            if (dj4Var != null) {
                dj4Var.postRunnable(new aj4(dj4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(cp5 cp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(cp5Var);
        if (u55Var != null) {
            ae4 ae4Var = (ae4) this.b;
            ae4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            o5f.g(simpleName, "Listener type must not be empty");
            ae4Var.c(new rd6(u55Var, simpleName), 2418).continueWith(xq3.c, um7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(dp5 dp5Var, cp5 cp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(cp5Var);
        if (u55Var != null) {
            ae4 ae4Var = (ae4) this.b;
            ae4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            o5f.g(simpleName, "Listener type must not be empty");
            ae4Var.c(new rd6(u55Var, simpleName), 2418).continueWith(xq3.c, um7.e);
        }
        u55 u55Var2 = new u55(cp5Var);
        ((HashMap) this.d).put(cp5Var, u55Var2);
        ((ae4) this.b).j(((w55) dp5Var).a, u55Var2, Looper.getMainLooper());
    }

    public final co5 s() {
        HttpsURLConnection httpsURLConnection;
        j37.y();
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
                return new co5(responseCode, sb);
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
                return ((vo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ta9 ta9Var = (ta9) this.b;
                sb.append(ta9Var.b);
                sb.append(", ");
                sb.append(ta9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((hk2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                jm7 jm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jm7 jm7Var2 = (jm7) obj;
                    if (jm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(jm7Var2.toString());
                    jm7Var = jm7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                kt4 kt4Var = (kt4) this.b;
                String str = "";
                while (true) {
                    kt4Var = (kt4) kt4Var.c;
                    if (kt4Var != null) {
                        Object obj2 = kt4Var.b;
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

    public final to5 u(uo5 uo5Var) {
        InflaterInputStream inflaterInputStream;
        int i = uo5Var.c;
        InputStream inputStream = (ta9) this.b;
        if (uo5Var.d) {
            so4 so4Var = (so4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) so4Var.b).read(bArr, i2, i - i2);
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
        if (!uo5Var.f) {
            if (uo5Var.e) {
                i = uo5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new to5(inflaterInputStream, uo5Var.b, i, (wo5) this.c, uo5Var);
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

    public final int x(omc omcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jm7 jm7Var = (jm7) obj;
            int i3 = jm7Var.d;
            sm7 sm7Var = jm7Var.a;
            int a = sm7Var.a(omcVar);
            int i4 = a + 4;
            int ordinal = sm7Var.ordinal();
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
                        i4 += jm7Var.a() << 3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.y():boolean");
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
    public final void N() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public xo3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public xo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public xo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xo3(byte b) {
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
                this.d = hk2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public xo3(InputStream inputStream, long j, int i, wo5 wo5Var) {
        this.a = (byte) 11;
        ta9 ta9Var = new ta9(inputStream, j, i);
        this.b = ta9Var;
        this.d = new so4(ta9Var, (byte) 8);
        this.c = wo5Var;
    }

    public xo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public xo3(String str, gm9[] gm9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = gm9VarArr;
        this.d = null;
    }

    public xo3(FirebaseMessagingService firebaseMessagingService, hz6 hz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = hz6Var;
    }

    public xo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public xo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                tr4 tr4Var = new tr4();
                tr4Var.r = gm7.n("video/mp2t");
                tr4Var.s = gm7.n(str);
                this.b = new ur4(tr4Var);
                return;
            default:
                kt4 kt4Var = new kt4((byte) 11, false);
                this.b = kt4Var;
                this.d = kt4Var;
                this.c = str;
                return;
        }
    }

    public xo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public xo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public xo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public xo3(byte b, boolean z) {
        this.a = b;
    }

    public xo3(i47 i47Var, j47 j47Var, f47 f47Var, p27 p27Var) {
        this.a = (byte) 18;
        this.d = i47Var;
        this.b = j47Var;
        this.c = p27Var;
    }
}
