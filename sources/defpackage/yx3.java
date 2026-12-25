package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.tlgen.TLMethod_messages_clearRecentStickers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class yx3 implements a78, d8b, we, ym9, o7, axc, fl6, ye8, af3, WriteToSocketDelegate, m8, fn9, OnTokenCanceledListener, hl0, kr9, kn9, OnSuccessListener {
    public final byte a;
    public final Object b;

    public yx3(pq2 pq2Var, mmc mmcVar) {
        this.a = (byte) 19;
        this.b = pq2Var;
    }

    @Override
    public final void a(bf3 bf3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) bf3Var);
    }

    @Override
    public final void b(af8 af8Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        xwa.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (cn.S1()) {
            externalActionActivity.d.e0();
        }
        v28.e().k(v28.q0, af8Var);
    }

    @Override
    public final long c(long j) {
        bt4 bt4Var = (bt4) this.b;
        return swc.k((j * bt4Var.e) / 1000000, 0L, bt4Var.j - 1);
    }

    @Override
    public final boolean d(int i, View view) {
        g35 g35Var = (g35) this.b;
        ArrayList arrayList = g35Var.f0;
        ArrayList arrayList2 = g35Var.n0;
        if (i >= 2 && g35Var.d0 != null && (view instanceof c35)) {
            int i2 = i - 2;
            if (g35Var.g0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (g35Var.h0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < g35Var.j0.size()) {
                l17 l17Var = (l17) g35Var.j0.get(i2);
                if (arrayList2.isEmpty() && !g35Var.U) {
                    if (arrayList2.contains(l17Var)) {
                        arrayList2.remove(l17Var);
                    } else if (arrayList2.size() + 1 > g35Var.V) {
                        int i3 = -g35Var.R;
                        g35Var.R = i3;
                        cn.E3(i3, view, null);
                        sz0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(l17Var);
                    }
                    cn.Z3(g35Var.d);
                    g35Var.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        ((f34) this.b).invalidate();
    }

    @Override
    public final void g(z7b z7bVar, float f, float f2) {
        ((v04) this.b).i(z7bVar, f, f2);
    }

    @Override
    public final void h(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        m54 m54Var = (m54) this.b;
        Pattern pattern = m54.O1;
        e eVar = m54Var.l1;
        z44 z44Var = m54Var.n1;
        if (z44Var != null && (arrayList = z44Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) z44Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + cq7.w1(m54Var.a).S2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + cq7.w1(m54Var.a).S2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = m54Var.getContext();
                }
                c54 c54Var = new c54(m54Var, context, str2, str2, m54Var.K0);
                if (eVar != null) {
                    eVar.showDialog(c54Var);
                } else {
                    c54Var.show();
                }
            } else if (i == 2) {
                try {
                    cn.g(str2);
                    new b61((FrameLayout) m54Var.b, m54Var.K0).k(false).j();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ((cw8) obj).C((l67) obj2);
                return;
            case 11:
                ((cw8) obj).l((e20) obj2);
                return;
            case 12:
                ((cw8) obj).n((qlc) obj2);
                return;
            case 13:
                ((cw8) obj).y((n93) obj2);
                return;
            case 14:
                ((cw8) obj).C(((sd4) obj2).a.Q);
                return;
            case 15:
                ((cw8) obj).M((ct7) obj2);
                return;
            case 16:
                ((cw8) obj).H((zp9) obj2);
                return;
            default:
                ((pq2) obj2).getClass();
                ((m4a) obj).getClass();
                return;
        }
    }

    @Override
    public final void k(long j, yd8 yd8Var) {
        xie.a(j, yd8Var, ((l05) this.b).K);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        TLRPC.Document document;
        boolean z;
        boolean z2;
        float f;
        TLRPC.StickerSet stickerSet2;
        TLRPC.Document document2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = false;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                n84 n84Var = (n84) obj3;
                yrc yrcVar = (yrc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                i84 i84Var = n84Var.c;
                n94 n94Var = n84Var.J;
                ep0 ep0Var = n94Var.b;
                Object obj4 = yrcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    g84 g84Var = (g84) yrcVar.I;
                    long j = n84Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        n84Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        n84Var.d = j2;
                        n84Var.f = g84Var.d;
                        n84Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = n84Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            n84Var.d = 0L;
                        } else {
                            n84Var.d = j4;
                            n84Var.f = tL_messages_stickerSet.documents;
                            n84Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = i84Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    wx4 wx4Var = (wx4) i84Var.getChildAt(i);
                    if (wx4Var != view) {
                        wx4Var.a(false, true);
                    }
                }
                if (n84Var.d != 0 && n84Var.f.size() < n84Var.e.count) {
                    i57 e0 = i57.e0(n94Var.g1);
                    TLRPC.StickerSet stickerSet5 = n84Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_inputStickerSetID, false);
                    if (o0 != null) {
                        n84Var.f = o0.documents;
                    }
                }
                TLObject tLObject = (TLObject) yrcVar.H;
                vx4 vx4Var = n94Var.P;
                ArrayList arrayList = n84Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) n84Var.f.get(0);
                } else {
                    document = null;
                }
                if (ep0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                n94Var.I(vx4Var, tLObject, stickerSet, document, true, z);
                wx4 wx4Var2 = (wx4) view;
                if (n84Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wx4Var2.a(z2, true);
                if (n84Var.d != 0) {
                    z5 = true;
                }
                ep0Var.a(z5, true);
                n84Var.f();
                n94Var.c0.a();
                if (n84Var.d != 0) {
                    i84Var.U1(view);
                    return;
                }
                return;
            case 7:
            default:
                ga4 ga4Var = (ga4) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((yrc) obj).d == 1 && ga4Var.b != null) {
                    boolean z6 = !ga4Var.c;
                    ga4Var.c = z6;
                    or0 or0Var = ga4Var.h;
                    if (or0Var != null) {
                        or0Var.a(Boolean.valueOf(z6), Boolean.valueOf(ga4Var.d), Boolean.valueOf(ga4Var.e));
                    }
                    ((a4c) view2).setChecked(ga4Var.c);
                    ga4Var.f.j3.O(true);
                    return;
                }
                return;
            case 8:
                i94 i94Var = (i94) obj3;
                yrc yrcVar2 = (yrc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                i84 i84Var2 = i94Var.c;
                n94 n94Var2 = i94Var.U;
                ep0 ep0Var2 = n94Var2.a;
                Object obj5 = yrcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    g84 g84Var2 = (g84) yrcVar2.I;
                    long j5 = i94Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        i94Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        i94Var.d = j6;
                        i94Var.f = g84Var2.d;
                        i94Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = i94Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            i94Var.d = 0L;
                        } else {
                            i94Var.d = j8;
                            i94Var.f = tL_messages_stickerSet2.documents;
                            i94Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = i84Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    wx4 wx4Var3 = (wx4) i84Var2.getChildAt(i2);
                    if (wx4Var3 != view3) {
                        wx4Var3.a(false, true);
                    }
                }
                if (i94Var.d != 0 && i94Var.f.size() < i94Var.e.count) {
                    i57 e02 = i57.e0(n94Var2.g1);
                    TLRPC.StickerSet stickerSet7 = i94Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet o02 = e02.o0(tL_inputStickerSetID2, false);
                    if (o02 != null) {
                        i94Var.f = o02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) yrcVar2.H;
                vx4 vx4Var2 = n94Var2.R;
                ArrayList arrayList2 = i94Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) i94Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (ep0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                n94Var2.I(vx4Var2, tLObject2, stickerSet2, document2, false, z3);
                wx4 wx4Var4 = (wx4) view3;
                if (i94Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                wx4Var4.a(z4, true);
                if (i94Var.d != 0) {
                    z5 = true;
                }
                ep0Var2.a(z5, true);
                i94Var.f();
                n94Var2.K0.a();
                if (i94Var.d != 0) {
                    i84Var2.U1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        zm4 zm4Var = (zm4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && zm4Var.y.isShowing()) {
            zm4Var.y.d(true);
        }
    }

    @Override
    public final void onCanceled() {
        Runnable runnable = ((Runnable[]) this.b)[0];
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        ((k63) this.b).invoke(obj);
    }

    @Override
    public final void run() {
        Utilities.d.b(new bm4((fm4) this.b, (byte) 3));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((b14) obj).a.d.p();
                return;
            case 7:
                i57 e0 = i57.e0(((f94) obj).w.g1);
                e0.getConnectionsManager().sendRequest(new TLMethod_messages_clearRecentStickers(), new f27(e0, (byte) 2));
                return;
            default:
                ((gs7) obj).run();
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        zx3 zx3Var = (zx3) this.b;
        zx3Var.e = ipdVar;
        x26 J0 = cn.J0(ipdVar, false);
        x26 J02 = cn.J0(ipdVar, true);
        if (!zx3Var.f.equals(J0) || !zx3Var.h.equals(J02)) {
            cn.m = J0.b;
            cn.n = J0.d;
            zx3Var.f = J0;
            zx3Var.h = J02;
            zx3Var.requestLayout();
        }
        int childCount = zx3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zx3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                b3d.b(childAt, ipdVar);
            }
        }
        zx3Var.invalidate();
        return ipd.b;
    }

    public yx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
