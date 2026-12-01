package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class zo4 implements lo4, if9, n19, jxb, c49, ba6, wk9, pkc, m19, SuccessContinuation, qcb {
    public final byte a;
    public Object b;
    public Object c;

    public zo4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static zo4 U(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        zo4 zo4Var = new zo4((byte) 10);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return zo4Var;
                }
                SerializedData serializedData = new SerializedData();
                serializedData.writeBytes(bArr2, 0, 16);
                serializedData.writeBytes(bArr, i2, 36);
                byte[] byteArray2 = serializedData.toByteArray();
                Pattern pattern = Utilities.a;
                byte[] o = Utilities.o(byteArray2.length, byteArray2);
                serializedData.cleanup();
                SerializedData serializedData2 = new SerializedData();
                serializedData2.writeBytes(bArr, i2 + 40, 36);
                serializedData2.writeBytes(bArr2, 0, 16);
                byte[] o2 = Utilities.o(byteArray.length, serializedData2.toByteArray());
                serializedData2.cleanup();
                SerializedData serializedData3 = new SerializedData();
                serializedData3.writeBytes(o, 0, 8);
                serializedData3.writeBytes(o2, 8, 16);
                serializedData3.writeBytes(o, 24, 8);
                zo4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                zo4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return zo4Var;
            }
            SerializedData serializedData5 = new SerializedData();
            serializedData5.writeBytes(bArr2);
            serializedData5.writeBytes(bArr, i2, 32);
            byte[] n = Utilities.n(serializedData5.toByteArray());
            serializedData5.cleanup();
            SerializedData serializedData6 = new SerializedData();
            serializedData6.writeBytes(bArr, i2 + 32, 16);
            serializedData6.writeBytes(bArr2);
            serializedData6.writeBytes(bArr, i2 + 48, 16);
            byte[] n2 = Utilities.n(serializedData6.toByteArray());
            serializedData6.cleanup();
            SerializedData serializedData7 = new SerializedData();
            serializedData7.writeBytes(bArr, i2 + 64, 32);
            serializedData7.writeBytes(bArr2);
            byte[] n3 = Utilities.n(serializedData7.toByteArray());
            serializedData7.cleanup();
            SerializedData serializedData8 = new SerializedData();
            serializedData8.writeBytes(bArr2);
            serializedData8.writeBytes(bArr, i2 + 96, 32);
            byte[] n4 = Utilities.n(serializedData8.toByteArray());
            serializedData8.cleanup();
            SerializedData serializedData9 = new SerializedData();
            serializedData9.writeBytes(n, 0, 8);
            serializedData9.writeBytes(n2, 8, 12);
            serializedData9.writeBytes(n3, 4, 12);
            zo4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            zo4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return zo4Var;
        }
        zo4Var.c = null;
        zo4Var.b = null;
        return zo4Var;
    }

    @Override
    public final Closeable A(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void B(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.B(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void E(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.E(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    @Override
    public final void F() {
        ((qf9) this.b).e((rf9) this.c);
    }

    public final void G(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.G(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    @Override
    public final boolean H(xk9 xk9Var) {
        return false;
    }

    public final void J(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.J(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void K(fr4 fr4Var, boolean z) {
        is4 is4Var = (is4) this.b;
        Context context = is4Var.w.b;
        fr4 fr4Var2 = is4Var.y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.K(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void L(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.L(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void M(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.M(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void N(fr4 fr4Var, Bundle bundle, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.N(fr4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void O(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.O(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        ((ck9) this.b).O0(charSequence);
    }

    public final void Q(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.Q(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void R(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.R(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void S(int[] iArr, int i) {
        zw4 zw4Var = (zw4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ax4 ax4Var = (ax4) m00.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ax4Var = ax4Var.g(new ax4(zw4Var, new int[]{1, zw4Var.a[(size - 1) + (zw4Var.g ? 1 : 0)]}));
                        arrayList.add(ax4Var);
                    }
                }
                ax4 ax4Var2 = (ax4) arrayList.get(i);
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
                            iArr4[i4] = zw4Var.c(iArr2[i4], 1);
                        }
                        ax4 ax4Var3 = new ax4(zw4Var, iArr4);
                        if (zw4Var.equals(ax4Var2.a)) {
                            if (!ax4Var2.e()) {
                                ax4 ax4Var4 = zw4Var.c;
                                int b = zw4Var.b(ax4Var2.c(ax4Var2.d()));
                                while (ax4Var3.d() >= ax4Var2.d() && !ax4Var3.e()) {
                                    int d = ax4Var3.d() - ax4Var2.d();
                                    int c = zw4Var.c(ax4Var3.c(ax4Var3.d()), b);
                                    ax4 h = ax4Var2.h(d, c);
                                    ax4Var4 = ax4Var4.a(zw4Var.a(d, c));
                                    ax4Var3 = ax4Var3.a(h);
                                }
                                int[] iArr5 = new ax4[]{ax4Var4, ax4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            te6.i("Divide by 0");
                            return;
                        }
                        te6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    af8.d();
                    return;
                }
                af8.d();
                return;
            }
            te6.i("No data bytes provided");
            return;
        }
        te6.i("No error correction bytes");
    }

    @Override
    public final void T(Editable editable) {
        ((dk9) this.c).i();
        ((ck9) this.b).E1();
    }

    @Override
    public final void W(xk9 xk9Var) {
        ((ck9) this.b).p();
    }

    @Override
    public final void X(boolean z, float f) {
        f58 f58Var = (f58) this.b;
        yh8 yh8Var = (yh8) this.c;
        rkc rkcVar = yh8Var.d;
        if (rkcVar != null) {
            long U = rkcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            yh8Var.e = j;
            yh8Var.d.p0(j, !z);
            if (!z) {
                gl.r(f58Var);
                gl.e3(f58Var, 120L);
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    public final synchronized Map Z() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final void a(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(rw6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final fs6 a0() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return new c(transportControls);
        }
        if (i >= 24) {
            return new c(transportControls);
        }
        return new c(transportControls);
    }

    public final void b(fr4 fr4Var, boolean z) {
        fr4 fr4Var2 = ((is4) this.b).y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.b(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    public final void b0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        l58 l58Var = ((v48) this.c).a;
        if (equals) {
            l58Var.R1(true, str2, (ja7) this.b, this, l58Var.C1);
        } else {
            l58Var.Q1(true, false);
        }
    }

    @Override
    public final void c(String str) {
        ((vhc) this.b).a(str);
    }

    public final void c0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        sa8 sa8Var = (sa8) this.c;
        ohb ohbVar = sa8Var.e;
        ohb.B1 = f;
        nhb nhbVar = ohbVar.A0;
        if (nhbVar != null) {
            nhbVar.setSpeed(f);
        }
        ya8 ya8Var = sa8Var.x;
        int i = ya8.U3;
        ya8Var.g1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void d() {
        ((qf9) this.b).d();
    }

    public final void d0(by6 by6Var) {
        if (by6Var != null) {
            if (!((Set) this.c).add(by6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            by6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(by6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    as6 as6Var = new as6(by6Var);
                    aVar.d.put(by6Var, as6Var);
                    by6Var.c = as6Var;
                    try {
                        aVar.e.a().F(as6Var);
                        by6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    by6Var.c = null;
                    aVar.c.add(by6Var);
                }
            }
            return;
        }
        te6.i("callback must not be null");
    }

    @Override
    public final void e(xk9 xk9Var) {
        ((ck9) this.b).e(xk9Var);
    }

    public final void e0(int i) {
        try {
            lge lgeVar = (lge) this.b;
            Parcel R = lgeVar.R();
            R.writeInt(i);
            lgeVar.V(R, 16);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final List f0(CharSequence charSequence) {
        charSequence.getClass();
        gua guaVar = new gua((ru8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (guaVar.hasNext()) {
            arrayList.add((String) guaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void g() {
        ((je8) this.b).run();
    }

    public final void g0(by6 by6Var) {
        if (by6Var != null) {
            if (!((Set) this.c).remove(by6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(by6Var);
                return;
            } finally {
                by6Var.f(null);
            }
        }
        te6.i("callback must not be null");
    }

    @Override
    public final Object mo14get() {
        switch (this.a) {
            case 11:
                return new hj7((Context) ((ot5) this.b).a, (u07) ((f33) this.c).mo14get());
            default:
                return new xea((wwb) ((m19) this.b).mo14get(), (bic) ((m19) this.c).mo14get());
        }
    }

    @Override
    public final boolean h() {
        return ((ck9) this.b).g1();
    }

    @Override
    public final void i() {
        sb sbVar = ((ug8) this.c).N0;
        if (sbVar != null) {
            sbVar.invalidate();
        }
    }

    @Override
    public final void j(d49 d49Var) {
        gl.C2(d49Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final java.lang.Object k(defpackage.mo4 r5, defpackage.dy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo4.k(mo4, dy2):java.lang.Object");
    }

    @Override
    public final void m(int i, int i2) {
        ((ck9) this.b).r1(i, i2);
    }

    @Override
    public final void n() {
        ug8 ug8Var = (ug8) this.c;
        if (ug8Var.a1) {
            ug8Var.a1 = false;
            return;
        }
        ug8Var.j1.b(1);
        ug8Var.s((h11) h11.a.get(0));
    }

    @Override
    public final String o() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void onError(rkc rkcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            gl.e3(new ko9(this, (File) this.b, (byte) 23), 100L);
            return;
        }
        zd4.g(exc, true);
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
        s2a s2aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            gl.r(s2aVar);
            gl.d3(s2aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    zd4.g(e2, true);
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
        hx hxVar = ((SecretMediaViewer) this.c).x;
        if (hxVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            hxVar.a(f2, 0);
        }
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q(float f) {
        return false;
    }

    @Override
    public final boolean r() {
        boolean z;
        ug8 ug8Var = (ug8) this.c;
        if (ug8Var.I0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ug8Var.t0(null, true);
        }
        return z;
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        uc1 uc1Var = (uc1) this.c;
        JSONObject jSONObject = (JSONObject) ((l13) ((u07) this.b).d).a.submit(new lk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            fga k0 = ((jc9) uc1Var.d).k0(jSONObject);
            xl6 xl6Var = (xl6) uc1Var.e;
            long j = k0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) xl6Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        lo2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    lo2.b(closeable, "Failed to close settings writer.");
                    uc1.f("Loaded settings: ", jSONObject);
                    String str = ((zga) uc1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) uc1Var.g).set(k0);
                    ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).trySetResult(k0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                lo2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            lo2.b(closeable, "Failed to close settings writer.");
            uc1.f("Loaded settings: ", jSONObject);
            String str2 = ((zga) uc1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) uc1Var.g).set(k0);
            ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).trySetResult(k0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 14:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(xk9 xk9Var, int i, int i2) {
        grb H0;
        ck9 ck9Var = (ck9) this.b;
        if (!((dk9) this.c).d && i != i2 && (H0 = ck9Var.H0()) != null) {
            if (!H0.w() || H0.W != ck9Var.Y0()) {
                xk9Var.post(new uz0(this, xk9Var, i2, H0, ck9Var, i));
            }
        }
    }

    @Override
    public final void v() {
        ug8 ug8Var = (ug8) this.c;
        ug8Var.v0.a.i();
        ug8Var.b1.setViewHidden(false);
    }

    @Override
    public final void w() {
        ug8 ug8Var = (ug8) this.c;
        if (ug8Var.I0 != null) {
            ug8Var.t0(null, true);
        }
        ug8Var.b1.setViewHidden(true);
    }

    public final void x(fr4 fr4Var, boolean z) {
        is4 is4Var = (is4) this.b;
        Context context = is4Var.w.b;
        fr4 fr4Var2 = is4Var.y;
        if (fr4Var2 != null) {
            fr4Var2.p().o.x(fr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nic.d();
        }
    }

    @Override
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V1() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void H1(float f) {
    }

    @Override
    public final void K0(float f) {
    }

    @Override
    public final void S1(float f) {
    }

    @Override
    public final void c2(float f) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void f1(long j) {
    }

    @Override
    public final void h1(boolean z) {
    }

    @Override
    public final void k2(long j) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void n0(float f) {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void v1(float f) {
    }

    @Override
    public final void w0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void E0(float f, int i) {
    }

    @Override
    public final void R1(float f, int i) {
    }

    @Override
    public final void e2(int i, long j) {
    }

    @Override
    public final void s1(float f, int i) {
    }

    public zo4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zo4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zo4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public zo4(lge lgeVar) {
        this.a = (byte) 2;
        x1f.h(lgeVar);
        this.b = lgeVar;
    }

    public zo4(is4 is4Var) {
        this.a = (byte) 1;
        this.b = is4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public zo4(zw4 zw4Var) {
        this.a = (byte) 21;
        this.b = zw4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ax4(zw4Var, new int[]{1}));
    }

    public zo4(c08 c08Var) {
        this.a = (byte) 15;
        this.b = c08Var;
    }

    public zo4(yh8 yh8Var) {
        this.a = (byte) 18;
        this.c = yh8Var;
        this.b = new f58(this, (byte) 27);
    }

    public zo4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public zo4(ru8 ru8Var) {
        this.a = (byte) 28;
        nk1 nk1Var = nk1.f;
        this.c = ru8Var;
        this.b = nk1Var;
    }

    public zo4(byte b) {
        this.a = b;
    }

    public zo4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public zo4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 8;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        te6.i("sessionToken must not be null");
        throw null;
    }

    public zo4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public zo4(de9 de9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = or5.q(de9Var);
        this.c = iArr;
    }
}
