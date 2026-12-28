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
public final class y11 implements RequestDelegateTimestamp, z7f, re, tm3, ji9, s9, xd0, af9, ti7, ok, a66, oe9, cc9, ol7, ResultCallback, mq5, kg8, du5, c32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public y11(dh1 dh1Var, od2 od2Var, qzc qzcVar) {
        this.a = (byte) 7;
        this.b = dh1Var;
        this.c = qzcVar;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l72 l72Var = (l72) this.b;
        uu6 uu6Var = (uu6) this.c;
        if (z && !z2 && uu6Var.M && l72Var.d.m() == null) {
            if (l72Var.d.m() != null && !l72Var.d.m().isRecycled()) {
                l72Var.d.m().recycle();
                l72Var.d.e0(null);
            }
            l72Var.d.d0(Utilities.E(imageReceiver.m(), false));
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        xa7 threadMessage;
        fda fdaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                yv1 yv1Var = (yv1) obj2;
                yv1Var.getSendMessagesHelper().q0(tfa.c((String) obj, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                yv1Var.e0.setFieldText("");
                yv1Var.M7(false);
                return;
            case 15:
                yv1 yv1Var2 = (yv1) obj2;
                yv1Var2.O6();
                vfa.X(yv1Var2.getAccountInstance(), (Uri) obj, yv1Var2.q6, yv1Var2.K5, yv1Var2.q4, null, yv1Var2.M5, z, i, yv1Var2.h7());
                return;
            case 18:
                kv1 kv1Var = (kv1) obj2;
                xa7 xa7Var = (xa7) obj;
                if (z) {
                    kv1Var.a.getMessagesController().t(xa7Var.k.id, i, fj3.n(xa7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((ty1) obj2).a;
                long j = chatActivityEnterView.I3;
                xa7 xa7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                tfa c = tfa.c(str, j, xa7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                yv1 yv1Var3 = chatActivityEnterView.H3;
                if (yv1Var3 != null) {
                    fdaVar = yv1Var3.h7();
                } else {
                    fdaVar = null;
                }
                c.K = fdaVar;
                c.Q = chatActivityEnterView.G8;
                vfa.B(chatActivityEnterView.U).q0(c);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                cy1 cy1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 23:
                ((xz1) obj2).M((mk4) obj, z, i, i2);
                return;
            default:
                o82 o82Var = (o82) obj2;
                View view = (View) obj;
                if (z) {
                    o82Var.n0 = i;
                    o82Var.m0 = 0;
                    if (view instanceof tfe) {
                        o82Var.j0((tfe) view, true);
                        return;
                    } else {
                        o82Var.N.g(o82Var.X0);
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
    public final boolean a(MotionEvent motionEvent, m85 m85Var) {
        Location location;
        a62 a62Var = (a62) this.b;
        wie wieVar = (wie) this.c;
        ImageView imageView = a62Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = a62Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            a62Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = a62Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            a62Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            a62Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, a62Var.E0 - nm.M(10.0f)));
            a62Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = a62Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            a62Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            a62Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            a62Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, a62Var.E0));
            a62Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!a62Var.G0) {
                int i = aje.dj;
                cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                a62Var.G0 = true;
            }
            j85 j85Var = a62Var.b0;
            if (j85Var != null && (location = a62Var.D0) != null) {
                location.setLatitude(((nq5) j85Var.d().b).a);
                a62Var.D0.setLongitude(((nq5) a62Var.b0.d().b).b);
            }
            a62Var.i0.L(a62Var.D0);
        }
        return m85Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((yv1) this.b).a9((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c() {
        ((c65) this.c).g();
        ((yv1) this.b).Y7();
    }

    @Override
    public final void mo5call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        d8f d8fVar = (d8f) this.b;
        w51 w51Var = (w51) this.c;
        if (!arrayList.isEmpty()) {
            d8fVar.a(new tp8((xa7) arrayList.get(0)));
        }
        w51Var.V(true);
    }

    @Override
    public final void e(long j, kfc kfcVar) {
        xa7 xa7Var = (xa7) this.c;
        yv1 yv1Var = ((xq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", xa7Var.j1());
        bundle.putLong("report_reaction_from_dialog_id", yv1Var.q6);
        yv1Var.presentFragment(new ProfileActivity(bundle, null));
        yv1Var.T5(true);
    }

    @Override
    public final boolean f(int i, View view) {
        return ((ai1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void g(ee0 ee0Var) {
        dh1 dh1Var = (dh1) this.b;
        qzc qzcVar = (qzc) this.c;
        int ordinal = ee0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                hh1 hh1Var = dh1Var.a;
                if (qzcVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar.id);
                    e eVar = hh1Var.n;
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
        dh1Var.a(qzcVar);
    }

    @Override
    public final void h(lg8 lg8Var) {
        int i;
        tub tubVar;
        g72 g72Var = (g72) this.b;
        lg8 lg8Var2 = (lg8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g72Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = v22Var.c2;
            e eVar = v22Var.n1;
            if (b == 0 && !v22Var.L0) {
                int intValue = ((Integer) lg8Var.getTag()).intValue();
                uu6 photoEntry = lg8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.o0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new u41(v22Var.B2, chatAttachAlertPhotoLayout.c).t(nm.X2(ki6.G(eVar.getMessagesController().r4.y0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && v22Var.Z2 >= 0 && hashMap.size() >= v22Var.Z2) {
                        if (v22Var.a3 && (eVar instanceof yv1) && (tubVar = ((yv1) eVar).e) != null && !pe2.N(tubVar) && tubVar.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            qk.L(chatAttachAlertPhotoLayout.getContext(), ki6.M0(2131744837, null), ki6.M0(2131744830, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof yv1) && v22Var.a3) {
                        lg8Var.e(i, z3, true);
                    } else {
                        lg8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.f0(photoEntry, intValue);
                    g72 g72Var2 = chatAttachAlertPhotoLayout.P;
                    if (g72Var == g72Var2) {
                        g72 g72Var3 = chatAttachAlertPhotoLayout.V;
                        if (g72Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (g72Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        g72Var3.g(intValue);
                    } else {
                        g72Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    v22Var.m1(i2);
                    lg8Var2.setHasSpoiler(photoEntry.M);
                    lg8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    lg8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        x51 x51Var = (x51) this.b;
        x51Var.x = false;
        nm.r(x51Var.e);
        s51 s51Var = x51Var.n;
        x51Var.y = document;
        s51Var.setSticker(document);
        ((tfe) ((View) this.c)).setValueSticker(document);
        x51Var.o0(true);
    }

    @Override
    public final void n(boolean z) {
        long j = ((qzc) this.c).id;
        yv1 yv1Var = ((vr1) this.b).b;
        long j2 = yv1Var.w4;
        if (j != j2) {
            return;
        }
        yv1Var.Sa(j2, false);
    }

    @Override
    public final void o(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        tg4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        wv1 wv1Var = (wv1) this.b;
        wn7 wn7Var = (wn7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            x24 x24Var = wv1Var.f;
            if (x24Var != null && longValue == x24Var.i(wv1Var.j ? 1 : 0) && bitmap != null) {
                wn7Var.I = bitmap;
                wn7Var.i();
            }
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        f11 f11Var;
        f11 f11Var2;
        int i;
        a21 a21Var = (a21) this.b;
        g11 g11Var = (g11) this.c;
        if (tLObject instanceof pid) {
            pid pidVar = (pid) tLObject;
            NativeByteBuffer nativeByteBuffer = pidVar.bytes;
            if (nativeByteBuffer != null) {
                i = nativeByteBuffer.limit();
            } else {
                i = 0;
            }
            byte[] bArr = new byte[i];
            if (i > 0) {
                pidVar.bytes.position(0);
                pidVar.bytes.readBytes(bArr, false);
            }
            f11Var2 = new f11(j, bArr, 0, i);
        } else {
            if (tLObject instanceof qid) {
                f11Var = new f11(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        f11Var2 = new f11(0L, null, 3, 0);
                    } else {
                        f11Var = new f11(j, null, 2, 0);
                    }
                } else {
                    f11Var = new f11(j, null, 1, 0);
                }
            }
            f11Var2 = f11Var;
        }
        a21Var.e.execute(new z11(g11Var, f11Var2, (byte) 0));
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        v71 v71Var = (v71) this.b;
        ArrayList arrayList2 = v71Var.c;
        ((zm3) this.c).finishFragment();
        n71 n71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < v71Var.d.size()) {
                    if (((n71) v71Var.d.get(i5)).a == ((wl7) arrayList.get(i4)).a) {
                        n71Var = (n71) v71Var.d.get(i5);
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
                if (v71Var.getMessagesController().n4.c(v71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = v71Var.d;
                n71 n71Var2 = new n71(((wl7) arrayList.get(i4)).a, i6);
                arrayList3.add(n71Var2);
                n71Var = n71Var2;
            }
            i4++;
        }
        v71Var.getMessagesController().n4.h(v71Var.e, v71Var.d);
        v71Var.h0();
        if (n71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((u71) arrayList2.get(i7)).c != null && ((u71) arrayList2.get(i7)).c.a == n71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            v71Var.b.B0(i3);
            nm.i3(new z11(v71Var, n71Var, (byte) 6), 150L);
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
                ((e61) obj2).o0((wrb) obj);
                return;
            case 6:
                e21.q(((jh1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 8:
                ((ai1) obj2).O0((qxb) obj);
                return;
            default:
                ((uj1) obj2).m0((tub) obj);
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
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public y11(Object obj, Object obj2, byte b) {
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
