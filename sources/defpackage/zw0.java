package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.LaunchActivity;
public final class zw0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zw0(d81 d81Var, h01[] h01VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = d81Var;
        this.e = h01VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                cn.g3(new rv((ly0) obj4, (String) obj, tLObject, tL_error, this.b, (gy0) obj2, (iy0) obj3));
                return;
            case 1:
                cn.g3(new pg(tLObject, this.b, (ef) obj4, (Context) obj, (z6c) obj2, (po5) obj3));
                return;
            case 2:
                cn.g3(new pg((dh2) obj4, this.b, tLObject, (lv0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                cn.g3(new rv(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (hr1) obj3));
                return;
            case 4:
                cn.g3(new rv((ef) obj4, (j31) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.I1;
                cn.g3(new rv((LaunchActivity) obj4, tLObject, (j31) obj2, tL_error, (cq7) obj3, this.b, (String) obj, (byte) 10));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                cn.g3(new rv((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (mc6) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.I1;
                cn.g3(new rv((LaunchActivity) obj4, tL_error, tLObject, this.b, (ef) obj2, (mc6) obj3, (String) obj));
                return;
            case 8:
                cn.g3(new rv((je7) obj4, this.b, (ArrayList) obj, (jv6) obj2, tL_error, tLObject, (cq7) obj3));
                return;
            case 9:
                cn.g3(new pg(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (wv1) obj2, (dx5) obj3, (byte) 9));
                return;
            case 10:
                cn.g3(new pg((xy8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 10));
                return;
            case 11:
                cn.g3(new pg((d81) obj4, tLObject, (h01[]) obj, (z6c) obj2, this.b, (TLMethod_messages_checkChatInvite) obj3));
                return;
            case 12:
                cn.g3(new pk7((d81) obj4, (h01[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 29));
                return;
            case 13:
                cn.g3(new rv((ef) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLMethod_stickers_addStickerToSet) obj3));
                return;
            default:
                cn.g3(new pg((uqb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public zw0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public zw0(d81 d81Var, h01[] h01VarArr, z6c z6cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = d81Var;
        this.d = h01VarArr;
        this.e = z6cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    public zw0(uqb uqbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = uqbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public zw0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public zw0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public zw0(LaunchActivity launchActivity, int i, ef efVar, mc6 mc6Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = efVar;
        this.f = mc6Var;
        this.d = str;
    }

    public zw0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
