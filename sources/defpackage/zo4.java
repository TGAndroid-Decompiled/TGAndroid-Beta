package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class zo4 implements fo9, xje, xv5, rwa, mo8, ie9, j45, ky6, uga, nda, uyb, no4, ud8, n42, sp9, y2f, ple {
    public final byte a;
    public Object b;

    public zo4(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = t06.p();
                return;
            case 20:
                this.b = new te8();
                return;
            case 28:
                this.b = new Paint(2);
                return;
            default:
                this.b = new t05(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static zo4 D(Object obj) {
        if (obj != null) {
            return new zo4(obj, (byte) 10);
        }
        yaf.i("instance cannot be null");
        return null;
    }

    @Override
    public final void A() {
        jt1 jt1Var = (jt1) this.b;
        View view = jt1Var.a;
        if (view != null) {
            view.setPressed(false);
            jt1Var.a.setSelected(false);
        }
        View view2 = jt1Var.n;
        if (view2 != null && !jt1Var.d) {
            view2.callOnClick();
            jt1Var.d = true;
        }
    }

    @Override
    public final boolean B(int i) {
        Object obj;
        bq8 bq8Var = (bq8) this.b;
        j17 j17Var = bq8Var.N;
        if (j17Var != null) {
            obj = Integer.valueOf(((t17) j17Var.e.get(i)).C);
        } else {
            obj = ((x17) bq8Var.f.get(i)).B;
        }
        return bq8Var.b.containsKey(obj);
    }

    public final i77 C() {
        i77 i77Var = (i77) this.b;
        if (i77Var.a != null) {
            if (!Double.isNaN(i77Var.d) && i77Var.d < 0.0d) {
                po6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(i77Var.e)) {
                if (!Double.isNaN(i77Var.f) && i77Var.f >= 0.0d) {
                    return i77Var;
                }
                po6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                po6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        po6.j("media cannot be null.");
        return null;
    }

    public final android.view.ViewGroup E(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo4.E(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final fv6 F() {
        return null;
    }

    public final zo4 G(cw5 cw5Var) {
        lc6 lc6Var = (lc6) this.b;
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        lc6Var.getClass();
        double d = lc6Var.b;
        double d2 = latLng.a;
        lc6Var.b = Math.min(d, d2);
        lc6Var.c = Math.max(lc6Var.c, d2);
        boolean isNaN = Double.isNaN(lc6Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            lc6Var.d = d3;
            lc6Var.e = d3;
            return this;
        }
        double d4 = lc6Var.d;
        double d5 = lc6Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                lc6Var.d = d3;
                return this;
            }
            lc6Var.e = d3;
        }
        return this;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var;
        rh8 rh8Var = (rh8) this.b;
        if (rh8Var.getParentActivity() != null && (t42Var = rh8Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    t42Var.V(true);
                } else {
                    t42Var.X(i);
                    rh8Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = rh8Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = rh8Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    t17 t17Var = (t17) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = t17Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = t17Var.I;
                    }
                    arrayList.add(obj);
                    t17Var.e();
                }
                rh8Var.R1(arrayList);
            }
        }
    }

    public final void K() {
        ((ay4) this.b).d.R();
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void L(ArrayList arrayList) {
        ue7 ue7Var = (ue7) this.b;
        String str = ue7Var.d0;
        if (str != null) {
            ue7Var.U(str, ue7Var.g0, ue7Var.h0, ue7Var.f0, ue7Var.e0);
        }
    }

    @Override
    public final void N1(float f) {
        qub qubVar = (qub) this.b;
        rn8.e(qubVar.l1).k(String.valueOf(p31.a.indexOf(qubVar.s0.getCurrentBrush())), f);
        l0c l0cVar = qubVar.g1;
        l0cVar.c = f;
        qubVar.y0(l0cVar, null, false);
    }

    @Override
    public final boolean b() {
        return !((y08) this.b).Q;
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((g15) this.b).apply(obj2);
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        op4 op4Var = (op4) this.b;
        if (view instanceof rxa) {
            op4Var.f(((rxa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof uxa) {
            op4Var.f(((uxa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof nxa) {
            op4Var.f(((nxa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof l13) {
            op4Var.f(((l13) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof vl3) {
                if (!op4Var.s0.z()) {
                    vl3 vl3Var = (vl3) view;
                    if (vl3Var.W(f)) {
                        op4Var.m0.D(vl3Var);
                        return true;
                    }
                }
                op4Var.f(((vl3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void e(boolean z) {
        bq8 bq8Var = (bq8) this.b;
        bq8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            bq8.i0(bq8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        bq8Var.O.j1(true);
    }

    @Override
    public final void f() {
        ((y08) this.b).x();
    }

    @Override
    public final void g() {
        ((op4) this.b).m0.finish();
    }

    @Override
    public final float get() {
        qub qubVar = (qub) this.b;
        p31 currentBrush = qubVar.s0.getCurrentBrush();
        int i = qubVar.l1;
        if (currentBrush == null) {
            return rn8.e(i).i;
        }
        return rn8.e(i).f(String.valueOf(p31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        kb3 kb3Var = (kb3) this.b;
        sb.append((Object) kb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) kb3Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(ArrayList arrayList) {
        ((e06) this.b).e(arrayList, false);
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final boolean i(qo4 qo4Var) {
        return false;
    }

    @Override
    public final void invalidate() {
        ((mu4) this.b).p.invalidate();
    }

    @Override
    public final void j(float f) {
        ((op4) this.b).m0.l(f);
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(m2fVar.a);
        canvas.save();
        canvas.concat(m2fVar.c);
        canvas.drawBitmap(m2fVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void k(int i) {
        ((ue7) this.b).f();
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean m(int i) {
        if (((bq8) this.b).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0() {
        an.x1(((rh8) this.b).fragmentView.findFocus());
    }

    @Override
    public final void o(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo4.o(boolean, float):void");
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        jt1 jt1Var = (jt1) this.b;
        View view = jt1Var.a;
        if (view != null) {
            view.setPressed(true);
            jt1Var.a.setSelected(true);
            jt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        jt1 jt1Var = (jt1) this.b;
        rx1 rx1Var = jt1Var.x;
        if (jt1Var.a != null) {
            rx1Var.p9 = xf0.b(rx1Var, jt1Var.w, rx1Var.q6, rx1Var.c(), rx1Var.Na);
            o8 o8Var = rx1Var.p9;
            if (o8Var != null) {
                jt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(jt1Var, (byte) 3));
                rx1Var.E0.I0();
                rx1Var.G0.R = false;
                ImageView imageView = jt1Var.w;
                rx1Var.ac(imageView);
                if (imageView != rx1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                rx1Var.F6(false, z, 0.3f);
                rx1Var.P7(false);
                bv1 bv1Var = rx1Var.S3;
                if (bv1Var != null) {
                    bv1Var.d(1, true);
                }
                UndoView undoView = rx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null && eu1Var.getEditField() != null) {
                    rx1Var.e0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        jt1 jt1Var = (jt1) this.b;
        if (!jt1Var.e && (view = jt1Var.a) != null) {
            view.callOnClick();
            jt1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        n39 n39Var = (n39) this.b;
        m39 m39Var = n39Var.P;
        an.r(m39Var);
        rle rleVar = n39Var.H;
        if (rleVar != null && rleVar.c0()) {
            an.h3(m39Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((n39) this.b).h();
    }

    @Override
    public final jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    @Override
    public final int r(int i) {
        return 0;
    }

    @Override
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final boolean s0() {
        if (an.H3()) {
            ((pl5) this.b).Y0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void t(oo4 oo4Var, boolean z) {
        zt1 zt1Var = ((y08) this.b).x;
        if (zt1Var != null) {
            zt1Var.E(oo4Var.a);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                rwb rwbVar = rwb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        boolean z;
        f93 a;
        boolean z2;
        te8 te8Var = (te8) this.b;
        te8Var.L(i2 + i, bArr);
        te8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (te8Var.a() > 0) {
            if (te8Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            i4h.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = te8Var.m() - 8;
            if (te8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                e93 e93Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4h.e("Incomplete vtt cue box header found.", z2);
                    int m2 = te8Var.m();
                    int m3 = te8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = te8Var.a;
                    int i4 = te8Var.b;
                    String str = ghe.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    te8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        y6f y6fVar = new y6f();
                        z6f.e(str2, y6fVar);
                        e93Var = y6fVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = z6f.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (e93Var != null) {
                    e93Var.a = charSequence;
                    e93Var.b = null;
                    a = e93Var.a();
                } else {
                    Pattern pattern = z6f.a;
                    y6f y6fVar2 = new y6f();
                    y6fVar2.c = charSequence;
                    a = y6fVar2.a().a();
                }
                arrayList.add(a);
            } else {
                te8Var.O(m);
            }
        }
        fy2Var.accept(new i93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void v(View view, boolean z) {
        if (z == ((bq8) this.b).b0 && (view instanceof uo8)) {
            uo8 uo8Var = (uo8) view;
            uo8Var.y.c(uo8Var);
        }
    }

    @Override
    public final int w() {
        return 2;
    }

    @Override
    public final void x0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((e06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final jc5 y() {
        lc6 lc6Var = (lc6) this.b;
        g4h.j("no included points", !Double.isNaN(lc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(lc6Var.b, lc6Var.d), new LatLng(lc6Var.c, lc6Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void n(int i) {
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final Object mo11get() {
        return this.b;
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override
    public final void q(int i, int i2) {
    }

    public zo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zo4(MediaInfo mediaInfo) {
        this.a = (byte) 18;
        i77 i77Var = new i77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = i77Var;
        } else {
            po6.j("media cannot be null.");
            throw null;
        }
    }

    public zo4(JSONObject jSONObject) {
        this.a = (byte) 18;
        this.b = new i77(jSONObject);
    }

    public zo4(byte b, boolean z) {
        this.a = b;
    }

    public zo4(Context context, sa7 sa7Var) {
        this.a = (byte) 17;
        ra7 ra7Var = ((ia7) sa7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new d27(context, ra7Var);
        } else {
            this.b = new d27(context, ra7Var);
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
