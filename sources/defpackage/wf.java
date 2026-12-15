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
public final class wf implements vd, ew2, xmc, gp7, vmc, ny6, xqb, NativeInstance.PayloadCallback {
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
        cu9 cu9Var = (cu9) this.c;
        AtomicReference atomicReference = cu9Var.E;
        StaticLayout staticLayout = cu9Var.b;
        ArrayList arrayList = cu9Var.x;
        dza.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        pza.a(canvas, cu9Var.b);
        bn.drawAnimatedEmojis(canvas, cu9Var.b, cu9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = bb7.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        de deVar = new de(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = qy6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = qy6.c0(document, str);
        ConnectionsManager.getInstance(glc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0(deVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        xeb xebVar = (xeb) this.c;
        HashMap hashMap = (HashMap) this.d;
        yeb yebVar = xebVar.a;
        int i = yebVar.Q;
        HashMap hashMap2 = yebVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((my6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    xebVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        yebVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                yebVar.f();
            }
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((nt7) this.c).e1(this.b, (jt7) this.d, (iic) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object m() {
        ((lp3) ((kb0) this.c).d).C((cc0) this.d, this.b + 1, false);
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
                yl7 yl7Var = (yl7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    yl7Var.a(trim);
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
                ((gw1) obj2).z9(i3, (bb7) obj);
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
                vf5 vf5Var = ((se5) obj2).n1.b;
                vf5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                bm.w1(editTextBoldCursor);
                UndoView X0 = vf5Var.X0();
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
                    oj6 oj6Var = new oj6(0);
                    oj6Var.M0 = new qh(hashMap, i3, (byte) 9);
                    launchActivity.t0(oj6Var);
                    return;
                }
                return;
            case 8:
                ((oj6) obj2).J0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                k1d.P0(i3, (ayb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).s0((py7) obj, i3);
                return;
            case 15:
                g5a g5aVar = (g5a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = g5aVar.getText().toString();
                if (obj4.length() > 12) {
                    bm.C3(g5aVar);
                    return;
                }
                mj7.s1(i3).x4(yd9.d(reaction), obj4);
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
