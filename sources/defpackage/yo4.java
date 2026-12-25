package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class yo4 implements Runnable {
    public final byte a;
    public final Object b;

    public yo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        long j;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ap4 ap4Var = (ap4) ((zo4) obj).g;
                ArrayList arrayList = ap4Var.h;
                if (!yuc.h(yuc.w0).p()) {
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        if (((vo4) arrayList.get(i5)).e && i5 != 0) {
                            ra2 ra2Var = ap4Var.M;
                            ap4 ap4Var2 = (ap4) ra2Var.e;
                            ArrayList arrayList2 = ap4Var2.h;
                            SparseIntArray sparseIntArray = ap4Var2.p0;
                            int size = arrayList2.size();
                            if (i5 >= 0 && i5 < size) {
                                ArrayList V0 = cq7.w1(yuc.w0).V0();
                                int i6 = sparseIntArray.get(i5);
                                int i7 = ((vo4) arrayList2.get(i5)).a;
                                for (int i8 = i5 - 1; i8 >= 0; i8--) {
                                    sparseIntArray.put(i8 + 1, sparseIntArray.get(i8));
                                }
                                ip7 ip7Var = (ip7) V0.remove(i5);
                                ip7Var.f = 0;
                                V0.add(0, ip7Var);
                                sparseIntArray.put(0, i6);
                                arrayList2.add(0, (vo4) arrayList2.remove(i5));
                                ((vo4) arrayList2.get(0)).a = i7;
                                for (int i9 = 0; i9 <= i5; i9++) {
                                    ((vo4) arrayList2.get(i9)).a = i9;
                                    ((ip7) V0.get(i9)).f = i9;
                                }
                                for (int i10 = 0; i10 <= i5; i10++) {
                                    if (ap4Var2.O == i10) {
                                        if (i10 == i5) {
                                            i2 = 0;
                                        } else {
                                            i2 = i10 + 1;
                                        }
                                        ap4Var2.P = i2;
                                        ap4Var2.O = i2;
                                    }
                                    if (ap4Var2.v0 == i10) {
                                        if (i10 == i5) {
                                            i = 0;
                                        } else {
                                            i = i10 + 1;
                                        }
                                        ap4Var2.w0 = i;
                                        ap4Var2.v0 = i;
                                    }
                                }
                                ra2Var.j(i5, 0);
                                ap4Var2.N.m(((vo4) arrayList2.get(i5)).a, i7);
                                ap4Var2.o();
                                ap4Var2.H = true;
                                ap4Var2.J.setItemAnimator(ap4Var2.x0);
                            }
                            ap4Var.J.B0(0);
                            ap4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                vp4 vp4Var = (vp4) obj;
                cn.r(vp4Var.r0);
                vp4Var.a.a(false, true);
                return;
            case 2:
                vp4 vp4Var2 = ((ip4) obj).a;
                vp4Var2.h(vp4Var2.I, vp4Var2.J, vp4Var2.L, vp4Var2.K, vp4Var2.H, vp4Var2.N, vp4Var2.x, false);
                return;
            case 3:
                ((FiltersSetupActivity) ((ew) obj).j3).getMessagesController().v3();
                return;
            case 4:
                aq4 aq4Var = (aq4) obj;
                aq4Var.s.a();
                aq4Var.n.invalidate();
                aq4Var.L.n0(true);
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((zo4) obj).g;
                if (!yuc.h(yuc.w0).p()) {
                    ArrayList V02 = filtersSetupActivity.getMessagesController().V0();
                    int i11 = 0;
                    while (true) {
                        if (i11 < V02.size()) {
                            if (((ip7) V02.get(i11)).d() && i11 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList3 = filtersSetupActivity2.getMessagesController().L0;
                                if (i11 >= 0 && i11 < arrayList3.size()) {
                                    arrayList3.add(0, (ip7) arrayList3.remove(i11));
                                    for (int i12 = 0; i12 <= i11; i12++) {
                                        ((ip7) arrayList3.get(i12)).f = i12;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.n0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                b61.b0(filtersSetupActivity).J(2131624018, cn.W2(uo6.a0("LimitReachedReorderFolder", null, 2131748583, uo6.M0(2131750730, null))), uo6.M0(2131746599, null), 5000, false, new yp4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                filtersSetupActivity.m0(null);
                return;
            case 6:
                ((CancellationSignal) obj).cancel();
                return;
            case 7:
                ns4 ns4Var = (ns4) obj;
                if (!ns4Var.c) {
                    ns4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 8:
                ((ju4) obj).invalidate();
                return;
            case 9:
                qu4 qu4Var = (qu4) ((m83) obj).b;
                qu4Var.k.invalidate();
                qu4Var.l.requestLayout();
                return;
            case 10:
                ((ou4) obj).invalidate();
                return;
            case 11:
                dv4 dv4Var = (dv4) ((jf) obj).b;
                dv4Var.k();
                dv4Var.j();
                return;
            case 12:
                dv4 dv4Var2 = ((zu4) obj).b;
                dv4Var2.c.dismiss();
                dv4Var2.f.removeAllViews();
                return;
            case 13:
                ((zu4) obj).b.c.dismiss();
                return;
            case 14:
                rw4 rw4Var = (rw4) obj;
                synchronized (rw4Var.c) {
                    if (rw4Var.g != null) {
                        try {
                            cx4 d = rw4Var.d();
                            int i13 = d.e;
                            if (i13 == 2) {
                                synchronized (rw4Var.c) {
                                }
                            }
                            if (i13 == 0) {
                                int i14 = alc.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = rw4Var.a;
                                cx4[] cx4VarArr = {d};
                                jpf jpfVar = orc.a;
                                bpf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b2 = orc.a.b(context, cx4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = lpf.d(rw4Var.a, d.a);
                                    if (d2 != null && b2 != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            qqa qqaVar = new qqa(b2, bhf.a(d2));
                                            Trace.endSection();
                                            synchronized (rw4Var.c) {
                                                j7f j7fVar = rw4Var.g;
                                                if (j7fVar != null) {
                                                    j7fVar.b(qqaVar);
                                                }
                                            }
                                            rw4Var.b();
                                            return;
                                        } catch (Throwable th) {
                                            int i15 = alc.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i13 + ")");
                        } catch (Throwable th2) {
                            synchronized (rw4Var.c) {
                                j7f j7fVar2 = rw4Var.g;
                                if (j7fVar2 != null) {
                                    j7fVar2.a(th2);
                                }
                                rw4Var.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 15:
                Iterator it = ((fz4) obj).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw jz6.k(it);
            case 16:
                e T = LaunchActivity.T();
                ((a05) obj).dismiss();
                if (T != null && !(T instanceof ycd)) {
                    T.presentFragment(new ycd());
                    return;
                }
                return;
            case 17:
                e05 e05Var = (e05) obj;
                int i16 = e05Var.O + 1;
                e05Var.O = i16;
                int[] c = f05.c(i16);
                e05Var.Q = c;
                e05Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                e05Var.T = ofFloat;
                ofFloat.addUpdateListener(new b05(e05Var, (byte) 0));
                e05Var.T.addListener(new d05(e05Var, (byte) 0));
                e05Var.T.setDuration(320L);
                e05Var.T.setInterpolator(k93.h);
                e05Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i3 = iArr[Utilities.c.nextInt(3)];
                } while (i3 == e05Var.a0);
                e05Var.a0 = i3;
                while (true) {
                    int[] iArr2 = e05Var.V;
                    if (i4 < iArr2.length) {
                        e05Var.W[i4] = iArr2[i4];
                        if (iArr2[i4] != 0) {
                            iArr2[i4] = i3;
                        }
                        i4++;
                    } else {
                        ValueAnimator valueAnimator = e05Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        e05Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new b05(e05Var, (byte) 2));
                        e05Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = e05Var.d0;
                        k93 k93Var = k93.g;
                        valueAnimator2.setInterpolator(k93Var);
                        e05Var.d0.start();
                        ValueAnimator valueAnimator3 = e05Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        e05Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new b05(e05Var, (byte) 3));
                        e05Var.e0.addListener(new d05(e05Var, (byte) 1));
                        e05Var.e0.setDuration(320L);
                        e05Var.e0.setInterpolator(k93Var);
                        e05Var.e0.start();
                        return;
                    }
                }
            case 18:
                ((c35) obj).b(null);
                return;
            case 19:
                ((f35) obj).E();
                return;
            case 20:
                v35 v35Var = (v35) obj;
                n11 n11Var = v35Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                n11Var.a = -1L;
                n11Var.b = uptimeMillis;
                if (a.x) {
                    v35Var.i = true;
                    return;
                } else {
                    v35Var.d(1, 0);
                    return;
                }
            case 21:
                t93 t93Var = (t93) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                v35 v35Var2 = (v35) t93Var.b;
                n11 n11Var2 = v35Var2.l;
                if (!v35Var2.m) {
                    n11Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    n11Var2.a = j;
                } else {
                    long j2 = n11Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, n11Var2.b + 1000);
                        n11Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                cn.r(((v35) t93Var.b).k);
                cn.h3(((v35) t93Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 22:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 23:
                t55 t55Var = ((s55) obj).r;
                n19 n19Var = new n19(t55Var.q1, t55Var.a, null, null, null, t55Var.K0);
                n19Var.D2 = true;
                n19Var.W1 = true;
                t55Var.q1.showDialog(n19Var);
                return;
            case 24:
                g65 g65Var = (g65) obj;
                Object obj2 = g65.W1;
                if (!g65Var.L && g65Var.Q1 > 0) {
                    ValueAnimator valueAnimator4 = g65Var.U1;
                    if (valueAnimator4 != null) {
                        valueAnimator4.cancel();
                    }
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g65Var.U1 = ofFloat4;
                    ofFloat4.addUpdateListener(new da4(g65Var, g65Var.Q1, new int[1], (byte) 1));
                    g65Var.U1.setDuration(250L);
                    g65Var.U1.setInterpolator(kb.w);
                    g65Var.U1.start();
                    return;
                }
                return;
            case 25:
                ((ys9) obj).a.H0();
                return;
            case 26:
                w65 w65Var = (w65) obj;
                Drawable drawable = w65Var.T;
                if (drawable != null && !w65Var.e0) {
                    drawable.setAlpha(255);
                }
                w65Var.a.setAlpha(1.0f);
                if (w65Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) w65Var.getParent()).removeView(w65Var);
                }
                Runnable runnable = w65Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                EditTextBoldCursor editTextBoldCursor = ((r75) obj).q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            case 28:
                jtc jtcVar = ((b95) obj).S1;
                if (jtcVar != null) {
                    jtcVar.O(false);
                    return;
                }
                return;
            default:
                ((r85) obj).c();
                return;
        }
    }
}
