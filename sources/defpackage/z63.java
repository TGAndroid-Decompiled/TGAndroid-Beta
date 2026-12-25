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
import android.media.AudioAttributes;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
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
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.ui.ActionBar.e;
public final class z63 implements md9, ILocationServiceProvider, s26, c25, bo1, rp7 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public z63(tq4 tq4Var, kyc kycVar, nt7 nt7Var) {
        xt7 xt7Var;
        int i;
        int i2;
        boolean z;
        byte b;
        this.a = (byte) 28;
        this.d = tq4Var;
        this.b = new ArrayList();
        nt7 nt7Var2 = nt7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            xt7Var = xt7.ECI;
            if (nt7Var2 == null) {
                break;
            }
            int i4 = nt7Var2.c;
            int i5 = b2 + nt7Var2.d;
            nt7 nt7Var3 = nt7Var2.e;
            int i6 = i3;
            xt7 xt7Var2 = nt7Var2.a;
            if ((xt7Var2 == xt7.BYTE && nt7Var3 == null && i4 != 0) || (nt7Var3 != null && i4 != nt7Var3.c)) {
                z = true;
            } else {
                z = false;
            }
            i = z ? 1 : i6;
            if (nt7Var3 != null && nt7Var3.a == xt7Var2 && !z) {
                b = i5;
            } else {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var2, nt7Var2.b, i4, i5));
                b = 0;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var, nt7Var2.b, nt7Var2.c, 0));
            }
            i3 = i;
            nt7Var2 = nt7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z2 = tq4Var.a;
        rb4 rb4Var = (rb4) tq4Var.d;
        if (z2) {
            ot7 ot7Var = (ot7) ((ArrayList) this.b).get(0);
            if (ot7Var != null && ot7Var.a != xt7Var && i7 != 0) {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((ot7) ((ArrayList) this.b).get(0)).a == xt7Var ? 1 : 0, new ot7(this, xt7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i8 = kycVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 <= 26) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        int F = k09.F(i2);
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
        int t = t(kycVar);
        while (i8 < i9 && !ka4.d(t, kyc.c(i8), rb4Var)) {
            i8++;
        }
        while (i8 > i && ka4.d(t, kyc.c(i8 - 1), rb4Var)) {
            i8--;
        }
        this.c = kyc.c(i8);
    }

    public static jg3 j(v57 v57Var) {
        String uri;
        boolean z;
        boolean z2;
        tq4 tq4Var = new tq4((byte) 5);
        byte[] bArr = null;
        tq4Var.d = null;
        Uri uri2 = v57Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = v57Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        obj.b = tq4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        wtc n = v57Var.c.entrySet().n();
        while (n.hasNext()) {
            Map.Entry entry = (Map.Entry) n.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) obj.d)) {
                ((HashMap) obj.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = p81.a;
        ?? obj2 = new Object();
        UUID uuid = v57Var.a;
        uuid.getClass();
        boolean z4 = v57Var.d;
        boolean z5 = v57Var.e;
        int[] f = hdf.f(v57Var.g);
        for (int i2 : f) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            tjf.f(z2);
        }
        jg3 jg3Var = new jg3(uuid, obj, hashMap, z4, (int[]) f.clone(), z5, obj2);
        byte[] bArr2 = v57Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        tjf.q(jg3Var.x.isEmpty());
        jg3Var.O = bArr;
        return jg3Var;
    }

    public static String k(String str, HashMap hashMap) {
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
        return jz6.n(str, "?", sb2);
    }

    public static StringBuilder y(String str) {
        StringBuilder sb;
        String[] strArr;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            z63 z63Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            z63Var = new z63((byte) 26, z2);
                            z63Var.c = new ArrayList();
                            z63Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && z63Var != null) {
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
                        if (strArr.length >= 2 && z63Var != null) {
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
                                z63Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = cn.I(cn.k1((String) z63Var.b))) != null && I.length != 0) {
                                    z63Var.b = new String(I, str4);
                                }
                                z63Var.b = ((String) z63Var.b).replace(';', ' ');
                            } else {
                                ?? r17 = z2 ? 1 : 0;
                                if (strArr[r17].startsWith("TEL")) {
                                    z = r17;
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) z63Var.d).add(strArr[1]);
                                        z = r17;
                                    }
                                } else {
                                    boolean startsWith = strArr[r17].startsWith("EMAIL");
                                    z = r17;
                                    if (startsWith) {
                                        String str5 = strArr[1];
                                        z = r17;
                                        if (str5.length() > 0) {
                                            ((ArrayList) z63Var.c).add(str5);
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
                rk4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) z63Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) z63Var.d).get(i3);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(an8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) z63Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(an8.g().f((String) ((ArrayList) z63Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) z63Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) z63Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void A(nd0 nd0Var, int i, boolean z) {
        Long l;
        char c;
        fd0 fd0Var = (fd0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nd0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        v29 v29Var = nd0Var.c;
        adler32.update(allocate.putInt(w29.a(v29Var)).array());
        byte[] bArr = nd0Var.b;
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
                        wff.a(nd0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((d9a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(w29.a(v29Var))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            long longValue = l.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(fd0Var.a(v29Var, longValue, i));
            Set set = ((gd0) fd0Var.b.get(v29Var)).c;
            Long l2 = l;
            if (set.contains(iba.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(iba.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(iba.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", w29.a(v29Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf = Integer.valueOf(value);
            Long valueOf2 = Long.valueOf(fd0Var.a(v29Var, longValue, i));
            Integer valueOf3 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = nd0Var;
            objArr[1] = valueOf;
            objArr[2] = valueOf2;
            objArr[3] = l2;
            objArr[4] = valueOf3;
            String c2 = wff.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void B() {
        ((wh3) this.d).c.E();
    }

    @Override
    public final void a() {
        ((bt1) this.b).c(false);
        ((e) this.c).presentFragment(new wx1((Bundle) this.d));
    }

    @Override
    public final Uri b() {
        return (Uri) this.b;
    }

    @Override
    public final void checkLocationSettings(xv5 xv5Var, my2 my2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((lc5) xv5Var).a);
        fj4 fj4Var = (fj4) this.c;
        uq6 uq6Var = new uq6(arrayList, false, false);
        fj4Var.getClass();
        z2c b = a3c.b();
        b.a = new awd(uq6Var, (byte) 3);
        b.d = (char) 2426;
        fj4Var.e(0, b.a()).addOnCompleteListener(new hc5(my2Var, (byte) 1));
    }

    @Override
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override
    public final Uri d() {
        return (Uri) this.d;
    }

    @Override
    public final Object e() {
        return null;
    }

    @Override
    public final void f(boolean z) {
        ((bt1) this.b).c(false);
        ((e) this.c).presentFragment(new wx1((Bundle) this.d));
    }

    @Override
    public final void g(Throwable th) {
        lb7 lb7Var = (lb7) this.d;
        ru ruVar = lb7Var.h;
        mb7 mb7Var = (mb7) this.b;
        Future future = (Future) ruVar.remove(mb7Var);
        lb7Var.i.remove(mb7Var);
    }

    @Override
    public final Object mo24get() {
        Context context = (Context) ((sp4) this.b).b;
        i23 i23Var = (i23) ((sp4) this.c).b;
        lra lraVar = (lra) ((md9) this.d).mo24get();
        context.getClass();
        i23Var.getClass();
        lraVar.getClass();
        return es4.a(lraVar, new ef9(new z1(lraVar, (byte) 4), (byte) 4), q2f.a(i23Var), new ds4(context, (byte) 1));
    }

    @Override
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override
    public final void getLastLocation(my2 my2Var) {
        fj4 fj4Var = (fj4) this.b;
        fj4Var.getClass();
        z2c b = a3c.b();
        b.a = ntf.f;
        b.d = (char) 2414;
        fj4Var.e(0, b.a()).addOnCompleteListener(new hc5(my2Var, (byte) 0));
    }

    public final void i() {
        ma7 ma7Var = (ma7) this.b;
        if (ma7Var != null) {
            int i = ((sb5) this.d).n.d;
            z97 z97Var = (z97) ma7Var.b;
            z97Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            z97Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override
    public final void init(Context context) {
        bq bqVar = tq6.a;
        bq bqVar2 = fj4.r;
        xb5 xb5Var = xb5.c;
        xp xpVar = yp.g;
        this.b = new yb5(context, bqVar2, xpVar, xb5Var);
        this.c = new yb5(context, bqVar2, xpVar, xb5Var);
    }

    public final void l(Canvas canvas, RectF rectF, int i, float f) {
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

    public final void m(zp9 zp9Var, s95 s95Var) {
        float[] fArr;
        z63 z63Var = this;
        zp9 zp9Var2 = zp9Var;
        kc0 kc0Var = (kc0) z63Var.c;
        float[] fArr2 = (float[]) kc0Var.h;
        float[] fArr3 = (float[]) kc0Var.g;
        float[] fArr4 = (float[]) kc0Var.d;
        float[] fArr5 = (float[]) kc0Var.e;
        float[] fArr6 = (float[]) kc0Var.a;
        float[] fArr7 = (float[]) kc0Var.b;
        float[] fArr8 = (float[]) kc0Var.f;
        float[] fArr9 = (float[]) kc0Var.c;
        float[] fArr10 = (float[]) kc0Var.i;
        if (((bh0) z63Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                bh0 bh0Var = new bh0((Context) z63Var.b, 2131624343, 2131624031);
                z63Var.d = bh0Var;
                bh0Var.f("aFramePosition", i1e.r());
                ((bh0) z63Var.d).h("uTexTransformationMatrix", i1e.g());
            } catch (IOException e) {
                throw new jzc(e);
            }
        }
        int i = s95Var.b;
        int i2 = s95Var.d;
        int i3 = s95Var.c;
        i1e.n(i, i3, i2);
        kc0Var.j = new e5b(i3, i2);
        i1e.f();
        bh0 bh0Var2 = (bh0) z63Var.d;
        bh0Var2.getClass();
        GLES20.glUseProgram(bh0Var2.a);
        i1e.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        i1e.d();
        int i5 = zp9Var2.d - 1;
        while (i5 >= 0) {
            bh0 bh0Var3 = (bh0) z63Var.d;
            bh0Var3.getClass();
            s95 s95Var2 = ((j95) zp9Var2.get(i5)).a;
            int i6 = i4;
            bh0Var3.j(s95Var2.a, 0, "uTexSampler");
            e5b e5bVar = new e5b(s95Var2.c, s95Var2.d);
            android.opengl.Matrix.setIdentityM(fArr7, 0);
            android.opengl.Matrix.setIdentityM(fArr6, 0);
            android.opengl.Matrix.setIdentityM(fArr5, 0);
            android.opengl.Matrix.setIdentityM(fArr9, 0);
            android.opengl.Matrix.setIdentityM(fArr4, 0);
            android.opengl.Matrix.setIdentityM(fArr8, 0);
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            android.opengl.Matrix.setIdentityM(fArr2, 0);
            float[] fArr11 = fArr;
            android.opengl.Matrix.setIdentityM(fArr11, 0);
            Pair pair = ga8.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((e5b) kc0Var.j).getClass();
            float f = e5bVar.a;
            e5b e5bVar2 = (e5b) kc0Var.j;
            float f2 = e5bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / e5bVar2.a, f2 / e5bVar2.b, 1.0f);
            Pair pair2 = ga8.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = ga8.B;
            android.opengl.Matrix.translateM(fArr5, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            android.opengl.Matrix.rotateM(fArr8, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            float[] fArr13 = fArr8;
            android.opengl.Matrix.scaleM(fArr3, 0, f2 / f, 1.0f, 1.0f);
            android.opengl.Matrix.invertM(fArr2, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr12, 0);
            float[] fArr14 = fArr7;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr14, 0);
            float[] fArr15 = fArr9;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            float[] fArr16 = fArr5;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr16, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr4, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr13, 0);
            fArr8 = fArr13;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr2, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            bh0Var3.h("uTransformationMatrix", fArr11);
            bh0Var3.g("uAlphaScale", 1.0f);
            bh0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            i1e.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            z63Var = this;
            zp9Var2 = zp9Var;
        }
        GLES20.glDisable(i4);
        i1e.d();
    }

    public final wu5 n() {
        HttpsURLConnection httpsURLConnection;
        ma7.r();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(k);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(k).openConnection();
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
                return new wu5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String o() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    @Override
    public final xv5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        ?? obj = new Object();
        obj.a = locationRequest;
        return obj;
    }

    @Override
    public final yv5 onCreateLocationServicesAPI(Context context, uv5 uv5Var, final vv5 vv5Var) {
        List list;
        boolean z;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ?? f4bVar = new f4b(0);
        Object f4bVar2 = new f4b(0);
        Object obj = zb5.d;
        k46 k46Var = ytd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        bq bqVar = tq6.a;
        rjf.i(bqVar, "Api must not be null");
        yv5 yv5Var = null;
        f4bVar2.put(bqVar, null);
        switch (bqVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new jc5(uv5Var));
        arrayList2.add(new cc5() {
            @Override
            public final void onConnectionFailed(tx2 tx2Var) {
                pq6 pq6Var = (pq6) vv5.this;
                if (!pq6Var.P) {
                    pq6Var.O = Boolean.FALSE;
                    if (pq6Var.H) {
                        pq6Var.H = false;
                        pq6Var.p();
                    }
                }
            }
        });
        boolean z2 = true;
        rjf.a("must call addApi() to add at least one API", !f4bVar2.isEmpty());
        v2b v2bVar = v2b.a;
        bq bqVar2 = ytd.b;
        if (f4bVar2.containsKey(bqVar2)) {
            v2bVar = (v2b) f4bVar2.get(bqVar2);
        }
        yl4 yl4Var = new yl4(hashSet, f4bVar, packageName, name, v2bVar);
        Map map = (Map) yl4Var.d;
        f4b f4bVar3 = new f4b(0);
        f4b f4bVar4 = new f4b(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((pu) f4bVar2.keySet()).iterator();
        bq bqVar3 = null;
        while (true) {
            ou ouVar = (ou) it;
            if (ouVar.hasNext()) {
                yv5 yv5Var2 = yv5Var;
                bq bqVar4 = (bq) ouVar.next();
                Object obj2 = f4bVar2.get(bqVar4);
                if (map.get(bqVar4) != null) {
                    z = z2;
                } else {
                    z = false;
                }
                f4bVar3.put(bqVar4, Boolean.valueOf(z));
                f4b f4bVar5 = f4bVar4;
                Looper looper = mainLooper;
                tud tudVar = new tud(bqVar4, z);
                arrayList3.add(tudVar);
                ArrayList arrayList4 = arrayList3;
                Map map2 = map;
                yl4 yl4Var2 = yl4Var;
                Object obj3 = f4bVar2;
                f4b f4bVar6 = f4bVar3;
                vb5 a = bqVar4.a.a(context2, looper, yl4Var2, obj2, tudVar, tudVar);
                f4bVar5.put(bqVar4.b, a);
                vb5 vb5Var = a;
                vb5Var.getClass();
                if (vb5Var instanceof nvd) {
                    if (bqVar3 == null) {
                        mainLooper = looper;
                        yl4Var = yl4Var2;
                        f4bVar4 = f4bVar5;
                        bqVar3 = bqVar4;
                        map = map2;
                        f4bVar3 = f4bVar6;
                        f4bVar2 = obj3;
                        arrayList3 = arrayList4;
                        z2 = true;
                        yv5Var = yv5Var2;
                    } else {
                        String str = bqVar4.c;
                        String str2 = bqVar3.c;
                        qac.g(jz6.p(str, " cannot be used with ", str2, new StringBuilder(str.length() + 21 + str2.length())));
                        return yv5Var2;
                    }
                } else {
                    yv5Var = yv5Var2;
                    mainLooper = looper;
                    yl4Var = yl4Var2;
                    f4bVar4 = f4bVar5;
                    map = map2;
                    f4bVar3 = f4bVar6;
                    f4bVar2 = obj3;
                    arrayList3 = arrayList4;
                    z2 = true;
                }
            } else {
                yl4 yl4Var3 = yl4Var;
                ?? r17 = f4bVar3;
                ?? r11 = f4bVar4;
                ArrayList arrayList5 = arrayList3;
                yv5 yv5Var3 = yv5Var;
                Looper looper2 = mainLooper;
                if (bqVar3 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str3 = bqVar3.c;
                    if (!equals) {
                        qac.g(jz6.n("Must not set scopes in GoogleApiClient.Builder when using ", str3, ". Set account in GoogleSignInOptions.Builder instead."));
                        return yv5Var3;
                    }
                }
                xsd xsdVar = new xsd(context2, new ReentrantLock(), looper2, yl4Var3, r17, arrayList, arrayList2, r11, xsd.g(r11.values(), true), arrayList5);
                Set set = dc5.a;
                synchronized (set) {
                    set.add(xsdVar);
                }
                ?? obj4 = new Object();
                obj4.a = xsdVar;
                return obj4;
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        q97 q97Var = (q97) obj;
        Future future = (Future) ((lb7) this.d).h.remove((mb7) this.b);
        List<kb7> list = (List) ((lb7) this.d).i.remove((mb7) this.b);
        if (!((lb7) this.d).j.i() && q97Var != null) {
            ma7 ma7Var = ((lb7) this.d).g;
            s97 s97Var = (s97) this.c;
            ma7Var.e(s97Var.a, s97Var, q97Var.a, q97Var.b);
            ta7 ta7Var = ((lb7) this.d).j;
            s97 s97Var2 = (s97) this.c;
            if (!ta7Var.x || !ta7.j(s97Var2)) {
                ta7Var.e.getClass();
            }
            lb7 lb7Var = (lb7) this.d;
            c1 c1Var = lb7Var.m;
            s97 s97Var3 = (s97) this.c;
            long j = lb7Var.t;
            c1Var.removeMessages(1001, s97Var3);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, s97Var3), j);
            if (list != null) {
                for (kb7 kb7Var : list) {
                    try {
                        kb7Var.a((s97) this.c);
                    } catch (RemoteException e) {
                        b2e.h("MediaSessionLegacyStub", "Exception in " + ((s97) this.c), e);
                    }
                }
            }
        }
    }

    public final nv5 p(ov5 ov5Var) {
        InflaterInputStream inflaterInputStream;
        int i = ov5Var.c;
        InputStream inputStream = (hj9) this.b;
        if (ov5Var.d) {
            mo4 mo4Var = (mo4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((j81) mo4Var.b).read(bArr, i2, i - i2);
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
        if (!ov5Var.f) {
            if (ov5Var.e) {
                i = ov5Var.g;
                inflaterInputStream = new InflaterInputStream(inputStream);
            } else {
                inflaterInputStream = inputStream;
            }
            return new nv5(inflaterInputStream, ov5Var.b, i, (qv5) this.c, ov5Var);
        }
        throw new Exception("Frame encryption is not supported");
    }

    public final jy3 q(d67 d67Var) {
        jg3 jg3Var;
        d67Var.b.getClass();
        v57 v57Var = d67Var.b.c;
        if (v57Var == null) {
            return jy3.u;
        }
        synchronized (this.b) {
            if (!v57Var.equals((v57) this.c)) {
                this.c = v57Var;
                this.d = j(v57Var);
            }
            jg3Var = (jg3) this.d;
            jg3Var.getClass();
        }
        return jg3Var;
    }

    public final ByteBuffer r() {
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

    @Override
    public final synchronized void removeLocationUpdates(wv5 wv5Var) {
        ic5 ic5Var = (ic5) ((HashMap) this.d).remove(wv5Var);
        if (ic5Var != null) {
            fj4 fj4Var = (fj4) this.b;
            fj4Var.getClass();
            String simpleName = ic5.class.getSimpleName();
            rjf.g(simpleName, "Listener type must not be empty");
            fj4Var.c(new cl6(ic5Var, simpleName), 2418).continueWith(hv3.c, mqf.f);
        }
    }

    @Override
    public final synchronized void requestLocationUpdates(xv5 xv5Var, wv5 wv5Var) {
        ic5 ic5Var = (ic5) ((HashMap) this.d).remove(wv5Var);
        if (ic5Var != null) {
            fj4 fj4Var = (fj4) this.b;
            fj4Var.getClass();
            String simpleName = ic5.class.getSimpleName();
            rjf.g(simpleName, "Listener type must not be empty");
            fj4Var.c(new cl6(ic5Var, simpleName), 2418).continueWith(hv3.c, mqf.f);
        }
        ic5 ic5Var2 = new ic5(wv5Var);
        ((HashMap) this.d).put(wv5Var, ic5Var2);
        ((fj4) this.b).j(((lc5) xv5Var).a, ic5Var2, Looper.getMainLooper());
    }

    public final Paint s(float f, int i) {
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

    public final int t(kyc kycVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ot7 ot7Var = (ot7) obj;
            int i3 = ot7Var.d;
            xt7 xt7Var = ot7Var.a;
            int a = xt7Var.a(kycVar);
            int i4 = a + 4;
            int ordinal = xt7Var.ordinal();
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
                        i4 += ot7Var.a() << 3;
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

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                return ((dt3) this.b).a + ":" + ((String) this.c);
            case 16:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                hj9 hj9Var = (hj9) this.b;
                sb.append(hj9Var.b);
                sb.append(", ");
                sb.append(hj9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 19:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((xm2) this.d) + ')';
            case 28:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                ot7 ot7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ot7 ot7Var2 = (ot7) obj;
                    if (ot7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(ot7Var2.toString());
                    ot7Var = ot7Var2;
                }
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                yi4 yi4Var = (yi4) this.c;
                String str = "";
                while (true) {
                    yi4Var = (yi4) yi4Var.c;
                    if (yi4Var != null) {
                        Object obj2 = yi4Var.b;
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
            default:
                return super.toString();
        }
    }

    public final boolean u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z63.u():boolean");
    }

    public final boolean v() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) != null) {
            return true;
        }
        if (!arrayDeque.isEmpty()) {
            String str = (String) arrayDeque.poll();
            str.getClass();
            this.d = str;
            return true;
        }
        do {
            String readLine = ((BufferedReader) this.b).readLine();
            this.d = readLine;
            if (readLine != null) {
                trim = readLine.trim();
                this.d = trim;
            } else {
                return false;
            }
        } while (trim.isEmpty());
        return true;
    }

    public final void w(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String x() {
        if (v()) {
            String str = (String) this.d;
            this.d = null;
            return str;
        }
        bf5.n();
        return null;
    }

    public final void z(il ilVar) {
        jw8 jw8Var = (jw8) ((HashMap) this.b).remove(ilVar);
        jw8Var.getClass();
        vh3 vh3Var = (vh3) ((wh3) this.d).p.get(jw8Var);
        if (vh3Var != null) {
            synchronized (vh3Var) {
                vh3Var.d--;
            }
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void h() {
    }

    public z63(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public z63(InputStream inputStream, long j, int i, qv5 qv5Var) {
        this.a = (byte) 16;
        hj9 hj9Var = new hj9(inputStream, j, i);
        this.b = hj9Var;
        this.d = new mo4(hj9Var, (byte) 9);
        this.c = qv5Var;
    }

    public z63(String str, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public z63(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new Object();
                this.c = null;
                this.d = null;
                return;
            case 12:
                this.d = new HashMap();
                return;
            case 13:
                this.b = new Paint[4];
                this.d = new Matrix();
                return;
            case 19:
                this.b = "    ";
                this.c = "type";
                this.d = xm2.a;
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public z63(Context context) {
        this.a = (byte) 2;
        this.b = context;
        ?? obj = new Object();
        obj.b = i1e.g();
        obj.a = i1e.g();
        obj.e = i1e.g();
        obj.f = i1e.g();
        obj.c = i1e.g();
        obj.d = i1e.g();
        obj.g = i1e.g();
        obj.h = i1e.g();
        obj.i = i1e.g();
        this.c = obj;
    }

    public z63(FirebaseMessagingService firebaseMessagingService, jo4 jo4Var, ExecutorService executorService) {
        this.a = (byte) 6;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = jo4Var;
    }

    public z63(Runnable runnable) {
        this.a = (byte) 24;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public z63(String str) {
        this.a = (byte) 29;
        yi4 yi4Var = new yi4((byte) 15, false);
        this.c = yi4Var;
        this.d = yi4Var;
        this.b = str;
    }

    public z63(h50[] h50VarArr) {
        this.a = (byte) 1;
        ?? zh0Var = new zh0();
        zh0Var.m = 0;
        zh0Var.o = 0;
        zh0Var.p = 0;
        byte[] bArr = swc.b;
        zh0Var.n = bArr;
        zh0Var.q = bArr;
        s6b s6bVar = new s6b(false);
        h50[] h50VarArr2 = new h50[h50VarArr.length + 2];
        this.b = h50VarArr2;
        System.arraycopy(h50VarArr, 0, h50VarArr2, 0, h50VarArr.length);
        this.c = zh0Var;
        this.d = s6bVar;
        h50VarArr2[h50VarArr.length] = zh0Var;
        h50VarArr2[h50VarArr.length + 1] = s6bVar;
    }

    public z63(Signature signature) {
        this.a = (byte) 7;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public z63(Cipher cipher) {
        this.a = (byte) 7;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public z63(Mac mac) {
        this.a = (byte) 7;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public z63(byte b, boolean z) {
        this.a = b;
    }

    public z63(wg7 wg7Var, TextPaint textPaint, wo0 wo0Var) {
        this.a = (byte) 25;
        this.d = wg7Var;
        this.b = textPaint;
        this.c = wo0Var;
    }

    public z63(wh3 wh3Var, jw8 jw8Var) {
        this.a = (byte) 4;
        this.d = wh3Var;
        this.b = new HashMap();
        this.c = jw8Var;
    }

    public z63(lb7 lb7Var, mb7 mb7Var, ib7 ib7Var, s97 s97Var) {
        this.a = (byte) 23;
        this.d = lb7Var;
        this.b = mb7Var;
        this.c = s97Var;
    }

    public z63(sb5 sb5Var, ma7 ma7Var) {
        this.a = (byte) 11;
        this.d = sb5Var;
        this.b = ma7Var;
    }

    public z63(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 14;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
