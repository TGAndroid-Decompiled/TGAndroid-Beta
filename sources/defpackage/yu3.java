package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;
public final class yu3 implements v99, m7, lgc, fd, ha6, i28, fa3, WriteToSocketDelegate, k8, ca9, OnTokenCanceledListener, mi0, ie9, ha9, OnSuccessListener, qu7, k05, Continuation {
    public final byte a;
    public final Object b;

    public yu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        ((zx4) this.b).q1.j(a7dVar);
        return a7d.b;
    }

    @Override
    public final void a(ga3 ga3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) ga3Var);
    }

    @Override
    public final long c(long j) {
        hl4 hl4Var = (hl4) this.b;
        return egc.j((j * hl4Var.e) / 1000000, 0L, hl4Var.j - 1);
    }

    @Override
    public final boolean d(int i, View view) {
        cv4 cv4Var = (cv4) this.b;
        ArrayList arrayList = cv4Var.c0;
        ArrayList arrayList2 = cv4Var.k0;
        if (i >= 2 && cv4Var.a0 != null && (view instanceof yu4)) {
            int i2 = i - 2;
            if (cv4Var.d0) {
                if (i2 != 0) {
                    i2 = i - 3;
                } else {
                    return false;
                }
            } else if (cv4Var.e0) {
                if (i2 < 0 || i2 >= arrayList.size()) {
                    i2 -= arrayList.size();
                } else {
                    return false;
                }
            }
            if (i2 >= 0 && i2 < cv4Var.g0.size()) {
                uq6 uq6Var = (uq6) cv4Var.g0.get(i2);
                if (arrayList2.isEmpty() && !cv4Var.R) {
                    if (arrayList2.contains(uq6Var)) {
                        arrayList2.remove(uq6Var);
                    } else if (arrayList2.size() + 1 > cv4Var.S) {
                        int i3 = -cv4Var.O;
                        cv4Var.O = i3;
                        hl.B3(i3, view, null);
                        yw0.APP_ERROR.a();
                        return true;
                    } else {
                        arrayList2.add(uq6Var);
                    }
                    hl.W3(cv4Var.d);
                    cv4Var.k();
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
        ((pw3) this.b).invalidate();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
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
            case 3:
                a24 a24Var = (a24) obj3;
                acc accVar = (acc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f2 = (Float) serializable;
                Float f3 = (Float) serializable2;
                v14 v14Var = a24Var.c;
                a34 a34Var = a24Var.G;
                fm0 fm0Var = a34Var.b;
                Object obj4 = accVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    t14 t14Var = (t14) accVar.I;
                    long j = a24Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        a24Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        a24Var.d = j2;
                        a24Var.f = t14Var.d;
                        a24Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = a24Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            a24Var.d = 0L;
                        } else {
                            a24Var.d = j4;
                            a24Var.f = tL_messages_stickerSet.documents;
                            a24Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = v14Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    dq4 dq4Var = (dq4) v14Var.getChildAt(i);
                    if (dq4Var != view) {
                        dq4Var.a(false, true);
                    }
                }
                if (a24Var.d != 0 && a24Var.f.size() < a24Var.e.count) {
                    qu6 d0 = qu6.d0(a34Var.d1);
                    TLRPC.StickerSet stickerSet5 = a24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        a24Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) accVar.H;
                cq4 cq4Var = a34Var.M;
                ArrayList arrayList = a24Var.f;
                if (arrayList != null && !arrayList.isEmpty()) {
                    document = (TLRPC.Document) a24Var.f.get(0);
                } else {
                    document = null;
                }
                if (fm0Var.e > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                a34Var.I(cq4Var, tLObject, stickerSet, document, true, z);
                dq4 dq4Var2 = (dq4) view;
                if (a24Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dq4Var2.a(z2, true);
                if (a24Var.d != 0) {
                    z5 = true;
                }
                fm0Var.a(z5, true);
                a24Var.f();
                a34Var.W.a();
                if (a24Var.d != 0) {
                    v14Var.O1(view);
                    return;
                }
                return;
            case 4:
            default:
                t34 t34Var = (t34) obj3;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                if (((acc) obj).d == 1 && t34Var.b != null) {
                    boolean z6 = !t34Var.c;
                    t34Var.c = z6;
                    qo0 qo0Var = t34Var.h;
                    if (qo0Var != null) {
                        qo0Var.a(Boolean.valueOf(z6), Boolean.valueOf(t34Var.d), Boolean.valueOf(t34Var.e));
                    }
                    ((tob) view2).setChecked(t34Var.c);
                    t34Var.f.g3.O(true);
                    return;
                }
                return;
            case 5:
                v24 v24Var = (v24) obj3;
                acc accVar2 = (acc) obj;
                View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f6 = (Float) serializable;
                Float f7 = (Float) serializable2;
                v14 v14Var2 = v24Var.c;
                a34 a34Var2 = v24Var.R;
                fm0 fm0Var2 = a34Var2.a;
                Object obj5 = accVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    t14 t14Var2 = (t14) accVar2.I;
                    long j5 = v24Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        v24Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        v24Var.d = j6;
                        v24Var.f = t14Var2.d;
                        v24Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = v24Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            v24Var.d = 0L;
                        } else {
                            v24Var.d = j8;
                            v24Var.f = tL_messages_stickerSet2.documents;
                            v24Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = v14Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    dq4 dq4Var3 = (dq4) v14Var2.getChildAt(i2);
                    if (dq4Var3 != view3) {
                        dq4Var3.a(false, true);
                    }
                }
                if (v24Var.d != 0 && v24Var.f.size() < v24Var.e.count) {
                    qu6 d02 = qu6.d0(a34Var2.d1);
                    TLRPC.StickerSet stickerSet7 = v24Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        v24Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) accVar2.H;
                cq4 cq4Var2 = a34Var2.O;
                ArrayList arrayList2 = v24Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    document2 = (TLRPC.Document) v24Var.f.get(0);
                } else {
                    document2 = null;
                }
                if (fm0Var2.e > f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a34Var2.I(cq4Var2, tLObject2, stickerSet2, document2, false, z3);
                dq4 dq4Var4 = (dq4) view3;
                if (v24Var.d != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dq4Var4.a(z4, true);
                if (v24Var.d != 0) {
                    z5 = true;
                }
                fm0Var2.a(z5, true);
                v24Var.f();
                a34Var2.H0.a();
                if (v24Var.d != 0) {
                    v14Var2.O1(view3);
                    return;
                }
                return;
        }
    }

    @Override
    public final int g() {
        return xrb.v0(xrb.a7, ((ty4) this.b).J0);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((lj8) obj).B((tv6) obj2);
                return;
            case 8:
                ((lj8) obj).l((nz) obj2);
                return;
            case 9:
                ((lj8) obj).m((a6c) obj2);
                return;
            case 10:
                ((lj8) obj).x((y43) obj2);
                return;
            case 11:
                ((lj8) obj).B(((y64) obj2).a.Q);
                return;
            case 12:
                ((lj8) obj).L((fi7) obj2);
                return;
            default:
                ((lj8) obj).G((yc9) obj2);
                return;
        }
    }

    @Override
    public final void j(k28 k28Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        qia.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (hl.P1()) {
            externalActionActivity.d.e0();
        }
        lq7.e().k(lq7.o0, k28Var);
    }

    @Override
    public final void m(int i) {
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        Context context;
        xy3 xy3Var = (xy3) this.b;
        Pattern pattern = xy3.P1;
        e eVar = xy3Var.m1;
        jy3 jy3Var = xy3Var.o1;
        if (jy3Var != null && (arrayList = jy3Var.b) != null && !arrayList.isEmpty()) {
            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) jy3Var.b.get(0)).set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ef7.s1(xy3Var.a).N2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
            } else {
                str = "https://" + ef7.s1(xy3Var.a).N2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                if (eVar != null) {
                    context = eVar.getParentActivity();
                } else {
                    context = null;
                }
                if (context == null) {
                    context = xy3Var.getContext();
                }
                my3 my3Var = new my3(xy3Var, context, str2, str2, xy3Var.J0);
                if (eVar != null) {
                    eVar.showDialog(my3Var);
                } else {
                    my3Var.show();
                }
            } else if (i == 2) {
                try {
                    hl.g(str2);
                    new e31((FrameLayout) xy3Var.b, xy3Var.J0).k(false).j();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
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
        ((w13) this.b).invoke(obj);
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        kf4 kf4Var = (kf4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && kf4Var.y.isShowing()) {
            kf4Var.y.d(true);
        }
    }

    @Override
    public final void run() {
        Utilities.d.c(new le4((pe4) this.b, (byte) 3));
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        km2 km2Var = (km2) this.b;
        km2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((uj4) ((vj4) km2Var.d)).c.y().delete();
            return km2Var.E();
        }
        return task;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                qu6 d0 = qu6.d0(((s24) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new mr6(d0, (byte) 2));
                return;
            case 22:
                ((lh7) obj).run();
                return;
            default:
                ((tz4) obj).F0();
                return;
        }
    }

    @Override
    public final void v(long j, i18 i18Var) {
        c0e.a(j, i18Var, ((js4) this.b).K);
    }

    @Override
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
