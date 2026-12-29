package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
public final class xa8 implements q22, fd8, doa, o7, jj8, eef, s31, t18, wff, ohf, r8a, ok, bp9, vp9, j1a, fr4, sff, p5a, epa, v8a, fu5 {
    public final byte a;
    public Object b;

    public xa8(Context context) {
        boolean isEmpty;
        this.a = (byte) 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        z();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ic9 x;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
            x.J(0, false, false);
            nm.h3(new i15(x, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void A0(CharSequence charSequence) {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            bs9 bs9Var = (bs9) us9Var;
            if (charSequence != null && charSequence.length() > 0) {
                bs9Var.a.D4(charSequence.toString());
            }
        }
    }

    public final void B(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void B0() {
        nm.x1(((mb8) this.b).fragmentView.findFocus());
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        qq9 qq9Var = (qq9) this.b;
        qq9Var.E0(i, i2, z);
        be7 be7Var = qq9Var.S0;
        if (be7Var != null) {
            be7Var.g();
            qq9Var.S0 = null;
        }
    }

    @Override
    public final void C1(wp9 wp9Var) {
        nm0 nm0Var;
        gv9 gv9Var = (gv9) this.b;
        ev9 ev9Var = gv9Var.s;
        if (ev9Var != null && (nm0Var = gv9Var.a) != null) {
            fs9 fs9Var = ((mr9) ev9Var).a;
            ArrayList arrayList = fs9Var.w3;
            long j = nm0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((nm0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    uq9 uq9Var = fs9Var.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = nm0Var.k;
                    ArrayList arrayList3 = nm0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        sh4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, nm0Var2);
                    fs9Var.C4();
                    fs9Var.j3.O(false);
                    uq9 uq9Var2 = fs9Var.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.h();
                    }
                    fs9Var.post(new br9(fs9Var, nm0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final void D(wp9 wp9Var, int i, int i2) {
        ev9 ev9Var;
        yje textSelectionHelper;
        gv9 gv9Var = (gv9) this.b;
        if (!gv9Var.x && i != i2 && (ev9Var = gv9Var.s) != null && (textSelectionHelper = ((mr9) ev9Var).a.getTextSelectionHelper()) != null) {
            wp9Var.post(new z01(this, wp9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int E() {
        return ((nh9) this.b).F();
    }

    @Override
    public final xje E0() {
        return (ws9) this.b;
    }

    @Override
    public final boolean F1(boolean z) {
        return false;
    }

    @Override
    public final void I(t31 t31Var, d31 d31Var, e31 e31Var, px pxVar) {
        ((zn8) this.b).g(false, d31Var, e31Var, pxVar);
    }

    @Override
    public final int L() {
        nh9 nh9Var = (nh9) this.b;
        return nh9Var.n - nh9Var.B();
    }

    @Override
    public final nm0 L0() {
        return ((ws9) this.b).a;
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final boolean M(wp9 wp9Var) {
        return false;
    }

    @Override
    public final void M0(boolean z, float[] fArr) {
        ((i8a) this.b).a0.d(z, fArr);
    }

    @Override
    public final void N(eae eaeVar) {
        m mVar = (m) this.b;
        mVar.M0 = eaeVar;
        mVar.P0(eaeVar.info);
    }

    @Override
    public final void O() {
        int i;
        int i2;
        kj8 kj8Var = (kj8) this.b;
        a8 a8Var = kj8Var.U;
        if (kj8Var.c0) {
            i = 2131744869;
        } else {
            i = 2131744868;
        }
        a8Var.setText(fj6.M0(i, null));
        a8 a8Var2 = kj8Var.U;
        if (kj8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        a8Var2.setIcon(i2);
    }

    @Override
    public final View R(int i) {
        return ((nh9) this.b).q(i);
    }

    @Override
    public final boolean T() {
        if (((i8a) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void U1() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            ((bs9) us9Var).a.f4();
        }
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z0() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null && ((bs9) us9Var).a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(wp9 wp9Var) {
        switch (this.a) {
            case 16:
                us9 us9Var = ((ws9) this.b).K;
                if (us9Var != null) {
                    fs9 fs9Var = ((bs9) us9Var).a;
                    fs9Var.r4(wp9Var);
                    fs9Var.s3.L(wp9Var, true);
                    return;
                }
                return;
            default:
                ev9 ev9Var = ((gv9) this.b).s;
                if (ev9Var != null) {
                    fs9 fs9Var2 = ((mr9) ev9Var).a;
                    fs9Var2.r4(wp9Var);
                    fs9Var2.s3.L(wp9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final int a0(View view) {
        return nh9.v(view) + ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void b() {
        sj8 sj8Var = (sj8) this.b;
        sj8Var.a.k0();
        sj8Var.b.k0();
    }

    @Override
    public final boolean c() {
        return !((nsa) this.b).r1;
    }

    @Override
    public final void d(t31 t31Var, d31 d31Var, nt0 nt0Var, i62 i62Var) {
        ((zn8) this.b).g(true, d31Var, nt0Var, i62Var);
    }

    @Override
    public final void e(String str, boolean z) {
        nsa nsaVar = (nsa) this.b;
        e eVar = nsaVar.k1;
        if (z) {
            dz0 j = nu8.j(eVar.getParentActivity(), false, 1, null);
            j.R = str;
            j.S = false;
            CharSequence[] charSequenceArr = {fj6.M0(2131747349, "Open"), fj6.M0(2131751690, "Copy")};
            zi ziVar = new zi(this, str, (byte) 13);
            j.O = charSequenceArr;
            j.N = ziVar;
            eVar.showDialog(j);
            return;
        }
        nsaVar.f1(str);
    }

    @Override
    public final java.lang.Object f(defpackage.gr4 r5, defpackage.wy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.f(gr4, wy2):java.lang.Object");
    }

    @Override
    public final int f0() {
        ywa ywaVar = ((zwa) this.b).r;
        if (ywaVar == null) {
            return 0;
        }
        int[] iArr = ywaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * ywaVar.d;
        }
        return ywaVar.a() - ywaVar.b();
    }

    @Override
    public final void g(float f) {
        so9 so9Var = (so9) this.b;
        dc7 dc7Var = so9Var.T;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(so9Var.T, f);
    }

    @Override
    public final CharSequence getContentDescription() {
        obf obfVar;
        zwa zwaVar = (zwa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(zwaVar.s)) {
                sb.append(zwaVar.s);
            }
            ywa ywaVar = zwaVar.r;
            if (ywaVar != null && (obfVar = ywaVar.e) != null) {
                CharSequence charSequence = (CharSequence) obfVar.h(0, Integer.valueOf(zwaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) zwaVar.r.e.h(-1, Integer.valueOf(zwaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) zwaVar.r.e.h(1, Integer.valueOf(zwaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            ug4.g(th, true);
            return zwaVar.s;
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void h1(int i, int i2) {
        uq9 uq9Var;
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null && (uq9Var = ((bs9) us9Var).a.U3) != null) {
            uq9Var.f(i, i2);
        }
    }

    @Override
    public final void i(float f) {
        dc7 dc7Var = ((so9) this.b).T;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
    }

    @Override
    public final void i1(Editable editable) {
        ((gv9) this.b).g();
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override
    public final int j(View view) {
        return nh9.y(view) - ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void l1() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            fs9 fs9Var = ((bs9) us9Var).a;
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.g();
            }
            fs9Var.s3.onContentChanged();
        }
    }

    @Override
    public final boolean m0() {
        ((tg8) this.b).C0();
        return true;
    }

    @Override
    public final void n(d5d d5dVar, dc7 dc7Var) {
        nsa nsaVar = (nsa) this.b;
        hz3.E0(nsaVar.k1, dc7Var, nsaVar.g1, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
    }

    @Override
    public final void n0(String str) {
        ((sj8) this.b).u0(str);
    }

    @Override
    public final void o(boolean z, float f) {
        int[] iArr;
        int round;
        zwa zwaVar = (zwa) this.b;
        ywa ywaVar = zwaVar.r;
        if (ywaVar != null && zwaVar.n != null) {
            if (ywaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), zwaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), zwaVar.r.c.length - 1, 0);
                int[] iArr2 = zwaVar.r.c;
                round = Math.round(nm.Y1(Math.round(((float) (length - Math.floor(length))) * zwaVar.r.d) / zwaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((zwaVar.r.a() - zwaVar.r.b()) * f) + ywaVar.b());
            }
            int i = zwaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = zwaVar.f;
            if (i2 != round) {
                if (zwaVar.c(i2) != zwaVar.c(round)) {
                    nm.c4(zwaVar.e);
                }
                zwaVar.f = round;
                zwaVar.e(round, true);
                ubf ubfVar = zwaVar.n;
                if (ubfVar != null) {
                    ubfVar.a(Integer.valueOf(zwaVar.f));
                }
            }
        }
    }

    @Override
    public final void onRejoinRequested() {
        nm.h3(new um9(this, (byte) 17));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        tw8 tw8Var = (tw8) this.b;
        yff yffVar = tw8Var.y;
        if (yffVar == null) {
            return;
        }
        boolean c0 = yffVar.c0();
        sw8 sw8Var = tw8Var.Q;
        if (c0) {
            nm.h3(sw8Var);
        } else {
            nm.r(sw8Var);
        }
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new po9(this, arrayList, (byte) 19));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        uz9 uz9Var = ((tw8) this.b).x;
        if (uz9Var != null) {
            float f2 = i / i2;
            if (Math.abs(uz9Var.D0 - f2) >= 1.0E-4f) {
                uz9Var.D0 = f2;
                uz9Var.requestLayout();
            }
        }
    }

    @Override
    public final boolean p0(wp9 wp9Var) {
        return false;
    }

    @Override
    public final void q(int i) {
        koa koaVar = (koa) this.b;
        noa noaVar = koaVar.O;
        koaVar.s = i;
        if (koaVar.w != i) {
            koaVar.d.clear();
        }
        int i2 = koaVar.N;
        if (koaVar.b() == 0 && !koaVar.e.e() && !koaVar.M) {
            noaVar.K1.e(false, true);
        } else {
            noaVar.r2.b(i2);
        }
        koaVar.f();
        int i3 = noa.S2;
        noaVar.z0(true);
    }

    @Override
    public final boolean q1(int i) {
        if (i == ((koa) this.b).r) {
            return true;
        }
        return false;
    }

    public final void r(gj9 gj9Var) {
        for (int i = 0; i < gj9Var.d; i++) {
            ((HashSet) this.b).add(new hja(((Integer) gj9Var.get(i)).intValue()));
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        mb8 mb8Var = (mb8) this.b;
        if (mb8Var.getParentActivity() != null && (w22Var = mb8Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    w22Var.W(true);
                } else {
                    w22Var.Y(i);
                    mb8Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = mb8Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = mb8Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    bw6 bw6Var = (bw6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = bw6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = bw6Var.I;
                    }
                    arrayList.add(obj);
                    bw6Var.e();
                }
                mb8Var.R1(arrayList);
            }
        }
    }

    @Override
    public final void s() {
        ws9 ws9Var = (ws9) this.b;
        us9 us9Var = ws9Var.K;
        if (us9Var != null) {
            ((bs9) us9Var).a.c4(ws9Var.a);
        }
    }

    @Override
    public final sp6 t0() {
        return null;
    }

    public final defpackage.cc7 u(defpackage.c57 r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa8.u(c57):cc7");
    }

    @Override
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        return false;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ns8 ns8Var = (ns8) this.b;
        ex5 g = b4gVar.a.g(519);
        ns8Var.r = g;
        ns8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ns8Var.c.requestLayout();
        return b4g.b;
    }

    public final synchronized void z() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final yje z0() {
        us9 us9Var = ((ws9) this.b).K;
        if (us9Var != null) {
            return ((bs9) us9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void H1(ArrayList arrayList) {
    }

    @Override
    public final void I0(CharSequence charSequence) {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void w(j6d j6dVar) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void onError(yff yffVar, Exception exc) {
    }

    @Override
    public final void x(int i, int i2) {
    }

    public xa8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xa8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new HashSet();
                return;
            default:
                this.b = new oag((byte) 25);
                return;
        }
    }

    public xa8(byte b, boolean z) {
        this.a = b;
    }

    public xa8(ArrayList arrayList) {
        this.a = (byte) 27;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
