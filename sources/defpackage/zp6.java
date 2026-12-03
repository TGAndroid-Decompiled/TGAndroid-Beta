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
public final class zp6 implements sa4, pm4, tdb, t17, kv2, l37, i37, NativeLifecycleLock.NativeDisposer, bc9, oj, um7, qo6, nic, hr5, a1a, md, zec, id1, vx4 {
    public final byte a;
    public final Object b;

    public zp6(tea teaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = teaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        ((cq6) this.b).c0();
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            s87 s87Var = MediaController.y().v0;
            if (s87Var != null) {
                musicPlayerService.a(s87Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((tl8) obj).c((tk8) this.b);
    }

    @Override
    public final void b(s07 s07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                s07Var.a(i, (tea) obj);
                return;
            default:
                s07Var.f(i, (el8) obj);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final bb7 bb7Var = (bb7) obj;
                if (i >= bb7Var.J && i < bb7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final s87 s87Var = (s87) bb7Var.y.get(i - bb7Var.J);
                    final long B0 = s87.B0(s87Var.k);
                    final boolean D = uh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bb7Var.getResourceProvider(), bb7Var.getParentActivity());
                    if (s87Var.w4()) {
                        if (D) {
                            i2 = 2131747500;
                        } else {
                            i2 = 2131747525;
                        }
                        arrayList.add(of6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        z00.s(null, 2131743188, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = ol.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            s87 s87Var2 = s87Var;
                            boolean w4 = s87Var2.w4();
                            e eVar = bb7.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                if (z) {
                                    ga = ProfileActivity.Q2(j);
                                } else {
                                    ga = bw1.ga(j);
                                }
                                eVar.presentFragment(ga);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", s87Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new bw1(bundle));
                            }
                        }
                    };
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.Q = charSequenceArr;
                    pdVar.R = iArr;
                    pdVar.N = onClickListener;
                    bb7Var.showDialog(pdVar);
                }
                return false;
            default:
                xu7 xu7Var = (xu7) obj;
                if (view instanceof wu7) {
                    wu7 wu7Var = (wu7) view;
                    xu7Var.c0(wu7Var.e);
                    wu7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final Object d(Object obj, Object obj2) {
        return jze.b((List) ((Collection) obj2), new mo6(((hn7) this.b).f, obj));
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
    public final void e(tl8 tl8Var, t07 t07Var) {
        ((kv2) this.b).accept(tl8Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        ry7 ry7Var;
        ry7 ry7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                jgb jgbVar = (jgb) obj3;
                bec becVar = (bec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = becVar.d;
                vdb vdbVar = (vdb) becVar.H;
                jgbVar.d(false, true);
                nhb nhbVar = jgbVar.P;
                if (vdbVar != nhbVar.L1 && !nhbVar.Y1) {
                    nhbVar.e1.setSelected(i3);
                    nhbVar.Y1 = true;
                    mi7 mi7Var = new mi7(nhbVar, i3, (byte) 23);
                    rgb rgbVar = nhbVar.w1;
                    vdb vdbVar2 = nhbVar.L1;
                    if (rgbVar != null && vdbVar2 != null) {
                        if (!rgbVar.t0()) {
                            mi7Var.run();
                            return;
                        }
                        vdbVar2.f();
                        Utilities.g.c(new lba(nhbVar, rgbVar, vdbVar2.i0, vdbVar2.j0, vdbVar2, rgbVar.I0.getPainting().E, rgbVar.t0(), mi7Var, (byte) 2));
                        return;
                    }
                    mi7Var.run();
                    return;
                }
                return;
            case 23:
                sy7 sy7Var = (sy7) obj3;
                bec becVar2 = (bec) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = becVar2.d;
                if (i4 == -1) {
                    boolean z = !sy7Var.d;
                    sy7Var.d = z;
                    ((tqb) view2).setChecked(z);
                    sy7Var.a.g3.O(true);
                    sy7Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = sy7Var.n;
                    eVar.c = new t65(sy7Var, view2, (byte) 15);
                    sy7Var.presentFragment((e) eVar);
                    return;
                } else if (becVar2.a == 5 && i4 >= 0 && i4 < sy7Var.f.length) {
                    if (!of6.a0 ? floatValue >= view2.getMeasuredWidth() - ol.M(76.0f) : floatValue <= ol.M(76.0f)) {
                        if (sy7Var.f[becVar2.d].isEmpty()) {
                            ((pt7) view2).setChecked(true);
                            sy7Var.f[becVar2.d].add(new ry7(0, 1439));
                            sy7Var.Z(becVar2.d);
                        } else {
                            sy7Var.f[becVar2.d].clear();
                            ((pt7) view2).setChecked(false);
                        }
                        ((pt7) view2).setValue(sy7.d0(sy7Var.f[becVar2.d]));
                        sy7Var.a0(true);
                        return;
                    }
                    int i5 = (becVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < sy7Var.f[i5].size(); i7++) {
                        if (((ry7) sy7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((ry7) sy7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (becVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < sy7Var.f[i8].size(); i10++) {
                        if (((ry7) sy7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((ry7) sy7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = becVar2.m;
                    ArrayList arrayList = sy7Var.f[becVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = sy7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    uy7 uy7Var = new uy7(charSequence, arrayList, max, i11, 28 - i12);
                    uy7Var.f = new nf7(sy7Var, (byte) 20);
                    uy7Var.h = new rp7(sy7Var, becVar2, (byte) 17);
                    sy7Var.presentFragment(uy7Var);
                    return;
                } else {
                    return;
                }
            default:
                final uy7 uy7Var2 = (uy7) obj3;
                bec becVar3 = (bec) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = uy7Var2.c;
                int i15 = uy7Var2.d;
                ArrayList arrayList3 = uy7Var2.b;
                int i16 = becVar3.d;
                if (i16 == -1) {
                    uy7Var2.r = !uy7Var2.r;
                    arrayList3.clear();
                    if (uy7Var2.r) {
                        arrayList3.add(new ry7(0, 1439));
                    }
                    tqb tqbVar = (tqb) view3;
                    boolean z2 = uy7Var2.r;
                    becVar3.e = z2;
                    tqbVar.setChecked(z2);
                    boolean z3 = uy7Var2.r;
                    if (z3) {
                        i2 = wtb.f6;
                    } else {
                        i2 = wtb.e6;
                    }
                    tqbVar.b(wtb.w0(null, i2, false), z3);
                    uy7Var2.n.g3.O(true);
                    nf7 nf7Var = uy7Var2.f;
                    if (nf7Var != null) {
                        nf7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !uy7Var2.Z()) {
                        int i17 = ((ry7) z00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new ry7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (uy7Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new ry7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    nf7 nf7Var2 = uy7Var2.f;
                    if (nf7Var2 != null) {
                        nf7Var2.run();
                    }
                    uy7Var2.n.g3.O(true);
                    return;
                } else if (becVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        ry7Var = (ry7) arrayList3.get(i18);
                    } else {
                        ry7Var = null;
                    }
                    final ry7 ry7Var3 = (ry7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        ry7Var2 = (ry7) arrayList3.get(i19);
                    } else {
                        ry7Var2 = null;
                    }
                    int i20 = becVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = uy7Var2.getParentActivity();
                        String M0 = of6.M0(2131752723, null);
                        int i21 = ry7Var3.a;
                        if (ry7Var != null) {
                            i14 = ry7Var.b + 1;
                        }
                        qj.U(parentActivity, M0, i21, i14, ry7Var3.b - 1, new pic() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                ry7 ry7Var4 = ry7Var3;
                                View view4 = view3;
                                uy7 uy7Var3 = uy7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = uy7Var3.a0();
                                        int intValue = num4.intValue();
                                        ry7Var4.a = intValue;
                                        ((pqb) view4).w(ry7.a(intValue), true);
                                        if (a0 != uy7Var3.a0()) {
                                            uy7Var3.n.g3.O(true);
                                        }
                                        nf7 nf7Var3 = uy7Var3.f;
                                        if (nf7Var3 != null) {
                                            nf7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = uy7Var3.a0();
                                        int intValue2 = num4.intValue();
                                        ry7Var4.b = intValue2;
                                        ((pqb) view4).w(ry7.a(intValue2), true);
                                        if (a02 != uy7Var3.a0()) {
                                            uy7Var3.n.g3.O(true);
                                        }
                                        nf7 nf7Var4 = uy7Var3.f;
                                        if (nf7Var4 != null) {
                                            nf7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = uy7Var2.getParentActivity();
                        String M02 = of6.M0(2131752729, null);
                        int i22 = ry7Var3.b;
                        int i23 = ry7Var3.a + 1;
                        if (ry7Var2 != null) {
                            i15 = ry7Var2.a - 1;
                        }
                        qj.U(parentActivity2, M02, i22, i23, i15, new pic() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                ry7 ry7Var4 = ry7Var3;
                                View view4 = view3;
                                uy7 uy7Var3 = uy7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = uy7Var3.a0();
                                        int intValue = num4.intValue();
                                        ry7Var4.a = intValue;
                                        ((pqb) view4).w(ry7.a(intValue), true);
                                        if (a0 != uy7Var3.a0()) {
                                            uy7Var3.n.g3.O(true);
                                        }
                                        nf7 nf7Var3 = uy7Var3.f;
                                        if (nf7Var3 != null) {
                                            nf7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = uy7Var3.a0();
                                        int intValue2 = num4.intValue();
                                        ry7Var4.b = intValue2;
                                        ((pqb) view4).w(ry7.a(intValue2), true);
                                        if (a02 != uy7Var3.a0()) {
                                            uy7Var3.n.g3.O(true);
                                        }
                                        nf7 nf7Var4 = uy7Var3.f;
                                        if (nf7Var4 != null) {
                                            nf7Var4.run();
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
                            arrayList3.add(new ry7(0, 1439));
                        }
                        uy7Var2.n.g3.O(true);
                        nf7 nf7Var3 = uy7Var2.f;
                        if (nf7Var3 != null) {
                            nf7Var3.run();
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
    public final void g(float f) {
        zq6 zq6Var = (zq6) this.b;
        alc alcVar = zq6Var.f1.b;
        if (alcVar.f != f) {
            alcVar.f = f;
            alcVar.c(false);
        }
        zq6Var.G0(zq6Var.d0);
    }

    @Override
    public final long get() {
        return ((bo4) this.b).r();
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        ks6 ks6Var = (ks6) this.b;
        String str = ks6Var.i;
        if (str == null) {
            str = ks6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void i() {
        float f;
        rgb rgbVar = (rgb) this.b;
        TextView textView = rgbVar.i1;
        boolean a = rgbVar.x0.a();
        ImageView imageView = rgbVar.h1;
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
    public final Object j(Object obj) {
        ml7 ml7Var = (ml7) obj;
        return Float.valueOf(((on4) this.b).a / 100.0f);
    }

    @Override
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                i37 i37Var = (i37) obj;
                if (u17Var.i()) {
                    return wr5.b;
                }
                u17Var.t();
                i37Var.e(u17Var.t, t07Var);
                o37.W(u17Var, t07Var, i, new sfa(0));
                return wr5.b;
            default:
                return u17Var.o(t07Var, is5.u((bx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        is9 is9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((ru7) obj).run();
                return;
            case 22:
                xu7 xu7Var = ((uu7) obj).b;
                SparseArray sparseArray = xu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    vu7 vu7Var = (vu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = vu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        gs9 gs9Var = xu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = vu7Var.e;
                        ArrayList arrayList2 = gs9Var.e;
                        if (document2 != null) {
                            if (!gs9Var.f) {
                                gs9Var.f(true);
                                gs9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((fs9) arrayList2.get(i3)).a != null && ((fs9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (vu7Var.g != null && (is9Var = (is9) xu7Var.getMediaDataController().a0.get(vu7Var.g)) != null) {
                        is9Var.c = true;
                        is9Var.a();
                        int i4 = is9Var.a;
                        pe4 H = pe4.H(i4);
                        String str = is9Var.b;
                        H.b(str, false);
                        gw6.d0(i4).k1(str, null, true);
                    }
                    if (vu7Var == xu7Var.H) {
                        xu7Var.N = null;
                        xu7Var.H = (vu7) xu7Var.b.get(0);
                        xu7Var.I = true;
                    }
                    xu7Var.a.remove(vu7Var);
                    xu7Var.c.remove(vu7Var);
                }
                xu7Var.getMediaDataController().A0.h();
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
                    xu7Var.getConnectionsManager().sendRequest(saveringtone, new ng2((byte) 0));
                }
                xu7Var.d0();
                xu7Var.i0();
                xu7Var.e.f();
                pdVar.dismiss();
                return;
            case 27:
                ((u18) obj).a.n2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                lka.q = "";
                lka.v = false;
                lka.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof nsb) {
                            uub.X(((nsb) childAt).getTextView(), wtb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ds7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void o(int i) {
        pu7 pu7Var = (pu7) this.b;
        if (pu7Var.f == null && !pu7Var.h.e()) {
            pu7Var.n.c.c();
        }
        pu7Var.f();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        cb7 cb7Var = (cb7) this.b;
        if (z) {
            long j = i;
            if (cb7Var.s1 != j) {
                cb7Var.s1 = j;
                cb7Var.m1.setText(cb7.A0(j));
            }
            cb7Var.z0(true);
        }
    }

    public zp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
