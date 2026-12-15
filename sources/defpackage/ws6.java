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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class ws6 implements qb4, vn4, gib, f47, ew2, w57, t57, NativeLifecycleLock.NativeDisposer, wf9, bk, ip7, nr6, anc, au5, r4a, vd, jjc, wd1, gz4 {
    public final byte a;
    public final Object b;

    public ws6(pia piaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = piaVar;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        rd7 rd7Var = (rd7) this.b;
        if (z) {
            long j = i;
            if (rd7Var.s1 != j) {
                rd7Var.s1 = j;
                rd7Var.m1.setText(rd7.A0(j));
            }
            rd7Var.z0(true);
        }
    }

    @Override
    public final wo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void accept(Object obj) {
        ((lp8) obj).b((lo8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final od7 od7Var = (od7) obj;
                if (i >= od7Var.J && i < od7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final db7 db7Var = (db7) od7Var.y.get(i - od7Var.J);
                    final long B0 = db7.B0(db7Var.k);
                    final boolean D = si3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, od7Var.getResourceProvider(), od7Var.getParentActivity());
                    if (db7Var.y4()) {
                        if (D) {
                            i2 = 2131747428;
                        } else {
                            i2 = 2131747453;
                        }
                        arrayList.add(ki6.M0(i2, null));
                        if (D) {
                            i3 = 2131232276;
                        } else {
                            i3 = 2131232098;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        o40.t(null, 2131743105, arrayList, 2131232265, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = bm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e da;
                            db7 db7Var2 = db7Var;
                            boolean y4 = db7Var2.y4();
                            e eVar = od7.this;
                            boolean z = D;
                            long j = B0;
                            if (y4) {
                                if (z) {
                                    da = ProfileActivity.b3(j);
                                } else {
                                    da = gw1.da(j);
                                }
                                eVar.presentFragment(da);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", db7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new gw1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    od7Var.showDialog(deVar);
                }
                return false;
            default:
                ky7 ky7Var = (ky7) obj;
                if (view instanceof jy7) {
                    jy7 jy7Var = (jy7) view;
                    ky7Var.d0(jy7Var.e);
                    jy7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void d(c37 c37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                c37Var.a(i, (pia) obj);
                return;
            default:
                c37Var.f(i, (wo8) obj);
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return c4f.b((List) ((Collection) obj2), new jr6(((vp7) this.b).f, obj));
    }

    @Override
    public final void f(lp8 lp8Var, d37 d37Var) {
        ((ew2) this.b).accept(lp8Var);
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        wu6 wu6Var = (wu6) this.b;
        String str = wu6Var.i;
        if (str == null) {
            str = wu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final long get() {
        return ((yl4) this.b).D();
    }

    @Override
    public final void h(float f) {
        wt6 wt6Var = (wt6) this.b;
        mpc mpcVar = wt6Var.f1.b;
        if (mpcVar.f != f) {
            mpcVar.f = f;
            mpcVar.c(false);
        }
        wt6Var.G0(wt6Var.d0);
    }

    @Override
    public final void i() {
        float f;
        dlb dlbVar = (dlb) this.b;
        TextView textView = dlbVar.P0;
        boolean a = dlbVar.e0.a();
        ImageView imageView = dlbVar.O0;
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
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        l28 l28Var;
        l28 l28Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                vkb vkbVar = (vkb) obj3;
                kic kicVar = (kic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = kicVar.d;
                iib iibVar = (iib) kicVar.H;
                vkbVar.d(false, true);
                zlb zlbVar = vkbVar.P;
                if (iibVar != zlbVar.L1 && !zlbVar.Y1) {
                    zlbVar.e1.setSelected(i3);
                    zlbVar.Y1 = true;
                    mi7 mi7Var = new mi7(zlbVar, i3, (byte) 27);
                    dlb dlbVar = zlbVar.w1;
                    iib iibVar2 = zlbVar.L1;
                    if (dlbVar != null && iibVar2 != null) {
                        if (!dlbVar.l0()) {
                            mi7Var.run();
                            return;
                        }
                        iibVar2.f();
                        Utilities.g.b(new dfa(zlbVar, dlbVar, iibVar2.i0, iibVar2.j0, iibVar2, dlbVar.p0.getPainting().E, dlbVar.l0(), mi7Var, (byte) 2));
                        return;
                    }
                    mi7Var.run();
                    return;
                }
                return;
            case 23:
                m28 m28Var = (m28) obj3;
                kic kicVar2 = (kic) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = kicVar2.d;
                if (i4 == -1) {
                    boolean z = !m28Var.d;
                    m28Var.d = z;
                    ((evb) view2).setChecked(z);
                    m28Var.a.h3.O(true);
                    m28Var.b0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = m28Var.n;
                    eVar.c = new o85(m28Var, view2, (byte) 17);
                    m28Var.presentFragment((e) eVar);
                    return;
                } else if (kicVar2.a == 5 && i4 >= 0 && i4 < m28Var.f.length) {
                    if (!ki6.a0 ? floatValue >= view2.getMeasuredWidth() - bm.M(76.0f) : floatValue <= bm.M(76.0f)) {
                        if (m28Var.f[kicVar2.d].isEmpty()) {
                            ((fx7) view2).setChecked(true);
                            m28Var.f[kicVar2.d].add(new l28(0, 1439));
                            m28Var.a0(kicVar2.d);
                        } else {
                            m28Var.f[kicVar2.d].clear();
                            ((fx7) view2).setChecked(false);
                        }
                        ((fx7) view2).setValue(m28.e0(m28Var.f[kicVar2.d]));
                        m28Var.b0(true);
                        return;
                    }
                    int i5 = (kicVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < m28Var.f[i5].size(); i7++) {
                        if (((l28) m28Var.f[i5].get(i7)).b > i6) {
                            i6 = ((l28) m28Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (kicVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < m28Var.f[i8].size(); i10++) {
                        if (((l28) m28Var.f[i8].get(i10)).a < i9) {
                            i9 = ((l28) m28Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = kicVar2.m;
                    ArrayList arrayList = m28Var.f[kicVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = m28Var.f[i13];
                        if (arrayList2 != null) {
                            i12 += Math.max(1, arrayList2.size());
                        }
                    }
                    o28 o28Var = new o28(charSequence, arrayList, max, i11, 28 - i12);
                    o28Var.f = new j28(m28Var, (byte) 0);
                    o28Var.h = new k28(m28Var, kicVar2, (byte) 0);
                    m28Var.presentFragment(o28Var);
                    return;
                } else {
                    return;
                }
            default:
                final o28 o28Var2 = (o28) obj3;
                kic kicVar3 = (kic) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = o28Var2.c;
                int i15 = o28Var2.d;
                ArrayList arrayList3 = o28Var2.b;
                int i16 = kicVar3.d;
                if (i16 == -1) {
                    o28Var2.r = !o28Var2.r;
                    arrayList3.clear();
                    if (o28Var2.r) {
                        arrayList3.add(new l28(0, 1439));
                    }
                    evb evbVar = (evb) view3;
                    boolean z2 = o28Var2.r;
                    kicVar3.e = z2;
                    evbVar.setChecked(z2);
                    boolean z3 = o28Var2.r;
                    if (z3) {
                        i2 = gyb.Z5;
                    } else {
                        i2 = gyb.Y5;
                    }
                    evbVar.b(gyb.v0(null, i2, false), z3);
                    o28Var2.n.h3.O(true);
                    j28 j28Var = o28Var2.f;
                    if (j28Var != null) {
                        j28Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !o28Var2.a0()) {
                        int i17 = ((l28) o40.h(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new l28(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (o28Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new l28(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    j28 j28Var2 = o28Var2.f;
                    if (j28Var2 != null) {
                        j28Var2.run();
                    }
                    o28Var2.n.h3.O(true);
                    return;
                } else if (kicVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        l28Var = (l28) arrayList3.get(i18);
                    } else {
                        l28Var = null;
                    }
                    final l28 l28Var3 = (l28) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        l28Var2 = (l28) arrayList3.get(i19);
                    } else {
                        l28Var2 = null;
                    }
                    int i20 = kicVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = o28Var2.getParentActivity();
                        String M0 = ki6.M0(2131752725, null);
                        int i21 = l28Var3.a;
                        if (l28Var != null) {
                            i14 = l28Var.b + 1;
                        }
                        dk.U(parentActivity, M0, i21, i14, l28Var3.b - 1, new cnc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                l28 l28Var4 = l28Var3;
                                View view4 = view3;
                                o28 o28Var3 = o28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = o28Var3.b0();
                                        int intValue = num4.intValue();
                                        l28Var4.a = intValue;
                                        ((avb) view4).w(l28.a(intValue), true);
                                        if (b0 != o28Var3.b0()) {
                                            o28Var3.n.h3.O(true);
                                        }
                                        j28 j28Var3 = o28Var3.f;
                                        if (j28Var3 != null) {
                                            j28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = o28Var3.b0();
                                        int intValue2 = num4.intValue();
                                        l28Var4.b = intValue2;
                                        ((avb) view4).w(l28.a(intValue2), true);
                                        if (b02 != o28Var3.b0()) {
                                            o28Var3.n.h3.O(true);
                                        }
                                        j28 j28Var4 = o28Var3.f;
                                        if (j28Var4 != null) {
                                            j28Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = o28Var2.getParentActivity();
                        String M02 = ki6.M0(2131752731, null);
                        int i22 = l28Var3.b;
                        int i23 = l28Var3.a + 1;
                        if (l28Var2 != null) {
                            i15 = l28Var2.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i15, new cnc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                l28 l28Var4 = l28Var3;
                                View view4 = view3;
                                o28 o28Var3 = o28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = o28Var3.b0();
                                        int intValue = num4.intValue();
                                        l28Var4.a = intValue;
                                        ((avb) view4).w(l28.a(intValue), true);
                                        if (b0 != o28Var3.b0()) {
                                            o28Var3.n.h3.O(true);
                                        }
                                        j28 j28Var3 = o28Var3.f;
                                        if (j28Var3 != null) {
                                            j28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = o28Var3.b0();
                                        int intValue2 = num4.intValue();
                                        l28Var4.b = intValue2;
                                        ((avb) view4).w(l28.a(intValue2), true);
                                        if (b02 != o28Var3.b0()) {
                                            o28Var3.n.h3.O(true);
                                        }
                                        j28 j28Var4 = o28Var3.f;
                                        if (j28Var4 != null) {
                                            j28Var4.run();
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
                            arrayList3.add(new l28(0, 1439));
                        }
                        o28Var2.n.h3.O(true);
                        j28 j28Var3 = o28Var2.f;
                        if (j28Var3 != null) {
                            j28Var3.run();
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
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                t57 t57Var = (t57) obj;
                if (g47Var.i()) {
                    return pu5.b;
                }
                g47Var.t();
                t57Var.f(g47Var.t, d37Var);
                z57.W(g47Var, d37Var, i, new pja(0));
                return pu5.b;
            default:
                return g47Var.o(d37Var, bv5.u((nz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final Object n(Object obj) {
        ao7 ao7Var = (ao7) obj;
        return Float.valueOf(((vo4) this.b).a / 100.0f);
    }

    @Override
    public final void o(de deVar, int i) {
        yv9 yv9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((ey7) obj).run();
                return;
            case 22:
                ky7 ky7Var = ((hy7) obj).b;
                SparseArray sparseArray = ky7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    iy7 iy7Var = (iy7) sparseArray.valueAt(i2);
                    TLRPC.Document document = iy7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        wv9 wv9Var = ky7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = iy7Var.e;
                        ArrayList arrayList2 = wv9Var.e;
                        if (document2 != null) {
                            if (!wv9Var.f) {
                                wv9Var.f(true);
                                wv9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((vv9) arrayList2.get(i3)).a != null && ((vv9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (iy7Var.g != null && (yv9Var = (yv9) ky7Var.getMediaDataController().a0.get(iy7Var.g)) != null) {
                        yv9Var.c = true;
                        yv9Var.a();
                        int i4 = yv9Var.a;
                        xf4 H = xf4.H(i4);
                        String str = yv9Var.b;
                        H.b(str, false);
                        sy6.d0(i4).k1(str, null, true);
                    }
                    if (iy7Var == ky7Var.H) {
                        ky7Var.N = null;
                        ky7Var.H = (iy7) ky7Var.b.get(0);
                        ky7Var.I = true;
                    }
                    ky7Var.a.remove(iy7Var);
                    ky7Var.c.remove(iy7Var);
                }
                ky7Var.getMediaDataController().A0.h();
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
                    ky7Var.getConnectionsManager().sendRequest(saveringtone, new eh2((byte) 0));
                }
                ky7Var.e0();
                ky7Var.j0();
                ky7Var.e.f();
                deVar.dismiss();
                return;
            case 27:
                ((n58) obj).a.U1.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                joa.r = "";
                joa.w = false;
                joa.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof ywb) {
                            izb.X(((ywb) childAt).getTextView(), gyb.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                uv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void s(int i) {
        cy7 cy7Var = (cy7) this.b;
        if (cy7Var.f == null && !cy7Var.h.e()) {
            cy7Var.n.c.c();
        }
        cy7Var.f();
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            db7 db7Var = MediaController.y().v0;
            if (db7Var != null) {
                musicPlayerService.a(db7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((zs6) this.b).d0();
    }

    @Override
    public final wo6 u1() {
        return null;
    }

    public ws6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
