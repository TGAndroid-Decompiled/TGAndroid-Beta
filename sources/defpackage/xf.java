package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class xf implements wd, kx2, wvc, dv7, uvc, i47, azb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        c1a c1aVar = (c1a) this.c;
        AtomicReference atomicReference = c1aVar.H;
        StaticLayout staticLayout = c1aVar.b;
        ArrayList arrayList = c1aVar.x;
        b7b.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        l7b.a(canvas, c1aVar.b);
        cn.drawAnimatedEmojis(canvas, c1aVar.b, c1aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        rmb rmbVar = (rmb) this.c;
        HashMap hashMap = (HashMap) this.d;
        smb smbVar = rmbVar.a;
        int i = smbVar.T;
        HashMap hashMap2 = smbVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((h47) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rmbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        smbVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                smbVar.f();
            }
        }
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = ug7.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        ee eeVar = new ee(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = l47.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = l47.c0(document, str);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_addStickerToSet, new bw0(eeVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            eeVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object i() {
        ((re3) ((vb0) this.c).d).C((nc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((pz7) this.c).l1(this.b, (lz7) this.d, (zqc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                dk dkVar = (dk) obj2;
                qr7 qr7Var = (qr7) obj;
                String trim = dkVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    qr7Var.a(trim);
                    eeVar.dismiss();
                    return;
                }
                cm.C3(dkVar);
                return;
            case 1:
                k61 k61Var = (k61) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k61Var.getText().toString();
                if (obj3.length() > 32) {
                    cm.C3(k61Var);
                    return;
                }
                r61 d = r61.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                eeVar.dismiss();
                return;
            case 2:
                zw1 zw1Var = (zw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                zw1Var.getMessagesController().M3(zw1Var.e, zw1Var.f, this.b, false, !zArr[1], z);
                w41 B = d51.B(zw1Var, true, null, null, zw1Var.Ka);
                B.j();
                a41 a41Var = B.e;
                a41Var.postDelayed(new k31(a41Var, (byte) 2), 550L);
                return;
            case 3:
                ((zw1) obj2).G9(i3, (ug7) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).r0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                rk5 rk5Var = ((nj5) obj2).q1.b;
                rk5Var.S2.C(i3, editTextBoldCursor.getText().toString());
                cm.w1(editTextBoldCursor);
                UndoView X0 = rk5Var.X0();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                X0.j(i2, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && cm.K1((e) y40.g(1, arrayList))) {
                    vo6 vo6Var = new vo6(0);
                    vo6Var.P0 = new rh(hashMap, i3, (byte) 11);
                    launchActivity.t0(vo6Var);
                    return;
                }
                return;
            case 8:
                ((vo6) obj2).Q0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                vbd.W0(i3, (f6c) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).y0((s48) obj, i3);
                return;
            case 15:
                zca zcaVar = (zca) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = zcaVar.getText().toString();
                if (obj4.length() > 12) {
                    cm.C3(zcaVar);
                    return;
                }
                ep7.s1(i3).x4(vk9.d(reaction), obj4);
                eeVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).r0(i3, (boolean[]) obj);
                return;
        }
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public xf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public xf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
