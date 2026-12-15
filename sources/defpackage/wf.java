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
public final class wf implements vd, ew2, omc, cp7, mmc, jy6, mqb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        yt9 yt9Var = (yt9) this.c;
        AtomicReference atomicReference = yt9Var.E;
        StaticLayout staticLayout = yt9Var.b;
        ArrayList arrayList = yt9Var.x;
        zya.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        lza.a(canvas, yt9Var.b);
        bn.drawAnimatedEmojis(canvas, yt9Var.b, yt9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = xa7.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        de deVar = new de(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = my6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = my6.c0(document, str);
        ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0(deVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        seb sebVar = (seb) this.c;
        HashMap hashMap = (HashMap) this.d;
        teb tebVar = sebVar.a;
        int i = tebVar.Q;
        HashMap hashMap2 = tebVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((iy6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    sebVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        tebVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                tebVar.f();
            }
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((jt7) this.c).e1(this.b, (ft7) this.d, (zhc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object m() {
        ((jp3) ((kb0) this.c).d).C((cc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                ul7 ul7Var = (ul7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    ul7Var.a(trim);
                    deVar.dismiss();
                    return;
                }
                bm.C3(ckVar);
                return;
            case 1:
                t51 t51Var = (t51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = t51Var.getText().toString();
                if (obj3.length() > 32) {
                    bm.C3(t51Var);
                    return;
                }
                a61 d = a61.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                deVar.dismiss();
                return;
            case 2:
                gw1 gw1Var = (gw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, this.b, false, !zArr[1], z);
                e41 B = m41.B(gw1Var, true, null, null, gw1Var.Ga);
                B.j();
                i31 i31Var = B.e;
                i31Var.postDelayed(new s21(i31Var, (byte) 2), 550L);
                return;
            case 3:
                ((gw1) obj2).z9(i3, (xa7) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).l0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                sf5 sf5Var = ((pe5) obj2).n1.b;
                sf5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                bm.w1(editTextBoldCursor);
                UndoView X0 = sf5Var.X0();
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
                String str = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.K1((e) o40.h(1, arrayList))) {
                    lj6 lj6Var = new lj6(0);
                    lj6Var.M0 = new qh(hashMap, i3, (byte) 9);
                    launchActivity.t0(lj6Var);
                    return;
                }
                return;
            case 8:
                ((lj6) obj2).J0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                z0d.P0(i3, (rxb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).s0((ly7) obj, i3);
                return;
            case 15:
                c5a c5aVar = (c5a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = c5aVar.getText().toString();
                if (obj4.length() > 12) {
                    bm.C3(c5aVar);
                    return;
                }
                ij7.s1(i3).x4(ud9.d(reaction), obj4);
                deVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).l0(i3, (boolean[]) obj);
                return;
        }
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public wf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public wf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
