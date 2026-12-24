package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class x44 implements ko9, OnCompleteListener, jo9, we, b06, aq3, w2b, mv2, aq6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(rq6 rq6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.J1;
        int i = rq6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        eq6 eq6Var = new eq6(2);
        eq6Var.O0(rq6Var.h);
        eq6Var.P0 = new l32(iArr, fi7.E0(rq6Var.h.k), (byte) 8);
        launchActivity.u0(eq6Var);
    }

    @Override
    public final void b(org.telegram.tgnet.TLRPC.MessageMedia r1, int r2, boolean r3, int r4, long r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x44.b(org.telegram.tgnet.TLRPC$MessageMedia, int, boolean, int, long):void");
    }

    @Override
    public final boolean d(int i, View view) {
        co coVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                o54 o54Var = (o54) obj2;
                Context context = (Context) obj;
                if (!(view instanceof h54) || (coVar = ((h54) view).a) == null) {
                    return false;
                }
                c8 c8Var = new c8(o54Var.getContext(), true, true);
                c8Var.setItemHeight(48);
                c8Var.setPadding(cn.M(26.0f), 0, cn.M(26.0f), 0);
                c8Var.setText(xo6.M0(2131751690, null));
                c8Var.getTextView().setTextSize(1, 14.4f);
                c8Var.getTextView().setTypeface(cn.o());
                c8Var.setOnClickListener(new yk3(o54Var, coVar, (byte) 9));
                LinearLayout linearLayout = new LinearLayout(context);
                Drawable mutate = o54Var.getContext().getDrawable(2131232595).mutate();
                n9c.x(linearLayout, mutate, l8c.A8, o54Var.K0, PorterDuff.Mode.MULTIPLY);
                linearLayout.setBackground(mutate);
                linearLayout.addView(c8Var);
                o8 o8Var = new o8(linearLayout, -2, -2);
                o54Var.z1 = o8Var;
                o8Var.setClippingEnabled(true);
                o54Var.z1.g();
                o54Var.z1.setInputMethodMode(2);
                o54Var.z1.setSoftInputMode(0);
                o54Var.z1.setOutsideTouchable(true);
                o54Var.z1.setAnimationStyle(2131755191);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                o54Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - cn.M(49.0f)), iArr[1] - cn.M(52.0f));
                try {
                    view.performHapticFeedback(0, 1);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            default:
                eq6 eq6Var = (eq6) obj2;
                Context context2 = (Context) obj;
                if (eq6Var.Q0 == 2) {
                    Object I = eq6Var.T.I(i);
                    if (I instanceof zp6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, eq6Var.getResourceProvider(), eq6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(cn.M(200.0f));
                        c8Var2.k(xo6.M0(2131750354, null), 2131231110, null);
                        c8Var2.setOnClickListener(new r46(eq6Var, (zp6) I, (byte) 9));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        yp6 yp6Var = new yp6(eq6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        eq6Var.S0 = yp6Var;
                        yp6Var.setOutsideTouchable(true);
                        eq6Var.S0.setClippingEnabled(true);
                        eq6Var.S0.setInputMethodMode(2);
                        eq6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        eq6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - cn.M(52.0f));
                        eq6Var.S0.b();
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).l0((Context) this.c, view, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                return;
            case 25:
                hj4 hj4Var = (hj4) obj;
                ev6 ev6Var = ((ps6) obj2).d0;
                if (ev6Var.getParentActivity() != null) {
                    ev6Var.getParentActivity().startActivityForResult(hj4Var.h(), 200);
                    return;
                }
                return;
            default:
                hj4 hj4Var2 = (hj4) obj;
                ev6 ev6Var2 = ((tt6) obj2).I;
                if (ev6Var2.getParentActivity() != null && !ev6Var2.getParentActivity().isFinishing()) {
                    ev6Var2.getParentActivity().startActivityForResult(hj4Var2.h(), 200);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vj9 x;
        Bitmap p0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                o55 o55Var = (o55) obj2;
                zd2 zd2Var = (zd2) obj;
                if (z && (x = o55Var.e.x()) != null) {
                    fi7 fi7Var = o55Var.i;
                    if (fi7Var != null && !fi7Var.o1) {
                        fi7Var.o1 = true;
                        x.J(0, false, false);
                        cn.g3(new n55(x, (byte) 0));
                        if (fi7Var.n1 || o55Var.i0) {
                            fi7Var.n1 = false;
                            o55Var.i0 = false;
                            try {
                                zd2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (zd2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) zd2Var.getContext()).z0.c(false);
                            }
                            co1 delegate = zd2Var.getDelegate();
                            TLRPC.VideoSize videoSize = o55Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.D0(zd2Var, o55Var.g0, videoSize);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (x.e0 < 1) {
                        x.stop();
                        x.J(x.e[0] - 1, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                eq6 eq6Var = (eq6) obj2;
                zp6 zp6Var = (zp6) obj;
                if (z && !z2 && zp6Var.e != null && (p0 = eq6Var.p0(zp6Var)) != null) {
                    zp6Var.e.a.a(phe.a(p0));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                t55 t55Var = (t55) obj2;
                String str = (String) obj;
                t55Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((dt7) arrayList.get(i3)).a;
                    t55Var.e.getSendMessagesHelper().q0(cqa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                gq3Var.finishFragment();
                xp0.h(j);
                return true;
            default:
                pa6 pa6Var = (pa6) obj2;
                gq3 gq3Var2 = (gq3) obj;
                x81 x81Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = pa6Var.j0;
                    x81 x81Var2 = new x81(((dt7) arrayList.get(i3)).a, 3);
                    arrayList2.add(x81Var2);
                    i3++;
                    x81Var = x81Var2;
                }
                pa6Var.h0.h(pa6Var.g0, pa6Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt("type", pa6Var.g0);
                la6 la6Var = new la6(bundle, gq3Var2);
                la6Var.d = pa6Var.j0;
                la6Var.g0();
                pa6Var.k0.presentFragment(la6Var);
                cn.h3(new ef5(la6Var, x81Var, (byte) 28), 150L);
                return true;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        String str = (String) this.b;
        Context context = (Context) rq2Var.a(Context.class);
        String str2 = "";
        switch (((jr4) this.c).a) {
            case 0:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 1:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 2:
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
        return new uc0(str, str2);
    }

    @Override
    public final void y(ef efVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ef efVar2 = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                gq4 gq4Var = (gq4) obj2;
                vp7 vp7Var = (vp7) obj;
                FiltersSetupActivity filtersSetupActivity = gq4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ef efVar3 = new ef(3, null, filtersSetupActivity.getParentActivity());
                    efVar3.m0 = false;
                    efVar3.show();
                    efVar2 = efVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = vp7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new eq0(gq4Var, efVar2, vp7Var, (byte) 25));
                return;
            case 7:
                yl5 yl5Var = (yl5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = yl5Var.m1;
                if (yl5Var.c1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        fh2 fh2Var = yl5Var.S2;
                        long j = user.id;
                        ArrayList arrayList = fh2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            fh2Var.B();
                            j38.f(fh2Var.C.a).k(168, Long.valueOf(fh2Var.c), Long.valueOf(fh2Var.b.id), Boolean.FALSE);
                        }
                        yl5Var.Y0().k(0L, 102, user, null, null, null);
                        return;
                    }
                    return;
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    pq7.v1(k5Var.a).d0(yl5Var.V0(), user2);
                    yl5Var.Y0().k(0L, 32, user2, null, null, null);
                    return;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    pq7.v1(k5Var.a).e0(yl5Var.V0(), null, chat, false, false);
                    yl5Var.Y0().k(0L, 32, chat, null, null, null);
                    return;
                }
            case 8:
                ep5 ep5Var = (ep5) obj2;
                ep5Var.y.f((TLRPC.User) obj);
                if (ep5Var.f.r.length() > 0) {
                    ep5Var.f.r.setText((CharSequence) null);
                    return;
                }
                return;
            case 9:
                ep5 ep5Var2 = (ep5) obj2;
                jl2 jl2Var = ((jl2[]) obj)[0];
                if (jl2Var != null && jl2Var.b()) {
                    i2 = 100;
                }
                ep5Var2.y0(i2);
                return;
            case 10:
                hr5 hr5Var = (hr5) obj2;
                or5 a = or5.a(hr5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                hr5Var.f.O(true);
                return;
            case 13:
                ((LanguageSelectActivity) obj2).q0((uo6) obj);
                return;
            case 15:
                String str = LaunchActivity.J1;
                ((LaunchActivity) obj2).u0((ev6) obj);
                return;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.J1;
                xo6.D0().d(((uo6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                return;
            case 20:
                rh6 rh6Var = (rh6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                rh6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    tLMethod_channels_updateUsername.channel = pq7.j1((TLRPC.Chat) arrayList3.get(i2));
                    tLMethod_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(rh6Var.a).sendRequest(tLMethod_channels_updateUsername, new ah6(rh6Var, (byte) 1), 64);
                    i2++;
                }
                return;
            case 26:
                ((us6) obj2).K.S1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                return;
            case 27:
                ys6 ys6Var = (ys6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", ys6Var.r);
                bundle.putString("requestPhone", ys6Var.s);
                bundle.putString("phoneHash", ys6Var.w);
                bundle.putString("phoneCode", ys6Var.x);
                ys6Var.H.a2(7, true, bundle, false);
                return;
            default:
                ((iu6) obj2).u((Context) obj);
                return;
        }
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void c(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
