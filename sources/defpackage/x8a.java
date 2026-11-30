package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class x8a implements RequestDelegate {
    public final byte a = 2;
    public final eaa b;
    public final Object c;
    public final y57 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public x8a(eaa eaaVar, String str, List list, boolean z, y57 y57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = eaaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = y57Var;
        this.c = keyboardButtonProto;
        this.f = cv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8a.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public x8a(eaa eaaVar, TLObject tLObject, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = eaaVar;
        this.c = tLObject;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.g = z;
        this.h = p9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public x8a(eaa eaaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = eaaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.g = z;
        this.h = p9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
