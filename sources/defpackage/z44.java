package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class z44 implements OnCompleteListener, j99, fe, vk3, xma, zr2, k99, jp5, pe6, lub {
    public final byte a;
    public final Object b;
    public final Object c;

    public z44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(gf6 gf6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = gf6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        te6 te6Var = new te6(2);
        te6Var.G0(gf6Var.h);
        te6Var.M0 = new h12(iArr, s67.B0(gf6Var.h.k), (byte) 8);
        launchActivity.t0(te6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z44.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        String str = (String) this.b;
        Context context = (Context) hn2Var.a(Context.class);
        String str2 = "";
        switch (((et3) this.c).a) {
            case 26:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 27:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 28:
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    str2 = "tv";
                    break;
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    str2 = "watch";
                    break;
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                    str2 = "auto";
                    break;
                } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                    str2 = "embedded";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new ab0(str, str2);
    }

    @Override
    public final boolean d(int i, View view) {
        te6 te6Var = (te6) this.b;
        Context context = (Context) this.c;
        if (te6Var.N0 == 2) {
            Object I = te6Var.Q.I(i);
            if (I instanceof oe6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, te6Var.getResourceProvider(), te6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(hm.L(200.0f));
                a8Var.j(nd6.M0(2131750402, null), 2131231107, null);
                a8Var.setOnClickListener(new qx5(te6Var, (oe6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                ne6 ne6Var = new ne6(te6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                te6Var.P0 = ne6Var;
                ne6Var.setOutsideTouchable(true);
                te6Var.P0.setClippingEnabled(true);
                te6Var.P0.setInputMethodMode(2);
                te6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                te6Var.P0.showAtLocation(view, 48, 0, iArr[1] - hm.L(52.0f));
                te6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                return;
            case 22:
                tb4 tb4Var = (tb4) obj;
                rj6 rj6Var = ((dh6) obj2).a0;
                if (rj6Var.getParentActivity() != null) {
                    rj6Var.getParentActivity().startActivityForResult(tb4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                tb4 tb4Var2 = (tb4) obj;
                rj6 rj6Var2 = ((gi6) obj2).F;
                if (rj6Var2.getParentActivity() != null && !rj6Var2.getParentActivity().isFinishing()) {
                    rj6Var2.getParentActivity().startActivityForResult(tb4Var2.h(), 200);
                    return;
                }
                return;
            default:
                qj6 qj6Var = (qj6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                ie ieVar = qj6Var.c0;
                if (ieVar != null) {
                    ieVar.dismiss();
                    qj6Var.c0 = null;
                }
                if (qj6Var.b0 == cancellationTokenSource) {
                    qj6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                jx4 jx4Var = (jx4) obj2;
                String str = (String) obj;
                jx4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((mh7) arrayList.get(i3)).a;
                    jx4Var.e.getSendMessagesHelper().q0(haa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                bl3Var.finishFragment();
                yn0.h(j);
                return true;
            default:
                kz5 kz5Var = (kz5) obj2;
                bl3 bl3Var2 = (bl3) obj;
                u61 u61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = kz5Var.g0;
                    u61 u61Var2 = new u61(((mh7) arrayList.get(i3)).a, 3);
                    arrayList2.add(u61Var2);
                    i3++;
                    u61Var = u61Var2;
                }
                kz5Var.e0.h(kz5Var.d0, kz5Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", kz5Var.d0);
                gz5 gz5Var = new gz5(bundle, bl3Var2);
                gz5Var.d = kz5Var.g0;
                gz5Var.Z();
                kz5Var.h0.presentFragment(gz5Var);
                hm.d3(new hi5(gz5Var, u61Var, (byte) 16), 150L);
                return true;
        }
    }

    @Override
    public final void run() {
        po6 po6Var = (po6) this.b;
        po6Var.T.set(po6Var.A((pk4) this.c, po6Var.N, 0));
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ie ieVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                ni4 ni4Var = (ni4) obj2;
                ee7 ee7Var = (ee7) obj;
                FiltersSetupActivity filtersSetupActivity = ni4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ie ieVar3 = new ie(3, null, filtersSetupActivity.getParentActivity());
                    ieVar3.j0 = false;
                    ieVar3.show();
                    ieVar2 = ieVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ee7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new fo0(ni4Var, ieVar2, ee7Var, (byte) 25));
                return;
            case 5:
                db5 db5Var = (db5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = db5Var.n1;
                if (db5Var.h1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        be2 be2Var = db5Var.T2;
                        long j = user.id;
                        ArrayList arrayList = be2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            be2Var.B();
                            op7.f(be2Var.C.a).k(166, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
                        }
                        db5Var.d1().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ye7.t1(k5Var.a).d0(db5Var.a1(), user2);
                    db5Var.d1().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ye7.t1(k5Var.a).e0(db5Var.a1(), null, chat, false, false);
                    db5Var.d1().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                le5 le5Var = (le5) obj2;
                le5Var.y.f((TLRPC.User) obj);
                if (le5Var.f.r.length() > 0) {
                    le5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                le5 le5Var2 = (le5) obj2;
                ai2 ai2Var = ((ai2[]) obj)[0];
                if (ai2Var != null && ai2Var.b()) {
                    i2 = 100;
                }
                le5Var2.q0(i2);
                return;
            case 8:
                pg5 pg5Var = (pg5) obj2;
                wg5 a = wg5.a(pg5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                pg5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).j0((ld6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((rj6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                nd6.D0().d(((ld6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                j66 j66Var = (j66) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                j66Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ye7.j1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(j66Var.a).sendRequest(tL_channels_updateUsername, new s56(j66Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((ih6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                mh6 mh6Var = (mh6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", mh6Var.r);
                bundle.putString("requestPhone", mh6Var.s);
                bundle.putString("phoneHash", mh6Var.w);
                bundle.putString("phoneCode", mh6Var.x);
                mh6Var.E.J1(7, true, bundle, false);
                return;
            case 26:
                ((vi6) obj2).u((Context) obj);
                return;
            default:
                qj6 qj6Var = (qj6) obj2;
                ((boolean[]) obj)[0] = true;
                if (qj6Var.o()) {
                    lc lcVar = new lc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    qj6Var.b0 = cancellationTokenSource;
                    Context context = qj6Var.getContext();
                    int k1 = rj6.k1(qj6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    x56 x56Var = new x56(qj6Var, cancellationTokenSource, (byte) 25);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    vk0 vk0Var = new vk0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ks3(runnableArr, (byte) 24));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = f21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = f21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        aec h = aec.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new fu2(k1, ConnectionsManager.getInstance(k1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new lc((byte) 0), new gk4(token, taskCompletionSource, runnableArr, vk0Var, context, x56Var, k1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(lcVar, new z44(qj6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(lcVar, new mj6(qj6Var)).addOnFailureListener(lcVar, new mj6(qj6Var));
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        te6 te6Var = (te6) this.b;
        oe6 oe6Var = (oe6) this.c;
        if (z && !z2 && oe6Var.e != null && (i0 = te6Var.i0(oe6Var)) != null) {
            oe6Var.e.a.a(gwd.a(i0));
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
