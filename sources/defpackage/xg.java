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
public final class xg implements we, ny2, iyc, ow7, gyc, u57, c1c, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        s2a s2aVar = (s2a) this.c;
        AtomicReference atomicReference = s2aVar.H;
        StaticLayout staticLayout = s2aVar.b;
        ArrayList arrayList = s2aVar.x;
        y8b.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        i9b.a(canvas, s2aVar.b);
        co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        oob oobVar = (oob) this.c;
        HashMap hashMap = (HashMap) this.d;
        pob pobVar = oobVar.a;
        int i = pobVar.T;
        HashMap hashMap2 = pobVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((t57) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    oobVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        pobVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                pobVar.f();
            }
        }
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String W = fi7.W(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(W)) {
            str = W;
        }
        ef efVar = new ef(3, null, context);
        TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
        tLMethod_stickers_addStickerToSet.stickerset = x57.c0(tL_messages_stickerSet.set);
        tLMethod_stickers_addStickerToSet.sticker = x57.d0(document, str);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_stickers_addStickerToSet, new ax0(efVar, i, document, obj, tLMethod_stickers_addStickerToSet, (byte) 13));
        try {
            efVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((c18) this.c).i1(this.b, (y08) this.d, (htc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object n() {
        ((b73) ((vc0) this.c).d).A((nd0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                dl dlVar = (dl) obj2;
                ct7 ct7Var = (ct7) obj;
                String trim = dlVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    ct7Var.a(trim);
                    efVar.dismiss();
                    return;
                }
                cn.D3(dlVar);
                return;
            case 1:
                k71 k71Var = (k71) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k71Var.getText().toString();
                if (obj3.length() > 32) {
                    cn.D3(k71Var);
                    return;
                }
                r71 d = r71.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                efVar.dismiss();
                return;
            case 2:
                yx1 yx1Var = (yx1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                yx1Var.getMessagesController().Q3(yx1Var.e, yx1Var.f, this.b, false, !zArr[1], z);
                w51 B = d61.B(yx1Var, true, null, null, yx1Var.Ma);
                B.j();
                a51 a51Var = B.e;
                a51Var.postDelayed(new k41(a51Var, (byte) 2), 550L);
                return;
            case 3:
                ((yx1) obj2).J9(i3, (fi7) obj);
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
                yl5 yl5Var = ((vk5) obj2).q1.b;
                yl5Var.S2.C(i3, editTextBoldCursor.getText().toString());
                cn.x1(editTextBoldCursor);
                UndoView Y0 = yl5Var.Y0();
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
                String str = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && cn.L1((e) y50.g(1, arrayList))) {
                    eq6 eq6Var = new eq6(0);
                    eq6Var.P0 = new ri(hashMap, i3, (byte) 10);
                    launchActivity.u0(eq6Var);
                    return;
                }
                return;
            case 8:
                ((eq6) obj2).Q0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                ied.W0(i3, (h8c) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).z0((h68) obj, i3);
                return;
            case 15:
                oea oeaVar = (oea) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = oeaVar.getText().toString();
                if (obj4.length() > 12) {
                    cn.D3(oeaVar);
                    return;
                }
                pq7.v1(i3).B4(pm9.d(reaction), obj4);
                efVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).r0(i3, (boolean[]) obj);
                return;
        }
    }

    public xg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public xg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
