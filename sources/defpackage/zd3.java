package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zd3 implements l6a, wo8, sh9, isc, af6, qq5, pd1, mq5, ll9, l18, xj4, n78, o22 {
    public Object a;

    public zd3(byte b) {
        switch (b) {
            case 9:
                this.a = new xv4(5, 1.0f, false, (byte) 0);
                return;
            case 15:
                this.a = new m88(10);
                return;
            case 18:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 23:
                this.a = new Bundle();
                return;
            default:
                this.a = new ConcurrentHashMap(16);
                return;
        }
    }

    public static ff6 B0(Looper looper, Object obj, String str) {
        raf.i(obj, "Listener must not be null");
        raf.i(looper, "Looper must not be null");
        return new ff6(looper, obj, str);
    }

    public static void F0(String str, TreeMap treeMap) {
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

    public final void A0(StringBuilder sb, Iterator it) {
        o36 o36Var = (o36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(o36.c(entry.getKey()));
            sb.append("=");
            sb.append(o36.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) o36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(o36.c(entry2.getKey()));
                sb.append("=");
                sb.append(o36.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final boolean C() {
        ly3 ly3Var = (ly3) this.a;
        if (ly3Var.J1 == ly3Var.h1 && ly3Var.t1 && "inapp".equals(pk7.u1(ly3Var.a).n4.X0.f)) {
            return false;
        }
        return true;
    }

    public final void C0() {
        ((gt4) this.a).d.R();
    }

    @Override
    public final vd1 D() {
        s56 s56Var = ((sm8) this.a).A0;
        for (int i = 0; i < s56Var.getChildCount(); i++) {
            if (s56Var.getChildAt(i) instanceof vd1) {
                return (vd1) s56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void D0(j37 j37Var, o27 o27Var, ArrayList arrayList) {
        h65 h65Var = (h65) this.a;
        if (j37Var == h65Var.y && o27Var != null) {
            r37 r37Var = h65Var.x.a;
            String d = o27Var.d();
            s37 s37Var = new s37(r37Var, d, h65Var.b(r37Var, d), false);
            s37Var.i(o27Var);
            if (h65Var.d != s37Var) {
                h65Var.h(h65Var, s37Var, h65Var.y, 3, h65Var.x, arrayList);
                h65Var.x = null;
                h65Var.y = null;
            }
        } else if (j37Var == h65Var.e) {
            if (o27Var != null) {
                h65Var.n(h65Var.d, o27Var);
            }
            h65Var.d.n(arrayList);
        }
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var;
        jb8 jb8Var = (jb8) this.a;
        if (jb8Var.getParentActivity() != null && (u22Var = jb8Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    u22Var.V(true);
                } else {
                    u22Var.X(i);
                    jb8Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = jb8Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = jb8Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    xv6 xv6Var = (xv6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = xv6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = xv6Var.I;
                    }
                    arrayList.add(obj);
                    xv6Var.e();
                }
                jb8Var.K1(arrayList);
            }
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final long G() {
        return ((sm8) this.a).getCaptionsVideoPosition();
    }

    public final defpackage.pn7 G0(defpackage.sd3 r17, defpackage.rs5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd3.G0(sd3, rs5, int):pn7");
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    public final void H0(String str, Bitmap bitmap) {
        Integer num = (Integer) z07.c.get(str);
        if (num != null && num.intValue() != 2) {
            vi6.i(ho4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    public final void J0(long j, String str) {
        Integer num = (Integer) z07.c.get(str);
        if (num != null && num.intValue() != 0) {
            vi6.i(ho4.x("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final void K(int i, int i2) {
        ((i15) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final void K0(int i, int i2) {
        ((i15) this.a).r1.n(i + 1, i2, null);
    }

    public final void L0(String str, vd9 vd9Var) {
        Rating rating;
        float f = vd9Var.b;
        Integer num = (Integer) z07.c.get(str);
        if (num != null && num.intValue() != 3) {
            vi6.i(ho4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = vd9Var.c;
        if (rating2 == null) {
            boolean b = vd9Var.b();
            int i = vd9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        vd9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        vd9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, vd9Var.a());
                        vd9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && vd9Var.b()) ? -1.0f : -1.0f);
                        vd9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            vd9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void M0(String str, String str2) {
        Integer num = (Integer) z07.c.get(str);
        if (num != null && num.intValue() != 1) {
            vi6.i(ho4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final boolean M1(int i) {
        if (i == ((b8a) this.a).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        fe7 fe7Var = (fe7) this.a;
        hx5 J0 = bm.J0(bhdVar, false);
        fe7Var.d = J0;
        fe7Var.G.setPadding(J0.a, J0.b, J0.c, J0.d);
        fe7Var.F.requestLayout();
        return bhd.b;
    }

    @Override
    public final View O() {
        return ((ly3) this.a).J1;
    }

    public final void O0(CharSequence charSequence, String str) {
        Integer num = (Integer) z07.c.get(str);
        if (num != null && num.intValue() != 1) {
            vi6.i(ho4.x("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    public final void P0() {
        k59 k59Var = (k59) this.a;
        k59Var.getClass();
        try {
            mzd mzdVar = (mzd) k59Var.b;
            Parcel R = mzdVar.R();
            int i = xzd.a;
            R.writeInt(0);
            mzdVar.V(R, 2);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void Q0() {
        k59 k59Var = (k59) this.a;
        k59Var.getClass();
        try {
            mzd mzdVar = (mzd) k59Var.b;
            Parcel R = mzdVar.R();
            int i = xzd.a;
            R.writeInt(0);
            mzdVar.V(R, 3);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void R0() {
        k59 k59Var = (k59) this.a;
        k59Var.getClass();
        try {
            mzd mzdVar = (mzd) k59Var.b;
            Parcel R = mzdVar.R();
            int i = xzd.a;
            R.writeInt(0);
            mzdVar.V(R, 1);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    @Override
    public final int S() {
        return 0;
    }

    public final void S0(mp5 mp5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((cdd) this.a).c) {
            }
            throw new v38(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), mp5Var);
        }
    }

    @Override
    public final void T() {
        bm.x1(((jb8) this.a).fragmentView.findFocus());
    }

    @Override
    public final FrameLayout U() {
        return (sm8) this.a;
    }

    @Override
    public final long W() {
        return ((sm8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final int X() {
        return ((ly3) this.a).K1;
    }

    @Override
    public final void Y1(float f) {
        bnb bnbVar = (bnb) this.a;
        hh8.e(bnbVar.i1).k(String.valueOf(b21.a.indexOf(bnbVar.p0.getCurrentBrush())), f);
        vsb vsbVar = bnbVar.d1;
        vsbVar.c = f;
        bnbVar.y0(vsbVar, null, false);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return !((su7) this.a).N;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c() {
        tcd tcdVar = ((ly3) this.a).i1;
        if (tcdVar != null && tcdVar.x) {
            tcdVar.a.f0();
            tcdVar.n();
            tcdVar.g0.d(true, true);
        }
    }

    @Override
    public final int c0(int i) {
        return 0;
    }

    @Override
    public final qq8 d0() {
        return null;
    }

    @Override
    public final void e() {
        ((su7) this.a).v();
    }

    @Override
    public final void e0(yj4 yj4Var, boolean z) {
        ks1 ks1Var = ((su7) this.a).x;
        if (ks1Var != null) {
            ks1Var.E(yj4Var.a);
        }
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        vk4 vk4Var = (vk4) this.a;
        if (view instanceof jqa) {
            vk4Var.f(((jqa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mqa) {
            vk4Var.f(((mqa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof fqa) {
            vk4Var.f(((fqa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof jz2) {
            vk4Var.f(((jz2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof ii3) {
                if (!vk4Var.p0.m()) {
                    ii3 ii3Var = (ii3) view;
                    if (ii3Var.Y(f)) {
                        vk4Var.j0.M(ii3Var);
                        return true;
                    }
                }
                vk4Var.f(((ii3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final void g() {
        ((vk4) this.a).j0.finish();
    }

    @Override
    public final void g0() {
        ly3 ly3Var = (ly3) this.a;
        ly3Var.I1 = null;
        ly3Var.A0();
    }

    @Override
    public final float get() {
        bnb bnbVar = (bnb) this.a;
        b21 currentBrush = bnbVar.p0.getCurrentBrush();
        int i = bnbVar.i1;
        if (currentBrush == null) {
            return hh8.e(i).i;
        }
        return hh8.e(i).f(String.valueOf(b21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean h(ak4 ak4Var) {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final long i0() {
        return ((sm8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void invalidate() {
        ((tp4) this.a).o.invalidate();
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0() {
        ((ly3) this.a).B0();
    }

    @Override
    public final void k2(ArrayList arrayList) {
        boolean z;
        b8a b8aVar = (b8a) this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            b8aVar.K.add(((k6a) arrayList.get(i)).a);
        }
        wl3 wl3Var = b8aVar.V;
        if (wl3Var != null) {
            if (b8aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            wl3Var.d(z, false);
        }
        b8aVar.f();
    }

    @Override
    public final void l0(vd1 vd1Var) {
        ((sm8) this.a).U(vd1Var);
    }

    @Override
    public final void m(float f) {
        ((vk4) this.a).j0.n(f);
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final int n() {
        return 0;
    }

    @Override
    public final int n0() {
        return ((ly3) this.a).L1;
    }

    @Override
    public final void o(boolean z) {
        sm8 sm8Var = (sm8) this.a;
        PhotoViewer photoViewer = sm8Var.V1;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null) {
            if (z) {
                if (ctcVar.c0()) {
                    sm8Var.U1 = true;
                    photoViewer.n();
                    photoViewer.G2.f0();
                }
            } else if (sm8Var.U1) {
                sm8Var.U1 = false;
                if (!photoViewer.H2 && !photoViewer.U0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((qk6) this.a).m(location);
    }

    @Override
    public final void p0() {
        rm8 rm8Var = (rm8) this.a;
        rm8Var.b.a.l();
        rm8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = rm8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.h2(true, true);
    }

    @Override
    public final void q(int i) {
        boolean z;
        b8a b8aVar = (b8a) this.a;
        b8aVar.E0--;
        b8aVar.f0 = i;
        if (b8aVar.g0 != i) {
            b8aVar.s.clear();
        }
        if (b8aVar.h0 != i) {
            b8aVar.J.clear();
        }
        b8aVar.O = true;
        wl3 wl3Var = b8aVar.V;
        if (wl3Var != null) {
            if (b8aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            wl3Var.d(z, true);
        }
        b8aVar.f();
        wl3 wl3Var2 = b8aVar.V;
        if (wl3Var2 != null) {
            wl3Var2.c();
        }
    }

    @Override
    public final FrameLayout r() {
        return ((sm8) this.a).V1.f0;
    }

    @Override
    public final void r0(long j) {
        o94 o94Var;
        PhotoViewer photoViewer = ((sm8) this.a).V1;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar != null && (o94Var = ctcVar.d) != null && o94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void t0(e74 e74Var) {
        ((sm8) this.a).n0(e74Var);
    }

    @Override
    public final void u(int i, int i2) {
        ((i15) this.a).r1.j(i + 1, i2 + 1);
    }

    @Override
    public final k0c v() {
        return ((sm8) this.a).s1;
    }

    @Override
    public final void v0() {
        ((rm8) this.a).x.setViewHidden(true);
    }

    @Override
    public final vd1 w() {
        return ((sm8) this.a).W();
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final void x() {
        rm8 rm8Var = (rm8) this.a;
        rm8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new hg6(rm8Var, (byte) 4)).setInterpolator(a73.h);
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void y0(int i, int i2) {
        ((i15) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final void B() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void A(int i) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void R(ap8 ap8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void h0(View view) {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void Z(int i, int i2) {
    }

    @Override
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    public zd3(Object obj) {
        this.a = obj;
    }

    @Override
    public final void s0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
