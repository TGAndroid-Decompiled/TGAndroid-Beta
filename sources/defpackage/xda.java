package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xda implements Runnable {
    public final byte a = 0;
    public final vea b;
    public final TLObject c;
    public final k97 d;
    public final String e;
    public final hea f;
    public final boolean h;
    public final hea n;
    public final Object r;
    public final HashMap s;
    public final boolean w;
    public final Object x;
    public final TLObject y;

    public xda(vea veaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = veaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.h = z;
        this.n = heaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.y;
        Object obj = this.x;
        switch (b) {
            case 0:
                TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer = (TLRPC.TL_messages_addPollAnswer) tLObject;
                TLObject tLObject2 = (TLObject) obj;
                TLObject tLObject3 = this.c;
                boolean z = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                vea veaVar = this.b;
                k97 k97Var = this.d;
                String str = this.e;
                hea heaVar = this.f;
                boolean z2 = this.h;
                hea heaVar2 = this.n;
                Object obj2 = this.r;
                HashMap hashMap = this.s;
                boolean z3 = this.w;
                if (z) {
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_messages_addPollAnswer.answer.input_media = tL_inputMediaDocument;
                    veaVar.N(tLObject2, k97Var, str, heaVar, z2, heaVar2, obj2, hashMap, z3);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    tL_inputPhoto.file_reference = photo.file_reference;
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                    tL_inputMediaPhoto.id = tL_inputPhoto;
                    tL_messages_addPollAnswer.answer.input_media = tL_inputMediaPhoto;
                    veaVar.N(tLObject2, k97Var, str, heaVar, z2, heaVar2, obj2, hashMap, z3);
                    return;
                } else if (heaVar2 != null) {
                    heaVar2.c();
                    return;
                } else {
                    return;
                }
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                nvb resourceProvider = eVar.getResourceProvider();
                ck j = ck.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, dk.b);
                vea veaVar2 = this.b;
                TLObject tLObject4 = this.c;
                k97 k97Var2 = this.d;
                new jpb(context, resourceProvider, j, new rca(veaVar2, tLObject4, k97Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(k97Var2);
                veaVar2.g(arrayList);
                return;
        }
    }

    public xda(vea veaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = veaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.h = z;
        this.n = heaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
