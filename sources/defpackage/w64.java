package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class w64 implements vf9, bpc, me6, dq5, sd1, zp5, oj9, wz7, bk4, u58, v22, ih9, s6d, o2c, s39 {
    public Object a;

    public w64(byte b) {
        switch (b) {
            case 10:
                this.a = new t68(10);
                return;
            case 13:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 18:
                this.a = new Bundle();
                return;
            case 27:
                this.a = new Paint(2);
                return;
            default:
                this.a = new qv4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static re6 j0(Looper looper, Object obj, String str) {
        l7f.i(obj, "Listener must not be null");
        l7f.i(looper, "Looper must not be null");
        return new re6(looper, obj, str);
    }

    public static void o0(String str, TreeMap treeMap) {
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
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void B(boolean z, float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null) {
            gibVar.Z = f;
            gibVar.j = true;
            vpc vpcVar = kv8Var.e;
            if (vpcVar != null && vpcVar.U() != -9223372036854775807L) {
                kv8Var.m(f * ((float) kv8Var.e.U()));
            }
        }
    }

    @Override
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        s98 s98Var = (s98) this.a;
        if (s98Var.getParentActivity() != null && (b32Var = s98Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    s98Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = s98Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = s98Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = uu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = uu6Var.I;
                    }
                    arrayList.add(obj);
                    uu6Var.e();
                }
                s98Var.K1(arrayList);
            }
        }
    }

    @Override
    public final long D() {
        return ((zk8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void F(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.s0 = f;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override
    public final void G(boolean z) {
        kv8 kv8Var = (kv8) this.a;
        if (kv8Var.i()) {
            kv8Var.F.getClass();
        }
        kv8Var.x(-4, z);
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(g6dVar.a);
        canvas.save();
        canvas.concat(g6dVar.c);
        canvas.drawBitmap(g6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void I(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null && (arrayList = gibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((gib) kv8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final FrameLayout J() {
        return (zk8) this.a;
    }

    @Override
    public final long K() {
        return ((zk8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void K1(float f) {
        blb blbVar = (blb) this.a;
        rf8.e(blbVar.g1).k(String.valueOf(e21.a.indexOf(blbVar.p0.getCurrentBrush())), f);
        nqb nqbVar = blbVar.b1;
        nqbVar.c = f;
        blbVar.y0(nqbVar, null, false);
    }

    @Override
    public final void L(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.P = f;
        kv8Var.b();
    }

    @Override
    public final void M0() {
        bm.w1(((s98) this.a).fragmentView.findFocus());
    }

    @Override
    public final int N(int i) {
        return 0;
    }

    @Override
    public final void O(ck4 ck4Var, boolean z) {
        rs1 rs1Var = ((nt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(ck4Var.a);
        }
    }

    @Override
    public final void P(long j) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.r0 = j;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override
    public final void Q(boolean z) {
        oy9 oy9Var;
        xlb xlbVar = ((mlb) ((kv8) this.a)).D0;
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            oy9 oy9Var2 = null;
            if (!z) {
                if (blbVar.getSelectedEntity() instanceof oy9) {
                    xlbVar.w1.x0(null, true);
                }
            } else if (!(blbVar.getSelectedEntity() instanceof oy9)) {
                n58 n58Var = xlbVar.w1.s0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < n58Var.getChildCount()) {
                        View childAt = n58Var.getChildAt(i2);
                        if (childAt instanceof oy9) {
                            oy9Var = (oy9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        oy9Var = null;
                        break;
                    }
                }
                if (oy9Var != null) {
                    blb blbVar2 = xlbVar.w1;
                    n58 n58Var2 = blbVar2.s0;
                    while (true) {
                        if (i >= n58Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = n58Var2.getChildAt(i);
                        if (childAt2 instanceof oy9) {
                            oy9Var2 = (oy9) childAt2;
                            break;
                        }
                        i++;
                    }
                    blbVar2.x0(oy9Var2, true);
                }
            }
        }
    }

    @Override
    public final void R(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null && (arrayList = gibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((gib) kv8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void S(View view, boolean z) {
        if (z == ((ai8) this.a).Y && (view instanceof ug8)) {
            ug8 ug8Var = (ug8) view;
            ug8Var.y.d(ug8Var);
        }
    }

    @Override
    public final long T() {
        return ((zk8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void U(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.F = f;
        gibVar.j = true;
        kv8Var.w(true);
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void W(yd1 yd1Var) {
        ((zk8) this.a).U(yd1Var);
    }

    @Override
    public final void X(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.E = f;
        gibVar.j = true;
        kv8Var.w(true);
    }

    @Override
    public final void Y() {
        yk8 yk8Var = (yk8) this.a;
        yk8Var.b.a.i();
        yk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = yk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void Z(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null && (arrayList = gibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((gib) kv8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void a0(float f) {
        gib gibVar = ((kv8) this.a).d;
        if (gibVar == null) {
            return;
        }
        gibVar.a0 = f;
        gibVar.j = true;
    }

    @Override
    public final boolean b() {
        return !((nt7) this.a).N;
    }

    @Override
    public final void b0() {
        ((kv8) this.a).p(null);
    }

    @Override
    public final void c(int i) {
        wn2 wn2Var = ((kv8) this.a).F;
        if (wn2Var != null) {
            ArrayList arrayList = wn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vn2 vn2Var = (vn2) obj;
                if (vn2Var.a == i) {
                    vn2Var.b.e(true, 1.0f);
                    wn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean c0(int i) {
        Object obj;
        ai8 ai8Var = (ai8) this.a;
        ju6 ju6Var = ai8Var.K;
        if (ju6Var != null) {
            obj = Integer.valueOf(((uu6) ju6Var.e.get(i)).C);
        } else {
            obj = ((yu6) ai8Var.f.get(i)).B;
        }
        return ai8Var.b.containsKey(obj);
    }

    @Override
    public final void d() {
        ((nt7) this.a).w();
    }

    @Override
    public final void d0(long j) {
        r94 r94Var;
        PhotoViewer photoViewer = ((zk8) this.a).U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar != null && (r94Var = vpcVar.d) != null && r94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void e() {
        ((zk4) this.a).j0.finish();
    }

    @Override
    public final void e0(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.t0 = f;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override
    public final void e2(int i, int i2) {
        ((z05) this.a).r1.n(i + 1, i2, null);
    }

    @Override
    public final boolean f(ek4 ek4Var) {
        return false;
    }

    @Override
    public final void f0(int i, long j) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null && (arrayList = gibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((gib) kv8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final boolean mo5g(float f, float f2, int i, View view) {
        zk4 zk4Var = (zk4) this.a;
        if (view instanceof joa) {
            zk4Var.f(((joa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof moa) {
            zk4Var.f(((moa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof foa) {
            zk4Var.f(((foa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mz2) {
            zk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof ki3) {
                if (!zk4Var.p0.u()) {
                    ki3 ki3Var = (ki3) view;
                    if (ki3Var.Z(f)) {
                        zk4Var.j0.w(ki3Var);
                        return true;
                    }
                }
                zk4Var.f(((ki3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void g0(h74 h74Var) {
        ((zk8) this.a).m0(h74Var);
    }

    @Override
    public final float get() {
        blb blbVar = (blb) this.a;
        e21 currentBrush = blbVar.p0.getCurrentBrush();
        int i = blbVar.g1;
        if (currentBrush == null) {
            return rf8.e(i).i;
        }
        return rf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final void h(float f) {
        ((zk4) this.a).j0.h(f);
    }

    @Override
    public final void h0() {
        ((yk8) this.a).x.setViewHidden(true);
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
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    public final void i0(StringBuilder sb, Iterator it) {
        b36 b36Var = (b36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(b36.e(entry.getKey()));
            sb.append("=");
            sb.append(b36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) b36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(b36.e(entry2.getKey()));
                sb.append("=");
                sb.append(b36.e(entry2.getValue()));
            }
        }
    }

    @Override
    public final void invalidate() {
        ((up4) this.a).o.invalidate();
    }

    @Override
    public final void j(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.u0 = f;
        gibVar.j = true;
        kv8Var.b();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void k0(long j) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.D = j;
        gibVar.j = true;
        kv8Var.w(true);
    }

    @Override
    public final void l(boolean z) {
        zk8 zk8Var = (zk8) this.a;
        PhotoViewer photoViewer = zk8Var.U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar != null) {
            if (z) {
                if (vpcVar.c0()) {
                    zk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (zk8Var.T1) {
                zk8Var.T1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final android.view.ViewGroup l0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w64.l0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void l1(int i, int i2) {
        ((z05) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final void m(boolean z) {
        ai8 ai8Var = (ai8) this.a;
        ai8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            ai8.b0(ai8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        ai8Var.L.i1(true);
    }

    public final void m0() {
        ((gt4) this.a).d.R();
    }

    @Override
    public final void n(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.G = f;
        gibVar.j = true;
        kv8Var.b();
    }

    public final void n0(e27 e27Var, j17 j17Var, ArrayList arrayList) {
        w55 w55Var = (w55) this.a;
        if (e27Var == w55Var.y && j17Var != null) {
            m27 m27Var = w55Var.x.a;
            String d = j17Var.d();
            n27 n27Var = new n27(m27Var, d, w55Var.b(m27Var, d), false);
            n27Var.i(j17Var);
            if (w55Var.d != n27Var) {
                w55Var.h(w55Var, n27Var, w55Var.y, 3, w55Var.x, arrayList);
                w55Var.x = null;
                w55Var.y = null;
            }
        } else if (e27Var == w55Var.e) {
            if (j17Var != null) {
                w55Var.n(w55Var.d, j17Var);
            }
            w55Var.d.n(arrayList);
        }
    }

    @Override
    public final FrameLayout o() {
        return ((zk8) this.a).U1.f0;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ck6) this.a).m(location);
    }

    @Override
    public final void p(long j, boolean z) {
        kv8 kv8Var = (kv8) this.a;
        if (!z) {
            kv8Var.m(j);
            return;
        }
        vpc vpcVar = kv8Var.e;
        if (vpcVar != null) {
            vpcVar.p0(j, true);
        } else if (kv8Var.i()) {
            kv8Var.F.m(j, true);
        } else {
            vpc vpcVar2 = kv8Var.E;
            if (vpcVar2 != null) {
                vpcVar2.p0(j, false);
            }
        }
    }

    public final defpackage.lm7 p0(defpackage.yd3 r17, defpackage.es5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w64.p0(yd3, es5, int):lm7");
    }

    @Override
    public final ayb q() {
        return ((zk8) this.a).r1;
    }

    @Override
    public final void q0(int i, int i2) {
        ((z05) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final yd1 r() {
        return ((zk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        cd7 cd7Var = (cd7) this.a;
        vw5 I0 = bm.I0(pddVar, false);
        cd7Var.d = I0;
        cd7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        cd7Var.F.requestLayout();
        return pdd.b;
    }

    @Override
    public final void s() {
        yk8 yk8Var = (yk8) this.a;
        yk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new tf6(yk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final boolean t(int i) {
        if (((ai8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final void t0(String str, xb9 xb9Var) {
        Rating rating;
        float f = xb9Var.b;
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = xb9Var.c;
        if (rating2 == null) {
            boolean b = xb9Var.b();
            int i = xb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        xb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        xb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, xb9Var.a());
                        xb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && xb9Var.b()) ? -1.0f : -1.0f);
                        xb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            xb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    public final void w0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 2);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override
    public final yd1 x() {
        e56 e56Var = ((zk8) this.a).A0;
        for (int i = 0; i < e56Var.getChildCount(); i++) {
            if (e56Var.getChildAt(i) instanceof yd1) {
                return (yd1) e56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 3);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override
    public final void y() {
        kv8 kv8Var = (kv8) this.a;
        kv8Var.s(null, null, true);
        xlb xlbVar = ((mlb) kv8Var).D0;
        mlb mlbVar = xlbVar.Y0;
        if (mlbVar != null) {
            mlbVar.s(null, null, true);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            blbVar.h0();
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            nlbVar.setHasRoundVideo(false);
        }
        gib gibVar = xlbVar.L1;
        if (gibVar != null) {
            File file = gibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                gibVar = xlbVar.L1;
                gibVar.o0 = null;
            }
            if (gibVar.p0 != null) {
                try {
                    new File(xlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 1);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((z05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(zo5 zo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((v9d) this.a).c) {
            }
            throw new g28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), zo5Var);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void v(int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    public w64(Object obj) {
        this.a = obj;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
