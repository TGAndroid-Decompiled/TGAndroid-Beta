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
public final class zm3 implements zy8, ILocationServiceProvider, hr5, tt4, rd7, w0a, zhc, t98, sd9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public zm3(si4 si4Var, ogc ogcVar, nh7 nh7Var) {
        xh7 xh7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 21;
        this.c = si4Var;
        this.d = new ArrayList();
        nh7 nh7Var2 = nh7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            xh7Var = xh7.ECI;
            if (nh7Var2 == null) {
                break;
            }
            int i4 = nh7Var2.c;
            int i5 = b2 + nh7Var2.d;
            nh7 nh7Var3 = nh7Var2.e;
            int i6 = i3;
            xh7 xh7Var2 = nh7Var2.a;
            if ((xh7Var2 == xh7.BYTE && nh7Var3 == null && i4 != 0) || (nh7Var3 != null && i4 != nh7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (nh7Var3 != null && nh7Var3.a == xh7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.d).add(0, new oh7(this, xh7Var2, nh7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new oh7(this, xh7Var, nh7Var2.b, nh7Var2.c, 0));
            }
            i3 = i;
            nh7Var2 = nh7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = si4Var.a;
        a54 a54Var = (a54) si4Var.d;
        if (z2) {
            oh7 oh7Var = (oh7) ((ArrayList) this.d).get(0);
            if (oh7Var != null && oh7Var.a != xh7Var && i7 != 0) {
                ((ArrayList) this.d).add(0, new oh7(this, xh7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((oh7) ((ArrayList) this.d).get(0)).a == xh7Var ? 1 : 0, new oh7(this, xh7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = ogcVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = km8.F(i2);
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
        int x = x(ogcVar);
        while (i8 < i9 && !t34.d(x, ogc.c(i8), a54Var)) {
            i8++;
        }
        while (i8 > i && t34.d(x, ogc.c(i8 - 1), a54Var)) {
            i8--;
        }
        this.b = ogc.c(i8);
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
            zm3 zm3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            zm3Var = new zm3((byte) 19, z2);
                            zm3Var.d = new ArrayList();
                            zm3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && zm3Var != null) {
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
                        if (strArr.length >= 2 && zm3Var != null) {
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
                                zm3Var.c = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = gl.I(gl.h1((String) zm3Var.c))) != null && I.length != 0) {
                                    zm3Var.c = new String(I, str4);
                                }
                                zm3Var.c = ((String) zm3Var.c).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) zm3Var.b).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) zm3Var.d).add(str5);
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
                yc4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) zm3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) zm3Var.b).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(d98.f().e(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) zm3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(d98.f().e((String) ((ArrayList) zm3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) zm3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) zm3Var.c);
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
        return me4.y(str, "?", sb2);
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
        kr5.n();
        return null;
    }

    public final void D(tg9 tg9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(tg9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) tg9Var, (tg9) serializable);
    }

    public final void E(ta0 ta0Var, int i, boolean z) {
        Long l;
        char c;
        la0 la0Var = (la0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = ta0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        uo8 uo8Var = ta0Var.c;
        adler32.update(allocate.putInt(vo8.a(uo8Var)).array());
        byte[] bArr = ta0Var.b;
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
                        mve.a(ta0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((mu9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(vo8.a(uo8Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(la0Var.a(uo8Var, longValue, i));
            Set set = ((ma0) la0Var.b.get(uo8Var)).c;
            Long l2 = l;
            if (set.contains(nw9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(nw9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(nw9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", vo8.a(uo8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(la0Var.a(uo8Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = ta0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = mve.c("JobInfoScheduler");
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
        ((fq1) this.b).c(false);
        ((e) this.c).presentFragment(new cv1((Bundle) this.d));
    }

    @Override
    public final void b(b08 b08Var) {
        long d;
        long j;
        ((kvb) this.c).getClass();
        String str = xec.a;
        kvb kvbVar = (kvb) this.c;
        synchronized (kvbVar) {
            long j2 = kvbVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + kvbVar.b;
            } else {
                d = kvbVar.d();
            }
            j = d;
        }
        long e = ((kvb) this.c).e();
        if (j != -9223372036854775807L && e != -9223372036854775807L) {
            ip4 ip4Var = (ip4) this.b;
            if (e != ip4Var.y) {
                hp4 a = ip4Var.a();
                a.x = e;
                ip4 ip4Var2 = new ip4(a);
                this.b = ip4Var2;
                ((o4c) this.d).g(ip4Var2);
            }
            int a2 = b08Var.a();
            ((o4c) this.d).e(a2, b08Var);
            ((o4c) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
        this.c = kvbVar;
        b9cVar.a();
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 5);
        this.d = e0;
        e0.g((ip4) this.b);
    }

    @Override
    public final void checkLocationSettings(pk5 pk5Var, yt2 yt2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((q15) pk5Var).a);
        mb4 mb4Var = (mb4) this.c;
        re6 re6Var = new re6(arrayList, false, false);
        mb4Var.getClass();
        lmb b = mmb.b();
        b.a = new t29(re6Var, (byte) 27);
        b.d = (char) 2426;
        mb4Var.e(0, b.a()).addOnCompleteListener(new n15(yt2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final void d() {
        gfc gfcVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (gfcVar = (gfc) this.c) != null) {
            zArr[0] = true;
            gfcVar.a(Boolean.TRUE);
        }
        gl.e3(new i((e31) this.d, (byte) 1), 200L);
    }

    @Override
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override
    public final Object mo24get() {
        Context context = (Context) ((jj3) this.b).b;
        vx2 vx2Var = (vx2) ((jj3) this.c).b;
        cca ccaVar = (cca) ((zy8) this.d).mo24get();
        context.getClass();
        vx2Var.getClass();
        ccaVar.getClass();
        return fk4.a(ccaVar, new r29(new a2(ccaVar, (byte) 4), (byte) 3), uge.a(vx2Var), new ek4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(yt2 yt2Var) {
        mb4 mb4Var = (mb4) this.b;
        mb4Var.getClass();
        lmb b = mmb.b();
        b.a = pde.d;
        b.d = (char) 2414;
        mb4Var.e(0, b.a()).addOnCompleteListener(new n15(yt2Var, (byte) 0));
    }

    @Override
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override
    public final void init(Context context) {
        yn ynVar = qe6.a;
        yn ynVar2 = mb4.r;
        d15 d15Var = d15.c;
        un unVar = vn.g;
        this.b = new e15(context, ynVar2, unVar, d15Var);
        this.c = new e15(context, ynVar2, unVar, d15Var);
    }

    @Override
    public final Object j() {
        return null;
    }

    @Override
    public final void k(Throwable th) {
        uz6 uz6Var = (uz6) this.d;
        ps psVar = uz6Var.h;
        vz6 vz6Var = (vz6) this.b;
        Future future = (Future) psVar.remove(vz6Var);
        uz6Var.i.remove(vz6Var);
    }

    @Override
    public final void l(boolean z) {
        ((fq1) this.b).c(false);
        ((e) this.c).presentFragment(new cv1((Bundle) this.d));
    }

    @Override
    public final void m(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((daa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        Utilities.e.c(new rr8(str2, (hfc) this.b, (e) this.c, (gfc) this.d, (byte) 7));
    }

    public final void o() {
        vy6 vy6Var = (vy6) this.b;
        if (vy6Var != null) {
            int i = ((x05) this.d).n.d;
            iy6 iy6Var = (iy6) vy6Var.b;
            iy6Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            iy6Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final pk5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final qk5 onCreateLocationServicesAPI(Context context, mk5 mk5Var, final nk5 nk5Var) {
        List list;
        boolean z;
        goa goaVar;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z2 = false;
        ?? goaVar2 = new goa(0);
        ?? goaVar3 = new goa(0);
        Object obj = f15.d;
        rs5 rs5Var = bad.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        yn ynVar = qe6.a;
        vye.i(ynVar, "Api must not be null");
        qk5 qk5Var = null;
        goaVar3.put(ynVar, null);
        switch (ynVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new p15(mk5Var));
        arrayList2.add(new i15() {
            @Override
            public final void onConnectionFailed(ft2 ft2Var) {
                me6 me6Var = (me6) nk5.this;
                if (!me6Var.M) {
                    me6Var.L = Boolean.FALSE;
                    if (me6Var.E) {
                        me6Var.E = false;
                        me6Var.p();
                    }
                }
            }
        });
        boolean z3 = true;
        vye.a("must call addApi() to add at least one API", !goaVar3.isEmpty());
        lna lnaVar = lna.a;
        yn ynVar2 = bad.b;
        if (goaVar3.containsKey(ynVar2)) {
            lnaVar = (lna) goaVar3.get(ynVar2);
        }
        f0c f0cVar = new f0c(hashSet, goaVar2, packageName, name, lnaVar);
        Map map = (Map) f0cVar.c;
        goa goaVar4 = new goa(0);
        goa goaVar5 = new goa(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ns) goaVar3.keySet()).iterator();
        yn ynVar3 = null;
        goa goaVar6 = goaVar4;
        goa goaVar7 = goaVar3;
        while (true) {
            ms msVar = (ms) it;
            if (msVar.hasNext()) {
                qk5 qk5Var2 = qk5Var;
                yn ynVar4 = (yn) msVar.next();
                Object obj2 = goaVar7.get(ynVar4);
                if (map.get(ynVar4) != null) {
                    z = z3;
                } else {
                    z = z2;
                }
                goaVar6.put(ynVar4, Boolean.valueOf(z));
                goa goaVar8 = goaVar5;
                vad vadVar = new vad(ynVar4, z);
                arrayList3.add(vadVar);
                Map map2 = map;
                f0c f0cVar2 = f0cVar;
                Looper looper = mainLooper;
                yn ynVar5 = ynVar3;
                goa goaVar9 = goaVar6;
                goa goaVar10 = goaVar7;
                a15 a = ynVar4.a.a(context2, looper, f0cVar2, obj2, vadVar, vadVar);
                goaVar8.put(ynVar4.b, a);
                a15 a15Var = a;
                a15Var.getClass();
                if (a15Var instanceof nbd) {
                    if (ynVar5 == null) {
                        mainLooper = looper;
                        f0cVar = f0cVar2;
                        goaVar5 = goaVar8;
                        ynVar3 = ynVar4;
                        map = map2;
                        goaVar = goaVar9;
                        z2 = false;
                        z3 = true;
                        qk5Var = qk5Var2;
                    } else {
                        String str = ynVar4.c;
                        String str2 = ynVar5.c;
                        wtb.i(uv6.o(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return qk5Var2;
                    }
                } else {
                    qk5Var = qk5Var2;
                    mainLooper = looper;
                    f0cVar = f0cVar2;
                    goaVar5 = goaVar8;
                    ynVar3 = ynVar5;
                    map = map2;
                    goaVar = goaVar9;
                    z2 = false;
                    z3 = true;
                }
                goaVar7 = goaVar10;
                goaVar6 = goaVar;
            } else {
                f0c f0cVar3 = f0cVar;
                ps psVar = goaVar6;
                ps psVar2 = goaVar5;
                yn ynVar6 = ynVar3;
                qk5 qk5Var3 = qk5Var;
                Looper looper2 = mainLooper;
                if (ynVar6 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = ynVar6.c;
                    if (!equals) {
                        wtb.i(me4.y("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return qk5Var3;
                    }
                }
                a9d a9dVar = new a9d(context2, new ReentrantLock(), looper2, f0cVar3, psVar, arrayList, arrayList2, psVar2, a9d.f(psVar2.values(), true), arrayList3);
                Set set = j15.a;
                synchronized (set) {
                    set.add(a9dVar);
                }
                jj3 jj3Var = new jj3((byte) 9, false);
                jj3Var.b = a9dVar;
                return jj3Var;
            }
        }
    }

    @Override
    public final void onError(bic bicVar, Exception exc) {
        tcb tcbVar = ((ro8) this.d).O;
        if (tcbVar != null) {
            tcbVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        rab rabVar = (rab) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        ro8 ro8Var = (ro8) this.d;
        n00 n00Var = ro8Var.I;
        if (n00Var != null && n00Var.g) {
            int i = ro8Var.f;
            int i2 = ro8Var.h;
            n00Var.d = true;
            n00Var.e = i;
            n00Var.f = i2;
            vu4 vu4Var = (vu4) n00Var.c;
            if (vu4Var != null) {
                vu4Var.a(Integer.valueOf(i), Integer.valueOf(n00Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            ro8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = ro8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (rabVar.M0 == ro8Var.a) {
                    rabVar.M0 = null;
                }
                ro8Var.a = null;
                ro8Var.invalidate();
                return;
            }
            return;
        }
        bhc bhcVar = ro8Var.n;
        if (bhcVar != null) {
            if (n00Var == null || !n00Var.g) {
                bhcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new b48(this, rabVar, (byte) 25)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ro8 ro8Var = (ro8) this.d;
        bic bicVar = ro8Var.e;
        if (bicVar == null) {
            return;
        }
        boolean c0 = bicVar.c0();
        qo8 qo8Var = ro8Var.L;
        if (c0) {
            gl.d3(qo8Var);
        } else {
            gl.r(qo8Var);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        zx6 zx6Var = (zx6) obj;
        Future future = (Future) ((uz6) this.d).h.remove((vz6) this.b);
        List<tz6> list = (List) ((uz6) this.d).i.remove((vz6) this.b);
        if (!((uz6) this.d).j.i() && zx6Var != null) {
            vy6 vy6Var = ((uz6) this.d).g;
            by6 by6Var = (by6) this.c;
            vy6Var.i(by6Var.a, by6Var, zx6Var.a, zx6Var.b);
            cz6 cz6Var = ((uz6) this.d).j;
            by6 by6Var2 = (by6) this.c;
            if (!cz6Var.x || !cz6.j(by6Var2)) {
                cz6Var.e.getClass();
            }
            uz6 uz6Var = (uz6) this.d;
            d1 d1Var = uz6Var.m;
            by6 by6Var3 = (by6) this.c;
            long j = uz6Var.t;
            d1Var.removeMessages(1001, by6Var3);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, by6Var3), j);
            if (list != null) {
                for (tz6 tz6Var : list) {
                    try {
                        tz6Var.a((by6) this.c);
                    } catch (RemoteException e) {
                        bid.g("MediaSessionLegacyStub", "Exception in " + ((by6) this.c), e);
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
        ((ro8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ro8 ro8Var = (ro8) this.d;
        rab rabVar = (rab) this.b;
        if (rabVar != null) {
            qab V = ro8Var.e.V(rabVar.d1);
            rabVar.d1 = V;
            bhc bhcVar = ro8Var.n;
            if (bhcVar != null) {
                bhcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        ro8Var.f = i4;
        int i5 = (int) (i2 * f);
        ro8Var.h = i5;
        if (rabVar != null && (rabVar.k0 != i4 || rabVar.l0 != i5)) {
            rabVar.k0 = i4;
            rabVar.l0 = i5;
            rabVar.z();
        }
        ro8Var.a();
        bhc bhcVar2 = ro8Var.n;
        if (bhcVar2 != null) {
            int i6 = ro8Var.f;
            int i7 = ro8Var.h;
            bhcVar2.d = i6;
            bhcVar2.e = i7;
            og4 og4Var = bhcVar2.b;
            if (og4Var != null) {
                og4Var.postRunnable(new lg4(og4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(ok5 ok5Var) {
        o15 o15Var = (o15) ((HashMap) this.d).remove(ok5Var);
        if (o15Var != null) {
            mb4 mb4Var = (mb4) this.b;
            mb4Var.getClass();
            String simpleName = o15.class.getSimpleName();
            vye.g(simpleName, "Listener type must not be empty");
            mb4Var.c(new b96(o15Var, simpleName), 2418).continueWith(xo3.c, zh7.e);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(pk5 pk5Var, ok5 ok5Var) {
        o15 o15Var = (o15) ((HashMap) this.d).remove(ok5Var);
        if (o15Var != null) {
            mb4 mb4Var = (mb4) this.b;
            mb4Var.getClass();
            String simpleName = o15.class.getSimpleName();
            vye.g(simpleName, "Listener type must not be empty");
            mb4Var.c(new b96(o15Var, simpleName), 2418).continueWith(xo3.c, zh7.e);
        }
        o15 o15Var2 = new o15(ok5Var);
        ((HashMap) this.d).put(ok5Var, o15Var2);
        ((mb4) this.b).j(((q15) pk5Var).a, o15Var2, Looper.getMainLooper());
    }

    public final oj5 s() {
        HttpsURLConnection httpsURLConnection;
        vy6.w();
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
                return new oj5(responseCode, sb);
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
                return ((xm3) this.b).a + ":" + ((String) this.c);
            case 10:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                u49 u49Var = (u49) this.b;
                sb.append(u49Var.b);
                sb.append(", ");
                sb.append(u49Var.e());
                sb.append(" left]");
                return sb.toString();
            case 13:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((ri2) this.d) + ')';
            case 21:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                oh7 oh7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    oh7 oh7Var2 = (oh7) obj;
                    if (oh7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(oh7Var2.toString());
                    oh7Var = oh7Var2;
                }
                return sb2.toString();
            case 22:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                rn4 rn4Var = (rn4) this.b;
                String str = "";
                while (true) {
                    rn4Var = (rn4) rn4Var.c;
                    if (rn4Var != null) {
                        Object obj2 = rn4Var.b;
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
            case 27:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final fk5 u(gk5 gk5Var) {
        InflaterInputStream inflaterInputStream;
        int i = gk5Var.c;
        InputStream inputStream = (u49) this.b;
        if (gk5Var.d) {
            ui4 ui4Var = (ui4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((j51) ui4Var.b).read(bArr, i2, i - i2);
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
        if (!gk5Var.f) {
            if (gk5Var.e) {
                i = gk5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new fk5(inflaterInputStream, gk5Var.b, i, (ik5) this.c, gk5Var);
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

    public final int x(ogc ogcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oh7 oh7Var = (oh7) obj;
            int i3 = oh7Var.d;
            xh7 xh7Var = oh7Var.a;
            int a = xh7Var.a(ogcVar);
            int i4 = a + 4;
            int ordinal = xh7Var.ordinal();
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
                        i4 += oh7Var.a() << 3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm3.y():boolean");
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
    public final void y0() {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    public zm3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public zm3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public zm3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public zm3(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.d = new HashMap();
                return;
            case 7:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 13:
                this.c = "    ";
                this.b = "type";
                this.d = ri2.a;
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
        }
    }

    public zm3(InputStream inputStream, long j, int i, ik5 ik5Var) {
        this.a = (byte) 10;
        u49 u49Var = new u49(inputStream, j, i);
        this.b = u49Var;
        this.d = new ui4(u49Var, (byte) 7);
        this.c = ik5Var;
    }

    public zm3(String str, HashMap hashMap) {
        this.a = (byte) 9;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public zm3(String str, ug9[] ug9VarArr) {
        this.a = (byte) 27;
        System.currentTimeMillis();
        this.c = str;
        this.b = ug9VarArr;
        this.d = null;
    }

    public zm3(FirebaseMessagingService firebaseMessagingService, su6 su6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = su6Var;
    }

    public zm3(Runnable runnable) {
        this.a = (byte) 18;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public zm3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                hp4 hp4Var = new hp4();
                hp4Var.r = lh7.n("video/mp2t");
                hp4Var.s = lh7.n(str);
                this.b = new ip4(hp4Var);
                return;
            default:
                rn4 rn4Var = new rn4((byte) 13);
                this.b = rn4Var;
                this.d = rn4Var;
                this.c = str;
                return;
        }
    }

    public zm3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public zm3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public zm3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public zm3(byte b, boolean z) {
        this.a = b;
    }

    public zm3(uz6 uz6Var, vz6 vz6Var, rz6 rz6Var, by6 by6Var) {
        this.a = (byte) 17;
        this.d = uz6Var;
        this.b = vz6Var;
        this.c = by6Var;
    }
}
