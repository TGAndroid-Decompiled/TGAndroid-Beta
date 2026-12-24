package defpackage;

import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
public final class zoa implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zoa(p94 p94Var, xx4 xx4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = p94Var;
        this.e = xx4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zoa.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zoa.run():void");
    }

    public zoa(yx1 yx1Var, ef efVar, boolean[] zArr, boolean z, fi7 fi7Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = yx1Var;
        this.c = efVar;
        this.d = zArr;
        this.b = z;
        this.e = fi7Var;
        this.h = tL_webPage;
    }

    public zoa(yx1 yx1Var, eg2 eg2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = yx1Var;
        this.c = eg2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public zoa(vd2 vd2Var, TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = vd2Var;
        this.e = tLMethod_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public zoa(j03 j03Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = j03Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public zoa(j63 j63Var, TLObject tLObject, f81 f81Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = j63Var;
        this.d = tLObject;
        this.e = f81Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public zoa(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public zoa(r18 r18Var, vj6 vj6Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 13;
        this.c = r18Var;
        this.d = vj6Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public zoa(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public zoa(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public zoa(String str, String str2, boolean z, HashSet hashSet, c8 c8Var, h8c h8cVar) {
        this.a = (byte) 12;
        this.h = str;
        this.c = str2;
        this.b = z;
        this.d = hashSet;
        this.e = c8Var;
        this.f = h8cVar;
    }
}
