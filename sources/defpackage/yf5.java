package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yf5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yf5(lg5 lg5Var, f71 f71Var, int[] iArr, f71 f71Var2) {
        this.a = (byte) 0;
        this.b = lg5Var;
        this.c = f71Var;
        this.e = iArr;
        this.d = f71Var2;
    }

    private final void a() {
        l47 l47Var = (l47) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = l47Var.K1;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_reactions)) {
            TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject;
            arrayList.clear();
            arrayList.addAll(tL_messages_reactions.reactions);
            l47.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
            l47Var.getNotificationCenter().k(v18.k3, 0L);
        }
        l47Var.N1 = false;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.run():void");
    }

    public yf5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
