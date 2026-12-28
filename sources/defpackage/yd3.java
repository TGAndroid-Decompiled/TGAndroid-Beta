package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yd3 implements pz7, oq3, um8, bf9, z6a, ks4, s9, gq5, ug5, qe6, dg8, l59, rc6, f74, cq5, a68, x50 {
    public final byte a;
    public Object b;

    public yd3() {
        this.a = (byte) 23;
        this.b = Collections.newSetFromMap(new WeakHashMap());
    }

    public static void m0(bl2 bl2Var, hka hkaVar) {
        String str = hkaVar.a;
        if (str != null) {
            bl2Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        bl2Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        bl2Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        bl2Var.A("Accept", "application/json");
        bl2Var.A("X-CRASHLYTICS-DEVICE-MODEL", hkaVar.b);
        String str2 = hkaVar.c;
        if (str2 != null) {
            bl2Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = hkaVar.d;
        if (str3 != null) {
            bl2Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = hkaVar.e.c().a;
        if (str4 != null) {
            bl2Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static yd3 p0(Object obj) {
        if (obj != null) {
            return new yd3(obj, (byte) 19);
        }
        i1g.h("instance cannot be null");
        return null;
    }

    public static ve6 s0(Looper looper, Object obj, String str) {
        dvh.i(obj, "Listener must not be null");
        dvh.i(looper, "Looper must not be null");
        return new ve6(looper, obj, str);
    }

    public static HashMap u0(hka hkaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", hkaVar.h);
        hashMap.put("display_version", hkaVar.g);
        hashMap.put("source", Integer.toString(hkaVar.i));
        String str = hkaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override
    public final void A() {
        ((rk8) this.b).n0(null, true);
    }

    public final void A0() {
        afe afeVar = (afe) this.b;
        afeVar.getClass();
        try {
            nig nigVar = (nig) afeVar.b;
            Parcel R = nigVar.R();
            int i = yig.a;
            R.writeInt(0);
            nigVar.V(R, 3);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    public final void B0() {
        afe afeVar = (afe) this.b;
        afeVar.getClass();
        try {
            nig nigVar = (nig) afeVar.b;
            Parcel R = nigVar.R();
            int i = yig.a;
            R.writeInt(0);
            nigVar.V(R, 1);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final void C0(long j, int i, long j2) {
        v37 v37Var = ((ft6) this.b).e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new n50(v37Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final View G() {
        return ((gz3) this.b).M1;
    }

    @Override
    public final void G0(Object obj) {
        switch (this.a) {
            case 2:
                da6 da6Var = (da6) obj;
                cj3 cj3Var = (cj3) this.b;
                if (da6Var != null && cj3Var.v0) {
                    fn4.e(cj3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    return;
                }
                return;
            default:
                CharSequence charSequence = (CharSequence) obj;
                vm4 vm4Var = (vm4) this.b;
                Handler handler = vm4Var.E0;
                qu3 qu3Var = vm4Var.F0;
                handler.removeCallbacks(qu3Var);
                TextView textView = vm4Var.K0;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                handler.postDelayed(qu3Var, 2000L);
                return;
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final void K0(float f) {
        qk8 qk8Var = (qk8) this.b;
        nf8.e(qk8Var.a).k("-1", f);
        qk8Var.e.setBrushSize(f);
    }

    @Override
    public final int L() {
        return ((gz3) this.b).N1;
    }

    @Override
    public final void M(g8h g8hVar) {
        v37 v37Var = ((ft6) this.b).e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new o50(v37Var, g8hVar, (byte) 1));
        }
    }

    @Override
    public final Cursor O(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override
    public final void O0(int i, int i2) {
        ((of9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void R() {
        ((ft6) this.b).u();
    }

    @Override
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        gz3 gz3Var = (gz3) this.b;
        gz3Var.L1 = null;
        gz3Var.A0();
    }

    @Override
    public final void V(Exception exc) {
        cdg.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        v37 v37Var = ((ft6) this.b).e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new l50(v37Var, exc, (byte) 1));
        }
    }

    @Override
    public final void W(int i, int i2) {
        ((of9) this.b).p(i, i2);
    }

    @Override
    public final void Y() {
        ((gz3) this.b).B0();
    }

    @Override
    public final int Z() {
        return ((gz3) this.b).O1;
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final void b() {
        awf awfVar = ((gz3) this.b).l1;
        if (awfVar != null && awfVar.x) {
            awfVar.a.f0();
            awfVar.n();
            awfVar.j0.d(true, true);
        }
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    @Override
    public final void c(int i) {
        dp6 dp6Var;
        ft6 ft6Var = (ft6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (dp6Var = ft6Var.g1) != null) {
            dp6Var.d(i);
        }
        v37 v37Var = ft6Var.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new xe(v37Var, i, (byte) 5));
        }
    }

    @Override
    public final void c0() {
        ((ft6) this.b).o1 = true;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        ul4 ul4Var = (ul4) this.b;
        if (view instanceof hna) {
            ul4Var.f(((hna) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof kna) {
            ul4Var.f(((kna) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof dna) {
            ul4Var.f(((dna) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof qy2) {
            ul4Var.f(((qy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof xi3) {
                if (!ul4Var.s0.q()) {
                    xi3 xi3Var = (xi3) view;
                    if (xi3Var.Y(f)) {
                        ul4Var.m0.B(xi3Var);
                        return true;
                    }
                }
                ul4Var.f(((xi3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void e0(g8h g8hVar) {
        v37 v37Var = ((ft6) this.b).e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new o50(v37Var, g8hVar, (byte) 0));
        }
    }

    @Override
    public final void f(int i, int i2) {
        ((of9) this.b).j(i, i2);
    }

    @Override
    public final n74 f0() {
        return ((rk8) this.b).w0;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float get() {
        qk8 qk8Var = (qk8) this.b;
        n21 currentBrush = qk8Var.e.getCurrentBrush();
        int i = qk8Var.a;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        bq4 bq4Var = (bq4) this.b;
        float f = bq4Var.b;
        return String.valueOf(Math.round((bq4Var.a.getProgress() * (bq4Var.c - f)) + f));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        v37 v37Var = ((ft6) this.b).e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new a6f(v37Var, z, (byte) 3));
        }
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final void j() {
        ((ul4) this.b).m0.finish();
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void m(ArrayList arrayList) {
        ((ou5) this.b).e(arrayList, false);
    }

    @Override
    public final void n(long j) {
        ft6 ft6Var = (ft6) this.b;
        ft6Var.r1 = true;
        v37 v37Var = ft6Var.e1;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new tu(v37Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(xzb xzbVar, TLObject tLObject) {
        i75 i75Var = ((vz5) this.b).a.c.c2;
        if (i75Var != null) {
            ?? tLObject2 = new TLObject();
            ?? tLObject3 = new TLObject();
            tLObject3.new_invite = xzbVar;
            tLObject3.prev_invite = xzbVar;
            tLObject2.action = tLObject3;
            tLObject2.date = (int) (System.currentTimeMillis() / 1000);
            jh1 jh1Var = (jh1) i75Var.b;
            tLObject2.user_id = b6f.h(jh1Var.getAccountInstance().a).n;
            if (new xa7(jh1.J0(jh1Var), (dsb) tLObject2, jh1Var.s0, jh1Var.r0, jh1Var.f, jh1Var.X, true).U != ub2.y) {
                jh1Var.W0();
                jh1Var.I.f();
                jh1Var.g1();
            }
        }
    }

    @Override
    public final void o(boolean z, float f) {
        bq4 bq4Var = (bq4) this.b;
        float f2 = bq4Var.b;
        float z2 = rh4.z(bq4Var.c, f2, f, f2);
        bq4Var.d = z2;
        if (z) {
            ep epVar = bq4Var.e;
            epVar.getClass();
            epVar.c(null, z2);
        }
        bq4Var.invalidate();
    }

    @Override
    public final void o0() {
        ia4 ia4Var = ((ft6) this.b).b0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ek6) this.b).m(location);
    }

    @Override
    public final void p(float f) {
        ((ul4) this.b).m0.e(f);
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void q0(int i, int i2) {
        ((of9) this.b).q(i, i2);
    }

    @Override
    public final void r0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((ou5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t() {
        ((ft6) this.b).q1 = true;
    }

    public final String t0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            r36 r36Var = (r36) this.b;
            x36 x36Var = new x36(stringWriter, r36Var.a, r36Var.b, r36Var.c, r36Var.d);
            x36Var.h(obj);
            x36Var.j();
            x36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final String toString() {
        switch (this.a) {
            case 29:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        gz3 gz3Var = (gz3) this.b;
        if (gz3Var.M1 == gz3Var.k1 && gz3Var.w1 && "inapp".equals((String) gj7.w1(gz3Var.a).r4.Y0.g)) {
            return false;
        }
        return true;
    }

    @Override
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        bv4 bv4Var = (bv4) this.b;
        xu4 xu4Var = (xu4) bv4Var.F.pollFirst();
        if (xu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xu4Var.a;
        int i = xu4Var.b;
        zt4 n = bv4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, r9Var.a, r9Var.b);
    }

    public final JSONObject v0(cp5 cp5Var) {
        String str = (String) this.b;
        int i = cp5Var.b;
        k1i k1iVar = k1i.d;
        k1iVar.j("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (k1iVar.f(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = cp5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            k1iVar.k("Failed to parse settings JSON from ".concat(str), e);
            k1iVar.k("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final void w() {
        ia4 ia4Var = ((ft6) this.b).b0;
        if (ia4Var != null) {
            ia4Var.a.m0 = true;
        }
    }

    public final void w0(e27 e27Var, j17 j17Var, ArrayList arrayList) {
        m75 m75Var = (m75) this.b;
        if (e27Var == m75Var.y && j17Var != null) {
            n27 n27Var = m75Var.x.a;
            String d = j17Var.d();
            o27 o27Var = new o27(n27Var, d, m75Var.b(n27Var, d), false);
            o27Var.i(j17Var);
            if (m75Var.d != o27Var) {
                m75Var.h(m75Var, o27Var, m75Var.y, 3, m75Var.x, arrayList);
                m75Var.x = null;
                m75Var.y = null;
            }
        } else if (e27Var == m75Var.e) {
            if (j17Var != null) {
                m75Var.n(m75Var.d, j17Var);
            }
            m75Var.d.n(arrayList);
        }
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    public final boolean x0(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd3.x0(android.view.MotionEvent):boolean");
    }

    public final void y0(GroupCallMessage groupCallMessage) {
        mg5 mg5Var = (mg5) this.b;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if ((R instanceof ProfileActivity) && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            mg5Var.dismiss();
            return;
        }
        int B0 = mg5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z = true;
        if (groupCallMessage.fromId == b6f.h(mg5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z = false;
        }
        R.presentFragment(profileActivity, false, z);
        mg5Var.dismiss();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        afe afeVar = (afe) this.b;
        afeVar.getClass();
        try {
            nig nigVar = (nig) afeVar.b;
            Parcel R = nigVar.R();
            int i = yig.a;
            R.writeInt(0);
            nigVar.V(R, 2);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public yd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yd3(byte b) {
        this.a = b;
    }

    public yd3(String str, kl2 kl2Var) {
        this.a = (byte) 1;
        this.b = str;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void y() {
    }

    public yd3(Context context, Uri uri) {
        this.a = (byte) 9;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public yd3(Context context, l05 l05Var) {
        this.a = (byte) 11;
        this.b = new k05(context, l05Var);
    }

    @Override
    public final void D(View view) {
    }

    @Override
    public final void F(View view) {
    }

    @Override
    public final void I(ym8 ym8Var) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void X(View view) {
    }

    @Override
    public final void a(xzb xzbVar) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void h1(TLObject tLObject) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(int i) {
    }

    @Override
    public final Object mo6get() {
        return this.b;
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
