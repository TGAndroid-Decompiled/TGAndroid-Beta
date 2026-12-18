package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_map;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class vw6 implements pw6, df4, nr4, ypb, v97, kx2, mb7, jb7, NativeLifecycleLock.NativeDisposer, rm9, ck, dv7, hx6, wvc, uy5, hca, wd, a68, yrc, ne1 {
    public final byte a;
    public final Object b;

    public vw6(mqa mqaVar) {
        this.a = (byte) 4;
        Bundle bundle = Bundle.EMPTY;
        this.b = mqaVar;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        hj7 hj7Var = (hj7) this.b;
        if (z) {
            long j = i;
            if (hj7Var.v1 != j) {
                hj7Var.v1 = j;
                hj7Var.p1.setText(hj7.A0(j));
            }
            hj7Var.y0(true);
        }
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((uy6) this.b).j0();
    }

    @Override
    public final void a() {
        float f;
        vsb vsbVar = (vsb) this.b;
        TextView textView = vsbVar.S0;
        boolean a = vsbVar.h0.a();
        ImageView imageView = vsbVar.R0;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final void accept(Object obj) {
        ((cw8) obj).b((bv8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return pef.b((List) ((Collection) obj2), new dx6(((qv7) this.b).f, obj));
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                final ej7 ej7Var = (ej7) obj;
                if (i >= ej7Var.M && i < ej7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final ug7 ug7Var = (ug7) ej7Var.y.get(i - ej7Var.M);
                    final long B0 = ug7.B0(ug7Var.k);
                    final boolean D = gl3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ej7Var.getResourceProvider(), ej7Var.getParentActivity());
                    if (ug7Var.B4()) {
                        if (D) {
                            i2 = 2131747392;
                        } else {
                            i2 = 2131747417;
                        }
                        arrayList.add(on6.M0(i2, null));
                        if (D) {
                            i3 = 2131232280;
                        } else {
                            i3 = 2131232102;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        y40.t(null, 2131743069, arrayList, 2131232269, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = cm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ka;
                            ug7 ug7Var2 = ug7Var;
                            boolean B4 = ug7Var2.B4();
                            e eVar = ej7.this;
                            boolean z = D;
                            long j = B0;
                            if (B4) {
                                if (z) {
                                    ka = ProfileActivity.i3(j);
                                } else {
                                    ka = zw1.ka(j);
                                }
                                eVar.presentFragment(ka);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", ug7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new zw1(bundle));
                            }
                        }
                    };
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.T = charSequenceArr;
                    eeVar.U = iArr;
                    eeVar.Q = onClickListener;
                    ej7Var.showDialog(eeVar);
                }
                return false;
            default:
                l48 l48Var = (l48) obj;
                if (view instanceof k48) {
                    k48 k48Var = (k48) view;
                    l48Var.j0(k48Var.e);
                    k48Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final TLRPC.Document e(TLRPC.Document document) {
        xw6 xw6Var = (xw6) this.b;
        xw6Var.b();
        TL_map.mapIndex j = xw6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        nn6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override
    public final void f(u87 u87Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                Bundle bundle = Bundle.EMPTY;
                u87Var.a(i, (mqa) obj);
                return;
            default:
                u87Var.f(i, (nv8) obj);
                return;
        }
    }

    @Override
    public final void g(cw8 cw8Var, v87 v87Var) {
        ((kx2) this.b).accept(cw8Var);
    }

    @Override
    public final long get() {
        return ((ah3) this.b).K();
    }

    @Override
    public final void h(float f) {
        rz6 rz6Var = (rz6) this.b;
        zyc zycVar = rz6Var.i1.b;
        if (zycVar.f != f) {
            zycVar.f = f;
            zycVar.c(false);
        }
        rz6Var.G0(rz6Var.g0);
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                jb7 jb7Var = (jb7) obj;
                if (w97Var.i()) {
                    return jz5.b;
                }
                w97Var.t();
                jb7Var.g(w97Var.t, v87Var);
                pb7.W(w97Var, v87Var, i, new lra(0));
                return jz5.b;
            default:
                return w97Var.o(v87Var, uz5.u((g57) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        p07 p07Var = (p07) this.b;
        String str = p07Var.i;
        if (str == null) {
            str = p07Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        v88 v88Var;
        v88 v88Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                nsb nsbVar = (nsb) obj3;
                zqc zqcVar = (zqc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = zqcVar.d;
                aqb aqbVar = (aqb) zqcVar.H;
                nsbVar.d(false, true);
                qtb qtbVar = nsbVar.S;
                if (aqbVar != qtbVar.O1 && !qtbVar.b2) {
                    qtbVar.h1.setSelected(i3);
                    qtbVar.b2 = true;
                    do7 do7Var = new do7(qtbVar, i3, (byte) 27);
                    vsb vsbVar = qtbVar.z1;
                    aqb aqbVar2 = qtbVar.O1;
                    if (vsbVar != null && aqbVar2 != null) {
                        if (!vsbVar.l0()) {
                            do7Var.run();
                            return;
                        }
                        aqbVar2.f();
                        Utilities.g.b(new xma(qtbVar, vsbVar, aqbVar2.i0, aqbVar2.j0, aqbVar2, vsbVar.s0.getPainting().E, vsbVar.l0(), do7Var, (byte) 2));
                        return;
                    }
                    do7Var.run();
                    return;
                }
                return;
            case 25:
                w88 w88Var = (w88) obj3;
                zqc zqcVar2 = (zqc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = zqcVar2.d;
                if (i4 == -1) {
                    boolean z = !w88Var.d;
                    w88Var.d = z;
                    ((f3c) view2).setChecked(z);
                    w88Var.a.k3.O(true);
                    w88Var.h0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = w88Var.n;
                    eVar.c = new cd5(w88Var, view2, (byte) 17);
                    w88Var.presentFragment((e) eVar);
                    return;
                } else if (zqcVar2.a == 5 && i4 >= 0 && i4 < w88Var.f.length) {
                    if (!on6.a0 ? floatValue >= view2.getMeasuredWidth() - cm.M(76.0f) : floatValue <= cm.M(76.0f)) {
                        if (w88Var.f[zqcVar2.d].isEmpty()) {
                            ((g38) view2).setChecked(true);
                            w88Var.f[zqcVar2.d].add(new v88(0, 1439));
                            w88Var.g0(zqcVar2.d);
                        } else {
                            w88Var.f[zqcVar2.d].clear();
                            ((g38) view2).setChecked(false);
                        }
                        ((g38) view2).setValue(w88.k0(w88Var.f[zqcVar2.d]));
                        w88Var.h0(true);
                        return;
                    }
                    int i5 = (zqcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < w88Var.f[i5].size(); i7++) {
                        if (((v88) w88Var.f[i5].get(i7)).b > i6) {
                            i6 = ((v88) w88Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (zqcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < w88Var.f[i8].size(); i10++) {
                        if (((v88) w88Var.f[i8].get(i10)).a < i9) {
                            i9 = ((v88) w88Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = zqcVar2.m;
                    ArrayList arrayList = w88Var.f[zqcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = w88Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    y88 y88Var = new y88(charSequence, arrayList, max, i11, 28 - i12);
                    y88Var.f = new p88(w88Var, (byte) 1);
                    y88Var.h = new j18(w88Var, zqcVar2, (byte) 12);
                    w88Var.presentFragment(y88Var);
                    return;
                } else {
                    return;
                }
            default:
                final y88 y88Var2 = (y88) obj3;
                zqc zqcVar3 = (zqc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = y88Var2.c;
                int i15 = y88Var2.d;
                ArrayList arrayList3 = y88Var2.b;
                int i16 = zqcVar3.d;
                if (i16 == -1) {
                    y88Var2.r = !y88Var2.r;
                    arrayList3.clear();
                    if (y88Var2.r) {
                        arrayList3.add(new v88(0, 1439));
                    }
                    f3c f3cVar = (f3c) view3;
                    boolean z2 = y88Var2.r;
                    zqcVar3.e = z2;
                    f3cVar.setChecked(z2);
                    boolean z3 = y88Var2.r;
                    if (z3) {
                        i2 = j6c.Z5;
                    } else {
                        i2 = j6c.Y5;
                    }
                    f3cVar.b(j6c.v0(null, i2, false), z3);
                    y88Var2.n.k3.O(true);
                    p88 p88Var = y88Var2.f;
                    if (p88Var != null) {
                        p88Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !y88Var2.g0()) {
                        int i17 = ((v88) y40.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new v88(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (y88Var2.g0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new v88(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    p88 p88Var2 = y88Var2.f;
                    if (p88Var2 != null) {
                        p88Var2.run();
                    }
                    y88Var2.n.k3.O(true);
                    return;
                } else if (zqcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        v88Var = (v88) arrayList3.get(i18);
                    } else {
                        v88Var = null;
                    }
                    final v88 v88Var3 = (v88) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        v88Var2 = (v88) arrayList3.get(i19);
                    } else {
                        v88Var2 = null;
                    }
                    int i20 = zqcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = y88Var2.getParentActivity();
                        String M0 = on6.M0(2131752725, null);
                        int i21 = v88Var3.a;
                        if (v88Var != null) {
                            i14 = v88Var.b + 1;
                        }
                        ek.U(parentActivity, M0, i21, i14, v88Var3.b - 1, new yvc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                v88 v88Var4 = v88Var3;
                                View view4 = view3;
                                y88 y88Var3 = y88Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = y88Var3.h0();
                                        int intValue = num4.intValue();
                                        v88Var4.a = intValue;
                                        ((b3c) view4).w(v88.a(intValue), true);
                                        if (h0 != y88Var3.h0()) {
                                            y88Var3.n.k3.O(true);
                                        }
                                        p88 p88Var3 = y88Var3.f;
                                        if (p88Var3 != null) {
                                            p88Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = y88Var3.h0();
                                        int intValue2 = num4.intValue();
                                        v88Var4.b = intValue2;
                                        ((b3c) view4).w(v88.a(intValue2), true);
                                        if (h02 != y88Var3.h0()) {
                                            y88Var3.n.k3.O(true);
                                        }
                                        p88 p88Var4 = y88Var3.f;
                                        if (p88Var4 != null) {
                                            p88Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = y88Var2.getParentActivity();
                        String M02 = on6.M0(2131752731, null);
                        int i22 = v88Var3.b;
                        int i23 = v88Var3.a + 1;
                        if (v88Var2 != null) {
                            i15 = v88Var2.a - 1;
                        }
                        ek.U(parentActivity2, M02, i22, i23, i15, new yvc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                v88 v88Var4 = v88Var3;
                                View view4 = view3;
                                y88 y88Var3 = y88Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = y88Var3.h0();
                                        int intValue = num4.intValue();
                                        v88Var4.a = intValue;
                                        ((b3c) view4).w(v88.a(intValue), true);
                                        if (h0 != y88Var3.h0()) {
                                            y88Var3.n.k3.O(true);
                                        }
                                        p88 p88Var3 = y88Var3.f;
                                        if (p88Var3 != null) {
                                            p88Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = y88Var3.h0();
                                        int intValue2 = num4.intValue();
                                        v88Var4.b = intValue2;
                                        ((b3c) view4).w(v88.a(intValue2), true);
                                        if (h02 != y88Var3.h0()) {
                                            y88Var3.n.k3.O(true);
                                        }
                                        p88 p88Var4 = y88Var3.f;
                                        if (p88Var4 != null) {
                                            p88Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new v88(0, 1439));
                        }
                        y88Var2.n.k3.O(true);
                        p88 p88Var3 = y88Var2.f;
                        if (p88Var3 != null) {
                            p88Var3.run();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void o(int i) {
        d48 d48Var = (d48) this.b;
        if (d48Var.f == null && !d48Var.h.e()) {
            d48Var.n.c.c();
        }
        d48Var.f();
    }

    @Override
    public final void p(ee eeVar, int i) {
        v2a v2aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((f48) obj).run();
                return;
            case 22:
            default:
                ((bc8) obj).a.X1.p();
                return;
            case 23:
                l48 l48Var = ((i48) obj).b;
                SparseArray sparseArray = l48Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    j48 j48Var = (j48) sparseArray.valueAt(i2);
                    TLRPC.Document document = j48Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        t2a t2aVar = l48Var.getMediaDataController().D0;
                        TLRPC.Document document2 = j48Var.e;
                        ArrayList arrayList2 = t2aVar.e;
                        if (document2 != null) {
                            if (!t2aVar.f) {
                                t2aVar.f(true);
                                t2aVar.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((s2a) arrayList2.get(i3)).a != null && ((s2a) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (j48Var.g != null && (v2aVar = (v2a) l48Var.getMediaDataController().d0.get(j48Var.g)) != null) {
                        v2aVar.c = true;
                        v2aVar.a();
                        int i4 = v2aVar.a;
                        kj4 H = kj4.H(i4);
                        String str = v2aVar.b;
                        H.b(str, false);
                        l47.d0(i4).k1(str, null, true);
                    }
                    if (j48Var == l48Var.K) {
                        l48Var.Q = null;
                        l48Var.K = (j48) l48Var.b.get(0);
                        l48Var.L = true;
                    }
                    l48Var.a.remove(j48Var);
                    l48Var.c.remove(j48Var);
                }
                l48Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    saveringtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    saveringtone.unsave = true;
                    l48Var.getConnectionsManager().sendRequest(saveringtone, new hi2((byte) 0));
                }
                l48Var.k0();
                l48Var.p0();
                l48Var.e.f();
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null) {
                musicPlayerService.a(ug7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    public vw6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
