package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;
public final class xp4 implements qp4, v22, du5, aya, l35, t39, l69, lb6, dn9, gnc, SuccessContinuation, hfb {
    public final byte a;
    public Object b;
    public Object c;

    public xp4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = ynb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new wnb(k));
            return;
        }
        String k2 = ynb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                wnb wnbVar = (wnb) hashMap.get(str.trim());
                if (wnbVar != null) {
                    ((ArrayList) this.b).add(wnbVar);
                }
            }
        }
    }

    public final lb0 A() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(p());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = lb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = er8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new lb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
            }
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                sb.append(" registrationStatus");
            }
            if ((b2 & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((b2 & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            fpb.c(gu2.n("Missing required properties:", sb));
            return null;
        }
        i8d.i("Null registrationStatus");
        return null;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        wr8 wr8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(svb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        wr8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, wr8Var.f);
    }

    public final void C() {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            qzeVar.V(qzeVar.R(), 1);
            ((w45) this.c).c.remove(rj2Var);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ct6 ct6Var = (ct6) selectedPhotos.values().iterator().next();
                String str = ct6Var.h;
                if (str == null) {
                    str = ct6Var.I;
                }
                i36 i36Var = (i36) this.c;
                i36Var.U(i36Var.X(str, true));
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final boolean E(en9 en9Var) {
        return false;
    }

    public final void G(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeInt(i);
            qzeVar.V(R, 11);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final void H(m69 m69Var) {
        ul.D2(m69Var);
        ((Runnable) this.c).run();
    }

    public final void I(double d) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeDouble(d);
            qzeVar.V(R, 5);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void J(CharSequence charSequence) {
        ((jm9) this.b).I0(charSequence);
    }

    public final void K(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeInt(i);
            qzeVar.V(R, 9);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final List L(CharSequence charSequence) {
        charSequence.getClass();
        uwa uwaVar = new uwa((he9) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (uwaVar.hasNext()) {
            arrayList.add((String) uwaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void M(Editable editable) {
        ((km9) this.c).i();
        ((jm9) this.b).r1();
    }

    @Override
    public final void P(en9 en9Var) {
        ((jm9) this.b).o();
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final cu5 X1(et4 et4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) et4Var.b;
        if (arrayList2 != null) {
            i = arrayList2.size();
        } else {
            i = 0;
        }
        if (i > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + i);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new wp6(et4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final void a() {
        ((wh9) this.b).a();
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final void c(String str) {
        ((mkc) this.b).a(str);
    }

    @Override
    public final void d(en9 en9Var) {
        ((jm9) this.b).d(en9Var);
    }

    @Override
    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final void f(String str, PrintWriter printWriter) {
        boolean z;
        jf6 jf6Var = (jf6) this.c;
        if (jf6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                yva yvaVar = jf6Var.b;
                if (i < yvaVar.c) {
                    if6 if6Var = (if6) yvaVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(jf6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(if6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(if6Var.l);
                    zgd zgdVar = if6Var.l;
                    String concat2 = concat.concat("  ");
                    zgdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(zgdVar.a);
                    if (zgdVar.b || zgdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(zgdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(zgdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (zgdVar.c || zgdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(zgdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(zgdVar.d);
                    }
                    if (zgdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(zgdVar.g);
                        printWriter.print(" waiting=");
                        zgdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (zgdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(zgdVar.h);
                        printWriter.print(" waiting=");
                        zgdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (if6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(if6Var.n);
                        r41 r41Var = if6Var.n;
                        String concat3 = concat.concat("  ");
                        r41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(r41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    zgd zgdVar2 = if6Var.l;
                    Object obj2 = if6Var.e;
                    if (obj2 != jo7.k) {
                        obj = obj2;
                    }
                    zgdVar2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    if (obj == null) {
                        sb.append("null");
                    } else {
                        Class<?> cls = obj.getClass();
                        sb.append(cls.getSimpleName());
                        sb.append("{");
                        sb.append(Integer.toHexString(System.identityHashCode(cls)));
                        sb.append("}");
                    }
                    printWriter.println(sb.toString());
                    printWriter.print(concat);
                    printWriter.print("mStarted=");
                    if (if6Var.c > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    printWriter.println(z);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void g(int[] iArr, int i) {
        jy4 jy4Var = (jy4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ky4 ky4Var = (ky4) f10.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ky4Var = ky4Var.g(new ky4(jy4Var, new int[]{1, jy4Var.a[(size - 1) + (jy4Var.g ? 1 : 0)]}));
                        arrayList.add(ky4Var);
                    }
                }
                ky4 ky4Var2 = (ky4) arrayList.get(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                if (length != 0) {
                    if (length > 1 && iArr2[0] == 0) {
                        int i2 = 1;
                        while (i2 < length && iArr2[i2] == 0) {
                            i2++;
                        }
                        if (i2 == length) {
                            iArr2 = new int[]{0};
                        } else {
                            int i3 = length - i2;
                            int[] iArr3 = new int[i3];
                            System.arraycopy(iArr2, i2, iArr3, 0, i3);
                            iArr2 = iArr3;
                        }
                    }
                    if (i >= 0) {
                        int length2 = iArr2.length;
                        int[] iArr4 = new int[length2 + i];
                        for (int i4 = 0; i4 < length2; i4++) {
                            iArr4[i4] = jy4Var.c(iArr2[i4], 1);
                        }
                        ky4 ky4Var3 = new ky4(jy4Var, iArr4);
                        if (jy4Var.equals(ky4Var2.a)) {
                            if (!ky4Var2.e()) {
                                ky4 ky4Var4 = jy4Var.c;
                                int b = jy4Var.b(ky4Var2.c(ky4Var2.d()));
                                while (ky4Var3.d() >= ky4Var2.d() && !ky4Var3.e()) {
                                    int d = ky4Var3.d() - ky4Var2.d();
                                    int c = jy4Var.c(ky4Var3.c(ky4Var3.d()), b);
                                    ky4 h = ky4Var2.h(d, c);
                                    ky4Var4 = ky4Var4.a(jy4Var.a(d, c));
                                    ky4Var3 = ky4Var3.a(h);
                                }
                                int[] iArr5 = new ky4[]{ky4Var4, ky4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            eg6.i("Divide by 0");
                            return;
                        }
                        eg6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    hb8.i();
                    return;
                }
                hb8.i();
                return;
            }
            eg6.i("No data bytes provided");
            return;
        }
        eg6.i("No error correction bytes");
    }

    @Override
    public final Object mo0get() {
        switch (this.a) {
            case 17:
                return new hv8((Context) ((u9) this.b).a, (skc) ((t39) this.c).mo0get());
            default:
                return new eha((mzb) ((t39) this.b).mo0get(), (skc) ((t39) this.c).mo0get());
        }
    }

    @Override
    public final Closeable h(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final boolean i() {
        return ((jm9) this.b).Z0();
    }

    @Override
    public final java.lang.Object j(defpackage.rp4 r8, defpackage.bz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.j(rp4, bz2):java.lang.Object");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory k(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.k(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final String l(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((wnb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return ynb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void m(int i, int i2) {
        ((jm9) this.b).g1(i, i2);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        aya[] ayaVarArr = (aya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            aya ayaVar = ayaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = ayaVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((ol7) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            ul.f3(new b4a(this, (File) this.b, (byte) 3), 100L);
            return;
        }
        if4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (!secretMediaViewer.b0) {
            secretMediaViewer.b0 = true;
            secretMediaViewer.e.invalidate();
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        a5a a5aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            ul.r(a5aVar);
            ul.e3(a5aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
            if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
                secretMediaViewer.x.setVisibility(0);
            }
            if (secretMediaViewer.E.c0() && i != 4) {
                if (!secretMediaViewer.F) {
                    secretMediaViewer.F = true;
                }
            } else if (secretMediaViewer.F) {
                secretMediaViewer.F = false;
                if (i == 4) {
                    secretMediaViewer.I = true;
                    if (secretMediaViewer.J) {
                        secretMediaViewer.c(true, !secretMediaViewer.p1);
                        return;
                    }
                    secretMediaViewer.E.p0(0L, false);
                    secretMediaViewer.E.g0();
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        ay ayVar = ((SecretMediaViewer) this.c).x;
        if (ayVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            ayVar.a(f2, 0);
        }
    }

    public final File p() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((ol4) this.c).d() + ".json";
                    ol4 ol4Var = (ol4) this.c;
                    ol4Var.a();
                    File file = new File(ol4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    ol4 ol4Var2 = (ol4) this.c;
                    ol4Var2.a();
                    File file2 = new File(ol4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    @Override
    public final void q(en9 en9Var, int i, int i2) {
        ttb D0;
        jm9 jm9Var = (jm9) this.b;
        if (!((km9) this.c).d && i != i2 && (D0 = jm9Var.D0()) != null) {
            if (!D0.w() || D0.W != jm9Var.L0()) {
                en9Var.post(new m01(this, en9Var, i2, D0, jm9Var, i));
            }
        }
    }

    @Override
    public final void q0() {
        ((wh9) this.b).h((xh9) this.c);
    }

    public final java.lang.Integer r(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.r(java.lang.String):java.lang.Integer");
    }

    public final void t(lb0 lb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", lb0Var.a);
            jSONObject.put("Status", er8.F(lb0Var.b));
            jSONObject.put("AuthToken", lb0Var.c);
            jSONObject.put("RefreshToken", lb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", lb0Var.f);
            jSONObject.put("ExpiresInSecs", lb0Var.e);
            jSONObject.put("FisError", lb0Var.g);
            ol4 ol4Var = (ol4) this.c;
            ol4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", ol4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(p())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        md1 md1Var = (md1) this.c;
        JSONObject jSONObject = (JSONObject) ((j23) ((f27) this.b).d).a.submit(new al(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            mia o0 = ((cp8) md1Var.d).o0(jSONObject);
            v35 v35Var = (v35) md1Var.e;
            long j = o0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) v35Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        dp2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    dp2.b(closeable, "Failed to close settings writer.");
                    md1.f("Loaded settings: ", jSONObject);
                    String str = ((gja) md1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) md1Var.g).set(o0);
                    ((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).trySetResult(o0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                dp2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            dp2.b(closeable, "Failed to close settings writer.");
            md1.f("Loaded settings: ", jSONObject);
            String str2 = ((gja) md1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) md1Var.g).set(o0);
            ((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).trySetResult(o0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((u76) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final boolean y(i37 i37Var, String str) {
        int i = i37Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, i37Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, i37Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s(boolean z) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    public xp4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public xp4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xp4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public xp4(aya[] ayaVarArr) {
        this.a = (byte) 11;
        this.b = ayaVarArr;
        this.c = new ol7((byte) 22);
    }

    public xp4(jy4 jy4Var) {
        this.a = (byte) 19;
        this.b = jy4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ky4(jy4Var, new int[]{1}));
    }

    public xp4(u76 u76Var, ppc ppcVar) {
        this.a = (byte) 6;
        this.b = u76Var;
        this.c = (jf6) new sg9(ppcVar, jf6.d).i(jf6.class);
    }

    public xp4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public xp4(ol4 ol4Var) {
        this.a = (byte) 15;
        this.c = ol4Var;
    }

    public xp4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public xp4(he9 he9Var) {
        this.a = (byte) 26;
        gl1 gl1Var = gl1.f;
        this.c = he9Var;
        this.b = gl1Var;
    }

    public xp4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public xp4(byte b) {
        this.a = b;
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
