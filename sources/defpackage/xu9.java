package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class xu9 implements bk, r87, yw0, q6a, zsa, v81, vmb, vyb, xj1, r77, ab4, o3a, j63, mg6, y2a, g5a, al2, vy7 {
    public static xu9 c;
    public static final yu9 d = new yu9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile xu9 f;
    public final byte a;
    public Object b;

    public xu9(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new n19(ny4.l, (byte) 4);
                return;
            default:
                this.b = new jj2[jk.values().length];
                return;
        }
    }

    public static synchronized xu9 I() {
        xu9 xu9Var;
        synchronized (xu9.class) {
            xu9Var = c;
            if (xu9Var == null) {
                xu9Var = new xu9((byte) 0, false);
                c = xu9Var;
            }
        }
        return xu9Var;
    }

    public static xu9 J(Context context) {
        xu9 xu9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                xu9 xu9Var2 = new xu9((byte) 1, false);
                dq4 dq4Var = new dq4((byte) 9);
                dq4Var.b = applicationContext;
                dq4Var.c = applicationContext.getContentResolver();
                xu9Var2.b = dq4Var;
                f = xu9Var2;
            }
            xu9Var = f;
        }
        return xu9Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                bm.g3(new be(this, i, (byte) 7), 50L);
                return;
        }
    }

    @Override
    public final void B(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kl4 kl4Var = (kl4) this.b;
        Handler handler = kl4Var.B0;
        qw3 qw3Var = kl4Var.C0;
        handler.removeCallbacks(qw3Var);
        TextView textView = kl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(qw3Var, 2000L);
    }

    @Override
    public final void C(boolean z) {
        hj1 hj1Var = (hj1) this.b;
        if (hj1.p0(hj1Var) instanceof gj1) {
            hj1 hj1Var2 = ((gj1) hj1.q0(hj1Var)).a;
            hj1Var2.K = !hj1Var2.K;
            hj1Var2.k1();
            hj1Var2.g1(false);
        }
        hj1Var.b1(b(), false);
        hj1Var.g1(false);
    }

    @Override
    public final void D(float f2, int i) {
        qa2 qa2Var = (qa2) this.b;
        qa2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !qa2Var.P) {
            qa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                qa2Var.F.setFocusableInTouchMode(false);
            }
        }
        dv7.e().k(dv7.m1, 512);
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    public final d83 E() {
        Context context = (Context) this.b;
        if (context != null) {
            ?? obj = new Object();
            obj.a = bs3.a(gnd.a);
            u9 u9Var = new u9(context);
            obj.b = u9Var;
            obj.c = bs3.a(new kt4(u9Var, new j43(u9Var, (byte) 0), (byte) 10));
            u9 u9Var2 = obj.b;
            obj.d = new dk9(u9Var2, (byte) 4);
            f59 a = bs3.a(new kt4(obj.d, bs3.a(new j43(u9Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            egf egfVar = new egf((byte) 25);
            u9 u9Var3 = obj.b;
            kv9 kv9Var = new kv9(u9Var3, a, egfVar, (byte) 3);
            f59 f59Var = obj.a;
            f59 f59Var2 = obj.c;
            obj.f = bs3.a(new kv9(new ao2(f59Var, f59Var2, kv9Var, a, a, (byte) 4), new d6c(u9Var3, f59Var2, a, kv9Var, f59Var, a, a), new uga(f59Var, a, kv9Var, a, false, (byte) 20), (byte) 10));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    public final defpackage.ec3 F(defpackage.hl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu9.F(hl4):ec3");
    }

    @Override
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        f32 f32Var = (f32) this.b;
        if (f32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                dy3.l(spannableStringBuilder, f32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            f32Var.j0().setText(spannableStringBuilder);
            f32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void H(float f2, float f3) {
        jq5 jq5Var;
        jq5Var = ((e) ((ul3) this.b).e0).parentLayout;
        ((ActionBarLayout) jq5Var).p();
    }

    @Override
    public final boolean I0(y77 y77Var) {
        switch (this.a) {
            case 3:
                d9 d9Var = (d9) this.b;
                if (y77Var != d9Var.c) {
                    c87 c87Var = ((nmb) y77Var).A;
                    r87 r87Var = d9Var.e;
                    if (r87Var != null) {
                        return r87Var.I0(y77Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((aq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, y77Var);
                    return true;
                }
                return true;
        }
    }

    public final boolean K(j47 j47Var) {
        dq4 dq4Var = (dq4) this.b;
        m47 m47Var = j47Var.a;
        dq4Var.getClass();
        int i = m47Var.c;
        String str = m47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) dq4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !dq4Var.x(m47Var, "android.permission.STATUS_BAR_SERVICE") && !dq4Var.x(m47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) dq4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            ood.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void L(int i, Object obj, c2a c2aVar) {
        xm2 xm2Var = (xm2) this.b;
        xm2Var.A(i, 3);
        c2aVar.g((p3) obj, xm2Var.a);
        xm2Var.A(i, 4);
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    @Override
    public final boolean U0(float f2, float f3) {
        return ((ul3) this.b).e0.isInPreviewMode();
    }

    @Override
    public final boolean V0(View view, float f2, float f3) {
        return false;
    }

    @Override
    public final void X() {
        ((u53) this.b).d.invalidate();
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final boolean Z1() {
        return false;
    }

    @Override
    public final void a(float f2) {
        li3 li3Var = (li3) this.b;
        ki3[] ki3VarArr = li3Var.f;
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i != 0 || ki3VarArr[1].getVisibility() == 0) {
            if (li3Var.r) {
                ki3 ki3Var = ki3VarArr[0];
                ki3Var.setTranslationX((-f2) * ki3Var.getMeasuredWidth());
                ki3VarArr[1].setTranslationX(ki3VarArr[0].getMeasuredWidth() - (f2 * ki3VarArr[0].getMeasuredWidth()));
            } else {
                ki3 ki3Var2 = ki3VarArr[0];
                ki3Var2.setTranslationX(ki3Var2.getMeasuredWidth() * f2);
                ki3VarArr[1].setTranslationX((f2 * ki3VarArr[0].getMeasuredWidth()) - ki3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ki3 ki3Var3 = ki3VarArr[0];
                ki3VarArr[0] = ki3VarArr[1];
                ki3VarArr[1] = ki3Var3;
                ki3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean b() {
        hj1 hj1Var = (hj1) this.b;
        if (hj1.n0(hj1Var) != null) {
            return hj1.o0(hj1Var).b();
        }
        return nwb.I.o();
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        li3 li3Var = (li3) this.b;
        ki3[] ki3VarArr = li3Var.f;
        if (ki3VarArr[0].f == i) {
            return;
        }
        if (i == li3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        li3Var.x = z2;
        ki3 ki3Var = ki3VarArr[1];
        ki3Var.f = i;
        ki3Var.setVisibility(0);
        li3Var.r0(true);
        li3Var.r = z;
    }

    @Override
    public final void clear() {
        ((i81) this.b).i0();
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
        switch (this.a) {
            case 3:
                if (y77Var instanceof nmb) {
                    ((nmb) y77Var).z.k().c(false);
                }
                r87 r87Var = ((d9) this.b).e;
                if (r87Var != null) {
                    r87Var.e(y77Var, z);
                    return;
                }
                return;
            default:
                ((aq) this.b).g(y77Var);
                return;
        }
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f() {
        r83 r83Var = (r83) this.b;
        r83Var.F.f();
        IOException iOException = r83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((bm3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final int g(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final Paint.FontMetricsInt g0() {
        return ((f32) this.b).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final CharSequence getContentDescription() {
        q30 q30Var = (q30) this.b;
        return kh6.a0("AccDescrPlayerDuration", null, 2131754801, kh6.G(q30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + kh6.G(q30Var.s2 % 60, "Seconds", new Object[0]), kh6.G(q30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + kh6.G(q30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(float f2) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((bm3) this.b).movePreviewFragment(f2);
        }
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        return 0L;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        HashSet hashSet;
        int i;
        i81 i81Var = (i81) this.b;
        if (c81Var != null) {
            if (i81Var.e0.j.size() <= 0 && !z) {
                if (i81Var.H > 0 && i81Var.getParentActivity() != null) {
                    c81Var.getClass();
                    m81 m81Var = new m81(true);
                    SparseArray sparseArray = c81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = m81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((d81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((d81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = m81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((d81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = m81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((d81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = m81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((d81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = m81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((l81) arrayList.get(i2));
                        if (((l81) arrayList.get(i2)).d == 0) {
                            m81Var.r += ((l81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            m81Var.s += ((l81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((l81) arrayList2.get(i3));
                        m81Var.t += ((l81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((l81) arrayList3.get(i4));
                        m81Var.u += ((l81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((l81) arrayList4.get(i5));
                        m81Var.v += ((l81) arrayList4.get(i5)).c;
                    }
                    m81Var.m = true;
                    m81Var.n = true;
                    m81Var.o = true;
                    m81Var.p = true;
                    m81Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(m81Var.h, new wa((byte) 14));
                    nh3 nh3Var = new nh3(i81Var, c81Var, m81Var, new i37(i81Var, c81Var, (byte) 10));
                    i81Var.a0 = nh3Var;
                    i81Var.showDialog(nh3Var);
                    return;
                }
                return;
            }
            m81 m81Var2 = i81Var.e0;
            HashSet hashSet2 = m81Var2.j;
            HashSet hashSet3 = m81Var2.l;
            long j = c81Var.a;
            SparseArray sparseArray2 = c81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((d81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        l81 l81Var2 = (l81) obj5;
                        if (hashSet2.add(l81Var2)) {
                            m81Var2.k += l81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((d81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        l81 l81Var3 = (l81) obj6;
                        if (hashSet2.remove(l81Var3)) {
                            m81Var2.k -= l81Var3.c;
                        }
                    }
                }
            }
            m81Var2.c();
            i81Var.N.e();
            i81Var.x0();
        } else if (l81Var != null) {
            i81Var.e0.i(l81Var);
            i81Var.N.e();
            i81Var.x0();
        }
    }

    @Override
    public final float l0() {
        return k10.d(9.66f, nh0.h(ju0.Z((ju0) this.b).b), 0);
    }

    @Override
    public final List m(long j) {
        if (j >= 0) {
            return (List) this.b;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && pa7Var.J3()) {
            ((q30) this.b).R0(pa7Var, false);
        }
    }

    @Override
    public final void o(yh3 yh3Var) {
        ((bm3) this.b).c5(yh3Var);
    }

    @Override
    public final int o0() {
        return ju0.a0((ju0) this.b).d;
    }

    @Override
    public final void p(int i) {
        bm.f3(new ab2(this, (byte) 7));
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(int i, float f2, float f3, bb4 bb4Var) {
        ((qa2) this.b).j0(f2);
    }

    @Override
    public final void u(boolean z) {
        ((pwc) this.b).setLanguagePillHidden(z);
    }

    @Override
    public final void v(RectF rectF) {
        rectF.set(((pwc) this.b).T);
    }

    @Override
    public final void x(boolean z) {
        nn0 nn0Var = ((ju0) this.b).s;
        if (nn0Var != null) {
            nn0Var.a(z, true);
        }
    }

    @Override
    public final void y() {
        i81 i81Var = (i81) this.b;
        m81 m81Var = i81Var.e0;
        if (m81Var != null && m81Var.j.size() > 0) {
            i81Var.e0.d();
            u71 u71Var = i81Var.N;
            if (u71Var != null) {
                u71Var.f(false);
                i81Var.N.e();
            }
        }
    }

    @Override
    public final View z() {
        return (pwc) this.b;
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void M0(String str) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void j0(boolean z) {
    }

    @Override
    public final void z0(boolean z) {
    }

    public xu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xu9(xm2 xm2Var) {
        this.a = (byte) 18;
        Charset charset = cx5.a;
        this.b = xm2Var;
        xm2Var.a = this;
    }

    public xu9(TextView textView) {
        this.a = (byte) 28;
        this.b = new m14(textView);
    }

    public xu9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void l(float f2, float f3) {
    }

    @Override
    public final void E1(View view, float f2, float f3) {
    }

    @Override
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void j(View view, float f2, float f3) {
    }

    @Override
    public final void r(View view, float f2, float f3) {
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }
}
