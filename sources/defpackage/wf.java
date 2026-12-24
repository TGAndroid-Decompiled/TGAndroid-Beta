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
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class wf implements vd, cw2, aqc, kq7, ypc, rz6, ftb, NativeInstance.PayloadCallback {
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
        zv9 zv9Var = (zv9) this.c;
        AtomicReference atomicReference = zv9Var.E;
        StaticLayout staticLayout = zv9Var.b;
        ArrayList arrayList = zv9Var.x;
        d1b.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        n1b.a(canvas, zv9Var.b);
        bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        tgb tgbVar = (tgb) this.c;
        HashMap hashMap = (HashMap) this.d;
        ugb ugbVar = tgbVar.a;
        int i = ugbVar.Q;
        HashMap hashMap2 = ugbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((qz6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    tgbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        ugbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                ugbVar.f();
            }
        }
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String W = fc7.W(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(W)) {
            str = W;
        }
        de deVar = new de(3, null, context);
        TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
        tLMethod_stickers_addStickerToSet.stickerset = uz6.c0(tL_messages_stickerSet.set);
        tLMethod_stickers_addStickerToSet.sticker = uz6.d0(document, str);
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_stickers_addStickerToSet, new jv0(deVar, i, document, obj, tLMethod_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((su7) this.c).b1(this.b, (ou7) this.d, (ykc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object n() {
        ((ue3) ((kb0) this.c).d).D((cc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                cn7 cn7Var = (cn7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    cn7Var.a(trim);
                    deVar.dismiss();
                    return;
                }
                bm.D3(ckVar);
                return;
            case 1:
                q51 q51Var = (q51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = q51Var.getText().toString();
                if (obj3.length() > 32) {
                    bm.D3(q51Var);
                    return;
                }
                x51 d = x51.d(i3);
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
                zv1 zv1Var = (zv1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                zv1Var.getMessagesController().O3(zv1Var.e, zv1Var.f, this.b, false, !zArr[1], z);
                b41 B = j41.B(zv1Var, true, null, null, zv1Var.Ia);
                B.j();
                f31 f31Var = B.e;
                f31Var.postDelayed(new p21(f31Var, (byte) 2), 550L);
                return;
            case 3:
                ((zv1) obj2).B9(i3, (fc7) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                jg5 jg5Var = ((ff5) obj2).n1.b;
                jg5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                bm.x1(editTextBoldCursor);
                UndoView Y0 = jg5Var.Y0();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                Y0.j(i2, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.L1((e) o40.h(1, arrayList))) {
                    ck6 ck6Var = new ck6(0);
                    ck6Var.M0 = new qh(hashMap, i3, (byte) 8);
                    launchActivity.u0(ck6Var);
                    return;
                }
                return;
            case 8:
                ((ck6) obj2).J0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                s4d.P0(i3, (k0c) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).s0((uz7) obj, i3);
                return;
            case 15:
                e7a e7aVar = (e7a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = e7aVar.getText().toString();
                if (obj4.length() > 12) {
                    bm.D3(e7aVar);
                    return;
                }
                pk7.u1(i3).z4(vf9.d(reaction), obj4);
                deVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).k0(i3, (boolean[]) obj);
                return;
        }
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
