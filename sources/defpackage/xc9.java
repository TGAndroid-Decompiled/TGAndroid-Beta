package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaExtractor;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;
public final class xc9 implements ia6, fk9, znf, hb9, v19, SuccessContinuation, ol0, nab, xc2, j2a, aq3, OnCompleteListener, fe9, ylg, xmg {
    public final byte a;
    public Object b;
    public Object c;

    public xc9(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 13;
        this.b = attributes;
        String k = jjb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(new hjb(k));
            return;
        }
        String k2 = jjb.k("class", attributes);
        if (k2 != null) {
            this.c = new ArrayList();
            for (String str : k2.split(" ")) {
                hjb hjbVar = (hjb) hashMap.get(str.trim());
                if (hjbVar != null) {
                    ((ArrayList) this.c).add(hjbVar);
                }
            }
        }
    }

    @Override
    public final void A() {
        int i;
        int i2;
        l6f l6fVar = (l6f) this.c;
        l6fVar.finishPreviewFragment();
        gg7 messagesController = l6fVar.getMessagesController();
        long j = l6fVar.a;
        fyb fybVar = (fyb) this.b;
        boolean t2 = messagesController.t2(-j, fybVar.id, null);
        l6fVar.getNotificationsController().J(-j, fybVar.id, !t2);
        if (j41.a(l6fVar)) {
            if (!t2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            j41.z(l6fVar, i, i2, l6fVar.getResourceProvider()).j();
        }
    }

    public final int B() {
        return ((edf) this.c).s.w;
    }

    @Override
    public final void C(String str, long j, int i, shf shfVar, long j2, long j3) {
        int i2;
        qmg qmgVar = (qmg) this.c;
        if (((xmg) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(qmgVar.i)};
                ii6 ii6Var = qmgVar.a;
                Log.w(ii6Var.a, ii6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ie9) qmgVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((he9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((xmg) this.b).C(str, j, i2, shfVar, j2, j3);
        }
    }

    public final boolean D() {
        wzf wzfVar = (wzf) this.c;
        if (wzfVar.U0 <= 0.0f && !wzfVar.B0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void E(final gk9 gk9Var, final int i, final int i2) {
        ate L;
        wl9 wl9Var;
        final ate textSelectionHelper;
        final int l;
        switch (this.a) {
            case 3:
                pj9 pj9Var = (pj9) this.b;
                if (!((gk4) this.c).b && i != i2 && (L = pj9Var.L()) != null) {
                    if (!L.w() || L.W != pj9Var.S()) {
                        gk9Var.post(new p01(this, gk9Var, i2, L, pj9Var, i, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
            default:
                tp9 tp9Var = (tp9) this.c;
                if (!tp9Var.K && i != i2 && (wl9Var = tp9Var.I) != null && (textSelectionHelper = wl9Var.a.getTextSelectionHelper()) != null) {
                    if ((!textSelectionHelper.w() || textSelectionHelper.W != tp9Var) && (l = tp9Var.l(((wp9) this.b).b)) >= 0) {
                        tp9Var.post(new Runnable() {
                            @Override
                            public final void run() {
                                tp9 tp9Var2 = (tp9) xc9.this.c;
                                gk9 gk9Var2 = gk9Var;
                                int length = gk9Var2.length();
                                int i3 = i2;
                                if (length >= i3 && gk9Var2.getSelectionStart() != gk9Var2.getSelectionEnd() && textSelectionHelper.i0(tp9Var2, l, i, i3)) {
                                    tp9Var2.K = true;
                                    gk9Var2.setSelection(i3);
                                    tp9Var2.K = false;
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(String str, long j, long j2, long j3) {
        xmg xmgVar = (xmg) this.b;
        if (xmgVar != null) {
            xmgVar.F(str, j, j2, j3);
        }
    }

    @Override
    public final void I() {
        ((l6f) this.c).finishPreviewFragment();
        pm.i3(new mwe(this, (fyb) this.b, (byte) 8), 500L);
    }

    @Override
    public final ib6 J(ex6 ex6Var) {
        ib6 J = ((pe) this.b).J(ex6Var);
        if (J == null) {
            return null;
        }
        return g4.p(J, new ot4(this, (byte) 3));
    }

    @Override
    public final void J0(CharSequence charSequence) {
        switch (this.a) {
            case 3:
                ((pj9) this.b).O(charSequence);
                return;
            default:
                wl9 wl9Var = ((tp9) this.c).I;
                if (wl9Var != null && charSequence != null && charSequence.length() > 0) {
                    wl9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final ib6 K(byte[] bArr) {
        return g4.p(((pe) this.b).K(bArr), new ot4(this, (byte) 3));
    }

    @Override
    public final boolean M(gk9 gk9Var) {
        byte b = this.a;
        return false;
    }

    public final n59 N(rc9 rc9Var, int i) {
        jqf jqfVar;
        n59 n59Var;
        cu cuVar = (cu) this.b;
        int d = cuVar.d(rc9Var);
        if (d >= 0 && (jqfVar = (jqf) cuVar.i(d)) != null) {
            int i2 = jqfVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                jqfVar.a = i3;
                if (i == 4) {
                    n59Var = jqfVar.b;
                } else if (i == 8) {
                    n59Var = jqfVar.c;
                } else {
                    qf6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    cuVar.g(d);
                    jqfVar.a = 0;
                    jqfVar.b = null;
                    jqfVar.c = null;
                    jqf.d.W(jqfVar);
                }
                return n59Var;
            }
        }
        return null;
    }

    @Override
    public final void O() {
        l6f l6fVar = (l6f) this.c;
        SharedPreferences sharedPreferences = gg7.w1(l6f.i0(l6fVar)).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = l6fVar.a;
        fyb fybVar = (fyb) this.b;
        sb.append(vu7.r(-j, fybVar.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + vu7.r(-j, fybVar.id, false), z2).apply();
        l6fVar.finishPreviewFragment();
        if (j41.a(l6fVar)) {
            j41.S(z ? 1 : 0, l6fVar.getResourceProvider(), l6fVar).j();
        }
    }

    public final void P(rc9 rc9Var) {
        jqf jqfVar = (jqf) ((cu) this.b).get(rc9Var);
        if (jqfVar == null) {
            return;
        }
        jqfVar.a &= -2;
    }

    @Override
    public final void Q(int i) {
        fyb fybVar = (fyb) this.b;
        l6f l6fVar = (l6f) this.c;
        long j = l6fVar.a;
        l6fVar.finishPreviewFragment();
        if (i == 0) {
            if (l6fVar.getMessagesController().t2(-j, fybVar.id, null)) {
                l6fVar.getNotificationsController().J(-j, fybVar.id, false);
            }
            if (j41.a(l6fVar)) {
                j41.z(l6fVar, 4, i, l6fVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        l6fVar.getNotificationsController().K(-j, i, fybVar.id);
        if (j41.a(l6fVar)) {
            j41.z(l6fVar, 5, i, l6fVar.getResourceProvider()).j();
        }
    }

    public final void R(rc9 rc9Var) {
        cu cuVar = (cu) this.b;
        bm6 bm6Var = (bm6) this.c;
        int m = bm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (rc9Var == bm6Var.n(m)) {
                Object[] objArr = bm6Var.c;
                Object obj = objArr[m];
                Object obj2 = mog.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    bm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        jqf jqfVar = (jqf) cuVar.get(rc9Var);
        if (jqfVar != null) {
            cuVar.remove(rc9Var);
            jqfVar.a = 0;
            jqfVar.b = null;
            jqfVar.c = null;
            jqf.d.W(jqfVar);
        }
    }

    @Override
    public final void R0(Editable editable) {
        switch (this.a) {
            case 3:
                ((gk4) this.c).L();
                ((pj9) this.b).e0();
                return;
            default:
                tp9 tp9Var = (tp9) this.c;
                kmc kmcVar = ((wp9) this.b).b;
                if (kmcVar != null) {
                    gqe.d(kmcVar, editable);
                }
                tp9Var.w.requestLayout();
                wl9 wl9Var = tp9Var.I;
                if (wl9Var != null && tp9Var.a != null) {
                    wl9Var.a();
                    return;
                }
                return;
        }
    }

    public final void S(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new nx9(this, obj, SystemClock.elapsedRealtime(), (byte) 20));
        }
    }

    public final void T(boolean z) {
        edf edfVar = (edf) this.c;
        mx mxVar = edfVar.n;
        if (z) {
            vb9 adapter = mxVar.getAdapter();
            p7b p7bVar = edfVar.w;
            if (adapter != p7bVar) {
                mxVar.setAdapter(p7bVar);
            } else {
                return;
            }
        } else {
            vb9 adapter2 = mxVar.getAdapter();
            ddf ddfVar = edfVar.s;
            if (adapter2 != ddfVar) {
                mxVar.setAdapter(ddfVar);
            } else {
                return;
            }
        }
        if (mxVar.getAdapter().b() > 0) {
            edfVar.r.h1(0, pm.M(58.0f) + (-mxVar.getPaddingTop()) + edfVar.I, false);
        }
    }

    @Override
    public final void T0(gk9 gk9Var) {
        switch (this.a) {
            case 3:
                ((pj9) this.b).k();
                return;
            default:
                return;
        }
    }

    public final void U(dpf dpfVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new nif(this, dpfVar, (byte) 21));
        }
    }

    @Override
    public final boolean W0(boolean z) {
        switch (this.a) {
            case 3:
                return false;
            default:
                return ((tp9) this.c).u((wp9) this.b, z);
        }
    }

    @Override
    public final void a() {
        ((kf9) this.b).a();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ugg uggVar = new ugg((fd4) this.b, (TaskCompletionSource) obj2, (byte) 1);
        lgg lggVar = (lgg) ((ihg) obj).k();
        Parcel c = lggVar.c();
        yfg.c(c, uggVar);
        yfg.b(c, (tp) this.c);
        c.writeStrongBinder(null);
        lggVar.d(c, 2);
    }

    @Override
    public final void b(String str, String str2) {
        String str3;
        vwf vwfVar = (vwf) this.c;
        bq3 bq3Var = (bq3) this.b;
        if (bq3Var != null && bq3Var == vwfVar.K) {
            if (!str.isEmpty()) {
                vwfVar.y(bq3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            qe4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            vwfVar.f(false);
        } else if (!vwfVar.Q) {
            if (bq3Var == vwfVar.f) {
                vwfVar.b(str, str2);
            }
        } else if (bq3Var == vwfVar.b0) {
            vwfVar.b0 = null;
            if (!str.isEmpty()) {
                vwfVar.y(bq3Var, str);
            }
            vwfVar.d();
            qe4.b("VoiceLive: field: final words in (" + vwfVar.S.size() + " words)");
            vwfVar.r();
        } else if (bq3Var != vwfVar.f) {
        } else {
            qe4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                vwfVar.y(bq3Var, str);
            }
            vwfVar.f = null;
            if (rei.a == vwfVar) {
                rei.a = null;
            }
            vwfVar.d = null;
            vwfVar.e = null;
            vwfVar.d();
            vwfVar.r();
        }
    }

    @Override
    public final void c(h48 h48Var) {
        kdf kdfVar = (kdf) this.c;
        SparseArray sparseArray = kdfVar.h;
        af1 af1Var = (af1) this.b;
        if (h48Var.A() == 0 && (h48Var.A() & 128) != 0) {
            h48Var.O(6);
            int a = h48Var.a() / 4;
            for (int i = 0; i < a; i++) {
                h48Var.k(0, 4, af1Var.b);
                af1Var.l(0);
                int f = af1Var.f(16);
                af1Var.n(3);
                if (f == 0) {
                    af1Var.n(13);
                } else {
                    int f2 = af1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new k2a(new mo6(kdfVar, f2)));
                        kdfVar.n++;
                    }
                }
            }
            if (kdfVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(gk9 gk9Var) {
        switch (this.a) {
            case 3:
                ((pj9) this.b).d(gk9Var);
                return;
            default:
                wl9 wl9Var = ((tp9) this.c).I;
                if (wl9Var != null) {
                    om9 om9Var = wl9Var.a;
                    om9Var.r4(gk9Var);
                    om9Var.s3.D(gk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void dismiss() {
        ((l6f) this.c).finishPreviewFragment();
    }

    @Override
    public final boolean f(int i, View view) {
        final s0d s0dVar;
        final gg7 w1;
        final s8d b2;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ?? r2;
        boolean z8;
        q6c c;
        efb efbVar = (efb) this.b;
        u7a u7aVar = (u7a) this.c;
        j63 j63Var = u7aVar.s;
        int i2 = u7aVar.w;
        if (view instanceof d89) {
            final d89 d89Var = (d89) view;
            if (efbVar.w != null && (s0dVar = ((o7a) ((ArrayList) u7aVar.x.d).get(i)).b) != null && (b2 = (w1 = gg7.w1(i2)).b2(Long.valueOf(s0dVar.user_id))) != null) {
                if (w1.C0.indexOfKey(b2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!b2.contact && uv2.r(i2).j0.get(Long.valueOf(b2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = u7aVar.b(s0dVar);
                boolean M = w1.S1().M(s0dVar);
                boolean D = iif.D(b2);
                if (TextUtils.isEmpty(b2.first_name)) {
                    if (TextUtils.isEmpty(b2.last_name)) {
                        str = "";
                    } else {
                        str = b2.last_name;
                    }
                } else {
                    str = b2.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    wx5 I = wx5.I(efbVar.w, j63Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(ave.u0(ave.b5, j63Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z9 = z;
                    final String str2 = str;
                    I.l(2131232403, rf6.a0(null, null, 2131744076, str), new Runnable(this) {
                        public final xc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            s0d s0dVar2 = s0dVar;
                            d89 d89Var2 = d89Var;
                            String str3 = str2;
                            s8d s8dVar = b2;
                            gg7 gg7Var = w1;
                            xc9 xc9Var = this.b;
                            switch (b3) {
                                case 0:
                                    gg7Var.S1().m0(s8dVar.id, true, true);
                                    u7a u7aVar2 = (u7a) xc9Var.c;
                                    new j41(u7aVar2, u7aVar2.s).Q(2131624066, 36, rf6.a0(null, null, 2131744077, str3)).j();
                                    if (u7aVar2.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                                default:
                                    gg7Var.S1().m0(s8dVar.id, false, true);
                                    u7a u7aVar3 = (u7a) xc9Var.c;
                                    new j41(u7aVar3, u7aVar3.s).Q(2131623990, 36, rf6.a0(null, null, 2131743875, str3)).j();
                                    if (u7aVar3.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z3);
                    I.H();
                    I.u();
                    if (M && !z9 && !D) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    I.l(2131232238, rf6.a0(null, null, 2131743876, str2), new Runnable(this) {
                        public final xc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            s0d s0dVar2 = s0dVar;
                            d89 d89Var2 = d89Var;
                            String str3 = str2;
                            s8d s8dVar = b2;
                            gg7 gg7Var = w1;
                            xc9 xc9Var = this.b;
                            switch (b3) {
                                case 0:
                                    gg7Var.S1().m0(s8dVar.id, true, true);
                                    u7a u7aVar2 = (u7a) xc9Var.c;
                                    new j41(u7aVar2, u7aVar2.s).Q(2131624066, 36, rf6.a0(null, null, 2131744077, str3)).j();
                                    if (u7aVar2.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                                default:
                                    gg7Var.S1().m0(s8dVar.id, false, true);
                                    u7a u7aVar3 = (u7a) xc9Var.c;
                                    new j41(u7aVar3, u7aVar3.s).Q(2131623990, 36, rf6.a0(null, null, 2131743875, str3)).j();
                                    if (u7aVar3.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z4);
                    I.H();
                    I.u();
                    if (!z2 && !z9 && !D) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    I.m(2131232430, new Runnable(this) {
                        public final xc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            s0d s0dVar2 = s0dVar;
                            d89 d89Var2 = d89Var;
                            s8d s8dVar = b2;
                            gg7 gg7Var = w1;
                            xc9 xc9Var = this.b;
                            switch (b3) {
                                case 0:
                                    gg7Var.u(s8dVar.id);
                                    u7a u7aVar2 = (u7a) xc9Var.c;
                                    new j41(u7aVar2, u7aVar2.s).e(true).j();
                                    if (u7aVar2.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                                default:
                                    gg7Var.S1().m0(s8dVar.id, false, true);
                                    gg7Var.y5(null, s8dVar.id);
                                    u7a u7aVar3 = (u7a) xc9Var.c;
                                    new j41(u7aVar3, u7aVar3.s).e(false).j();
                                    if (u7aVar3.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, rf6.M0(2131753646, null), z5, true);
                    if (!z2 && z9 && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, rf6.M0(2131743324, null), new Runnable(this) {
                        public final xc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            s0d s0dVar2 = s0dVar;
                            d89 d89Var2 = d89Var;
                            s8d s8dVar = b2;
                            gg7 gg7Var = w1;
                            xc9 xc9Var = this.b;
                            switch (b3) {
                                case 0:
                                    gg7Var.u(s8dVar.id);
                                    u7a u7aVar2 = (u7a) xc9Var.c;
                                    new j41(u7aVar2, u7aVar2.s).e(true).j();
                                    if (u7aVar2.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                                default:
                                    gg7Var.S1().m0(s8dVar.id, false, true);
                                    gg7Var.y5(null, s8dVar.id);
                                    u7a u7aVar3 = (u7a) xc9Var.c;
                                    new j41(u7aVar3, u7aVar3.s).e(false).j();
                                    if (u7aVar3.b(s0dVar2)) {
                                        f = 1.0f;
                                    }
                                    d89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new li7(this, b2, str2, d89Var, s0dVar, (byte) 22), rf6.M0(2131744101, null), z7, true);
                    qqc qqcVar = s0dVar.reaction;
                    if ((qqcVar instanceof uqc) && (c = en.g(i2).c(((uqc) qqcVar).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        r2 = 1;
                        y67 y67Var = new y67(u7aVar.w, 3, j63Var, u7aVar.getContext(), arrayList);
                        y67Var.setOnClickListener(new v05(this, arrayList, I, (byte) 21));
                        I.q(y67Var);
                        z8 = true;
                    } else {
                        r2 = 1;
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        u7aVar.performHapticFeedback(0, r2);
                    } catch (Exception unused) {
                    }
                    return r2;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(String[] strArr, float[] fArr, int i) {
        bq3 bq3Var = (bq3) this.b;
        vwf vwfVar = (vwf) this.c;
        if (bq3Var == vwfVar.f) {
            String[] e = xo3.e(strArr, fArr, i);
            vwfVar.P = e;
            ywf ywfVar = vwfVar.h;
            if (ywfVar != null) {
                ywfVar.setDetected(e);
            }
            lwf lwfVar = vwfVar.R;
            if (lwfVar != null) {
                lwfVar.setDetected(vwfVar.P);
            }
        }
    }

    @Override
    public final Object mo4get() {
        return new rda((qye) ((v19) this.b).mo4get(), (ekf) ((v19) this.c).mo4get());
    }

    @Override
    public final void h(float f) {
        bq3 bq3Var = (bq3) this.b;
        vwf vwfVar = (vwf) this.c;
        if (bq3Var == vwfVar.f) {
            vwfVar.h(f);
        }
    }

    @Override
    public final void i(String str) {
        ((vwf) this.c).q((bq3) this.b, str, -1);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean j0(gk9 gk9Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void k0() {
        byte b = this.a;
    }

    @Override
    public final void k1() {
        ((kf9) this.b).g((lf9) this.c);
    }

    @Override
    public final boolean l() {
        switch (this.a) {
            case 3:
                return ((pj9) this.b).X();
            default:
                tp9 tp9Var = (tp9) this.c;
                wl9 wl9Var = tp9Var.I;
                if (wl9Var != null && tp9Var.a != null) {
                    return wl9Var.a.e5();
                }
                return false;
        }
    }

    @Override
    public final void m(int i, String str) {
        ((vwf) this.c).q((bq3) this.b, str, i);
    }

    @Override
    public final String n() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void o(String str) {
        bq3 bq3Var = (bq3) this.b;
        vwf vwfVar = (vwf) this.c;
        if (bq3Var == vwfVar.f) {
            vwfVar.o(str);
        }
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 23:
                bdg bdgVar = (bdg) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (bdgVar.f) {
                    bdgVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((k49) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final void onError(bof bofVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            pm.i3(new cj9(this, (File) this.b, (byte) 29), 100L);
            return;
        }
        qe4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (!secretMediaViewer.e0) {
            secretMediaViewer.e0 = true;
            secretMediaViewer.e.invalidate();
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        u1a u1aVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            pm.r(u1aVar);
            pm.h3(u1aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
                secretMediaViewer.x.setVisibility(0);
            }
            if (secretMediaViewer.H.c0() && i != 4) {
                if (!secretMediaViewer.I) {
                    secretMediaViewer.I = true;
                }
            } else if (secretMediaViewer.I) {
                secretMediaViewer.I = false;
                if (i == 4) {
                    secretMediaViewer.L = true;
                    if (secretMediaViewer.M) {
                        secretMediaViewer.c(true, !secretMediaViewer.s1);
                        return;
                    }
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        ny nyVar = ((SecretMediaViewer) this.c).x;
        if (nyVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            nyVar.a(f2, 0);
        }
    }

    public final void q(rc9 rc9Var, n59 n59Var) {
        cu cuVar = (cu) this.b;
        jqf jqfVar = (jqf) cuVar.get(rc9Var);
        if (jqfVar == null) {
            jqfVar = jqf.a();
            cuVar.put(rc9Var, jqfVar);
        }
        jqfVar.c = n59Var;
        jqfVar.a |= 8;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final void s(int i, int i2) {
        dl9 dl9Var;
        switch (this.a) {
            case 3:
                ((pj9) this.b).b0(i, i2);
                return;
            default:
                tp9 tp9Var = (tp9) this.c;
                wl9 wl9Var = tp9Var.I;
                if (wl9Var != null && tp9Var.a != null && (dl9Var = wl9Var.a.U3) != null) {
                    dl9Var.f(i, i2);
                    return;
                }
                return;
        }
    }

    public final void t(fa3 fa3Var) {
        synchronized (fa3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mof(this, fa3Var, (byte) 1));
        }
    }

    @Override
    public final Task then(Object obj) {
        FileWriter fileWriter;
        Void r9 = (Void) obj;
        n39 n39Var = (n39) this.c;
        JSONObject jSONObject = (JSONObject) ((p03) ((f17) this.b).d).a.submit(new ul(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            xea o2 = ((fx6) n39Var.d).o2(jSONObject);
            tq9 tq9Var = (tq9) n39Var.e;
            long j = o2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) tq9Var.b);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        rn2.b(fileWriter, "Failed to close settings writer.");
                        n39.e("Loaded settings: ", jSONObject);
                        String str = ((rfa) n39Var.c).f;
                        SharedPreferences.Editor edit = ((Context) n39Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        n39Var.a.set(o2);
                        ((TaskCompletionSource) ((AtomicReference) n39Var.h).get()).trySetResult(o2);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    rn2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                rn2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            rn2.b(fileWriter, "Failed to close settings writer.");
            n39.e("Loaded settings: ", jSONObject);
            String str2 = ((rfa) n39Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) n39Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            n39Var.a.set(o2);
            ((TaskCompletionSource) ((AtomicReference) n39Var.h).get()).trySetResult(o2);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 22:
                return "Bounds{lower=" + ((ut5) this.b) + " upper=" + ((ut5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public final void u(int[] iArr, int i) {
        int i2;
        ox4 ox4Var = (ox4) this.b;
        if (i > 0) {
            int length = iArr.length - i;
            if (length > 0) {
                int length2 = iArr.length;
                short s = ox4Var.e;
                short s2 = ox4Var.e;
                if (length2 < s) {
                    for (int i3 = 0; i3 < length; i3++) {
                        int i4 = iArr[i3];
                        if (i4 < 0 || i4 >= s2) {
                            xi7.i(iArr[i3], "Invalid data value: ");
                            return;
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i >= arrayList.size()) {
                        px4 px4Var = (px4) c50.g(1, arrayList);
                        int i5 = (ox4Var.g ? 1 : 0) % (s2 - 1);
                        for (int size = arrayList.size(); size <= i; size++) {
                            int i6 = (size - 1) + i5;
                            int[] iArr2 = ox4Var.a;
                            if (i6 >= 0 && i6 < iArr2.length) {
                                i2 = iArr2[i6];
                            } else {
                                int i7 = s2 - 1;
                                int i8 = i6 % i7;
                                if (i8 < 0) {
                                    i8 += i7;
                                }
                                i2 = iArr2[i8];
                            }
                            px4Var = px4Var.f(new px4(ox4Var, new int[]{1, i2}));
                            arrayList.add(px4Var);
                        }
                    }
                    px4 px4Var2 = (px4) arrayList.get(i);
                    int[] iArr3 = new int[length];
                    System.arraycopy(iArr, 0, iArr3, 0, length);
                    if (length != 0) {
                        if (length > 1 && iArr3[0] == 0) {
                            int i9 = 1;
                            while (i9 < length && iArr3[i9] == 0) {
                                i9++;
                            }
                            if (i9 == length) {
                                iArr3 = new int[]{0};
                            } else {
                                int i10 = length - i9;
                                int[] iArr4 = new int[i10];
                                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                                iArr3 = iArr4;
                            }
                        }
                        if (i >= 0) {
                            int d = ox4Var.d(1);
                            int length3 = iArr3.length;
                            int[] iArr5 = new int[length3 + i];
                            for (int i11 = 0; i11 < length3; i11++) {
                                iArr5[i11] = ox4Var.f(iArr3[i11], d);
                            }
                            px4 px4Var3 = new px4(ox4Var, iArr5);
                            if (ox4Var.equals(px4Var2.a)) {
                                if (!px4Var2.d()) {
                                    px4 px4Var4 = ox4Var.c;
                                    int c = ox4Var.c(px4Var2.b(px4Var2.c()));
                                    while (px4Var3.c() >= px4Var2.c() && !px4Var3.d()) {
                                        int c2 = px4Var3.c() - px4Var2.c();
                                        int e = ox4Var.e(px4Var3.b(px4Var3.c()), c);
                                        px4 g = px4Var2.g(c2, e);
                                        px4Var4 = px4Var4.a(ox4Var.a(c2, e));
                                        px4Var3 = px4Var3.a(g);
                                    }
                                    int[] iArr6 = new px4[]{px4Var4, px4Var3}[1].b;
                                    int length4 = i - iArr6.length;
                                    for (int i12 = 0; i12 < length4; i12++) {
                                        iArr[length + i12] = 0;
                                    }
                                    System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
                                    return;
                                }
                                qf6.j("Divide by 0");
                                return;
                            }
                            qf6.j("GenericGFPolys do not have same GenericGF field");
                            return;
                        }
                        h58.d();
                        return;
                    }
                    h58.d();
                    return;
                }
                qf6.j("Block length exceeds field size");
                return;
            }
            qf6.j("No data bytes provided");
            return;
        }
        qf6.j("No error correction bytes");
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    public final String w(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((hjb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return jjb.k(str, (Attributes) this.b);
        }
        return str2;
    }

    public final java.lang.Integer x(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc9.x(java.lang.String):java.lang.Integer");
    }

    @Override
    public final Closeable z(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        yjg yjgVar = (yjg) this.b;
        kjg kjgVar = (kjg) this.c;
        kjgVar.getClass();
        if (yjg.e()) {
            z = ((Boolean) yjg.c(new ud3("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = kjgVar.a();
        } else {
            map = kjgVar.e;
        }
        if (map == null) {
            synchronized (kjgVar.d) {
                Map map2 = kjgVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = kjgVar.a();
                    kjgVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(yjgVar.b);
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
    }

    private final void G() {
    }

    private final void H() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void y() {
    }

    private final void L(gk9 gk9Var) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void onSeekFinished(cl clVar) {
    }

    @Override
    public final void onSeekStarted(cl clVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
    }

    public xc9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public xc9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xc9(k49 k49Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 26;
        this.b = taskCompletionSource;
        Objects.requireNonNull(k49Var);
        this.c = k49Var;
    }

    public xc9(ox4 ox4Var) {
        this.a = (byte) 0;
        this.b = ox4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new px4(ox4Var, new int[]{1}));
    }

    public xc9(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new Object();
                return;
            default:
                this.b = new zoa(0);
                this.c = new bm6();
                return;
        }
    }

    public xc9(int i) {
        this.a = (byte) 10;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public xc9(Handler handler, nof nofVar) {
        this.a = (byte) 17;
        if (nofVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = nofVar;
    }

    public xc9(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 22;
        this.b = zag.f(bounds);
        this.c = zag.e(bounds);
    }

    public xc9(vwf vwfVar) {
        this.a = (byte) 19;
        this.c = vwfVar;
    }

    public xc9(kdf kdfVar) {
        this.a = (byte) 16;
        this.c = kdfVar;
        this.b = new af1(4, new byte[4]);
    }

    public xc9(byte b, boolean z) {
        this.a = b;
    }
}
