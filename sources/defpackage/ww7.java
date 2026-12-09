package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ww7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ww7(o09 o09Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = o09Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww7.a():void");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww7.run():void");
    }

    public ww7(cx7 cx7Var, ArrayList arrayList, wn6 wn6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = cx7Var;
        this.c = arrayList;
        this.e = wn6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public ww7(i99 i99Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = i99Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public ww7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
