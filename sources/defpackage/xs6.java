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
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_map;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class xs6 implements we, hg4, ay6, ts4, zrb, hb7, ny2, zc7, wc7, NativeLifecycleLock.NativeDisposer, ko9, cl, ow7, ry6, iyc, b06, vda, p78 {
    public final byte a;
    public final Object b;

    public xs6(dsa dsaVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = dsaVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        tk7 tk7Var = (tk7) this.b;
        if (z) {
            long j = i;
            if (tk7Var.v1 != j) {
                tk7Var.v1 = j;
                tk7Var.p1.setText(tk7.B0(j));
            }
            tk7Var.A0(true);
        }
    }

    @Override
    public final mv6 H0() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((px8) obj).b((ow8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return chf.b((List) ((Collection) obj2), new ny6(((bx7) this.b).f, obj));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final qk7 qk7Var = (qk7) obj;
                if (i >= qk7Var.M && i < qk7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final fi7 fi7Var = (fi7) qk7Var.y.get(i - qk7Var.M);
                    final long E0 = fi7.E0(fi7Var.k);
                    final boolean D = km3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qk7Var.getResourceProvider(), qk7Var.getParentActivity());
                    if (fi7Var.I4()) {
                        if (D) {
                            i2 = 2131747348;
                        } else {
                            i2 = 2131747373;
                        }
                        arrayList.add(xo6.M0(i2, null));
                        if (D) {
                            i3 = 2131232281;
                        } else {
                            i3 = 2131232103;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        y50.t(null, 2131742993, arrayList, 2131232270, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = cn.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e na;
                            fi7 fi7Var2 = fi7Var;
                            boolean I4 = fi7Var2.I4();
                            e eVar = qk7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                if (z) {
                                    na = ProfileActivity.m3(j);
                                } else {
                                    na = yx1.na(j);
                                }
                                eVar.presentFragment(na);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", fi7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new yx1(bundle));
                            }
                        }
                    };
                    ef efVar = alertDialog$Builder.a;
                    efVar.T = charSequenceArr;
                    efVar.U = iArr;
                    efVar.Q = onClickListener;
                    qk7Var.showDialog(efVar);
                }
                return false;
            default:
                a68 a68Var = (a68) obj;
                if (view instanceof z58) {
                    z58 z58Var = (z58) view;
                    a68Var.j0(z58Var.e);
                    z58Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final TLRPC.Document e(TLRPC.Document document) {
        hy6 hy6Var = (hy6) this.b;
        hy6Var.b();
        TL_map.mapIndex j = hy6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        wo6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override
    public final void f(ga7 ga7Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                ga7Var.a(i, (dsa) obj);
                return;
            default:
                ga7Var.f(i, (ax8) obj);
                return;
        }
    }

    @Override
    public final void g(px8 px8Var, ha7 ha7Var) {
        ((ny2) this.b).accept(px8Var);
    }

    @Override
    public final void i(float f) {
        c17 c17Var = (c17) this.b;
        k1d k1dVar = c17Var.i1.b;
        if (k1dVar.f != f) {
            k1dVar.f = f;
            k1dVar.c(false);
        }
        c17Var.G0(c17Var.g0);
    }

    @Override
    public final boolean i1(int i) {
        return true;
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        a27 a27Var = (a27) this.b;
        String str = a27Var.i;
        if (str == null) {
            str = a27Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void l(int i) {
        s58 s58Var = (s58) this.b;
        if (s58Var.f == null && !s58Var.h.e()) {
            s58Var.n.c.c();
        }
        s58Var.f();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        ka8 ka8Var;
        ka8 ka8Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                oub oubVar = (oub) obj3;
                htc htcVar = (htc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = htcVar.d;
                bsb bsbVar = (bsb) htcVar.H;
                oubVar.d(false, true);
                svb svbVar = oubVar.S;
                if (bsbVar != svbVar.O1 && !svbVar.b2) {
                    svbVar.h1.setSelected(i3);
                    svbVar.b2 = true;
                    ds7 ds7Var = new ds7(svbVar, i3, (byte) 27);
                    xub xubVar = svbVar.z1;
                    bsb bsbVar2 = svbVar.O1;
                    if (xubVar != null && bsbVar2 != null) {
                        if (!xubVar.l0()) {
                            ds7Var.run();
                            return;
                        }
                        bsbVar2.f();
                        Utilities.g.b(new ooa(svbVar, xubVar, bsbVar2.i0, bsbVar2.j0, bsbVar2, xubVar.s0.getPainting().E, xubVar.l0(), ds7Var, (byte) 2));
                        return;
                    }
                    ds7Var.run();
                    return;
                }
                return;
            case 28:
                la8 la8Var = (la8) obj3;
                htc htcVar2 = (htc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = htcVar2.d;
                if (i4 == -1) {
                    boolean z = !la8Var.d;
                    la8Var.d = z;
                    ((g5c) view2).setChecked(z);
                    la8Var.a.j3.O(true);
                    la8Var.h0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = la8Var.n;
                    eVar.c = new je5(la8Var, view2, (byte) 20);
                    la8Var.presentFragment((e) eVar);
                    return;
                } else if (htcVar2.a == 5 && i4 >= 0 && i4 < la8Var.f.length) {
                    if (!xo6.a0 ? floatValue >= view2.getMeasuredWidth() - cn.M(76.0f) : floatValue <= cn.M(76.0f)) {
                        if (la8Var.f[htcVar2.d].isEmpty()) {
                            ((u48) view2).setChecked(true);
                            la8Var.f[htcVar2.d].add(new ka8(0, 1439));
                            la8Var.g0(htcVar2.d);
                        } else {
                            la8Var.f[htcVar2.d].clear();
                            ((u48) view2).setChecked(false);
                        }
                        ((u48) view2).setValue(la8.k0(la8Var.f[htcVar2.d]));
                        la8Var.h0(true);
                        return;
                    }
                    int i5 = (htcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < la8Var.f[i5].size(); i7++) {
                        if (((ka8) la8Var.f[i5].get(i7)).b > i6) {
                            i6 = ((ka8) la8Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (htcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < la8Var.f[i8].size(); i10++) {
                        if (((ka8) la8Var.f[i8].get(i10)).a < i9) {
                            i9 = ((ka8) la8Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = htcVar2.m;
                    ArrayList arrayList = la8Var.f[htcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = la8Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    na8 na8Var = new na8(charSequence, arrayList, max, i11, 28 - i12);
                    na8Var.f = new x28(la8Var, (byte) 7);
                    na8Var.h = new d28(la8Var, htcVar2, (byte) 15);
                    la8Var.presentFragment(na8Var);
                    return;
                } else {
                    return;
                }
            default:
                final na8 na8Var2 = (na8) obj3;
                htc htcVar3 = (htc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = na8Var2.c;
                int i15 = na8Var2.d;
                ArrayList arrayList3 = na8Var2.b;
                int i16 = htcVar3.d;
                if (i16 == -1) {
                    na8Var2.r = !na8Var2.r;
                    arrayList3.clear();
                    if (na8Var2.r) {
                        arrayList3.add(new ka8(0, 1439));
                    }
                    g5c g5cVar = (g5c) view3;
                    boolean z2 = na8Var2.r;
                    htcVar3.e = z2;
                    g5cVar.setChecked(z2);
                    boolean z3 = na8Var2.r;
                    if (z3) {
                        i2 = l8c.Z5;
                    } else {
                        i2 = l8c.Y5;
                    }
                    g5cVar.b(l8c.v0(null, i2, false), z3);
                    na8Var2.n.j3.O(true);
                    x28 x28Var = na8Var2.f;
                    if (x28Var != null) {
                        x28Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !na8Var2.g0()) {
                        int i17 = ((ka8) y50.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new ka8(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (na8Var2.g0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new ka8(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    x28 x28Var2 = na8Var2.f;
                    if (x28Var2 != null) {
                        x28Var2.run();
                    }
                    na8Var2.n.j3.O(true);
                    return;
                } else if (htcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        ka8Var = (ka8) arrayList3.get(i18);
                    } else {
                        ka8Var = null;
                    }
                    final ka8 ka8Var3 = (ka8) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        ka8Var2 = (ka8) arrayList3.get(i19);
                    } else {
                        ka8Var2 = null;
                    }
                    int i20 = htcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = na8Var2.getParentActivity();
                        String M0 = xo6.M0(2131752693, null);
                        int i21 = ka8Var3.a;
                        if (ka8Var != null) {
                            i14 = ka8Var.b + 1;
                        }
                        el.U(parentActivity, M0, i21, i14, ka8Var3.b - 1, new kyc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                ka8 ka8Var4 = ka8Var3;
                                View view4 = view3;
                                na8 na8Var3 = na8Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = na8Var3.h0();
                                        int intValue = num4.intValue();
                                        ka8Var4.a = intValue;
                                        ((c5c) view4).w(ka8.a(intValue), true);
                                        if (h0 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var3 = na8Var3.f;
                                        if (x28Var3 != null) {
                                            x28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = na8Var3.h0();
                                        int intValue2 = num4.intValue();
                                        ka8Var4.b = intValue2;
                                        ((c5c) view4).w(ka8.a(intValue2), true);
                                        if (h02 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var4 = na8Var3.f;
                                        if (x28Var4 != null) {
                                            x28Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = na8Var2.getParentActivity();
                        String M02 = xo6.M0(2131752699, null);
                        int i22 = ka8Var3.b;
                        int i23 = ka8Var3.a + 1;
                        if (ka8Var2 != null) {
                            i15 = ka8Var2.a - 1;
                        }
                        el.U(parentActivity2, M02, i22, i23, i15, new kyc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                ka8 ka8Var4 = ka8Var3;
                                View view4 = view3;
                                na8 na8Var3 = na8Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = na8Var3.h0();
                                        int intValue = num4.intValue();
                                        ka8Var4.a = intValue;
                                        ((c5c) view4).w(ka8.a(intValue), true);
                                        if (h0 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var3 = na8Var3.f;
                                        if (x28Var3 != null) {
                                            x28Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = na8Var3.h0();
                                        int intValue2 = num4.intValue();
                                        ka8Var4.b = intValue2;
                                        ((c5c) view4).w(ka8.a(intValue2), true);
                                        if (h02 != na8Var3.h0()) {
                                            na8Var3.n.j3.O(true);
                                        }
                                        x28 x28Var4 = na8Var3.f;
                                        if (x28Var4 != null) {
                                            x28Var4.run();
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
                            arrayList3.add(new ka8(0, 1439));
                        }
                        na8Var2.n.j3.O(true);
                        x28 x28Var3 = na8Var2.f;
                        if (x28Var3 != null) {
                            x28Var3.run();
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
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wc7 wc7Var = (wc7) obj;
                if (ib7Var.i()) {
                    return q06.b;
                }
                ib7Var.t();
                wc7Var.g(ib7Var.t, ha7Var);
                cd7.W(ib7Var, ha7Var, i, new cta(0));
                return q06.b;
            default:
                return ib7Var.o(ha7Var, b16.u((s67) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null) {
                musicPlayerService.a(fi7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final mv6 u0() {
        return null;
    }

    @Override
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                uw6 uw6Var = (uw6) obj;
                uw6Var.setScaleX(cn.V1(1.0f, 1.019f, f));
                uw6Var.setScaleY(cn.V1(1.0f, 1.019f, f));
                return;
            default:
                ((f07) obj).j0();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        k4a k4aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ys6 ys6Var = (ys6) obj;
                ys6Var.H.f2(ys6Var.s, ys6Var.w, ys6Var.x);
                return;
            case 1:
                rt6 rt6Var = (rt6) obj;
                ev6 ev6Var = rt6Var.K;
                ev6Var.R1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                ConnectionsManager.getInstance(ev6.Q0(ev6Var)).sendRequest(tLMethod_account_deleteAccount_layer142, new uk5(rt6Var, (byte) 5), 10);
                return;
            case 24:
                ((u58) obj).run();
                return;
            default:
                a68 a68Var = ((x58) obj).b;
                SparseArray sparseArray = a68Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    y58 y58Var = (y58) sparseArray.valueAt(i2);
                    TLRPC.Document document = y58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        j4a j4aVar = a68Var.getMediaDataController().D0;
                        TLRPC.Document document2 = y58Var.e;
                        ArrayList arrayList2 = j4aVar.e;
                        if (document2 != null) {
                            if (!j4aVar.f) {
                                j4aVar.f(true);
                                j4aVar.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((i4a) arrayList2.get(i3)).a != null && ((i4a) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (y58Var.g != null && (k4aVar = (k4a) a68Var.getMediaDataController().d0.get(y58Var.g)) != null) {
                        k4aVar.c = true;
                        k4aVar.a();
                        int i4 = k4aVar.a;
                        ok4 I = ok4.I(i4);
                        String str = k4aVar.b;
                        I.b(str, false);
                        x57.e0(i4).l1(str, null, true);
                    }
                    if (y58Var == a68Var.K) {
                        a68Var.Q = null;
                        a68Var.K = (y58) a68Var.b.get(0);
                        a68Var.L = true;
                    }
                    a68Var.a.remove(y58Var);
                    a68Var.c.remove(y58Var);
                }
                a68Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveRingtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_account_saveRingtone.unsave = true;
                    a68Var.getConnectionsManager().sendRequest(tLMethod_account_saveRingtone, new lj2((byte) 0));
                }
                a68Var.k0();
                a68Var.p0();
                a68Var.e.f();
                efVar.dismiss();
                return;
        }
    }

    public xs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void l1(ArrayList arrayList) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void h(float f, int i) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
