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
public final class zo3 implements ep3, woa, d29, r9, on5, ed1, kn5, yf9, lw7, ie8, l0a, klc, fj8, wz8, t49 {
    public static zo3 c;
    public static zo3 d;
    public final byte a;
    public Object b;

    public zo3(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new d38(10);
                return;
            case 13:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            default:
                this.b = new am6();
                return;
        }
    }

    public static yb6 C(Looper looper, Object obj, String str) {
        v2f.i(obj, "Listener must not be null");
        v2f.i(looper, "Looper must not be null");
        return new yb6(looper, obj, str);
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
    public final void A(u49 u49Var) {
        c59 c59Var = (c59) this.b;
        FrameLayout frameLayout = c59Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(u49Var);
        }
        if (c59Var.G == u49Var) {
            c59Var.G = null;
        }
        q59 q59Var = c59Var.d;
        if (q59Var != null) {
            q59Var.setScanHidden(false);
        }
    }

    @Override
    public final void B() {
        switch (this.a) {
            case 16:
                jh8 jh8Var = (jh8) this.b;
                jh8Var.b.a.i();
                jh8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = jh8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                sgb sgbVar = (sgb) this.b;
                sgbVar.x0.a.i();
                sgbVar.X0.setViewHidden(false);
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
                ((jh8) this.b).x.setViewHidden(true);
                return;
            default:
                sgb sgbVar = (sgb) this.b;
                if (sgbVar.D0 != null) {
                    sgbVar.E0(null, true);
                }
                sgbVar.X0.setViewHidden(true);
                return;
        }
    }

    @Override
    public final long G() {
        return ((kh8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void H(kd1 kd1Var) {
        ((kh8) this.b).c0(kd1Var);
    }

    public final SparseIntArray I(long j) {
        return (SparseIntArray) ((am6) this.b).f(j);
    }

    @Override
    public final void J(t87 t87Var) {
        gy8 gy8Var = ((ProfileActivity) this.b).n0;
        if (gy8Var != null && gy8Var.a) {
            gy8Var.L.e(true, 0.0f);
            gy8Var.invalidate();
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
            qj.t0(pf6.M0(2131747118, null), pVar);
        }
    }

    @Override
    public final void M(long j) {
        t84 t84Var;
        PhotoViewer photoViewer = ((kh8) this.b).n2;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null && (t84Var = mlcVar.d) != null && t84Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void N(j64 j64Var) {
        ((kh8) this.b).u0(j64Var);
    }

    public final void V(wz6 wz6Var, bz6 bz6Var, ArrayList arrayList) {
        k35 k35Var = (k35) this.b;
        if (wz6Var == k35Var.y && bz6Var != null) {
            f07 f07Var = k35Var.x.a;
            String d2 = bz6Var.d();
            g07 g07Var = new g07(f07Var, d2, k35Var.b(f07Var, d2), false);
            g07Var.i(bz6Var);
            if (k35Var.d != g07Var) {
                k35Var.h(k35Var, g07Var, k35Var.y, 3, k35Var.x, arrayList);
                k35Var.x = null;
                k35Var.y = null;
            }
        } else if (wz6Var == k35Var.e) {
            if (bz6Var != null) {
                k35Var.n(k35Var.d, bz6Var);
            }
            k35Var.d.n(arrayList);
        }
    }

    @Override
    public final void a(float f) {
        se8 se8Var = (se8) this.b;
        re8[] re8VarArr = se8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || re8VarArr[1].getVisibility() == 0) {
            if (se8Var.w) {
                re8 re8Var = re8VarArr[0];
                re8Var.setTranslationX((-f) * re8Var.getMeasuredWidth());
                re8VarArr[1].setTranslationX(re8VarArr[0].getMeasuredWidth() - (f * re8VarArr[0].getMeasuredWidth()));
            } else {
                re8 re8Var2 = re8VarArr[0];
                re8Var2.setTranslationX(re8Var2.getMeasuredWidth() * f);
                re8VarArr[1].setTranslationX((f * re8VarArr[0].getMeasuredWidth()) - re8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                re8 re8Var3 = re8VarArr[0];
                re8VarArr[0] = re8VarArr[1];
                re8VarArr[1] = re8Var3;
                re8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b() {
        wc8 wc8Var = (wc8) this.b;
        int size = wc8Var.b.size();
        tb tbVar = wc8Var.T;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            wc8Var.T.setPivotY(0.0f);
            wc8Var.b0(false);
            return;
        }
        tbVar.invalidate();
        wc8Var.b0(true);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        se8 se8Var = (se8) this.b;
        re8[] re8VarArr = se8Var.n;
        if (re8VarArr[0].e == i) {
            return;
        }
        if (i == se8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        se8Var.e = z2;
        re8 re8Var = re8VarArr[1];
        re8Var.e = i;
        re8Var.setVisibility(0);
        se8Var.o0(true);
        se8Var.w = z;
        r7 r7Var = se8Var.c;
        if (i == 0) {
            r7Var.setSearchFieldHint(pf6.M0(2131745476, null));
        } else {
            r7Var.setSearchFieldHint(pf6.M0(2131745479, null));
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final defpackage.ak7 e0(defpackage.bd3 r17, defpackage.op5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo3.e0(bd3, op5, int):ak7");
    }

    @Override
    public final void f(boolean z) {
        kh8 kh8Var = (kh8) this.b;
        PhotoViewer photoViewer = kh8Var.n2;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar != null) {
            if (z) {
                if (mlcVar.c0()) {
                    kh8Var.m2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (kh8Var.m2) {
                kh8Var.m2 = false;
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
                jh8 jh8Var = (jh8) this.b;
                jh8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new yh4(jh8Var, (byte) 28)).setInterpolator(j63.h);
                return;
            default:
                return;
        }
    }

    public final void g0() {
        gw8 gw8Var = (gw8) this.b;
        gw8Var.getClass();
        try {
            rrd rrdVar = (rrd) gw8Var.b;
            Parcel R = rrdVar.R();
            int i = csd.a;
            R.writeInt(0);
            rrdVar.V(R, 2);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override
    public final Object mo11get() {
        cl4 cl4Var = (cl4) ((ju5) this.b).a;
        cl4Var.getClass();
        ifa ifaVar = ifa.a;
        return ifa.a(cl4Var);
    }

    @Override
    public final void h(Object obj) {
        int i;
        Map map = (Map) obj;
        ct4 ct4Var = (ct4) this.b;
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
        ys4 ys4Var = (ys4) ct4Var.F.pollFirst();
        if (ys4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ys4Var.a;
        if (ct4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    public final void h0() {
        gw8 gw8Var = (gw8) this.b;
        gw8Var.getClass();
        try {
            rrd rrdVar = (rrd) gw8Var.b;
            Parcel R = rrdVar.R();
            int i = csd.a;
            R.writeInt(0);
            rrdVar.V(R, 3);
        } catch (RemoteException e) {
            h7d.k(e);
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
        gw8 gw8Var = (gw8) this.b;
        gw8Var.getClass();
        try {
            rrd rrdVar = (rrd) gw8Var.b;
            Parcel R = rrdVar.R();
            int i = csd.a;
            R.writeInt(0);
            rrdVar.V(R, 1);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override
    public final void j(Editable editable) {
        wc8 wc8Var = (wc8) this.b;
        nw3 nw3Var = wc8Var.P;
        wc8Var.a = editable;
        nw3Var.setText(editable);
    }

    public final void j0(km5 km5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((i5d) this.b).c) {
            }
            throw new ry7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), km5Var);
        }
    }

    @Override
    public final FrameLayout k() {
        return ((kh8) this.b).n2.f0;
    }

    @Override
    public final stb l() {
        return ((kh8) this.b).K1;
    }

    @Override
    public final kd1 m() {
        return ((kh8) this.b).e0();
    }

    @Override
    public final void n() {
        switch (this.a) {
            case 16:
                return;
            default:
                tb tbVar = ((sgb) this.b).J0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(t87 t87Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.M0(true);
        qw8 qw8Var = profileActivity.O;
        if (qw8Var != null && qw8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(lo2.f(0.1f, profileActivity.Y1(profileActivity.Z4.f), xtb.v0(xtb.a7, profileActivity.A0)));
    }

    @Override
    public final void onError(mlc mlcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((jh6) this.b).m(location);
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
                tr8 tr8Var = (tr8) this.b;
                mlc mlcVar = tr8Var.y;
                if (mlcVar != null) {
                    boolean c0 = mlcVar.c0();
                    sr8 sr8Var = tr8Var.N;
                    if (c0) {
                        ol.d3(sr8Var);
                        return;
                    } else {
                        ol.r(sr8Var);
                        return;
                    }
                }
                return;
            default:
                gb9 gb9Var = (gb9) this.b;
                if (z && gb9Var.n.S() >= 0) {
                    gb9Var.x = true;
                }
                sk8 sk8Var = gb9Var.f;
                ua9 ua9Var = gb9Var.y;
                sk8Var.a(z, true);
                ol.r(ua9Var);
                if (z) {
                    ol.e3(ua9Var, 16L);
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
                zu9 zu9Var = ((tr8) this.b).x;
                if (zu9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(zu9Var.A0 - f2) >= 1.0E-4f) {
                        zu9Var.A0 = f2;
                        zu9Var.requestLayout();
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
        n26 n26Var = ((kh8) this.b).T0;
        for (int i = 0; i < n26Var.getChildCount(); i++) {
            if (n26Var.getChildAt(i) instanceof kd1) {
                return (kd1) n26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        switch (this.a) {
            case 18:
                ta7 ta7Var = (ta7) this.b;
                fu5 I0 = ol.I0(e9dVar, false);
                ta7Var.d = I0;
                ta7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
                ta7Var.F.requestLayout();
                return e9d.b;
            default:
                pn8 pn8Var = (pn8) this.b;
                fu5 g = e9dVar.a.g(519);
                pn8Var.r = g;
                pn8Var.d.setPadding(g.a, g.b, g.c, g.d);
                pn8Var.c.requestLayout();
                return e9d.b;
        }
    }

    @Override
    public final long r() {
        return ((kh8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        wc8 wc8Var = (wc8) this.b;
        wc8Var.removeSelfFromStack();
        if (!z) {
            wc8Var.a0(wc8Var.b, wc8Var.c, z2, i);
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
                sgb sgbVar = (sgb) this.b;
                if (sgbVar.W0) {
                    sgbVar.W0 = false;
                    return;
                }
                sgbVar.e1.b(1);
                sgbVar.s((t11) t11.a.get(0));
                return;
        }
    }

    @Override
    public final void w(String str) {
        c59 c59Var = (c59) this.b;
        if (c59Var.getParentActivity() != null) {
            k11.u(c59Var.getParentActivity(), str);
        }
    }

    @Override
    public final boolean x() {
        boolean z;
        switch (this.a) {
            case 16:
                return true;
            default:
                sgb sgbVar = (sgb) this.b;
                if (sgbVar.D0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    sgbVar.E0(null, true);
                }
                return z;
        }
    }

    @Override
    public final FrameLayout y() {
        return (kh8) this.b;
    }

    @Override
    public final long z() {
        return ((kh8) this.b).getCaptionsTrimEnd();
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

    private final void O(mlc mlcVar, Exception exc) {
    }

    private final void P(mlc mlcVar, Exception exc) {
    }

    private final void c0(int i, int i2, float f, int i3) {
    }
}
