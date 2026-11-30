package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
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
public final class wn4 implements on4, de9, j09, bwb, w29, d96, sj9, hjc, i09, SuccessContinuation {
    public final byte a;
    public Object b;
    public Object c;

    public wn4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 4;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static wn4 U(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        wn4 wn4Var = new wn4((byte) 11);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return wn4Var;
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
                wn4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                wn4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return wn4Var;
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
            wn4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            wn4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return wn4Var;
        }
        wn4Var.c = null;
        wn4Var.b = null;
        return wn4Var;
    }

    @Override
    public final void A() {
        ((le9) this.b).e((me9) this.c);
    }

    @Override
    public final void B() {
        pf8 pf8Var = (pf8) this.c;
        if (pf8Var.I0 != null) {
            pf8Var.t0(null, true);
        }
        pf8Var.b1.setViewHidden(true);
    }

    @Override
    public final boolean E(tj9 tj9Var) {
        return false;
    }

    public final void G(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.G(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void H(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.H(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void I(jq4 jq4Var, boolean z) {
        mr4 mr4Var = (mr4) this.b;
        Context context = mr4Var.w.b;
        jq4 jq4Var2 = mr4Var.y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.I(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void J(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.J(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final void K(CharSequence charSequence) {
        ((yi9) this.b).L0(charSequence);
    }

    public final void L(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.L(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final void M(Editable editable) {
        ((zi9) this.c).i();
        ((yi9) this.b).B1();
    }

    public final void N(jq4 jq4Var, Bundle bundle, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.N(jq4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void O(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.O(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void P(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.P(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final void Q(tj9 tj9Var) {
        ((yi9) this.b).n();
    }

    public final void R(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.R(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    public final void T(int[] iArr, int i) {
        dw4 dw4Var = (dw4) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    ew4 ew4Var = (ew4) b00.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        ew4Var = ew4Var.g(new ew4(dw4Var, new int[]{1, dw4Var.a[(size - 1) + (dw4Var.g ? 1 : 0)]}));
                        arrayList.add(ew4Var);
                    }
                }
                ew4 ew4Var2 = (ew4) arrayList.get(i);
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
                            iArr4[i4] = dw4Var.c(iArr2[i4], 1);
                        }
                        ew4 ew4Var3 = new ew4(dw4Var, iArr4);
                        if (dw4Var.equals(ew4Var2.a)) {
                            if (!ew4Var2.e()) {
                                ew4 ew4Var4 = dw4Var.c;
                                int b = dw4Var.b(ew4Var2.c(ew4Var2.d()));
                                while (ew4Var3.d() >= ew4Var2.d() && !ew4Var3.e()) {
                                    int d = ew4Var3.d() - ew4Var2.d();
                                    int c = dw4Var.c(ew4Var3.c(ew4Var3.d()), b);
                                    ew4 h = ew4Var2.h(d, c);
                                    ew4Var4 = ew4Var4.a(dw4Var.a(d, c));
                                    ew4Var3 = ew4Var3.a(h);
                                }
                                int[] iArr5 = new ew4[]{ew4Var4, ew4Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            wd6.i("Divide by 0");
                            return;
                        }
                        wd6.i("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    vd8.d();
                    return;
                }
                vd8.d();
                return;
            }
            wd6.i("No data bytes provided");
            return;
        }
        wd6.i("No error correction bytes");
    }

    public final synchronized Map W() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    @Override
    public final void X(boolean z, float f) {
        a68 a68Var = (a68) this.b;
        tg8 tg8Var = (tg8) this.c;
        jjc jjcVar = tg8Var.d;
        if (jjcVar != null) {
            long U = jjcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            tg8Var.e = j;
            tg8Var.d.p0(j, !z);
            if (!z) {
                hl.r(a68Var);
                hl.e3(a68Var, 120L);
            }
        }
    }

    public final ir6 Y() {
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

    public final void Z(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        g48 g48Var = ((r38) this.c).a;
        if (equals) {
            g48Var.Q1(true, str2, (qg7) this.b, this, g48Var.C1);
        } else {
            g48Var.P1(true, false);
        }
    }

    public final void a(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(uv6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void a0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        o98 o98Var = (o98) this.c;
        jgb jgbVar = o98Var.e;
        jgb.B1 = f;
        igb igbVar = jgbVar.A0;
        if (igbVar != null) {
            igbVar.setSpeed(f);
        }
        t98 t98Var = o98Var.x;
        int i = t98.U3;
        t98Var.g1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void b(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.b(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    public final void b0(ex6 ex6Var) {
        if (ex6Var != null) {
            if (!((Set) this.c).add(ex6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            ex6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(ex6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    dr6 dr6Var = new dr6(ex6Var);
                    aVar.d.put(ex6Var, dr6Var);
                    ex6Var.c = dr6Var;
                    try {
                        aVar.e.a().F(dr6Var);
                        ex6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    ex6Var.c = null;
                    aVar.c.add(ex6Var);
                }
            }
            return;
        }
        wd6.i("callback must not be null");
    }

    @Override
    public final void c() {
        ((le9) this.b).c();
    }

    public final void c0(int i) {
        try {
            hfe hfeVar = (hfe) this.b;
            Parcel R = hfeVar.R();
            R.writeInt(i);
            hfeVar.V(R, 16);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final void d(String str) {
        ((ngc) this.b).a(str);
    }

    public final List d0(CharSequence charSequence) {
        charSequence.getClass();
        bta btaVar = new bta((d39) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (btaVar.hasNext()) {
            arrayList.add((String) btaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void e(tj9 tj9Var) {
        ((yi9) this.b).e(tj9Var);
    }

    public final void e0(ex6 ex6Var) {
        if (ex6Var != null) {
            if (!((Set) this.c).remove(ex6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(ex6Var);
                return;
            } finally {
                ex6Var.f(null);
            }
        }
        wd6.i("callback must not be null");
    }

    public final void g(jq4 jq4Var, boolean z) {
        mr4 mr4Var = (mr4) this.b;
        Context context = mr4Var.w.b;
        jq4 jq4Var2 = mr4Var.y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.g(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 12:
                return new gi7((Context) ((rs5) this.b).a, (wz6) ((l23) this.c).mo8get());
            default:
                return new sda((pvb) ((i09) this.b).mo8get(), (tgc) ((i09) this.c).mo8get());
        }
    }

    @Override
    public final boolean h() {
        return ((yi9) this.b).d1();
    }

    public final void i(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.i(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final java.lang.Object j(defpackage.pn4 r10, defpackage.kx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn4.j(pn4, kx2):java.lang.Object");
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        ((yi9) this.b).o1(i, i2);
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o() {
        ((fd8) this.b).run();
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i > 0) {
            secretMediaViewer.a0 = i - 1;
            hl.e3(new fp9(this, (File) this.b, (byte) 22), 100L);
            return;
        }
        ed4.g(exc, true);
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
        p1a p1aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E != null && secretMediaViewer.g0 != null) {
            hl.r(p1aVar);
            hl.d3(p1aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ed4.g(e2, true);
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
        ix ixVar = ((SecretMediaViewer) this.c).x;
        if (ixVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            ixVar.a(f2, 0);
        }
    }

    @Override
    public final void q(tj9 tj9Var, int i, int i2) {
        ypb E0;
        yi9 yi9Var = (yi9) this.b;
        if (!((zi9) this.c).d && i != i2 && (E0 = yi9Var.E0()) != null) {
            if (!E0.w() || E0.W != yi9Var.S0()) {
                tj9Var.post(new jz0(this, tj9Var, i2, E0, yi9Var, i));
            }
        }
    }

    @Override
    public final void r() {
        tb tbVar = ((pf8) this.c).N0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    @Override
    public final void t() {
        pf8 pf8Var = (pf8) this.c;
        if (pf8Var.a1) {
            pf8Var.a1 = false;
            return;
        }
        pf8Var.j1.b(1);
        pf8Var.s((w01) w01.a.get(0));
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        jc1 jc1Var = (jc1) this.c;
        JSONObject jSONObject = (JSONObject) ((s03) ((wz6) this.b).d).a.submit(new mk(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            afa d0 = ((es8) jc1Var.d).d0(jSONObject);
            al6 al6Var = (al6) jc1Var.e;
            long j = d0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) al6Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        tn2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    tn2.b(closeable, "Failed to close settings writer.");
                    jc1.f("Loaded settings: ", jSONObject);
                    String str = ((ufa) jc1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) jc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) jc1Var.g).set(d0);
                    ((TaskCompletionSource) ((AtomicReference) jc1Var.h).get()).trySetResult(d0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                tn2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            tn2.b(closeable, "Failed to close settings writer.");
            jc1.f("Loaded settings: ", jSONObject);
            String str2 = ((ufa) jc1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) jc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) jc1Var.g).set(d0);
            ((TaskCompletionSource) ((AtomicReference) jc1Var.h).get()).trySetResult(d0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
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
    public final boolean u() {
        boolean z;
        pf8 pf8Var = (pf8) this.c;
        if (pf8Var.I0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            pf8Var.t0(null, true);
        }
        return z;
    }

    @Override
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    public final void w(jq4 jq4Var, boolean z) {
        jq4 jq4Var2 = ((mr4) this.b).y;
        if (jq4Var2 != null) {
            jq4Var2.p().o.w(jq4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            fhc.d();
        }
    }

    @Override
    public final void x() {
        pf8 pf8Var = (pf8) this.c;
        pf8Var.v0.a.g();
        pf8Var.b1.setViewHidden(false);
    }

    @Override
    public final void z(x29 x29Var) {
        hl.C2(x29Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void E1(float f) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void b1(long j) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void p1(float f, int i) {
    }

    public wn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public wn4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public wn4(Object obj) {
        this.a = (byte) 15;
        this.c = obj;
        this.b = new ArrayList();
    }

    public wn4(hfe hfeVar) {
        this.a = (byte) 3;
        r0f.h(hfeVar);
        this.b = hfeVar;
    }

    public wn4(mr4 mr4Var) {
        this.a = (byte) 2;
        this.b = mr4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public wn4(dw4 dw4Var) {
        this.a = (byte) 22;
        this.b = dw4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ew4(dw4Var, new int[]{1}));
    }

    public wn4(xy7 xy7Var) {
        this.a = (byte) 16;
        this.b = xy7Var;
    }

    public wn4(tg8 tg8Var) {
        this.a = (byte) 19;
        this.c = tg8Var;
        this.b = new a68(this, (byte) 23);
    }

    public wn4() {
        this.a = (byte) 5;
        this.b = new HashMap();
    }

    public wn4(d39 d39Var) {
        this.a = (byte) 29;
        bk1 bk1Var = bk1.f;
        this.c = d39Var;
        this.b = bk1Var;
    }

    public wn4(byte b) {
        this.a = b;
    }

    public wn4(int i, int i2) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public wn4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 9;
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
        wd6.i("sessionToken must not be null");
        throw null;
    }

    public wn4(int i, int i2, int i3) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public wn4(yc9 yc9Var, int[] iArr) {
        this.a = (byte) 14;
        this.b = sq5.q(yc9Var);
        this.c = iArr;
    }
}
