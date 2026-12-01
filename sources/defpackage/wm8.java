package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public class wm8 implements uv7, mkc, oi8, ez8, z39, gj, oq5, vkc, l19, dna, ml0, yia, n18, rp6, n3a, e2a, ec8, le9, hcd {
    public final byte a;
    public final Object b;

    public wm8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new SparseArray();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final TextureView B() {
        return null;
    }

    @Override
    public final void C(tg3 tg3Var) {
        w4c w4cVar = ((s4c) this.b).w0;
        HashSet hashSet = w4c.s1;
        w4cVar.P0(tg3Var);
    }

    @Override
    public final void C0(int i) {
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            if (tddVar.n) {
                tddVar.n = false;
                tddVar.b.C0(i);
                tddVar.m = null;
                tddVar.l = null;
            } else {
                tddVar.n = true;
                tddVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void F(float f) {
        ((l8b) this.b).setOutlineWidth(f);
    }

    @Override
    public final boolean G() {
        h31 k = ((wza) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void J() {
        ((eoa) this.b).J.a(-1);
    }

    @Override
    public final int K1() {
        int i;
        t57 t57Var;
        tqa tqaVar = (tqa) this.b;
        ml0 h = h();
        if (h != null) {
            i = h.K1();
        } else {
            i = 0;
        }
        if (tqaVar.a < 1.0f && (t57Var = tqaVar.d) != null) {
            return yn2.f(tqaVar.a, t57Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        ((hp9) this.b).u0(true);
    }

    @Override
    public final a8 M(String str) {
        rqa rqaVar = ((eoa) this.b).J;
        return rqaVar.d(0, 0, null, str, true, true, rqaVar.n0);
    }

    public void T() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new uc(view, (byte) 7));
            }
        }
    }

    @Override
    public final int V() {
        int i;
        tqa tqaVar = (tqa) this.b;
        ml0 h = h();
        if (h != null && tqaVar.d.g()) {
            i = h.V();
        } else {
            i = 0;
        }
        ml0 l = l();
        if (l != null) {
            return yn2.f(tqaVar.a, l.V(), i);
        }
        return i;
    }

    @Override
    public final void a(int i, m53 m53Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, m53Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        hdd hddVar = (hdd) ((xbd) obj).k();
        Parcel c = hddVar.c();
        ncd.b(c, (wbd) this.b);
        try {
            hddVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void c(String str) {
        j49 j49Var = (j49) this.b;
        if (j49Var.getParentActivity() != null) {
            y01.u(j49Var.getParentActivity(), str);
        }
    }

    @Override
    public final void c0(a87 a87Var) {
        ox8 ox8Var = ((ProfileActivity) this.b).n0;
        if (ox8Var != null && ox8Var.a) {
            ox8Var.L.e(true, 0.0f);
            ox8Var.invalidate();
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        dn2 dn2Var = (dn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                mca mcaVar = (mca) arrayList.get(0);
                if (mcaVar.c != null) {
                    File A = vd4.A(4);
                    dn2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = iq5.G(mcaVar.c, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) dn2Var.f));
                    ((g1d) dn2Var.e).b((File) dn2Var.f, G, true);
                }
            }
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        eoa eoaVar = (eoa) this.b;
        a8 e = eoaVar.J.e(0, i, str);
        if (z) {
            int i2 = ctb.p7;
            e.d(eoaVar.c0(i2), eoaVar.c0(i2));
        }
        e.setOnClickListener(new lx2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((s4c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        mg8 mg8Var = secretMediaViewer.E;
        if (mg8Var != null) {
            long U = mg8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final int g0() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.g0();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((tqa) this.b).a, l.g0(), i);
        }
        return i;
    }

    @Override
    public final float g1() {
        float f;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.g1();
        } else {
            f = 0.0f;
        }
        if (l != null) {
            return gl.S1(l.g1(), f, ((tqa) this.b).a);
        }
        return f;
    }

    @Override
    public final Object mo15get() {
        return new wfa((xoa) ((l19) this.b).mo15get());
    }

    @Override
    public final CharSequence getContentDescription() {
        ttb ttbVar = (ttb) this.b;
        byte b = ttbVar.d;
        return String.valueOf(Math.round((ttbVar.b.getProgress() * (ttbVar.e - b)) + b));
    }

    public final ml0 h() {
        t57 t57Var = ((tqa) this.b).d;
        if (t57Var != null) {
            return t57Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int h1() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.h1();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((tqa) this.b).a, l.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        mg8 mg8Var = secretMediaViewer.E;
        if (mg8Var != null) {
            mg8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final void j(a49 a49Var) {
        j49 j49Var = (j49) this.b;
        FrameLayout frameLayout = j49Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(a49Var);
        }
        if (j49Var.G == a49Var) {
            j49Var.G = null;
        }
        x49 x49Var = j49Var.d;
        if (x49Var != null) {
            x49Var.setScanHidden(false);
        }
    }

    @Override
    public final int j0() {
        ttb ttbVar = (ttb) this.b;
        return ttbVar.e - ttbVar.d;
    }

    @Override
    public final void j1(Bundle bundle) {
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            tddVar.m = zt2.f;
            tddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void k(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((s4c) this.b).w0.movePreviewFragment(f);
        }
    }

    public final ml0 l() {
        t57 t57Var;
        tqa tqaVar = (tqa) this.b;
        if (tqaVar.a < 1.0f && (t57Var = tqaVar.d) != null) {
            return t57Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    public final void m(StringBuilder sb) {
        String str;
        if (((Boolean) of4.m(1, (ArrayList) this.b)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    @Override
    public final void n(boolean z, float f) {
        ttb ttbVar = (ttb) this.b;
        ThemeActivity themeActivity = ttbVar.r;
        byte b = ttbVar.d;
        themeActivity.C0(Math.round(((ttbVar.e - b) * f) + b));
    }

    @Override
    public final void o(a87 a87Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.M0(true);
        yv8 yv8Var = profileActivity.O;
        if (yv8Var != null && yv8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(yn2.f(0.1f, profileActivity.X1(profileActivity.Z4.f), ctb.v0(ctb.a7, profileActivity.A0)));
    }

    @Override
    public final void onError(okc okcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                dr8 dr8Var = (dr8) obj;
                okc okcVar = dr8Var.y;
                if (okcVar != null) {
                    boolean c0 = okcVar.c0();
                    cr8 cr8Var = dr8Var.N;
                    if (c0) {
                        gl.d3(cr8Var);
                        return;
                    } else {
                        gl.r(cr8Var);
                        return;
                    }
                }
                return;
            default:
                na9 na9Var = (na9) obj;
                if (z && na9Var.n.S() >= 0) {
                    na9Var.x = true;
                }
                ak8 ak8Var = na9Var.f;
                ba9 ba9Var = na9Var.y;
                ak8Var.a(z, true);
                gl.r(ba9Var);
                if (z) {
                    gl.e3(ba9Var, 16L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 1:
                iu9 iu9Var = ((dr8) this.b).x;
                if (iu9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(iu9Var.A0 - f2) >= 1.0E-4f) {
                        iu9Var.A0 = f2;
                        iu9Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((dn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void q(StringBuilder sb) {
        while (!((ArrayList) this.b).isEmpty()) {
            m(sb);
        }
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        zm8 zm8Var = (zm8) this.b;
        lt5 g = e8dVar.a.g(519);
        zm8Var.r = g;
        zm8Var.d.setPadding(g.a, g.b, g.c, g.d);
        zm8Var.c.requestLayout();
        return e8d.b;
    }

    public final qmc r(Class cls) {
        String str;
        String a;
        mj2 a2 = ld9.a(cls);
        gs9 gs9Var = (gs9) this.b;
        Map map = mj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = s1e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = s1e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return gs9Var.p(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ue6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final int r1() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.r1();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((tqa) this.b).a, l.r1(), i);
        }
        return i;
    }

    public void s() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final boolean t() {
        icd icdVar = ((vbd) this.b).d;
        if (icdVar != null && icdVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final int u0() {
        int i;
        tqa tqaVar = (tqa) this.b;
        ml0 h = h();
        if (h != null && tqaVar.d.g()) {
            i = h.u0();
        } else {
            i = 0;
        }
        ml0 l = l();
        if (l != null) {
            return yn2.f(tqaVar.a, l.u0(), i);
        }
        return i;
    }

    @Override
    public final void v(zt2 zt2Var) {
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            tddVar.m = zt2Var;
            tddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final float w0() {
        float f;
        float f2;
        tqa tqaVar = (tqa) this.b;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.w0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.w0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, tqaVar.a);
        }
        if (tqaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((ql9) this.b).v0(i, i2, z);
    }

    @Override
    public final float y0() {
        float f;
        float f2;
        tqa tqaVar = (tqa) this.b;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.y0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.y0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, tqaVar.a);
        }
        if (tqaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final float get() {
        return ((l8b) this.b).G;
    }

    private final void A() {
    }

    private final void H() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x() {
    }

    private final void E(tj tjVar) {
    }

    private final void I(tj tjVar) {
    }

    private final void K(tj tjVar) {
    }

    private final void N(tj tjVar) {
    }

    private final void O(tj tjVar) {
    }

    private final void P(tj tjVar) {
    }

    private final void Q(SurfaceTexture surfaceTexture) {
    }

    private final void R(SurfaceTexture surfaceTexture) {
    }

    public wm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wm8(umc umcVar, tmc tmcVar) {
        this(umcVar, tmcVar, g33.b);
        this.a = (byte) 24;
        umcVar.getClass();
    }

    public wm8(umc umcVar, tmc tmcVar, i33 i33Var) {
        this.a = (byte) 24;
        umcVar.getClass();
        tmcVar.getClass();
        i33Var.getClass();
        this.b = new gs9(umcVar, tmcVar, i33Var);
    }

    public wm8(jr4 jr4Var) {
        this(jr4Var.f(), jr4Var.c(), jr4Var.d());
        this.a = (byte) 24;
        jr4Var.getClass();
    }

    private final void u(okc okcVar, Exception exc) {
    }

    private final void z(okc okcVar, Exception exc) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    private final void S(int i, int i2, float f, int i3) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
