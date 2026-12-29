package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.CarAppPermissionActivity;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.car.app.IStartCarApp;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class z11 implements RequestDelegateTimestamp, qbf, re, um3, bk9, s9, xd0, sg9, yj7, ok, c66, gg9, ud9, tm7, ResultCallback, oq5, di8, fu5, d32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public z11(eh1 eh1Var, pd2 pd2Var, k2d k2dVar) {
        this.a = (byte) 7;
        this.b = eh1Var;
        this.c = k2dVar;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        m72 m72Var = (m72) this.b;
        bw6 bw6Var = (bw6) this.c;
        if (z && !z2 && bw6Var.M && m72Var.d.m() == null) {
            if (m72Var.d.m() != null && !m72Var.d.m().isRecycled()) {
                m72Var.d.m().recycle();
                m72Var.d.e0(null);
            }
            m72Var.d.d0(Utilities.E(imageReceiver.m(), false));
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        dc7 threadMessage;
        zea zeaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                yv1 yv1Var = (yv1) obj2;
                yv1Var.getSendMessagesHelper().q0(mha.c((String) obj, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                yv1Var.e0.setFieldText("");
                yv1Var.M7(false);
                return;
            case 15:
                yv1 yv1Var2 = (yv1) obj2;
                yv1Var2.O6();
                oha.X(yv1Var2.getAccountInstance(), (Uri) obj, yv1Var2.q6, yv1Var2.K5, yv1Var2.q4, null, yv1Var2.M5, z, i, yv1Var2.h7());
                return;
            case 18:
                kv1 kv1Var = (kv1) obj2;
                dc7 dc7Var = (dc7) obj;
                if (z) {
                    kv1Var.a.getMessagesController().t(dc7Var.k.id, i, gj3.n(dc7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((uy1) obj2).a;
                long j = chatActivityEnterView.I3;
                dc7 dc7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                mha c = mha.c(str, j, dc7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                yv1 yv1Var3 = chatActivityEnterView.H3;
                if (yv1Var3 != null) {
                    zeaVar = yv1Var3.h7();
                } else {
                    zeaVar = null;
                }
                c.K = zeaVar;
                c.Q = chatActivityEnterView.G8;
                oha.B(chatActivityEnterView.U).q0(c);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                dy1 dy1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                dy1Var.setEffect(0L);
                return;
            case 23:
                ((yz1) obj2).M((nk4) obj, z, i, i2);
                return;
            default:
                p82 p82Var = (p82) obj2;
                View view = (View) obj;
                if (z) {
                    p82Var.n0 = i;
                    p82Var.m0 = 0;
                    if (view instanceof pie) {
                        p82Var.j0((pie) view, true);
                        return;
                    } else {
                        p82Var.N.g(p82Var.X0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, n85 n85Var) {
        Location location;
        b62 b62Var = (b62) this.b;
        ule uleVar = (ule) this.c;
        ImageView imageView = b62Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = b62Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            b62Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = b62Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            b62Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            b62Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, b62Var.E0 - nm.M(10.0f)));
            b62Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = b62Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            b62Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            b62Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            b62Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, b62Var.E0));
            b62Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!b62Var.G0) {
                int i = yle.dj;
                ane.s(imageView, i, uleVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                b62Var.G0 = true;
            }
            k85 k85Var = b62Var.b0;
            if (k85Var != null && (location = b62Var.D0) != null) {
                location.setLatitude(((pq5) k85Var.d().b).a);
                b62Var.D0.setLongitude(((pq5) b62Var.b0.d().b).b);
            }
            b62Var.i0.L(b62Var.D0);
        }
        return n85Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((yv1) this.b).a9((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c() {
        ((d65) this.c).g();
        ((yv1) this.b).Y7();
    }

    @Override
    public final void mo24call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        ubf ubfVar = (ubf) this.b;
        x51 x51Var = (x51) this.c;
        if (!arrayList.isEmpty()) {
            ubfVar.a(new lr8((dc7) arrayList.get(0)));
        }
        x51Var.W(true);
    }

    @Override
    public final void e(long j, cic cicVar) {
        dc7 dc7Var = (dc7) this.c;
        yv1 yv1Var = ((zq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", dc7Var.j1());
        bundle.putLong("report_reaction_from_dialog_id", yv1Var.q6);
        yv1Var.presentFragment(new ProfileActivity(bundle, null));
        yv1Var.T5(true);
    }

    @Override
    public final boolean f(int i, View view) {
        return ((bi1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void g(ee0 ee0Var) {
        eh1 eh1Var = (eh1) this.b;
        k2d k2dVar = (k2d) this.c;
        int ordinal = ee0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                ih1 ih1Var = eh1Var.a;
                if (k2dVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k2dVar.id);
                    e eVar = ih1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new yv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        eh1Var.a(k2dVar);
    }

    @Override
    public final void h(ei8 ei8Var) {
        int i;
        bxb bxbVar;
        h72 h72Var = (h72) this.b;
        ei8 ei8Var2 = (ei8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h72Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = w22Var.c2;
            e eVar = w22Var.n1;
            if (b == 0 && !w22Var.L0) {
                int intValue = ((Integer) ei8Var.getTag()).intValue();
                bw6 photoEntry = ei8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.o0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new v41(w22Var.B2, chatAttachAlertPhotoLayout.c).t(nm.X2(fj6.G(eVar.getMessagesController().r4.z0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && w22Var.Z2 >= 0 && hashMap.size() >= w22Var.Z2) {
                        if (w22Var.a3 && (eVar instanceof yv1) && (bxbVar = ((yv1) eVar).e) != null && !qe2.N(bxbVar) && bxbVar.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            qk.L(chatAttachAlertPhotoLayout.getContext(), fj6.M0(2131744804, null), fj6.M0(2131744797, null), null, null, chatAttachAlertPhotoLayout.c).o();
                            if (chatAttachAlertPhotoLayout.d0 == 1) {
                                chatAttachAlertPhotoLayout.d0 = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.W1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof yv1) && w22Var.a3) {
                        ei8Var.e(i, z3, true);
                    } else {
                        ei8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.f0(photoEntry, intValue);
                    h72 h72Var2 = chatAttachAlertPhotoLayout.P;
                    if (h72Var == h72Var2) {
                        h72 h72Var3 = chatAttachAlertPhotoLayout.V;
                        if (h72Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (h72Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        h72Var3.g(intValue);
                    } else {
                        h72Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    w22Var.m1(i2);
                    ei8Var2.setHasSpoiler(photoEntry.M);
                    ei8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    ei8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        y51 y51Var = (y51) this.b;
        y51Var.x = false;
        nm.r(y51Var.e);
        t51 t51Var = y51Var.n;
        y51Var.y = document;
        t51Var.setSticker(document);
        ((pie) ((View) this.c)).setValueSticker(document);
        y51Var.o0(true);
    }

    @Override
    public final void l(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        ug4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void n(boolean z) {
        long j = ((k2d) this.c).id;
        yv1 yv1Var = ((xr1) this.b).b;
        long j2 = yv1Var.w4;
        if (j != j2) {
            return;
        }
        yv1Var.Sa(j2, false);
    }

    @Override
    public final void onComplete(Object obj) {
        wv1 wv1Var = (wv1) this.b;
        bp7 bp7Var = (bp7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            y24 y24Var = wv1Var.f;
            if (y24Var != null && longValue == y24Var.i(wv1Var.j ? 1 : 0) && bitmap != null) {
                bp7Var.I = bitmap;
                bp7Var.i();
            }
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        g11 g11Var;
        g11 g11Var2;
        int i;
        b21 b21Var = (b21) this.b;
        h11 h11Var = (h11) this.c;
        if (tLObject instanceof jld) {
            jld jldVar = (jld) tLObject;
            NativeByteBuffer nativeByteBuffer = jldVar.bytes;
            if (nativeByteBuffer != null) {
                i = nativeByteBuffer.limit();
            } else {
                i = 0;
            }
            byte[] bArr = new byte[i];
            if (i > 0) {
                jldVar.bytes.position(0);
                jldVar.bytes.readBytes(bArr, false);
            }
            g11Var2 = new g11(j, bArr, 0, i);
        } else {
            if (tLObject instanceof kld) {
                g11Var = new g11(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        g11Var2 = new g11(0L, null, 3, 0);
                    } else {
                        g11Var = new g11(j, null, 2, 0);
                    }
                } else {
                    g11Var = new g11(j, null, 1, 0);
                }
            }
            g11Var2 = g11Var;
        }
        b21Var.e.execute(new a21(h11Var, g11Var2, (byte) 0));
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        w71 w71Var = (w71) this.b;
        ArrayList arrayList2 = w71Var.c;
        ((an3) this.c).finishFragment();
        o71 o71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < w71Var.d.size()) {
                    if (((o71) w71Var.d.get(i5)).a == ((bn7) arrayList.get(i4)).a) {
                        o71Var = (o71) w71Var.d.get(i5);
                        break;
                    }
                    i5++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (!z3) {
                int i6 = 2;
                if (w71Var.getMessagesController().n4.c(w71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = w71Var.d;
                o71 o71Var2 = new o71(((bn7) arrayList.get(i4)).a, i6);
                arrayList3.add(o71Var2);
                o71Var = o71Var2;
            }
            i4++;
        }
        w71Var.getMessagesController().n4.h(w71Var.e, w71Var.d);
        w71Var.h0();
        if (o71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((v71) arrayList2.get(i7)).c != null && ((v71) arrayList2.get(i7)).c.a == o71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            w71Var.b.B0(i3);
            nm.i3(new a21(w71Var, o71Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((f61) obj2).o0((eub) obj);
                return;
            case 6:
                f21.q(((kh1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 8:
                ((bi1) obj2).O0((yzb) obj);
                return;
            default:
                ((vj1) obj2).m0((bxb) obj);
                return;
        }
    }

    @Override
    public final void v(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.N;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool != null && bool.booleanValue()) {
                arrayList.add((String) entry.getKey());
            } else {
                arrayList2.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException e) {
            Log.e("CarApp", "CarAppService dead when accepting/rejecting permissions", e);
        }
        carAppPermissionActivity.finish();
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public z11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
