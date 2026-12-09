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
public final class wf implements vd, uv2, elc, to7, clc, ay6, fpb, NativeInstance.PayloadCallback {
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
        at9 at9Var = (at9) this.c;
        AtomicReference atomicReference = at9Var.E;
        StaticLayout staticLayout = at9Var.b;
        ArrayList arrayList = at9Var.x;
        wxa.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        hya.a(canvas, at9Var.b);
        bn.drawAnimatedEmojis(canvas, at9Var.b, at9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        ldb ldbVar = (ldb) this.c;
        HashMap hashMap = (HashMap) this.d;
        mdb mdbVar = ldbVar.a;
        int i = mdbVar.Q;
        HashMap hashMap2 = mdbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((zx6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ldbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        mdbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                mdbVar.f();
            }
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((zs7) this.c).d1(this.b, (vs7) this.d, (sgc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = pa7.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        de deVar = new de(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = dy6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = dy6.c0(document, str);
        ConnectionsManager.getInstance(njc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0(deVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object l() {
        ((xo3) ((jb0) this.c).d).E((bc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                kl7 kl7Var = (kl7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    kl7Var.a(trim);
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
                kw1 kw1Var = (kw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                kw1Var.getMessagesController().M3(kw1Var.e, kw1Var.f, this.b, false, !zArr[1], z);
                e41 B = m41.B(kw1Var, true, null, null, kw1Var.Da);
                B.j();
                i31 i31Var = B.e;
                i31Var.postDelayed(new s21(i31Var, (byte) 2), 550L);
                return;
            case 3:
                ((kw1) obj2).C9(i3, (pa7) obj);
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
                xe5 xe5Var = ((ud5) obj2).n1.b;
                xe5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                bm.w1(editTextBoldCursor);
                UndoView X0 = xe5Var.X0();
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
                String str = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.K1((e) k10.g(1, arrayList))) {
                    qi6 qi6Var = new qi6(0);
                    qi6Var.M0 = new qh(hashMap, i3, (byte) 9);
                    launchActivity.t0(qi6Var);
                    return;
                }
                return;
            case 8:
                ((qi6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                ozc.O0(i3, (iwb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((by7) obj, i3);
                return;
            case 15:
                g4a g4aVar = (g4a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = g4aVar.getText().toString();
                if (obj4.length() > 12) {
                    bm.C3(g4aVar);
                    return;
                }
                xi7.s1(i3).x4(bd9.d(reaction), obj4);
                deVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).k0(i3, (boolean[]) obj);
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
