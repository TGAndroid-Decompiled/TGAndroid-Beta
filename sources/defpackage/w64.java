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
public final class w64 implements xf9, dpc, oe6, fq5, sd1, bq5, qj9, yz7, bk4, w58, v22, kh9, u6d, q2c, u39 {
    public Object a;

    public w64(byte b) {
        switch (b) {
            case 10:
                this.a = new v68(10);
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
                this.a = new sv4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static te6 j0(Looper looper, Object obj, String str) {
        n7f.i(obj, "Listener must not be null");
        n7f.i(looper, "Looper must not be null");
        return new te6(looper, obj, str);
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
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null) {
            iibVar.Z = f;
            iibVar.j = true;
            xpc xpcVar = mv8Var.e;
            if (xpcVar != null && xpcVar.U() != -9223372036854775807L) {
                mv8Var.m(f * ((float) mv8Var.e.U()));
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
        u98 u98Var = (u98) this.a;
        if (u98Var.getParentActivity() != null && (b32Var = u98Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    u98Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = u98Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = u98Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    wu6 wu6Var = (wu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = wu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = wu6Var.I;
                    }
                    arrayList.add(obj);
                    wu6Var.e();
                }
                u98Var.K1(arrayList);
            }
        }
    }

    @Override
    public final long D() {
        return ((bl8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void F(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.s0 = f;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override
    public final void G(boolean z) {
        mv8 mv8Var = (mv8) this.a;
        if (mv8Var.i()) {
            mv8Var.F.getClass();
        }
        mv8Var.x(-4, z);
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(i6dVar.a);
        canvas.save();
        canvas.concat(i6dVar.c);
        canvas.drawBitmap(i6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void I(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null && (arrayList = iibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((iib) mv8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final FrameLayout J() {
        return (bl8) this.a;
    }

    @Override
    public final long K() {
        return ((bl8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void K1(float f) {
        dlb dlbVar = (dlb) this.a;
        tf8.e(dlbVar.g1).k(String.valueOf(e21.a.indexOf(dlbVar.p0.getCurrentBrush())), f);
        pqb pqbVar = dlbVar.b1;
        pqbVar.c = f;
        dlbVar.y0(pqbVar, null, false);
    }

    @Override
    public final void L(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.P = f;
        mv8Var.b();
    }

    @Override
    public final void M0() {
        bm.w1(((u98) this.a).fragmentView.findFocus());
    }

    @Override
    public final int N(int i) {
        return 0;
    }

    @Override
    public final void O(ck4 ck4Var, boolean z) {
        rs1 rs1Var = ((pt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(ck4Var.a);
        }
    }

    @Override
    public final void P(long j) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.r0 = j;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override
    public final void Q(boolean z) {
        qy9 qy9Var;
        zlb zlbVar = ((olb) ((mv8) this.a)).D0;
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            qy9 qy9Var2 = null;
            if (!z) {
                if (dlbVar.getSelectedEntity() instanceof qy9) {
                    zlbVar.w1.x0(null, true);
                }
            } else if (!(dlbVar.getSelectedEntity() instanceof qy9)) {
                p58 p58Var = zlbVar.w1.s0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < p58Var.getChildCount()) {
                        View childAt = p58Var.getChildAt(i2);
                        if (childAt instanceof qy9) {
                            qy9Var = (qy9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        qy9Var = null;
                        break;
                    }
                }
                if (qy9Var != null) {
                    dlb dlbVar2 = zlbVar.w1;
                    p58 p58Var2 = dlbVar2.s0;
                    while (true) {
                        if (i >= p58Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = p58Var2.getChildAt(i);
                        if (childAt2 instanceof qy9) {
                            qy9Var2 = (qy9) childAt2;
                            break;
                        }
                        i++;
                    }
                    dlbVar2.x0(qy9Var2, true);
                }
            }
        }
    }

    @Override
    public final void R(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null && (arrayList = iibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((iib) mv8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void S(View view, boolean z) {
        if (z == ((ci8) this.a).Y && (view instanceof wg8)) {
            wg8 wg8Var = (wg8) view;
            wg8Var.y.d(wg8Var);
        }
    }

    @Override
    public final long T() {
        return ((bl8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void U(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.F = f;
        iibVar.j = true;
        mv8Var.w(true);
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
        ((bl8) this.a).U(yd1Var);
    }

    @Override
    public final void X(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.E = f;
        iibVar.j = true;
        mv8Var.w(true);
    }

    @Override
    public final void Y() {
        al8 al8Var = (al8) this.a;
        al8Var.b.a.i();
        al8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = al8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void Z(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null && (arrayList = iibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((iib) mv8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void a0(float f) {
        iib iibVar = ((mv8) this.a).d;
        if (iibVar == null) {
            return;
        }
        iibVar.a0 = f;
        iibVar.j = true;
    }

    @Override
    public final boolean b() {
        return !((pt7) this.a).N;
    }

    @Override
    public final void b0() {
        ((mv8) this.a).p(null);
    }

    @Override
    public final void c(int i) {
        wn2 wn2Var = ((mv8) this.a).F;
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
        ci8 ci8Var = (ci8) this.a;
        lu6 lu6Var = ci8Var.K;
        if (lu6Var != null) {
            obj = Integer.valueOf(((wu6) lu6Var.e.get(i)).C);
        } else {
            obj = ((av6) ci8Var.f.get(i)).B;
        }
        return ci8Var.b.containsKey(obj);
    }

    @Override
    public final void d() {
        ((pt7) this.a).w();
    }

    @Override
    public final void d0(long j) {
        r94 r94Var;
        PhotoViewer photoViewer = ((bl8) this.a).U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar != null && (r94Var = xpcVar.d) != null && r94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void e() {
        ((zk4) this.a).j0.finish();
    }

    @Override
    public final void e0(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.t0 = f;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override
    public final void e2(int i, int i2) {
        ((b15) this.a).r1.n(i + 1, i2, null);
    }

    @Override
    public final boolean f(ek4 ek4Var) {
        return false;
    }

    @Override
    public final void f0(int i, long j) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null && (arrayList = iibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((iib) mv8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final boolean mo0g(float f, float f2, int i, View view) {
        zk4 zk4Var = (zk4) this.a;
        if (view instanceof loa) {
            zk4Var.f(((loa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof ooa) {
            zk4Var.f(((ooa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof hoa) {
            zk4Var.f(((hoa) view).getMessage(), view, 0);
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
        ((bl8) this.a).m0(h74Var);
    }

    @Override
    public final float get() {
        dlb dlbVar = (dlb) this.a;
        e21 currentBrush = dlbVar.p0.getCurrentBrush();
        int i = dlbVar.g1;
        if (currentBrush == null) {
            return tf8.e(i).i;
        }
        return tf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final void h(float f) {
        ((zk4) this.a).j0.h(f);
    }

    @Override
    public final void h0() {
        ((al8) this.a).x.setViewHidden(true);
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
        d36 d36Var = (d36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(d36.e(entry.getKey()));
            sb.append("=");
            sb.append(d36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) d36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(d36.e(entry2.getKey()));
                sb.append("=");
                sb.append(d36.e(entry2.getValue()));
            }
        }
    }

    @Override
    public final void invalidate() {
        ((up4) this.a).o.invalidate();
    }

    @Override
    public final void j(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.u0 = f;
        iibVar.j = true;
        mv8Var.b();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void k0(long j) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.D = j;
        iibVar.j = true;
        mv8Var.w(true);
    }

    @Override
    public final void l(boolean z) {
        bl8 bl8Var = (bl8) this.a;
        PhotoViewer photoViewer = bl8Var.U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar != null) {
            if (z) {
                if (xpcVar.c0()) {
                    bl8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (bl8Var.T1) {
                bl8Var.T1 = false;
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
        ((b15) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final void m(boolean z) {
        ci8 ci8Var = (ci8) this.a;
        ci8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            ci8.b0(ci8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        ci8Var.L.i1(true);
    }

    public final void m0() {
        ((gt4) this.a).d.R();
    }

    @Override
    public final void n(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.G = f;
        iibVar.j = true;
        mv8Var.b();
    }

    public final void n0(g27 g27Var, l17 l17Var, ArrayList arrayList) {
        y55 y55Var = (y55) this.a;
        if (g27Var == y55Var.y && l17Var != null) {
            o27 o27Var = y55Var.x.a;
            String d = l17Var.d();
            p27 p27Var = new p27(o27Var, d, y55Var.b(o27Var, d), false);
            p27Var.i(l17Var);
            if (y55Var.d != p27Var) {
                y55Var.h(y55Var, p27Var, y55Var.y, 3, y55Var.x, arrayList);
                y55Var.x = null;
                y55Var.y = null;
            }
        } else if (g27Var == y55Var.e) {
            if (l17Var != null) {
                y55Var.n(y55Var.d, l17Var);
            }
            y55Var.d.n(arrayList);
        }
    }

    @Override
    public final FrameLayout o() {
        return ((bl8) this.a).U1.f0;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ek6) this.a).m(location);
    }

    @Override
    public final void p(long j, boolean z) {
        mv8 mv8Var = (mv8) this.a;
        if (!z) {
            mv8Var.m(j);
            return;
        }
        xpc xpcVar = mv8Var.e;
        if (xpcVar != null) {
            xpcVar.p0(j, true);
        } else if (mv8Var.i()) {
            mv8Var.F.m(j, true);
        } else {
            xpc xpcVar2 = mv8Var.E;
            if (xpcVar2 != null) {
                xpcVar2.p0(j, false);
            }
        }
    }

    public final defpackage.nm7 p0(defpackage.yd3 r17, defpackage.gs5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w64.p0(yd3, gs5, int):nm7");
    }

    @Override
    public final cyb q() {
        return ((bl8) this.a).r1;
    }

    @Override
    public final void q0(int i, int i2) {
        ((b15) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final yd1 r() {
        return ((bl8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        ed7 ed7Var = (ed7) this.a;
        xw5 I0 = bm.I0(rddVar, false);
        ed7Var.d = I0;
        ed7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        ed7Var.F.requestLayout();
        return rdd.b;
    }

    @Override
    public final void s() {
        al8 al8Var = (al8) this.a;
        al8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new vf6(al8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final boolean t(int i) {
        if (((ci8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final void t0(String str, zb9 zb9Var) {
        Rating rating;
        float f = zb9Var.b;
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = zb9Var.c;
        if (rating2 == null) {
            boolean b = zb9Var.b();
            int i = zb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        zb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        zb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, zb9Var.a());
                        zb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && zb9Var.b()) ? -1.0f : -1.0f);
                        zb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            zb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    public final void w0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 2);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override
    public final yd1 x() {
        g56 g56Var = ((bl8) this.a).A0;
        for (int i = 0; i < g56Var.getChildCount(); i++) {
            if (g56Var.getChildAt(i) instanceof yd1) {
                return (yd1) g56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 3);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override
    public final void y() {
        mv8 mv8Var = (mv8) this.a;
        mv8Var.s(null, null, true);
        zlb zlbVar = ((olb) mv8Var).D0;
        olb olbVar = zlbVar.Y0;
        if (olbVar != null) {
            olbVar.s(null, null, true);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            dlbVar.h0();
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            plbVar.setHasRoundVideo(false);
        }
        iib iibVar = zlbVar.L1;
        if (iibVar != null) {
            File file = iibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                iibVar = zlbVar.L1;
                iibVar.o0 = null;
            }
            if (iibVar.p0 != null) {
                try {
                    new File(zlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                zlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 1);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((b15) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(bp5 bp5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((x9d) this.a).c) {
            }
            throw new i28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), bp5Var);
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
