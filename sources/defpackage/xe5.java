package defpackage;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class xe5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xe5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String str;
        TLMethod<?> tLMethod;
        Object obj;
        Object obj2;
        Object obj3;
        s56 s56Var;
        ki1 ki1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((df5) obj6).l((TL_wallet.walletStakingInfo) obj5);
                return;
            case 1:
                kq7.w1(((wg5) obj6).a).f4((TLRPC.Updates) obj5, false);
                return;
            case 2:
                jh5 jh5Var = (jh5) obj6;
                uy7 uy7Var = (uy7) obj5;
                if (!jh5Var.e) {
                    uy7Var.f0 = true;
                    Runnable runnable = jh5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((pl5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((pm5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((pm5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    xg2 xg2Var = (xg2) arrayList.get(i2);
                    if (xg2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, xg2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(xg2Var.a, xg2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                pl5 pl5Var = (pl5) obj6;
                e38.f(pl5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                pl5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                pm5 pm5Var = (pm5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = pm5Var.J.h;
                xg2 xg2Var2 = pm5Var.x;
                boolean z = xg2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = xg2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                pm5 pm5Var2 = (pm5) obj5;
                ((qn5) obj6).getClass();
                pm5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new nm5(pm5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((pp5) obj6).o0((TLRPC.TL_error) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                pp5 pp5Var = ((lp5) obj6).a.h;
                if (tLObject != null) {
                    pp5Var.q0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    pp5Var.q0(null);
                    return;
                }
            case 10:
                lp5 lp5Var = (lp5) obj6;
                String str2 = (String) obj5;
                mp5 mp5Var = lp5Var.a;
                mp5Var.e = str2;
                ?? tLMethod2 = new TLMethod();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tLMethod2.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str2;
                mp5Var.c = mp5Var.h.getConnectionsManager().sendRequest(tLMethod2, new l34(lp5Var, str2, (byte) 11), 66);
                return;
            case 11:
                op5 op5Var = (op5) obj6;
                String str3 = (String) obj5;
                op5Var.h = str3;
                pp5 pp5Var2 = op5Var.r;
                if (pp5Var2.R) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.q = str3;
                    tLMethod = tLMethod3;
                } else {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.q = str3;
                    tLMethod = tLMethod4;
                }
                op5Var.n = pp5Var2.getConnectionsManager().sendRequest(tLMethod, new qi5(op5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                qs5 qs5Var = (qs5) ((yo0) obj6).c;
                ArrayList arrayList3 = qs5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                qs5Var.n = false;
                za zaVar = qs5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                ws5 ws5Var = (ws5) obj6;
                i4h.q(ws5Var.k);
                ws5Var.i.remove((String) obj5);
                if (ws5Var.m != null) {
                    ws5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                kc5 kc5Var = ((xt5) obj6).c;
                Uri uri = ((xs5) obj5).y;
                yg3 yg3Var = (yg3) ((ys5) kc5Var.b).b.d.get(uri);
                if (yg3Var != null) {
                    yg3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ly5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                an.h3(new xe5(((nz5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                hk4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                nz5 nz5Var = (nz5) obj6;
                nz5Var.B.add((ez5) obj5);
                an.h3(new ck4(nz5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                az5 az5Var = (az5) obj6;
                bz5 bz5Var = az5Var.a;
                nz5 nz5Var2 = az5Var.e;
                iz5 iz5Var = new iz5(nz5Var2, bz5Var, (String) obj5);
                bz5Var.t = iz5Var;
                nz5Var2.n.add(iz5Var);
                nz5Var2.R(false);
                return;
            case 20:
                cz5 cz5Var = (cz5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                nz5 nz5Var3 = cz5Var.e;
                ty5 ty5Var = nz5Var3.e;
                bz5 bz5Var2 = cz5Var.c;
                if (bitmapDrawable instanceof qj9) {
                    qj9 qj9Var = (qj9) bitmapDrawable;
                    Object obj7 = (Drawable) ty5Var.j(bz5Var2.d);
                    if (obj7 == null) {
                        ty5Var.p(bz5Var2.d, qj9Var);
                        obj3 = qj9Var;
                    } else {
                        qj9Var.y(false);
                        obj3 = obj7;
                    }
                    nz5Var3.D(bz5Var2.d);
                    obj = bz5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fo) {
                    fo foVar = (fo) bitmapDrawable;
                    if (foVar.r0) {
                        String str4 = bz5Var2.d;
                        ThreadLocal threadLocal = nz5.I;
                        Object u = nz5Var3.u(str4);
                        if (u == null) {
                            ty5Var.p(bz5Var2.d, foVar);
                            obj2 = foVar;
                        } else {
                            foVar.u();
                            obj2 = u;
                        }
                        nz5Var3.D(bz5Var2.d);
                        obj = bz5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (g19.B(bitmapDrawable)) {
                    BitmapDrawable v = nz5Var3.v(bz5Var2.d);
                    if (v == null) {
                        if (bz5Var2.d.endsWith("_f")) {
                            nz5Var3.d.p(bz5Var2.d, bitmapDrawable);
                        } else {
                            if (!bz5Var2.d.endsWith("_isc") && !bz5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= an.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= an.p * 80.0f) {
                                nz5Var3.b.p(bz5Var2.d, bitmapDrawable);
                            } else if (!bz5Var2.d.endsWith("_nocache")) {
                                nz5Var3.c.p(bz5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        an.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        nz5Var3.D(bz5Var2.d);
                        obj4 = bz5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                nz5Var3.s.c(new jn4(cz5Var, obj4, obj, (byte) 27), bz5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((mz5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                e06 e06Var = (e06) obj6;
                Uri uri2 = (Uri) obj5;
                e06Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) e06Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = e06Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    e06Var.r(false, nz5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                s56 s56Var2 = (s56) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        s56Var2.l1.put(Long.valueOf(s56Var2.k1.admin_id), (TLRPC.User) vector.objects.get(0));
                        s56Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                m56 m56Var = (m56) obj6;
                if (((TLRPC.TL_error) obj5) == null && (ki1Var = (s56Var = m56Var.a.c).c2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = s56Var.k1;
                    ui1 ui1Var = ki1Var.a;
                    ArrayList arrayList4 = ui1Var.t0;
                    int size = arrayList4.size();
                    int i5 = ui1Var.I.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = mfe.h(ui1Var.getAccountInstance().a).n;
                    i = ((e) ui1Var).currentAccount;
                    if (new vh7(i, tL_channelAdminLogEvent, ui1Var.s0, ui1Var.r0, ui1Var.f, ui1Var.X, true).U != xd2.y) {
                        ui1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            ui1Var.H0.N = true;
                            ri1 ri1Var = ui1Var.I;
                            ri1Var.p(ri1Var.h, size2);
                            ui1Var.g1();
                        }
                        ui1Var.D0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                n7 n7Var = (n7) obj5;
                ((c66) obj6).s0(true);
                n7Var.requestFocus();
                an.h3(new t56(n7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((qd2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                an.i3(new b31((da6) obj6, (r81) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
