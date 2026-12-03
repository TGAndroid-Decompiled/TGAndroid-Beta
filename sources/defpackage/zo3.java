package defpackage;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class zo3 implements ep3, voa, c29, r9, nn5, ed1, jn5, xf9, kw7, he8, k0a, jlc, ej8, vz8, s49 {
    public static zo3 c;
    public static zo3 d;
    public final byte a;
    public Object b;

    public zo3(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new c38(10);
                return;
            case 13:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            default:
                this.b = new zl6();
                return;
        }
    }

    public static xb6 C(Looper looper, Object obj, String str) {
        u2f.i(obj, "Listener must not be null");
        u2f.i(looper, "Looper must not be null");
        return new xb6(looper, obj, str);
    }

    public static zo3 F(boolean z) {
        if (z) {
            zo3 zo3Var = d;
            if (zo3Var == null) {
                Point point = ol.q;
                zo3 zo3Var2 = new zo3("pip_round_", point.x, point.y);
                d = zo3Var2;
                return zo3Var2;
            }
            return zo3Var;
        }
        zo3 zo3Var3 = c;
        if (zo3Var3 == null) {
            Point point2 = ol.q;
            zo3 zo3Var4 = new zo3("pip_floating_", point2.x, point2.y);
            c = zo3Var4;
            return zo3Var4;
        }
        return zo3Var3;
    }

    public static void d0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override
    public final void A(t49 t49Var) {
        b59 b59Var = (b59) this.b;
        FrameLayout frameLayout = b59Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(t49Var);
        }
        if (b59Var.G == t49Var) {
            b59Var.G = null;
        }
        p59 p59Var = b59Var.d;
        if (p59Var != null) {
            p59Var.setScanHidden(false);
        }
    }

    @Override
    public final void B() {
        switch (this.a) {
            case 16:
                ih8 ih8Var = (ih8) this.b;
                ih8Var.b.a.i();
                ih8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = ih8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                rgb rgbVar = (rgb) this.b;
                rgbVar.x0.a.i();
                rgbVar.X0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void E() {
        switch (this.a) {
            case 16:
                ((ih8) this.b).x.setViewHidden(true);
                return;
            default:
                rgb rgbVar = (rgb) this.b;
                if (rgbVar.D0 != null) {
                    rgbVar.E0(null, true);
                }
                rgbVar.X0.setViewHidden(true);
                return;
        }
    }

    @Override
    public final long G() {
        return ((jh8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void H(kd1 kd1Var) {
        ((jh8) this.b).c0(kd1Var);
    }

    public final SparseIntArray I(long j) {
        return (SparseIntArray) ((zl6) this.b).f(j);
    }

    @Override
    public final void J(s87 s87Var) {
        fy8 fy8Var = ((ProfileActivity) this.b).n0;
        if (fy8Var != null && fy8Var.a) {
            fy8Var.L.e(true, 0.0f);
            fy8Var.invalidate();
        }
    }

    public final void L(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            qj.t0(exc.getMessage(), pVar);
        } else {
            qj.t0(of6.M0(2131747118, null), pVar);
        }
    }

    @Override
    public final void M(long j) {
        t84 t84Var;
        PhotoViewer photoViewer = ((jh8) this.b).n2;
        llc llcVar = photoViewer.G2;
        if (llcVar != null && (t84Var = llcVar.d) != null && t84Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void N(j64 j64Var) {
        ((jh8) this.b).u0(j64Var);
    }

    public final void V(vz6 vz6Var, az6 az6Var, ArrayList arrayList) {
        j35 j35Var = (j35) this.b;
        if (vz6Var == j35Var.y && az6Var != null) {
            e07 e07Var = j35Var.x.a;
            String d2 = az6Var.d();
            f07 f07Var = new f07(e07Var, d2, j35Var.b(e07Var, d2), false);
            f07Var.i(az6Var);
            if (j35Var.d != f07Var) {
                j35Var.h(j35Var, f07Var, j35Var.y, 3, j35Var.x, arrayList);
                j35Var.x = null;
                j35Var.y = null;
            }
        } else if (vz6Var == j35Var.e) {
            if (az6Var != null) {
                j35Var.n(j35Var.d, az6Var);
            }
            j35Var.d.n(arrayList);
        }
    }

    @Override
    public final void a(float f) {
        re8 re8Var = (re8) this.b;
        qe8[] qe8VarArr = re8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || qe8VarArr[1].getVisibility() == 0) {
            if (re8Var.w) {
                qe8 qe8Var = qe8VarArr[0];
                qe8Var.setTranslationX((-f) * qe8Var.getMeasuredWidth());
                qe8VarArr[1].setTranslationX(qe8VarArr[0].getMeasuredWidth() - (f * qe8VarArr[0].getMeasuredWidth()));
            } else {
                qe8 qe8Var2 = qe8VarArr[0];
                qe8Var2.setTranslationX(qe8Var2.getMeasuredWidth() * f);
                qe8VarArr[1].setTranslationX((f * qe8VarArr[0].getMeasuredWidth()) - qe8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                qe8 qe8Var3 = qe8VarArr[0];
                qe8VarArr[0] = qe8VarArr[1];
                qe8VarArr[1] = qe8Var3;
                qe8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b() {
        vc8 vc8Var = (vc8) this.b;
        int size = vc8Var.b.size();
        tb tbVar = vc8Var.T;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            vc8Var.T.setPivotY(0.0f);
            vc8Var.b0(false);
            return;
        }
        tbVar.invalidate();
        vc8Var.b0(true);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        re8 re8Var = (re8) this.b;
        qe8[] qe8VarArr = re8Var.n;
        if (qe8VarArr[0].e == i) {
            return;
        }
        if (i == re8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        re8Var.e = z2;
        qe8 qe8Var = qe8VarArr[1];
        qe8Var.e = i;
        qe8Var.setVisibility(0);
        re8Var.o0(true);
        re8Var.w = z;
        r7 r7Var = re8Var.c;
        if (i == 0) {
            r7Var.setSearchFieldHint(of6.M0(2131745476, null));
        } else {
            r7Var.setSearchFieldHint(of6.M0(2131745479, null));
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final defpackage.zj7 e0(defpackage.bd3 r17, defpackage.np5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo3.e0(bd3, np5, int):zj7");
    }

    @Override
    public final void f(boolean z) {
        jh8 jh8Var = (jh8) this.b;
        PhotoViewer photoViewer = jh8Var.n2;
        llc llcVar = photoViewer.G2;
        if (llcVar != null) {
            if (z) {
                if (llcVar.c0()) {
                    jh8Var.m2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (jh8Var.m2) {
                jh8Var.m2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 16:
                ih8 ih8Var = (ih8) this.b;
                ih8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new xh4(ih8Var, (byte) 28)).setInterpolator(j63.h);
                return;
            default:
                return;
        }
    }

    public final void g0() {
        fw8 fw8Var = (fw8) this.b;
        fw8Var.getClass();
        try {
            qrd qrdVar = (qrd) fw8Var.b;
            Parcel R = qrdVar.R();
            int i = bsd.a;
            R.writeInt(0);
            qrdVar.V(R, 2);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override
    public final Object mo11get() {
        bl4 bl4Var = (bl4) ((iu5) this.b).a;
        bl4Var.getClass();
        hfa hfaVar = hfa.a;
        return hfa.a(bl4Var);
    }

    @Override
    public final void h(Object obj) {
        int i;
        Map map = (Map) obj;
        bt4 bt4Var = (bt4) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        xs4 xs4Var = (xs4) bt4Var.F.pollFirst();
        if (xs4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = xs4Var.a;
        if (bt4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    public final void h0() {
        fw8 fw8Var = (fw8) this.b;
        fw8Var.getClass();
        try {
            qrd qrdVar = (qrd) fw8Var.b;
            Parcel R = qrdVar.R();
            int i = bsd.a;
            R.writeInt(0);
            qrdVar.V(R, 3);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override
    public final void i(int i, Serializable serializable) {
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

    public final void i0() {
        fw8 fw8Var = (fw8) this.b;
        fw8Var.getClass();
        try {
            qrd qrdVar = (qrd) fw8Var.b;
            Parcel R = qrdVar.R();
            int i = bsd.a;
            R.writeInt(0);
            qrdVar.V(R, 1);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override
    public final void j(Editable editable) {
        vc8 vc8Var = (vc8) this.b;
        nw3 nw3Var = vc8Var.P;
        vc8Var.a = editable;
        nw3Var.setText(editable);
    }

    public final void j0(jm5 jm5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((h5d) this.b).c) {
            }
            throw new qy7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), jm5Var);
        }
    }

    @Override
    public final FrameLayout k() {
        return ((jh8) this.b).n2.f0;
    }

    @Override
    public final rtb l() {
        return ((jh8) this.b).K1;
    }

    @Override
    public final kd1 m() {
        return ((jh8) this.b).e0();
    }

    @Override
    public final void n() {
        switch (this.a) {
            case 16:
                return;
            default:
                tb tbVar = ((rgb) this.b).J0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(s87 s87Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.M0(true);
        pw8 pw8Var = profileActivity.O;
        if (pw8Var != null && pw8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(lo2.f(0.1f, profileActivity.Y1(profileActivity.Z4.f), wtb.v0(wtb.a7, profileActivity.A0)));
    }

    @Override
    public final void onError(llc llcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ih6) this.b).m(location);
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override
    public final void onSeekFinished(bk bkVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(bk bkVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 25:
                sr8 sr8Var = (sr8) this.b;
                llc llcVar = sr8Var.y;
                if (llcVar != null) {
                    boolean c0 = llcVar.c0();
                    rr8 rr8Var = sr8Var.N;
                    if (c0) {
                        ol.d3(rr8Var);
                        return;
                    } else {
                        ol.r(rr8Var);
                        return;
                    }
                }
                return;
            default:
                fb9 fb9Var = (fb9) this.b;
                if (z && fb9Var.n.S() >= 0) {
                    fb9Var.x = true;
                }
                rk8 rk8Var = fb9Var.f;
                ta9 ta9Var = fb9Var.y;
                rk8Var.a(z, true);
                ol.r(ta9Var);
                if (z) {
                    ol.e3(ta9Var, 16L);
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
            case 25:
                yu9 yu9Var = ((sr8) this.b).x;
                if (yu9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(yu9Var.A0 - f2) >= 1.0E-4f) {
                        yu9Var.A0 = f2;
                        yu9Var.requestLayout();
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
    public final kd1 p() {
        m26 m26Var = ((jh8) this.b).T0;
        for (int i = 0; i < m26Var.getChildCount(); i++) {
            if (m26Var.getChildAt(i) instanceof kd1) {
                return (kd1) m26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        switch (this.a) {
            case 18:
                sa7 sa7Var = (sa7) this.b;
                eu5 I0 = ol.I0(d9dVar, false);
                sa7Var.d = I0;
                sa7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
                sa7Var.F.requestLayout();
                return d9d.b;
            default:
                on8 on8Var = (on8) this.b;
                eu5 g = d9dVar.a.g(519);
                on8Var.r = g;
                on8Var.d.setPadding(g.a, g.b, g.c, g.d);
                on8Var.c.requestLayout();
                return d9d.b;
        }
    }

    @Override
    public final long r() {
        return ((jh8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        vc8 vc8Var = (vc8) this.b;
        vc8Var.removeSelfFromStack();
        if (!z) {
            vc8Var.a0(vc8Var.b, vc8Var.c, z2, i);
        }
    }

    @Override
    public final TextureView t() {
        return null;
    }

    public final void u(StringBuilder sb, Iterator it) {
        re3 re3Var = (re3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(re3.f(entry.getKey()));
            sb.append("=");
            sb.append(re3.f(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) re3Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(re3.f(entry2.getKey()));
                sb.append("=");
                sb.append(re3.f(entry2.getValue()));
            }
        }
    }

    @Override
    public final void v() {
        switch (this.a) {
            case 16:
                return;
            default:
                rgb rgbVar = (rgb) this.b;
                if (rgbVar.W0) {
                    rgbVar.W0 = false;
                    return;
                }
                rgbVar.e1.b(1);
                rgbVar.s((t11) t11.a.get(0));
                return;
        }
    }

    @Override
    public final void w(String str) {
        b59 b59Var = (b59) this.b;
        if (b59Var.getParentActivity() != null) {
            k11.u(b59Var.getParentActivity(), str);
        }
    }

    @Override
    public final boolean x() {
        boolean z;
        switch (this.a) {
            case 16:
                return true;
            default:
                rgb rgbVar = (rgb) this.b;
                if (rgbVar.D0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    rgbVar.E0(null, true);
                }
                return z;
        }
    }

    @Override
    public final FrameLayout y() {
        return (jh8) this.b;
    }

    @Override
    public final long z() {
        return ((jh8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void onRenderedFirstFrame(bk bkVar) {
        byte b = this.a;
    }

    private final void K() {
    }

    private final void Q() {
    }

    private final void R() {
    }

    private final void S(bk bkVar) {
    }

    private final void T() {
    }

    private final void U(bk bkVar) {
    }

    private final void W(bk bkVar) {
    }

    private final void X(bk bkVar) {
    }

    private final void Y(bk bkVar) {
    }

    private final void Z(bk bkVar) {
    }

    private final void a0(SurfaceTexture surfaceTexture) {
    }

    private final void b0(SurfaceTexture surfaceTexture) {
    }

    private final void f0() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void q() {
    }

    public zo3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zo3(byte b, boolean z) {
        this.a = b;
    }

    public zo3(String str, int i, int i2) {
        this.a = (byte) 4;
        this.b = a.b.getSharedPreferences(z00.h(i, i2, str, "_"), 0);
    }

    private final void O(llc llcVar, Exception exc) {
    }

    private final void P(llc llcVar, Exception exc) {
    }

    private final void c0(int i, int i2, float f, int i3) {
    }
}
