package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wba implements RequestDelegate {
    public final byte a = 2;
    public final dda b;
    public final Object c;
    public final t87 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public wba(dda ddaVar, String str, List list, boolean z, t87 t87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = ddaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = t87Var;
        this.c = keyboardButtonProto;
        this.f = bw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wba.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public wba(dda ddaVar, TLObject tLObject, t87 t87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ddaVar;
        this.c = tLObject;
        this.d = t87Var;
        this.e = str;
        this.f = pcaVar;
        this.g = z;
        this.h = pcaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public wba(dda ddaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, t87 t87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ddaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = t87Var;
        this.e = str;
        this.f = pcaVar;
        this.g = z;
        this.h = pcaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
