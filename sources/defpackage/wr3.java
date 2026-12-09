package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class wr3 implements e59, fj4, vy7, br4, t9, hga, sy4, pq6, q6a, o3a, fnb, vb1, j39, bm8, j63, dh8, jnc {
    public final byte a;
    public final Object b;

    public wr3(Context context, i37 i37Var) {
        this.a = (byte) 19;
        h37 h37Var = ((y27) i37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new ru6(context, h37Var);
        } else {
            this.b = new ru6(context, h37Var);
        }
    }

    public final void A() {
        in5[] in5VarArr;
        in5[] in5VarArr2;
        jm5 jm5Var = (jm5) this.b;
        int i = jm5Var.I - 1;
        jm5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (in5 in5Var : jm5Var.K) {
            in5Var.f();
            i2 += in5Var.Z.a;
        }
        fac[] facVarArr = new fac[i2];
        int i3 = 0;
        for (in5 in5Var2 : jm5Var.K) {
            in5Var2.f();
            int i4 = in5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                in5Var2.f();
                facVarArr[i3] = in5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        jm5Var.J = new gac(facVarArr);
        jm5Var.H.a(jm5Var);
    }

    @Override
    public final void B(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr3.B(java.lang.Object):void");
    }

    @Override
    public final void C(String str) {
        String c = v11.c(str);
        if (!TextUtils.isEmpty(c)) {
            xi7.s1(((sr7) this.b).a).a2().a(c, null, new jn0((byte) 19));
        } else {
            bm.f3(new lm6((byte) 7));
        }
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final void F0() {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            PhotoViewer photoViewer = ((pi8) dg8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final void X() {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            ((pi8) dg8Var).a.f0.invalidate();
        }
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        k77 k77Var = (k77) this.b;
        String str = k77Var.a0;
        if (str != null) {
            k77Var.U(str, k77Var.d0, k77Var.e0, k77Var.c0, k77Var.b0);
        }
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final void b(pa7 pa7Var) {
        ((qkb) ((ie8) this.b).q1).f(true);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((pv4) this.b).apply(obj2);
    }

    @Override
    public final String c0() {
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final ByteBuffer d() {
        ju6 ju6Var = (ju6) this.b;
        ju6Var.p.c();
        return (ByteBuffer) ju6Var.p.f;
    }

    @Override
    public final void e() {
        mh8 mh8Var = (mh8) this.b;
        mh8Var.a.c0();
        mh8Var.b.c0();
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Object mo9get() {
        return new h74((g59) ((bw5) this.b).a);
    }

    @Override
    public final float getBlurAngle() {
        return ((ju6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((ju6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((ju6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((ju6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((ju6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        w83 w83Var = (w83) this.b;
        sb.append((Object) w83Var.a.getText());
        sb.append(" ");
        sb.append((Object) w83Var.b.getText());
        return sb.toString();
    }

    @Override
    public final float getContrastValue() {
        return k10.B(((ju6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((ju6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((ju6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((ju6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((ju6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return k10.z(((ju6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((ju6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return k10.z(((ju6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return k10.B(((ju6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((ju6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((ju6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((ju6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((ju6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((ju6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((ju6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((ju6) this.b).e / 100.0f;
    }

    @Override
    public final vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    @Override
    public final void i() {
        bs1 bs1Var = (bs1) this.b;
        View view = bs1Var.a;
        if (view != null) {
            view.setPressed(false);
            bs1Var.a.setSelected(false);
        }
        View view2 = bs1Var.n;
        if (view2 != null && !bs1Var.d) {
            view2.callOnClick();
            bs1Var.d = true;
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final TextureView j() {
        return null;
    }

    @Override
    public final void j0(boolean z) {
        ((eg8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void k() {
        ((hx7) this.b).a();
    }

    @Override
    public final void l(pa7 pa7Var) {
        ((qkb) ((ie8) this.b).q1).f(false);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        boolean z;
        v63 a;
        boolean z2;
        z58 z58Var = (z58) this.b;
        z58Var.L(i2 + i, bArr);
        z58Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (z58Var.a() > 0) {
            if (z58Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            p5f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = z58Var.m() - 8;
            if (z58Var.m() == 1987343459) {
                CharSequence charSequence = null;
                u63 u63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p5f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = z58Var.m();
                    int m3 = z58Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = z58Var.a;
                    int i4 = z58Var.b;
                    String str = wkc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    z58Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        x8d x8dVar = new x8d();
                        y8d.e(str2, x8dVar);
                        u63Var = x8dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = y8d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (u63Var != null) {
                    u63Var.a = charSequence;
                    u63Var.b = null;
                    a = u63Var.a();
                } else {
                    Pattern pattern = y8d.a;
                    x8d x8dVar2 = new x8d();
                    x8dVar2.c = charSequence;
                    a = x8dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                z58Var.O(m);
            }
        }
        uv2Var.accept(new y63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr3.n(boolean, float):void");
    }

    @Override
    public final void o(iga igaVar) {
        in5 in5Var = (in5) igaVar;
        jm5 jm5Var = (jm5) this.b;
        jm5Var.H.o(jm5Var);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        bs1 bs1Var = (bs1) this.b;
        View view = bs1Var.a;
        if (view != null) {
            view.setPressed(true);
            bs1Var.a.setSelected(true);
            bs1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        bs1 bs1Var = (bs1) this.b;
        kw1 kw1Var = bs1Var.x;
        if (bs1Var.a != null) {
            kw1Var.i9 = ne0.b(kw1Var, bs1Var.w, kw1Var.l6, kw1Var.c(), kw1Var.Da);
            o8 o8Var = kw1Var.i9;
            if (o8Var != null) {
                bs1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(bs1Var, (byte) 3));
                kw1Var.A0.G0();
                kw1Var.C0.R = false;
                ImageView imageView = bs1Var.w;
                kw1Var.Ob(imageView);
                if (imageView != kw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                kw1Var.y6(false, z, 0.3f);
                kw1Var.G7(false);
                vt1 vt1Var = kw1Var.O3;
                if (vt1Var != null) {
                    vt1Var.d(1, true);
                }
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && ys1Var.getEditField() != null) {
                    kw1Var.a0.getEditField().setAllowDrawCursor(false);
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
        bs1 bs1Var = (bs1) this.b;
        if (!bs1Var.e && (view = bs1Var.a) != null) {
            view.callOnClick();
            bs1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        ((k77) this.b).f();
    }

    @Override
    public final void q(Object obj) {
        s9 s9Var = (s9) obj;
        ut4 ut4Var = (ut4) this.b;
        qt4 qt4Var = (qt4) ut4Var.F.pollLast();
        if (qt4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = qt4Var.a;
        int i = qt4Var.b;
        qs4 x = ut4Var.c.x(str);
        if (x == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        x.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final boolean s() {
        return !((ju6) this.b).p.r();
    }

    public final xz6 t() {
        xz6 xz6Var = (xz6) this.b;
        if (xz6Var.a != null) {
            if (!Double.isNaN(xz6Var.d) && xz6Var.d < 0.0d) {
                jh6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(xz6Var.e)) {
                if (!Double.isNaN(xz6Var.f) && xz6Var.f >= 0.0d) {
                    return xz6Var;
                }
                jh6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                jh6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        jh6.j("media cannot be null.");
        return null;
    }

    @Override
    public final void u(String str) {
        ((mh8) this.b).m0(str);
    }

    public final String v(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            l26 l26Var = (l26) this.b;
            r26 r26Var = new r26(stringWriter, l26Var.a, l26Var.b, l26Var.c, l26Var.d);
            r26Var.h(obj);
            r26Var.j();
            r26Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final Cursor x(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final ClipDescription y() {
        return ((vv5) this.b).getDescription();
    }

    public final StringBuilder z() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof w58) {
            StringBuilder sb = ((w58) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void z0(boolean z) {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            ((pi8) dg8Var).b(z);
        }
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void f(px7 px7Var) {
    }

    @Override
    public final void w0(eo7 eo7Var) {
    }

    public wr3(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        xz6 xz6Var = new xz6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = xz6Var;
        } else {
            jh6.j("media cannot be null.");
            throw null;
        }
    }

    public wr3(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new xz6(jSONObject);
    }

    public wr3() {
        this.a = (byte) 22;
        this.b = new z58();
    }

    public wr3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public wr3(EditText editText) {
        this.a = (byte) 1;
        this.b = new i37(editText, (byte) 23);
    }

    public wr3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 11;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new uv5(uri, clipDescription, uri2);
        } else {
            this.b = new xo3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public wr3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public wr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
