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
public final class x54 implements OnCompleteListener, ac9, md, ll3, rpa, js2, bc9, hr5, qg6, fxb {
    public final byte a;
    public final Object b;
    public final Object c;

    public x54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        ug6 ug6Var = (ug6) this.b;
        pg6 pg6Var = (pg6) this.c;
        if (z && !z2 && pg6Var.e != null && (i0 = ug6Var.i0(pg6Var)) != null) {
            pg6Var.e.a.a(wzd.a(i0));
        }
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        String str = (String) this.b;
        Context context = (Context) rn2Var.b(Context.class);
        String str2 = "";
        switch (((xt3) this.c).a) {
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
        return new xa0(str, str2);
    }

    @Override
    public final void a(hh6 hh6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = hh6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        ug6 ug6Var = new ug6(2);
        ug6Var.G0(hh6Var.h);
        ug6Var.M0 = new h12(iArr, s87.B0(hh6Var.h.k), (byte) 8);
        launchActivity.t0(ug6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x54.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final boolean c(int i, View view) {
        ug6 ug6Var = (ug6) this.b;
        Context context = (Context) this.c;
        if (ug6Var.N0 == 2) {
            Object I = ug6Var.Q.I(i);
            if (I instanceof pg6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, ug6Var.getResourceProvider(), ug6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(ol.M(200.0f));
                a8Var.j(of6.M0(2131750426, null), 2131231109, null);
                a8Var.setOnClickListener(new qz5(ug6Var, (pg6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                og6 og6Var = new og6(ug6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                ug6Var.P0 = og6Var;
                og6Var.setOutsideTouchable(true);
                ug6Var.P0.setClippingEnabled(true);
                ug6Var.P0.setInputMethodMode(2);
                ug6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ug6Var.P0.showAtLocation(view, 48, 0, iArr[1] - ol.M(52.0f));
                ug6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override
    public final void n(pd pdVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        pd pdVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                ck4 ck4Var = (ck4) obj2;
                eg7 eg7Var = (eg7) obj;
                FiltersSetupActivity filtersSetupActivity = ck4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    pd pdVar3 = new pd(3, null, filtersSetupActivity.getParentActivity());
                    pdVar3.j0 = false;
                    pdVar3.show();
                    pdVar2 = pdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = eg7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new co0(ck4Var, pdVar2, eg7Var, (byte) 25));
                return;
            case 5:
                dd5 dd5Var = (dd5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = dd5Var.j1;
                if (dd5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        le2 le2Var = dd5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = le2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            le2Var.B();
                            ds7.f(le2Var.C.a).k(166, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                        }
                        dd5Var.X0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    yg7.s1(k5Var.a).d0(dd5Var.U0(), user2);
                    dd5Var.X0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    yg7.s1(k5Var.a).e0(dd5Var.U0(), null, chat, false, false);
                    dd5Var.X0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 6:
                lg5 lg5Var = (lg5) obj2;
                lg5Var.y.f((TLRPC.User) obj);
                if (lg5Var.f.r.length() > 0) {
                    lg5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 7:
                lg5 lg5Var2 = (lg5) obj2;
                ii2 ii2Var = ((ii2[]) obj)[0];
                if (ii2Var != null && ii2Var.b()) {
                    i2 = 100;
                }
                lg5Var2.q0(i2);
                return;
            case 8:
                pi5 pi5Var = (pi5) obj2;
                wi5 a = wi5.a(pi5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                pi5Var.f.O(true);
                return;
            case 10:
                ((LanguageSelectActivity) obj2).j0((lf6) obj);
                return;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((rl6) obj);
                return;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                of6.D0().d(((lf6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                return;
            case 17:
                i86 i86Var = (i86) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                i86Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = yg7.i1((TLRPC.Chat) arrayList3.get(i2));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(i86Var.a).sendRequest(tL_channels_updateUsername, new r76(i86Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 23:
                ((jj6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 24:
                mj6 mj6Var = (mj6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", mj6Var.r);
                bundle.putString("requestPhone", mj6Var.s);
                bundle.putString("phoneHash", mj6Var.w);
                bundle.putString("phoneCode", mj6Var.x);
                mj6Var.E.J1(7, true, bundle, false);
                return;
            case 26:
                ((uk6) obj2).u((Context) obj);
                return;
            default:
                ql6 ql6Var = (ql6) obj2;
                ((boolean[]) obj)[0] = true;
                if (ql6Var.o()) {
                    pc pcVar = new pc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    ql6Var.b0 = cancellationTokenSource;
                    Context context = ql6Var.getContext();
                    int k1 = rl6.k1(ql6Var.h0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    w96 w96Var = new w96(ql6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    f43 f43Var = new f43(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new iw3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = d21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = d21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        xgc h = xgc.h(i3);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new vu2(k1, ConnectionsManager.getInstance(k1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new pc((byte) 0), new tl4(token, taskCompletionSource, runnableArr, f43Var, context, w96Var, k1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(pcVar, new x54(ql6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(pcVar, new ll6(ql6Var)).addOnFailureListener(pcVar, new ll6(ql6Var));
                    return;
                }
                return;
        }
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
                id4 id4Var = (id4) obj;
                rl6 rl6Var = ((ej6) obj2).a0;
                if (rl6Var.getParentActivity() != null) {
                    rl6Var.getParentActivity().startActivityForResult(id4Var.h(), 200);
                    return;
                }
                return;
            case 25:
                id4 id4Var2 = (id4) obj;
                rl6 rl6Var2 = ((gk6) obj2).F;
                if (rl6Var2.getParentActivity() != null && !rl6Var2.getParentActivity().isFinishing()) {
                    rl6Var2.getParentActivity().startActivityForResult(id4Var2.h(), 200);
                    return;
                }
                return;
            default:
                ql6 ql6Var = (ql6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                pd pdVar = ql6Var.c0;
                if (pdVar != null) {
                    pdVar.dismiss();
                    ql6Var.c0 = null;
                }
                if (ql6Var.b0 == cancellationTokenSource) {
                    ql6Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                zy4 zy4Var = (zy4) obj2;
                String str = (String) obj;
                zy4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((nj7) arrayList.get(i3)).a;
                    zy4Var.e.getSendMessagesHelper().q0(ada.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                rl3Var.finishFragment();
                vn0.h(j);
                return true;
            default:
                j16 j16Var = (j16) obj2;
                rl3 rl3Var2 = (rl3) obj;
                s61 s61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = j16Var.g0;
                    s61 s61Var2 = new s61(((nj7) arrayList.get(i3)).a, 3);
                    arrayList2.add(s61Var2);
                    i3++;
                    s61Var = s61Var2;
                }
                j16Var.e0.h(j16Var.d0, j16Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", j16Var.d0);
                f16 f16Var = new f16(bundle, rl3Var2);
                f16Var.d = j16Var.g0;
                f16Var.Z();
                j16Var.h0.presentFragment(f16Var);
                ol.e3(new nk5(f16Var, s61Var, (byte) 15), 150L);
                return true;
        }
    }

    @Override
    public final void run() {
        oq6 oq6Var = (oq6) this.b;
        oq6Var.T.set(oq6Var.A((dm4) this.c, oq6Var.N, 0));
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
