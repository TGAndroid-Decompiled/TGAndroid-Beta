package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class wh implements wd, bq9, qm9, Continuation, hy2, NativeLifecycleLock.NativePointerCallable, cqc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public wh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (h51) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.G1;
        TLRPC.UserFull Y1 = ep7.s1(launchActivity.S).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        u5d.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void f(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        f6c f6cVar = (f6c) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z2 = d42Var.Z0;
            e eVar2 = d42Var.n1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof p15)) {
                    return;
                }
                q82 q82Var = chatAttachAlertPhotoLayout.V;
                try {
                    if (q82Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.k1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = q82Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.a1) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.a1) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && z4) {
                            i2--;
                        }
                        long j = 0;
                        zw1 zw1Var = null;
                        if (chatAttachAlertPhotoLayout.E1) {
                            if (i2 == 0) {
                                if (view instanceof kd0) {
                                    chatAttachAlertPhotoLayout.Q0((kd0) view, null, 0L);
                                    d42Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof p07) {
                                final p07 p07Var = (p07) allPhotosArray.get(i2);
                                if (!p07Var.h()) {
                                    chatAttachAlertPhotoLayout.H1 = p07Var;
                                    final int i4 = i2;
                                    p07Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            d42 d42Var2 = chatAttachAlertPhotoLayout2.d;
                                            p07 p07Var2 = chatAttachAlertPhotoLayout2.H1;
                                            p07 p07Var3 = p07Var;
                                            if (p07Var2 == p07Var3) {
                                                chatAttachAlertPhotoLayout2.H1 = null;
                                                if (!d42Var2.Z0 && d42Var2.isShowing() && d42Var2.K1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.q0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == p07Var3) {
                                                        chatAttachAlertPhotoLayout2.G1.f(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            x32 x32Var = d42Var.g3;
                            if (x32Var != null && x32Var.J0() && (allPhotosArray.get(i2) instanceof p07)) {
                                p07 p07Var2 = (p07) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (p07Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(p07Var2, -1);
                                }
                                d42Var.B();
                                d42Var.g3.G0(7, true, true, 0, 0, 0L, d42Var.v0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.U1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.q0().T1(null, eVar, f6cVar);
                            PhotoViewer.q0().U1(d42Var);
                            PhotoViewer q0 = PhotoViewer.q0();
                            int i5 = d42Var.Z2;
                            boolean z6 = d42Var.a3;
                            q0.h = i5;
                            q0.n = z6;
                            if (d42Var.J0 && d42Var.K0) {
                                i3 = 11;
                                if (eVar2 instanceof zw1) {
                                    zw1Var = (zw1) eVar2;
                                }
                            } else if (d42Var.c2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof zw1) {
                                    zw1Var = (zw1) eVar2;
                                } else if (!d42Var.a1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!d42Var.g3.F()) {
                                cm.w1(eVar.getFragmentView().findFocus());
                                d42Var.j(d42Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof p07) {
                                    ((p07) obj).a = d42Var.i0().getText();
                                }
                                if (obj instanceof t07) {
                                    ((t07) obj).I = d42Var.i0().getText();
                                }
                            }
                            if (d42Var.U0 != null) {
                                if (allPhotosArray.get(i2) instanceof p07) {
                                    z = ((p07) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                d42Var.U0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof p07) || !((p07) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof p07) || !chatAttachAlertPhotoLayout.n0((p07) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                t72 t72Var = new t72(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, zw1Var);
                                if (z5) {
                                    j = 250;
                                }
                                cm.g3(t72Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        pcb pcbVar = (pcb) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(pcbVar.a).sendRequest(gettmppassword, new fab(pcbVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void p(ee eeVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z2 = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                if (Y1 != null && Y1.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                u5d.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                u61 u61Var = (u61) this.c;
                boolean z3 = this.b;
                zqc zqcVar = (zqc) this.d;
                if (!z3) {
                    arrayList = u61Var.k;
                } else {
                    arrayList = u61Var.j;
                }
                arrayList.remove(Long.valueOf(zqcVar.y));
                u61Var.e.run();
                return;
            case 2:
                nb1 nb1Var = (nb1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    nb1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    nb1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new wa1((byte) 0, nb1Var, z5));
                    nb1Var.x.clear();
                    nb1Var.y = false;
                    nb1Var.I = true;
                    nb1Var.w.setVisibility(8);
                    nb1Var.c.k3.O(true);
                } else {
                    nb1Var.getMessagesController().X(new ArrayList(nb1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                nb1Var.l0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                lg8 lg8Var = (lg8) this.c;
                boolean z6 = this.b;
                lg8Var.J1();
                lg8Var.k1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new ye8(lg8Var, (byte) 4), new bf8(lg8Var, (byte) 6), z6);
                return;
            case 4:
                ((tg1) this.c).a.v0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                wc2 wc2Var = ((uc2) this.c).a;
                wc2Var.G1((TLRPC.TL_username) this.d, z7, true);
                wc2Var.m3.i0();
                return;
            case 8:
                bn4 bn4Var = (bn4) this.c;
                tm4 tm4Var = (tm4) this.d;
                boolean z8 = this.b;
                short s = tm4Var.j;
                if (s > 0) {
                    bn4Var.H &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = bn4Var.J;
                    } else {
                        arrayList2 = bn4Var.K;
                    }
                    arrayList2.remove(Long.valueOf(tm4Var.h));
                }
                bn4Var.t0();
                bn4Var.K0();
                bn4Var.s0(true);
                if (z8) {
                    bn4Var.B0(1, false);
                    return;
                }
                return;
            case 10:
                boolean z9 = this.b;
                String str2 = (String) this.d;
                e eVar2 = (e) this.c;
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    Locale locale = Locale.US;
                    String str3 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:"));
                    if (z9) {
                        str = "recover@telegram.org";
                    } else {
                        str = "login@stel.com";
                    }
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
                    if (z9) {
                        intent.putExtra("android.intent.extra.SUBJECT", "Banned phone number: " + str2);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str2 + "\nBut Telegram says it's banned. Please help.\n\nApp version: " + str3 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    } else {
                        intent.putExtra("android.intent.extra.SUBJECT", "Invalid phone number: " + str2);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str2 + "\nBut Telegram says it's invalid. Please help.\n\nApp version: " + str3 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    }
                    eVar2.getParentActivity().startActivity(Intent.createChooser(intent, "Send email..."));
                    return;
                } catch (Exception unused) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                    alertDialog$Builder.a.V = on6.M0(2131745674, null);
                    alertDialog$Builder.a.X = on6.M0(2131747809, "NoMailInstalled");
                    alertDialog$Builder.j(on6.M0(2131747437, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (iif.a() && ((Integer) task.getResult()).intValue() == 402) {
            return o97.d(context, intent, this.b).continueWith(new tc((byte) 1), new au3((byte) 25));
        }
        return task;
    }

    public wh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public wh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
