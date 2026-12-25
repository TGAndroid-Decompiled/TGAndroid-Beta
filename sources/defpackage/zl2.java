package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public class zl2 implements yra, bi5, fi5, tm0, hs7, vt2, SuccessContinuation, l95, na1, p04, ce8 {
    public static volatile zl2 d;
    public static final int[] e = {16843067, 16843068};
    public static final zt7 f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public zl2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 22:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                return;
            case 25:
                int i = j16.c;
                this.c = new b5b(-2);
                this.b = new q06(4);
                return;
            case 27:
                this.b = new HashMap();
                this.c = ep2.b;
                return;
            default:
                lg1 c = lg1.c(a.b);
                zz1 zz1Var = new zz1((byte) 15);
                c.getClass();
                rjf.e("Must be called from the main thread.");
                xra xraVar = c.c;
                xraVar.getClass();
                try {
                    y1e y1eVar = xraVar.a;
                    gxd gxdVar = new gxd(zz1Var);
                    Parcel R = y1eVar.R();
                    r7e.d(R, gxdVar);
                    y1eVar.V(R, 4);
                } catch (RemoteException e2) {
                    xra.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", y1e.class.getSimpleName());
                }
                this.b = new ma7((byte) 27);
                xra b2 = c.b();
                this.c = b2;
                b2.a(this);
                f0(b2.c());
                return;
        }
    }

    public static boolean G(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl2.G(int, int, java.lang.CharSequence):boolean");
    }

    public static ep2 L(ep2 ep2Var, List list) {
        ep2Var.getClass();
        Map map = ep2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new ep2(hashMap);
    }

    public static zl2 Q() {
        zl2 zl2Var;
        zl2 zl2Var2 = d;
        if (zl2Var2 == null) {
            synchronized (zl2.class) {
                zl2Var = d;
                if (zl2Var == null) {
                    zl2Var = new zl2((byte) 0);
                    d = zl2Var;
                }
            }
            return zl2Var;
        }
        return zl2Var2;
    }

    public static void l(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(ub3.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    @Override
    public final s95 B(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        i1e.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        i1e.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        i1e.d();
        return new s95(i, iArr[0], i2, i3);
    }

    public final zk0 C() {
        if (((c59) this.b) != null) {
            return new zk0(this);
        }
        pod.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return i1e.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void D0(Canvas canvas, View view, long j) {
        ((cu0) this.c).c.drawChild(canvas, view, j);
    }

    @Override
    public final void E() {
        cu0 cu0Var = (cu0) this.c;
        cu0Var.b();
        cu0Var.c.invalidate();
    }

    @Override
    public final void F() {
        ((cu0) this.c).c.P0(true);
    }

    public final boolean H(int i) {
        return ((ft4) this.b).a.get(i);
    }

    @Override
    public final int I(Object obj) {
        hob hobVar;
        xt0 xt0Var = ((cu0) this.c).n;
        int indexOf = xt0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof qh7) && (hobVar = xt0Var.e) != null) {
            qh7 qh7Var = (qh7) obj;
            ArrayList arrayList = hobVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qh7 qh7Var2 = (qh7) arrayList.get(i);
                if (qh7Var2 == qh7Var || qh7Var2.i1() == qh7Var.i1()) {
                    return xt0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final bl6 J(l67 l67Var) {
        Uri uri;
        byte[] bArr;
        ma7 ma7Var = (ma7) this.c;
        if (ma7Var != null && (((uri = (Uri) ma7Var.c) != null && uri.equals(l67Var.n)) || ((bArr = (byte[]) ma7Var.b) != null && Arrays.equals(bArr, l67Var.k)))) {
            bl6 bl6Var = (bl6) ((ma7) this.c).d;
            bl6Var.getClass();
            return bl6Var;
        }
        bl6 J = ((tm0) this.b).J(l67Var);
        if (J == null) {
            return null;
        }
        this.c = new ma7(l67Var, J);
        return J;
    }

    @Override
    public final void K(ei5 ei5Var) {
        int[] iArr;
        u42 u42Var = (u42) this.b;
        cu0 cu0Var = (cu0) this.c;
        int b = cu0Var.n.b();
        wt0 wt0Var = cu0Var.c;
        int paddingBottom = wt0Var.getPaddingBottom();
        ei5Var.j = false;
        ei5Var.k = false;
        ei5Var.l = b;
        ei5Var.m = 0;
        ei5Var.n = paddingBottom;
        int width = wt0Var.getWidth();
        for (int i : (int[]) ei5Var.c.clone()) {
            u42Var.b(width, cn.M(2.0f), i, cn.M(2.0f));
            int i2 = u42Var.c;
            int i3 = u42Var.b;
            int i4 = u42Var.d;
            int i5 = u42Var.a;
            ei5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, bs1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override
    public final float M() {
        return ((cu0) this.c).c.getPaddingTop();
    }

    @Override
    public final void N(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            i1e.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        i1e.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        i1e.c("Error terminating display");
    }

    public final int O(int i, int i2, CharSequence charSequence) {
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        String str;
        int i10 = ((int[][]) this.b)[k09.F(i)][i2];
        if (i10 > 0) {
            return i10;
        }
        int i11 = i2 + 1;
        if (i11 >= charSequence.length()) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr = {1, 2};
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 5;
        for (int i15 = 1; i12 <= i15; i15 = 1) {
            if (G(iArr[i12], i2, charSequence)) {
                int i16 = iArr[i12];
                if (i != i16) {
                    z2 = z;
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                i6 = 4;
                                if (i16 == 4) {
                                    str = "NONE";
                                } else {
                                    throw null;
                                }
                            } else {
                                i6 = 4;
                                str = "C";
                            }
                        } else {
                            i6 = 4;
                            str = "B";
                        }
                    } else {
                        i6 = 4;
                        str = "A";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        to6.k("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    z2 = z;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z2) {
                    i7 += O(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = O(i, i11, charSequence) + 2;
                    } else {
                        i9 = 2;
                    }
                    if (i9 < i13) {
                        i13 = i9;
                        i14 = i6;
                    }
                }
            } else {
                z2 = z;
            }
            i12++;
            z = z2;
        }
        if (G(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            if (charSequence.charAt(i2) == 241) {
                i5 = 1;
            } else {
                i5 = 2;
            }
            int i17 = i2 + i5;
            if (i17 < charSequence.length()) {
                i3 += O(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[k09.F(i)][i2] = i13;
            ((int[][]) this.c)[k09.F(i)][i2] = i14;
            return i13;
        }
        rs7.g(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    public final void P() {
        f82 f82Var = (f82) this.c;
        if (f82Var.Y0 == this.b) {
            f82Var.Y0 = null;
            f82Var.X0 = false;
        }
    }

    public final KeyListener R(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof q44) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new q44(keyListener);
        }
        return keyListener;
    }

    @Override
    public final int S() {
        return ((cu0) this.c).d.J;
    }

    @Override
    public final void T(int i, boolean z) {
        cu0 cu0Var = (cu0) this.c;
        wt0 wt0Var = cu0Var.c;
        if (z) {
            cya cyaVar = cu0Var.J;
            cu0Var.b = i;
            cyaVar.H = i;
            xwa.G(i);
        }
        wt0Var.K1();
        cn.Z3(wt0Var);
        cu0Var.b();
        wt0Var.invalidate();
    }

    public final boolean U() {
        if (((yl2) ((ma7) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void V(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                xg8 R = xg8.R(absSeekBar.getContext(), attributeSet, e, i);
                Drawable H = R.H(0);
                if (H != null) {
                    if (H instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) H;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable d0 = d0(animationDrawable.getFrame(i2), true);
                            d0.setLevel(10000);
                            animationDrawable2.addFrame(d0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        H = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(H);
                }
                Drawable H2 = R.H(1);
                if (H2 != null) {
                    absSeekBar.setProgressDrawable(d0(H2, false));
                }
                R.X();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, qi9.i, i, 0);
                try {
                    if (obtainStyledAttributes.hasValue(14)) {
                        z = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    b0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final n44 W(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        bw6 bw6Var = (bw6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            la7 la7Var = (la7) bw6Var.a;
            if (!(inputConnection instanceof n44)) {
                inputConnection = new n44((EditText) la7Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (n44) inputConnection2;
    }

    public final void X(ep2 ep2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!L(ep2Var, list).equals(L((ep2) this.c, list))) {
                    throw null;
                }
            } else {
                qac.n();
                return;
            }
        }
        this.c = ep2Var;
    }

    @Override
    public final bl6 Y(byte[] bArr) {
        byte[] bArr2;
        ma7 ma7Var = (ma7) this.c;
        if (ma7Var != null && (bArr2 = (byte[]) ma7Var.b) != null && Arrays.equals(bArr2, bArr)) {
            bl6 bl6Var = (bl6) ((ma7) this.c).d;
            bl6Var.getClass();
            return bl6Var;
        }
        bl6 Y = ((tm0) this.b).Y(bArr);
        this.c = new ma7(bArr, Y);
        return Y;
    }

    public final void Z(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = v28.t2;
        m50 m50Var = (m50) this.c;
        if (m50Var.h) {
            m50Var.h = false;
            m50Var.b.i();
            return;
        }
        a60 a60Var = m50Var.b;
        a60Var.getClass();
        a60.s();
        x50 x50Var = a60Var.z;
        d57 d57Var = null;
        if (a60Var.G == 5 && x50Var != null) {
            file = x50Var.b;
        } else {
            file = null;
        }
        w07 w07Var = (w07) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = w07Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            rk4.e("AudioRecorderV2 failed", illegalStateException);
            v28.f(mediaController.j1).k(v28.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = w07Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        d57 d57Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        v28.f(mediaController2.j1).k(v28.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (d57Var2 != null) {
            v28.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(d57Var2.d), Float.valueOf(d57Var2.e));
        } else {
            i57 e0 = i57.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                d57Var = new d57();
                d57Var.a = absolutePath;
                c = 2;
                j2 = j3;
                d57Var.b = mediaController2.l1;
                d57Var.c = z;
                d57Var.d = 0.0f;
                d57Var.e = 1.0f;
            }
            e0.F1(j2, j4, d57Var);
            v28 f2 = v28.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (d57Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override
    public final void a(rqa rqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((pg1) rqaVar).a() + " " + i);
        ((ma7) this.b).t0(null);
    }

    public final void a0(em2 em2Var) {
        bm2 bm2Var;
        em2 em2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        ma7 ma7Var = (ma7) this.b;
        em2 em2Var3 = (em2) ma7Var.c;
        if (hq.w()) {
            if (em2Var3 == null) {
                if (em2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = em2Var3.a;
                if (em2Var != null && arrayList.size() == em2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        dm2 d2 = em2Var3.d(i);
                        dm2 d3 = em2Var.d(i);
                        if (d2 == null) {
                            if (d3 == null) {
                            }
                        } else if (d3 != null && Objects.equals(d2.a, d3.a) && Objects.equals(d2.b, d3.b) && Objects.equals(d2.c, d3.c) && d2.d.equals(d3.d) && d2.e == d3.e && d2.f == d3.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((yl2) ma7Var.d) != null && em2Var != null) {
            ma7Var.j(em2Var);
        }
        if (((yl2) ma7Var.d) != null && (em2Var2 = (em2) ma7Var.c) != null) {
            ma7Var.o0(em2Var2);
        }
        if (em2Var != null && em2Var.a.size() > 0 && !em2Var.d(0).a.startsWith("audio/") && (bm2Var = (bm2) ma7Var.b) != null) {
            bm2Var.k(null, null);
        }
        yl2 yl2Var = (yl2) ma7Var.d;
        if (yl2Var != null && em2Var != null) {
            yl2Var.d = em2Var;
            yl2Var.g = 0;
            yl2Var.h = 0;
            yl2Var.p();
        }
        ma7Var.c = em2Var;
    }

    @Override
    public final Object a1(Uri uri, oc3 oc3Var) {
        bp4 bp4Var = (bp4) ((ce8) this.b).a1(uri, oc3Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (bp4) bp4Var.a(list);
        }
        return bp4Var;
    }

    @Override
    public final void b(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + pg1Var.a());
        f0(pg1Var);
    }

    public final void b0(boolean z) {
        c64 c64Var = (c64) ((la7) ((bw6) this.c).a).c;
        if (c64Var.c != z) {
            if (c64Var.b != null) {
                i44 a = i44.a();
                b64 b64Var = c64Var.b;
                a.getClass();
                wjf.a(b64Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(b64Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c64Var.c = z;
            if (z) {
                c64.a(c64Var.a, i44.a().b());
            }
        }
    }

    @Override
    public final int c(View view) {
        if ((view instanceof d1b) && (view.getLayoutParams() instanceof ho9)) {
            ((cu0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    public final void c0(c59 c59Var) {
        this.b = c59Var;
        if (c59Var.a() != null) {
            c59Var.a().getClass();
            String str = c59Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override
    public final void close() {
        ((ot2) this.c).m1.E(0);
    }

    @Override
    public final void d(rqa rqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((pg1) rqaVar).a() + " " + i);
    }

    public final Drawable d0(Drawable drawable, boolean z) {
        boolean z2;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                Drawable drawable2 = layerDrawable.getDrawable(i);
                if (id != 16908301 && id != 16908303) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                drawableArr[i] = d0(drawable2, z2);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
                layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
            return shapeDrawable;
        } else {
            return drawable;
        }
    }

    @Override
    public final void dismiss() {
        ((pl3) this.c).dismiss();
    }

    @Override
    public final void e(rqa rqaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((pg1) rqaVar).a());
    }

    @Override
    public final int e0() {
        return cn.M(18.0f);
    }

    @Override
    public final void f(rqa rqaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((pg1) rqaVar).a() + " " + z);
    }

    public final void f0(pg1 pg1Var) {
        String str;
        String M0;
        ma7 ma7Var = (ma7) this.b;
        if (pg1Var != null) {
            rjf.e("Must be called from the main thread.");
            lq9 lq9Var = pg1Var.j;
            String a = pg1Var.a();
            if (!TextUtils.isEmpty(a) && lq9Var != null) {
                yl2 yl2Var = (yl2) ma7Var.d;
                if (yl2Var == null || !TextUtils.equals(yl2Var.c.a(), a)) {
                    ma7Var.t0(new yl2(pg1Var, (xra) this.c, lq9Var));
                    rjf.e("Must be called from the main thread.");
                    CastDevice castDevice = pg1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    bm2.h();
                    if (r0.I != null && r0.i0 != null && r0.W0()) {
                        b61 b61Var = new b61(r0.i0, new ab3());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = uo6.a0(null, null, 2131752025, str);
                        } else {
                            M0 = uo6.M0(2131752026, null);
                        }
                        b61Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final boolean g() {
        return !((cu0) this.c).J.L.a;
    }

    public final void g0(ArrayList arrayList) {
        q68 q68Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((p68) arrayList.get(i)).a == 1) {
                try {
                    q68Var = new q68((p68) arrayList.get(i));
                } catch (o68 unused) {
                    q68Var = null;
                }
                this.c = q68Var;
            }
        }
    }

    @Override
    public final void h(u91 u91Var, ea1 ea1Var, boolean z) {
        pl3 pl3Var = (pl3) this.c;
        ol3 ol3Var = pl3Var.R1;
        if (ea1Var != null) {
            ((fa1) this.b).i(ea1Var);
            pl3Var.Y1.e();
            fa1 fa1Var = pl3Var.a2;
            kf5[] kf5VarArr = pl3Var.V1;
            hl2[] hl2VarArr = pl3Var.W1;
            hl2 hl2Var = hl2VarArr[0];
            if (hl2Var != null) {
                kf5 kf5Var = kf5VarArr[0];
                boolean z2 = fa1Var.m;
                kf5Var.b = z2;
                hl2Var.c(z2, true);
            }
            hl2 hl2Var2 = hl2VarArr[1];
            if (hl2Var2 != null) {
                kf5 kf5Var2 = kf5VarArr[1];
                boolean z3 = fa1Var.n;
                kf5Var2.b = z3;
                hl2Var2.c(z3, true);
            }
            hl2 hl2Var3 = hl2VarArr[2];
            if (hl2Var3 != null) {
                kf5 kf5Var3 = kf5VarArr[2];
                boolean z4 = fa1Var.o;
                kf5Var3.b = z4;
                hl2Var3.c(z4, true);
            }
            hl2 hl2Var4 = hl2VarArr[3];
            if (hl2Var4 != null) {
                kf5 kf5Var4 = kf5VarArr[3];
                boolean z5 = fa1Var.p;
                kf5Var4.b = z5;
                hl2Var4.c(z5, true);
            }
            hl2 hl2Var5 = hl2VarArr[4];
            if (hl2Var5 != null) {
                kf5 kf5Var5 = kf5VarArr[4];
                boolean z6 = fa1Var.q;
                kf5Var5.b = z6;
                hl2Var5.c(z6, true);
            }
            pl3Var.U1.a(ol3Var.d(), true);
            ol3Var.c(true);
        }
    }

    public final int h0(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final void j(rqa rqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((pg1) rqaVar).a() + " " + i);
    }

    @Override
    public final void k(rqa rqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((pg1) rqaVar).a() + " " + i);
    }

    @Override
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = i1e.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    @Override
    public final Object o(int i) {
        xt0 xt0Var = ((cu0) this.c).n;
        if (i >= 0) {
            if (i < xt0Var.d.size()) {
                return xt0Var.d.get(i);
            }
            int size = i - xt0Var.d.size();
            hob hobVar = xt0Var.e;
            if (hobVar != null && size < hobVar.i.size()) {
                return xt0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void p(boolean z) {
        jb1 jb1Var = ((hb1) this.c).b;
        jb1Var.y.finishFragment();
        mb1 mb1Var = jb1Var.y;
        ((wx1) this.b).q6(mb1Var.T, mb1Var.U + 86400, z);
    }

    @Override
    public final void q(long j) {
        ((e) this.b).presentFragment(wx1.oa(j));
        ((ot2) this.c).dismiss();
    }

    @Override
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = i1e.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                to6.k(bxb.i(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = i1e.b;
            if (!z) {
                if (i == 6) {
                    if (i1e.s()) {
                        iArr2 = i1e.c;
                    } else {
                        throw new u95("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (i1e.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = i1e.d;
                } else {
                    throw new u95("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = i1e.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, i1e.q(eGLDisplay, iArr), obj, iArr2, 0);
        i1e.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void t() {
        ((cu0) this.c).c.K1();
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        t33 t33Var = (t33) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            yl4 yl4Var = t33Var.g;
            for (File file : yl4.e(((File) yl4Var.c).listFiles(t33.r))) {
                file.delete();
            }
            yl4 yl4Var2 = t33Var.m.b.b;
            c53.b(yl4.e(((File) yl4Var2.e).listFiles()));
            c53.b(yl4.e(((File) yl4Var2.f).listFiles()));
            c53.b(yl4.e(((File) yl4Var2.h).listFiles()));
            t33Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        sb3 sb3Var = t33Var.b;
        if (booleanValue) {
            sb3Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((e53) t33Var.e.b, new bw6(this));
        }
        qac.g("An invalid data collection token was used.");
        return null;
    }

    @Override
    public final void u() {
        ((i04) this.c).b(((r04) this.b).getText());
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        cu0 cu0Var = (cu0) this.c;
        mtc mtcVar = cu0Var.d;
        mtcVar.x1(i);
        wt0 wt0Var = cu0Var.c;
        cu0Var.d(wt0Var.getWidth());
        wt0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        mtcVar.g1(i2, Math.round(f2) - wt0Var.getPaddingTop());
    }

    @Override
    public final void w(rqa rqaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((pg1) rqaVar).a() + " " + str);
    }

    @Override
    public final boolean x(float f2) {
        cu0 cu0Var = (cu0) this.c;
        wt0 wt0Var = cu0Var.c;
        cya cyaVar = cu0Var.J;
        if (cu0Var.a != null && cu0Var.getParent() != null && cyaVar.n.getCurrentView() == cu0Var && !cyaVar.L.r1 && !cu0Var.y && cu0Var.n.b() > 0 && !wt0Var.getFastScroll().n && f2 >= wt0Var.getPaddingTop() - cn.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void y() {
        ot2 ot2Var = (ot2) this.c;
        ot2Var.u1.d.j3.O(true);
        ot2Var.t1.d.j3.O(true);
    }

    @Override
    public final void z(rqa rqaVar, String str) {
        pg1 pg1Var = (pg1) rqaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + pg1Var.a() + " " + str);
        f0(pg1Var);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void r() {
    }

    public zl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zl2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zl2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zl2(byte b, boolean z) {
        this.a = b;
    }

    public zl2(yl4 yl4Var) {
        this.a = (byte) 2;
        this.b = yl4Var;
        this.c = f;
    }

    public zl2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new bw6(editText);
    }

    public zl2(Context context) {
        this.a = (byte) 20;
        this.b = context.getApplicationContext();
        this.c = new kf3((byte) 16);
    }

    public zl2(ic3 ic3Var) {
        this.a = (byte) 19;
        l61 l61Var = new l61((byte) 0);
        l61Var.c = new ntf((byte) 18);
        this.c = l61Var;
        this.b = ic3Var;
    }

    public zl2(ft4 ft4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = ft4Var;
        SparseBooleanArray sparseBooleanArray = ft4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = ft4Var.a(i);
            pl plVar = (pl) sparseArray.get(a);
            plVar.getClass();
            sparseArray2.append(a, plVar);
        }
        this.c = sparseArray2;
    }

    public zl2(String str) {
        this.a = (byte) 28;
        this.c = null;
        this.b = str;
    }

    public zl2(Set set) {
        this.a = (byte) 25;
        tjf.q(!set.isEmpty());
        tjf.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", p14.e.containsAll(set));
        this.c = j16.q(set);
        this.b = new q06(4);
    }

    public zl2(List list) {
        this.a = (byte) 25;
        int i = j16.c;
        this.c = new b5b(-2);
        q06 q06Var = new q06(4);
        q06Var.d(list);
        this.b = q06Var;
    }

    public zl2(e54 e54Var) {
        this.a = (byte) 26;
        this.c = e54Var;
    }

    public zl2(cu0 cu0Var) {
        this.a = (byte) 10;
        this.c = cu0Var;
        this.b = new u42();
    }

    @Override
    public final void m(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
